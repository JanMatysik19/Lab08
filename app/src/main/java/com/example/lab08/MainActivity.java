package com.example.lab08;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab08.Initials.AnimalListAdapter;
import com.example.lab08.Initials.SpaceItemDecoration;
import com.example.lab08.Managers.SoundManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        var soundManager = new SoundManager(this);

        var mainRv = (RecyclerView) findViewById(R.id.mainRv);
        mainRv.setLayoutManager(new LinearLayoutManager(this));
        mainRv.addItemDecoration(new SpaceItemDecoration(100));
        mainRv.setAdapter(new AnimalListAdapter(soundManager));
    }
}