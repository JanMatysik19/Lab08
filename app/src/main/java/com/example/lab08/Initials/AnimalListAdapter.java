package com.example.lab08.Initials;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab08.Animals.Animal;
import com.example.lab08.Managers.SoundManager;
import com.example.lab08.R;

public class AnimalListAdapter extends RecyclerView.Adapter<AnimalListAdapter.ViewHolder> {
    private Animal[] animals;

    public AnimalListAdapter(SoundManager s) {
        animals = AnimalsData.createAnimalsArray(s);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        var view = LayoutInflater.from(parent.getContext()).inflate(R.layout.animal_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        var animal = animals[position];
        holder.getAnimalIv().setImageResource(animal.getImageResource());
        holder.getNameTv().setText(animal.getName());
        holder.getAnimalItem().setOnClickListener(v -> animal.makeSound());
    }

    @Override
    public int getItemCount() {
        return animals.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ConstraintLayout animalItem;
        private final TextView nameTv;
        private final ImageView animalIv;

        public ViewHolder(View itemView) {
            super(itemView);

            animalItem = itemView.findViewById(R.id.animalItem);
            nameTv = animalItem.findViewById(R.id.nameTv);
            animalIv = animalItem.findViewById(R.id.animalIv);
        }

        public TextView getNameTv() {
            return nameTv;
        }

        public ImageView getAnimalIv() {
            return animalIv;
        }

        public ConstraintLayout getAnimalItem() {
            return animalItem;
        }
    }
}
