package com.example.user; // Убедитесь, что тут ваш пакет!

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

public class AnimeImageFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_anim_image, container, false);

        ImageView image = rootView.findViewById(R.id.animeImage);

        if (getContext() != null) {
            Animation animation = AnimationUtils.loadAnimation(getContext(), R.anim.logo_rotate_animation);
            image.startAnimation(animation);
        }

        return rootView;
    }
}