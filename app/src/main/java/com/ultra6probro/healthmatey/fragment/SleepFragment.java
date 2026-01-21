package com.ultra6probro.healthmatey.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.ultra6probro.healthmatey.R;

import java.util.Calendar;

public class SleepFragment extends Fragment {

    private TimePicker timePicker;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sleep, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        timePicker = view.findViewById(R.id.timePicker);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnCopy = view.findViewById(R.id.btnCopy);
        btnShare = view.findViewById(R.id.btnShare);
        btnReset = view.findViewById(R.id.btnReset);
        resultCard = view.findViewById(R.id.resultCard);
        textResult = view.findViewById(R.id.textResult);

        resultCard.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateSleepCycles());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSleepCycles() {
        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);

        StringBuilder sb = new StringBuilder("Optimal wake-up times:\n");

        for (int i = 1; i <= 6; i++) {
            calendar.add(Calendar.MINUTE, 90);
            int wakeUpHour = calendar.get(Calendar.HOUR_OF_DAY);
            int wakeUpMinute = calendar.get(Calendar.MINUTE);
            sb.append(String.format("%02d:%02d", wakeUpHour, wakeUpMinute));
            if (i < 6) {
                sb.append(", ");
            }
        }

        resultText = sb.toString();
        textResult.setText(resultText);
        resultCard.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty() || getContext() == null) return;
        ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Sleep Cycle Result", resultText);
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
        resultText = "";
        resultCard.setVisibility(View.GONE);
        textResult.setText("Result will appear here.");
    }
}
