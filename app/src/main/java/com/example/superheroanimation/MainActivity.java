package com.example.superheroanimation;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageSuperhero;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageSuperhero = findViewById(R.id.imageSuperhero);

        imageSuperhero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                imageSuperhero.animate().alpha(0f).setDuration(1000).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        imageSuperhero.animate().alpha(1f).setDuration(1000);
                    }
                });

                imageSuperhero.animate().scaleX(1.5f).scaleY(1.5f).setDuration(1000).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        imageSuperhero.animate().scaleX(1f).scaleY(1f).setDuration(1000);
                    }
                });

                imageSuperhero.animate().translationX(300f).translationY(300f).setDuration(1000).withEndAction(new Runnable() {
                    @Override
                    public void run() {
                        imageSuperhero.animate().translationX(0f).translationY(0f).setDuration(1000);
                    }
                });
            }
        });
    }
}