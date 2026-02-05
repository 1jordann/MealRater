package com.example.mealrater;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity
        implements RateMealDialog.SaveRatingListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initRateButton();
    }

    private void initRateButton() {
        Button rateButton = findViewById(R.id.buttonRate);

        rateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RateMealDialog dialog = new RateMealDialog();
                dialog.show(getSupportFragmentManager(), "RateMeal");
            }
        });
    }


    @Override
    public void didFinishRatingDialog(int rating) {
        TextView textRating = findViewById(R.id.textRating);
        textRating.setText(rating + " Stars");
    }

}
