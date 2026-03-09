package com.example.vividhweek8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText input1;
    private EditText input2;
    private TextView result;
    private Button add;
    private Button subtract;
    private Button multiply;
    private Button divide;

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
        input1 = findViewById(R.id.Input1);
        input2 = findViewById(R.id.input2);
        result = findViewById(R.id.Resultoutput);
        add = findViewById(R.id.Addition);
        subtract = findViewById(R.id.subtract);
        multiply = findViewById(R.id.multiply);
        divide = findViewById(R.id.divide);
    }

    public void add(View view) {
        double num1 = Double.parseDouble(input1.getText().toString());
        double num2 = Double.parseDouble(input2.getText().toString());
        double sum = num1 + num2;
        result.setText(String.valueOf(sum));
    }

    public void subtract(View view) {
        double num1 = Double.parseDouble(input1.getText().toString());
        double num2 = Double.parseDouble(input2.getText().toString());
        double sub = num1 - num2;
        result.setText(String.valueOf(sub));
    }

    public void multiply(View view) {
        double num1 = Double.parseDouble(input1.getText().toString());
        double num2 = Double.parseDouble(input2.getText().toString());
        double mul = num1 * num2;
        result.setText(String.valueOf(mul));
    }

    public void divide(View view) {
        double num1 = Double.parseDouble(input1.getText().toString());
        double num2 = Double.parseDouble(input2.getText().toString());
        double div = num1 / num2;
        result.setText(String.valueOf(div));
    }
}
