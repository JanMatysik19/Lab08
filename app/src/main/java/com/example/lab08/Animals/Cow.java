package com.example.lab08.Animals;

import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class Cow implements Animal {
    private final SoundManager soundManager;
    public Cow(SoundManager soundManager) {
        this.soundManager = soundManager;
    }

    @Override
    public void makeSound() {
        soundManager.play(R.raw.cow);
    }

    @Override
    public int getImageResource() {
        return R.drawable.cow;
    }

    @Override
    public String getName() {
        return "Krowa";
    }
}
