package com.example.mealrater;

import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RatingBar;

public class RateMealDialog extends DialogFragment {

    public interface SaveRatingListener {
        void didFinishRatingDialog(int rating);
    }

    public RateMealDialog() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.dialog_rate_meal, container);

        if (getDialog() != null) {
            getDialog().setTitle("Rate Meal");
        }

        RatingBar ratingBar = view.findViewById(R.id.ratingBar);
        Button saveButton = view.findViewById(R.id.buttonSave);

        saveButton.setOnClickListener(v -> {
            SaveRatingListener activity =
                    (SaveRatingListener) getActivity();

            if (activity != null) {
                activity.didFinishRatingDialog((int) ratingBar.getRating());
            }

            if (getDialog() != null) {
                getDialog().dismiss();
            }
        });

        return view;
    }
}
