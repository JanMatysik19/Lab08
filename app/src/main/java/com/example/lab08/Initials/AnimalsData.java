package com.example.lab08.Initials;

import com.example.lab08.Animals.Bird;
import com.example.lab08.Animals.Animal;
import com.example.lab08.Animals.Cat;
import com.example.lab08.Animals.Cow;
import com.example.lab08.Animals.Dog;
import com.example.lab08.Animals.Lion;
import com.example.lab08.Managers.SoundManager;

public class AnimalsData {
    public static Animal[] createAnimalsArray(SoundManager s) {
        return new Animal[] {
            new Dog(s), new Cat(s), new Cow(s), new Bird(s), new Lion(s)
        };
    }
}
