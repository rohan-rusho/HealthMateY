package com.ultra6probro.healthmatey.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.ultra6probro.healthmatey.R;

public class CaloriesFragment extends Fragment {

    private EditText editTextWeight, editTextDuration;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_calories, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextWeight = view.findViewById(R.id.editTextWeight);
        editTextDuration = view.findViewById(R.id.editTextDuration);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnCopy = view.findViewById(R.id.btnCopy);
        btnShare = view.findViewById(R.id.btnShare);
        btnReset = view.findViewById(R.id.btnReset);
        resultCard = view.findViewById(R.id.resultCard);
        textResult = view.findViewById(R.id.textResult);

        resultCard.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateCalories());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCalories() {
        String weightStr = editTextWeight.getText().toString().trim();
        String durationStr = editTextDuration.getText().toString().trim();

        if (weightStr.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(getContext(), "Please enter both weight and duration.", Toast.LENGTH_SHORT).show();
            return;
        }

        double weight;
        int duration;
        try {
            weight = Double.parseDouble(weightStr);
            duration = Integer.parseInt(durationStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (weight <= 0 || duration <= 0) {
            Toast.makeText(getContext(), "Enter positive values for weight and duration.", Toast.LENGTH_SHORT).show();
            return;
        }

        // MET value for generic, moderate exercise
        double met = 4.0;
        double caloriesBurned = (met * weight * 3.5) / 200 * duration;

        resultText = String.format("Estimated calories burned:\n%.2f kcal", caloriesBurned);
        textResult.setText(resultText);
        resultCard.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty() || getContext() == null) return;
        ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Calories Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextWeight.setText("");
        editTextDuration.setText("");
        resultText = "";
        resultCard.setVisibility(View.GONE);
        textResult.setText("Result will appear here.");
    }
}
