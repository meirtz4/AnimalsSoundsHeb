package com.fatboydevelopers.animalssounds;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.SparseArray;

/**
 * Plays animal sounds. Different animals can sound together; an animal that is already sounding
 * is left to finish. Each player is released when its sound ends.
 */
class SoundPlayer {

    /** The players that are sounding now, by sound resource. */
    private final SparseArray<MediaPlayer> mPlayers = new SparseArray<>();

    void play(Context context, int soundResource) {
        if (mPlayers.get(soundResource) != null) {
            return;
        }
        MediaPlayer player = MediaPlayer.create(context, soundResource);
        if (player == null) {
            return;
        }
        mPlayers.put(soundResource, player);
        player.setOnCompletionListener(finished -> {
            finished.release();
            mPlayers.remove(soundResource);
        });
        player.start();
    }

    void stopAll() {
        for (int i = 0; i < mPlayers.size(); i++) {
            mPlayers.valueAt(i).release();
        }
        mPlayers.clear();
    }
}
