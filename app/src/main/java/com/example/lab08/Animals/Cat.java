package com.example.lab08.Animals;

import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class Cat implements Animal {
    private final SoundManager soundManager;
    public Cat(SoundManager soundManager) {
        this.soundManager = soundManager;
    }

    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public int getImageResource() {
        return R.drawable.cat;
    }

    @Override
    public void makeSound() {
        soundManager.play(R.raw.cat);
    }
}
