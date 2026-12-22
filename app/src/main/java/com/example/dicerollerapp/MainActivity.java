package com.example.dicerollerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImageView;
    private final Random random = new Random();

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

        diceImageView = findViewById(R.id.diceImageView);
        Button rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        // أنيميشن دوران وتكبير خفيف لإعطاء مظهر تفاعلي واحترافي
        diceImageView.animate()
                .rotationBy(360f)
                .scaleX(1.15f)
                .scaleY(1.15f)
                .setDuration(250)
                .withEndAction(() -> diceImageView.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(150)
                        .start())
                .start();

        // توليد رقم عشوائي من 1 إلى 6
        int randomNumber = random.nextInt(6) + 1;

        // تحديث صورة النرد بناءً على الرقم العشوائي
        int drawableResource;
        switch (randomNumber) {
            case 1:
                drawableResource = R.drawable.dice_1;
                break;
            case 2:
                drawableResource = R.drawable.dice_2;
                break;
            case 3:
                drawableResource = R.drawable.dice_3;
                break;
            case 4:
                drawableResource = R.drawable.dice_4;
                break;
            case 5:
                drawableResource = R.drawable.dice_5;
                break;
            default:
                drawableResource = R.drawable.dice_6;
                break;
        }

        diceImageView.setImageResource(drawableResource);
    }
}
