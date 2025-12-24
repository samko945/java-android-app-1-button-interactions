package com.example.app1_button_interactions;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        // Map animal buttons to their corresponding image resources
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

        // Map theme buttons to their corresponding colour resources
        Map<Integer, Integer[]> colourMap = Map.of(
                R.id.btnBlue, new Integer[]{R.color.blue, R.color.blue2},
                R.id.btnGreen, new Integer[]{R.color.green, R.color.green2},
                R.id.btnLight, new Integer[]{R.color.white, R.color.white2},
                R.id.btnPink, new Integer[]{R.color.pink, R.color.pink2}
        );

        // Define a click listener for animal buttons
        ImageView imageView = findViewById(R.id.imageView);

        View.OnClickListener animalListener = view -> {
            Integer resId = animalMap.get(view.getId());
            if (resId != null) {
                imageView.setImageResource(resId);
            }
        };
        // Set the click listener for each animal button
        for (Integer btnId : animalMap.keySet()) {
            Button button = findViewById(btnId);
            if (button != null) button.setOnClickListener(animalListener);
        }

        // Define a click listener for theme buttons
        View viewMain = findViewById(R.id.containerMain);
        View viewTwo = findViewById(R.id.containerTwo);

        if (viewMain == null || viewTwo == null) {
            Log.e("MainActivity", "containerMain or containerTwo not found");
            return;
        }

        View.OnClickListener colourListener = view -> {
            Integer[] resIds = colourMap.get(view.getId());
            if (resIds == null) return;

            Integer colourMain = resIds[0];
            Integer colourTwo = resIds[1];
            viewMain.setBackgroundColor(getColor(colourMain));
            viewTwo.setBackgroundColor(getColor(colourTwo));

        };
        // Set the click listener for each theme button
        for (int btnId : colourMap.keySet()) {
            Button button = findViewById(btnId);
            if (button != null) button.setOnClickListener(colourListener);
        }

        // Define and set click listener for the reset button
        Button btnReset = findViewById(R.id.btnReset);
        btnReset.setOnClickListener(view -> {
            imageView.setImageResource(R.drawable.placeholder);
            viewMain.setBackgroundColor(getColor(R.color.white));
            viewTwo.setBackgroundColor(getColor(R.color.white2));
        });

    }
}