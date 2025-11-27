package com.example.lab08.Animals;

import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class Dog implements Animal {
    private final SoundManager soundManager;
    public Dog(SoundManager soundManager) {
        this.soundManager = soundManager;
    }

    @Override
    public void makeSound() {
        soundManager.play(R.raw.dog);
    }

    @Override
    public int getImageResource() {
        return R.drawable.dog;
    }

    @Override
    public String getName() {
        return "Pies";
    }
}
