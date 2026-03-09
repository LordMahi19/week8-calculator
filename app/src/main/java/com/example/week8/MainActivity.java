package com.example.week8;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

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

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult = findViewById(R.id.textResult);

        Button buttonPlus = findViewById(R.id.buttonPlus);
        Button buttonMinus = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(view -> calculateResult("+"));
        buttonMinus.setOnClickListener(view -> calculateResult("-"));
        buttonMultiply.setOnClickListener(view -> calculateResult("*"));
        buttonDivide.setOnClickListener(view -> calculateResult("/"));
    }

    private void calculateResult(String operation) {
        String num1String = inputFirstNumber.getText().toString();
        String num2String = inputSecondNumber.getText().toString();

        if (num1String.isEmpty() || num2String.isEmpty()) {
            textResult.setText("Please enter both numbers");
            return;
        }

        try {
            float num1 = Float.parseFloat(num1String);
            float num2 = Float.parseFloat(num2String);
            float result = 0f;

            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        textResult.setText("Cannot divide by zero");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            textResult.setText(String.valueOf(result));

        } catch (NumberFormatException e) {
            textResult.setText("Invalid input");
        }
    }
}