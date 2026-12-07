package com.fatboydevelopers.animalssounds;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/** Opens this app's Play Store page so the user can rate it. */
final class StoreButton {

    private StoreButton() {
    }

    static void openStorePage(Context context) {
        String id = context.getPackageName();
        try {
            open(context, "market://details?id=" + id);
        } catch (ActivityNotFoundException noStoreApp) {
            try {
                open(context, "https://play.google.com/store/apps/details?id=" + id);
            } catch (ActivityNotFoundException noBrowser) {
                // Nothing on this device can show the page.
            }
        }
    }

    private static void open(Context context, String url) {
        context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
    }
}
