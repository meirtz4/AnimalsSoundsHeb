package com.fatboydevelopers.animalssounds;

import android.content.Context;
import android.media.MediaPlayer;

/** Plays one sound at a time and releases the player when it is done. */
class SoundPlayer {

    private MediaPlayer mPlayer;

    void play(Context context, int soundResource) {
        stop();
        mPlayer = MediaPlayer.create(context, soundResource);
        if (mPlayer == null) {
            return;
        }
        mPlayer.setOnCompletionListener(player -> stop());
        mPlayer.start();
    }

    void stop() {
        if (mPlayer != null) {
            mPlayer.release();
            mPlayer = null;
        }
    }
}
