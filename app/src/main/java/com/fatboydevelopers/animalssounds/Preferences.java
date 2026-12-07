package com.fatboydevelopers.animalssounds;

import android.content.Context;
import android.content.SharedPreferences;

/** The app's stored settings. The names match earlier versions so settings survive an update. */
final class Preferences {

    static final String ENABLE_ANIMALS_NAMES = "ENABLE_ANIMALS_NAMES";
    private static final String FILE = "com.fatboydevelopers.animalssounds";

    private Preferences() {
    }

    static SharedPreferences get(Context context) {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }
}
