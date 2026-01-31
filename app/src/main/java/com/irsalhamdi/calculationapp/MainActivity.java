package com.irsalhamdi.calculationapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText weightField;
    Button calculateButton;
    TextView resultField;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        findView();
        buttonClicked();
    }

    private void findView(){
        weightField = findViewById(R.id.weightField);
        resultField = findViewById(R.id.resultField);
        calculateButton = findViewById(R.id.calculateButton);
    }

    private void buttonClicked() {
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String weightInput = weightField.getText().toString();
                if (weightInput.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please input your weight", Toast.LENGTH_SHORT).show();
                } else {
                    Double result = calculateBMI(weightInput);
                    resultField.setText(String.valueOf(result));
                }
            }
        });
    }

    private double calculateBMI(String request) {
        double weight = Integer.parseInt(request);
        return weight * 0.0254;
    }
}