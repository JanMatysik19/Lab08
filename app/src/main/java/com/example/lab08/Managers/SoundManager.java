package com.example.lab08.Managers;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundManager {

    private static MediaPlayer player;
    private final Context ctx;

    public SoundManager(Context ctx) {
        this.ctx = ctx;
    }

    public void play(int resource) {
        try {
            if(player.isPlaying()) return;
        } catch (Exception ignore) { }

        player = MediaPlayer.create(ctx, resource);
        player.start();
        player.setOnCompletionListener(m -> {
            m.stop();
            m.release();
        });
    }
}
