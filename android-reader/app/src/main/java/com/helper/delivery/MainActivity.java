package com.helper.delivery;

import android.app.Activity;
import android.os.Bundle;
import android.provider.Settings;
import android.content.Intent;
import android.widget.*;
import android.graphics.Color;

public class MainActivity extends Activity {

    TextView orderText, decisionText;
    EditText minutesInput, distanceInput, payInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(11,18,32));

        TextView title = new TextView(this);
        title.setText("DELIVERY PROFIT CHECKER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(23);
        layout.addView(title);

        orderText = new TextView(this);
        orderText.setTextColor(Color.WHITE);
        orderText.setText("Waiting for delivery notifications...");
        layout.addView(orderText);

        Button permission = new Button(this);
        permission.setText("Enable notification access");
        permission.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        );
        layout.addView(permission);

        payInput = addInput(layout, "Gross offer (€)", "8");
        minutesInput = addInput(layout, "Total time (minutes)", "30");
        distanceInput = addInput(layout, "Total distance (km)", "6");

        Button calculate = new Button(this);
        calculate.setText("CHECK DELIVERY OFFER");
        layout.addView(calculate);

        decisionText = new TextView(this);
        decisionText.setTextColor(Color.WHITE);
        decisionText.setTextSize(24);
        layout.addView(decisionText);

        calculate.setOnClickListener(v -> calculateOffer());

        setContentView(layout);
    }

    EditText addInput(LinearLayout layout, String label, String value) {
        TextView text = new TextView(this);
        text.setText(label);
        text.setTextColor(Color.WHITE);
        layout.addView(text);

        EditText input = new EditText(this);
        input.setText(value);
        input.setTextColor(Color.WHITE);
        input.setSingleLine(true);
        layout.addView(input);
        return input;
    }

    void calculateOffer() {
        try {
            double pay = Double.parseDouble(payInput.getText().toString());
            double minutes = Double.parseDouble(minutesInput.getText().toString());
            double km = Double.parseDouble(distanceInput.getText().toString());

            if (pay <= 0 || minutes <= 0 || km < 0) {
                decisionText.setText("CHECK INPUTS");
                return;
            }

            double fuel = km * 3 / 100 * 1.75;
            double maintenance = km * 0.06;
            double net = pay - fuel - maintenance;
            double hourly = net * 60 / minutes;

            String decision = hourly >= 15 ? "YES"
                : hourly >= 13 ? "BORDERLINE" : "NO";

            decisionText.setText(
                decision + "\nNet: €" + String.format("%.2f", net) +
                "\nNet/hour: €" + String.format("%.2f", hourly)
            );
        } catch (Exception e) {
            decisionText.setText("Please enter valid numbers.");
        }
    }
}
