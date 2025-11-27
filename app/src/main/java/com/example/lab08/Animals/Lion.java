package com.example.lab08.Animals;

import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class Lion implements Animal {
    private final SoundManager soundManager;
    public Lion(SoundManager soundManager) {
        this.soundManager = soundManager;
    }

    @Override
    public String getName() {
        return "Lew";
    }

    @Override
    public int getImageResource() {
        return R.drawable.lion;
    }

    @Override
    public void makeSound() {
        soundManager.play(R.raw.lion);
    }
}
