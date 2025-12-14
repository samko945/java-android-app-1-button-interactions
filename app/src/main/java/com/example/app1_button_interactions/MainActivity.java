package com.example.app1_button_interactions;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Button btnCat = findViewById(R.id.btnCat);
        Button btnGecko = findViewById(R.id.btnGecko);
        Button btnMouse = findViewById(R.id.btnMouse);
        Button btnDog = findViewById(R.id.btnDog);
        Button btnBird = findViewById(R.id.btnBird);
        Button btnLamb = findViewById(R.id.btnLamb);
        Button btnDolphin = findViewById(R.id.btnDolphin);
        Button btnLocust = findViewById(R.id.btnLocust);

        ImageView imageView = findViewById(R.id.imageView);

        Map<Integer, Integer> animalMap = Map.of(
                R.id.btnCat, R.drawable.cat,
                R.id.btnGecko, R.drawable.gecko,
                R.id.btnMouse, R.drawable.mouse,
                R.id.btnDog, R.drawable.dog,
                R.id.btnBird, R.drawable.bird,
                R.id.btnLamb, R.drawable.lamb,
                R.id.btnDolphin, R.drawable.dolphin,
                R.id.btnLocust, R.drawable.locust
        );

        View.OnClickListener listener = view -> {
            Integer resId = animalMap.get(view.getId());
            if (resId != null) {
                imageView.setImageResource(resId);
            }
        };

        Button[] buttons = { btnCat, btnGecko, btnMouse, btnDog, btnBird, btnLamb, btnDolphin, btnLocust };

        for (Button b: buttons) {
            b.setOnClickListener(listener);
        }

    }


}