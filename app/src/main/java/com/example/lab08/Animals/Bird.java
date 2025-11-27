package com.example.lab08.Animals;

import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class Bird implements Animal {
    private final SoundManager soundManager;
    public Bird(SoundManager soundManager) {
        this.soundManager = soundManager;
    }

    @Override
    public String getName() {
        return "Ptak";
    }

    @Override
    public int getImageResource() {
        return R.drawable.bird;
    }

    @Override
    public void makeSound() {
        soundManager.play(R.raw.bird);
    }
}
