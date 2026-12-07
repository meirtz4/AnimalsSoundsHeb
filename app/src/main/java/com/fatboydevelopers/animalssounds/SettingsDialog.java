package com.fatboydevelopers.animalssounds;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Window;

import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsDialog extends AppCompatDialog {

    public SettingsDialog(Context context) {
        super(context);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.settings);

        SharedPreferences preferences = Preferences.get(getContext());
        SwitchCompat enableAnimalsNames = findViewById(R.id.switchEnableAnimalsNames);
        enableAnimalsNames.setChecked(
                preferences.getBoolean(Preferences.ENABLE_ANIMALS_NAMES, false));
        enableAnimalsNames.setOnCheckedChangeListener((button, isChecked) ->
                preferences.edit()
                        .putBoolean(Preferences.ENABLE_ANIMALS_NAMES, isChecked)
                        .apply());
    }
}
