package com.fatboydevelopers.animalssounds;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** A page of six random animals. */
public class ImagesFragment extends Fragment {

    private static final int[] BUTTON_IDS = {
            R.id.animal_button_top_left, R.id.animal_button_top_middle,
            R.id.animal_button_top_right, R.id.animal_button_bottom_left,
            R.id.animal_button_bottom_middle, R.id.animal_button_bottom_right};

    private final List<Button> mButtons = new ArrayList<>();
    private final List<Animal> mAnimals = new ArrayList<>(Arrays.asList(Animal.values()));

    // Held in a field because SharedPreferences only keeps a weak reference to its listeners.
    private final SharedPreferences.OnSharedPreferenceChangeListener mPreferencesListener =
            (preferences, key) -> showAnimalNames(preferences);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.images_layout, container, false);
        Collections.shuffle(mAnimals);
        mButtons.clear();
        for (int i = 0; i < BUTTON_IDS.length; i++) {
            Button button = view.findViewById(BUTTON_IDS[i]);
            Animal animal = mAnimals.get(i);
            button.setBackgroundResource(animal.image);
            button.setContentDescription(getString(animal.name));
            button.setOnClickListener(v -> ((EntryScreen) requireActivity())
                    .getSoundPlayer().play(requireContext(), animal.sound));
            mButtons.add(button);
        }

        SharedPreferences preferences = Preferences.get(requireContext());
        preferences.registerOnSharedPreferenceChangeListener(mPreferencesListener);
        showAnimalNames(preferences);
        return view;
    }

    @Override
    public void onDestroyView() {
        Preferences.get(requireContext())
                .unregisterOnSharedPreferenceChangeListener(mPreferencesListener);
        mButtons.clear();
        super.onDestroyView();
    }

    private void showAnimalNames(SharedPreferences preferences) {
        boolean enabled = preferences.getBoolean(Preferences.ENABLE_ANIMALS_NAMES, false);
        for (int i = 0; i < mButtons.size(); i++) {
            mButtons.get(i).setText(enabled ? getString(mAnimals.get(i).name) : "");
        }
    }
}
