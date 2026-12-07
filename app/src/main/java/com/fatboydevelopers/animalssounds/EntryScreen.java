package com.fatboydevelopers.animalssounds;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

public class EntryScreen extends AppCompatActivity {

    private static final long DOUBLE_BACK_MILLIS = 1000;

    private final SoundPlayer mSoundPlayer = new SoundPlayer();
    private long mFirstBackPress = -DOUBLE_BACK_MILLIS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entry_screen);
        setUpFullScreen();
        setUpViewPager();
        setUpDoubleBackToExit();
    }

    @Override
    protected void onStop() {
        mSoundPlayer.stopAll();
        super.onStop();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideStatusBar();
        }
    }

    SoundPlayer getSoundPlayer() {
        return mSoundPlayer;
    }

    private void setUpFullScreen() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        View root = findViewById(R.id.root);
        // Keep the buttons clear of the navigation bar and the camera cutout.
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, windowInsets) -> {
            Insets insets = windowInsets.getInsets(
                    WindowInsetsCompat.Type.navigationBars()
                            | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        hideStatusBar();
    }

    private void hideStatusBar() {
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        controller.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        controller.hide(WindowInsetsCompat.Type.statusBars());
    }

    private void setUpViewPager() {
        ViewPager2 pager = findViewById(R.id.vpPager);
        pager.setAdapter(new CircularPagerAdapter(this));
        // Start in the middle, on the first page of a cycle, so swiping works both ways.
        if (pager.getCurrentItem() == 0) {
            pager.setCurrentItem(CircularPagerAdapter.START_PAGE, false);
        }
        RecyclerView pages = (RecyclerView) pager.getChildAt(0);
        pages.setOverScrollMode(View.OVER_SCROLL_NEVER);
        // A change of width (system bars, camera cutout, rotation) can leave the pager between
        // two pages, so line it up with the current page again.
        pager.addOnLayoutChangeListener((view, left, top, right, bottom,
                                         oldLeft, oldTop, oldRight, oldBottom) -> {
            if (right - left != oldRight - oldLeft) {
                view.post(() -> pages.scrollToPosition(pager.getCurrentItem()));
            }
        });
    }

    private void setUpDoubleBackToExit() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                long now = SystemClock.elapsedRealtime();
                if (now - mFirstBackPress < DOUBLE_BACK_MILLIS) {
                    finish();
                }
                mFirstBackPress = now;
            }
        });
    }

    /** Six pages of animals with the menu in the middle, repeating endlessly. */
    private static class CircularPagerAdapter extends FragmentStateAdapter {

        private static final int PAGES_PER_CYCLE = 7;
        private static final int MENU_PAGE = 3;
        private static final int CYCLES = 1000;
        static final int START_PAGE = PAGES_PER_CYCLE * (CYCLES / 2);

        CircularPagerAdapter(FragmentActivity activity) {
            super(activity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            if (position % PAGES_PER_CYCLE == MENU_PAGE) {
                return new MenuFragment();
            }
            return new ImagesFragment();
        }

        @Override
        public int getItemCount() {
            return PAGES_PER_CYCLE * CYCLES;
        }
    }
}
