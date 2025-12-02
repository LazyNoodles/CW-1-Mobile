package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultTextView;
    private TextView inputTextView;

    // Calculator state variables
    private double firstNumber = 0;
    private double secondNumber = 0;
    private String currentOperator = "";
    private boolean isNewCalculation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);
        inputTextView = findViewById(R.id.inputTextView);

        setupNumberButton(R.id.button_0, "0");
        setupNumberButton(R.id.button_1, "1");
        setupNumberButton(R.id.button_2, "2");
        setupNumberButton(R.id.button_3, "3");
        setupNumberButton(R.id.button_4, "4");
        setupNumberButton(R.id.button_5, "5");
        setupNumberButton(R.id.button_6, "6");
        setupNumberButton(R.id.button_7, "7");
        setupNumberButton(R.id.button_8, "8");
        setupNumberButton(R.id.button_9, "9");

        setupOperatorButton(R.id.addButton, "+");
        setupOperatorButton(R.id.subtractButton, "-");
        setupOperatorButton(R.id.multiplyButton, "×");
        setupOperatorButton(R.id.divideButton, "÷");

        setupDecimalButton();
        setupEqualsButton();
        setupClearButton();
        setupClearAllButton();
    }

    private void setupNumberButton(int buttonId, final String number) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleNumberInput(number);
            }
        });
    }

    private void setupOperatorButton(int buttonId, final String operator) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleOperatorInput(operator);
            }
        });
    }

    private void setupDecimalButton() {
        Button button = findViewById(R.id.decimalButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String currentText = resultTextView.getText().toString();
                if (!currentText.contains(".")) {
                    resultTextView.setText(currentText + ".");
                }
            }
        });
    }

    private void setupEqualsButton() {
        Button button = findViewById(R.id.equalsButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult();
            }
        });
    }

    private void setupClearButton() {
        Button button = findViewById(R.id.clearButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clear last entry
                resultTextView.setText("0");
                isNewCalculation = true;
            }
        });
    }

    private void setupClearAllButton() {
        Button button = findViewById(R.id.clearAllButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resultTextView.setText("0");
                inputTextView.setText("");
                firstNumber = 0;
                secondNumber = 0;
                currentOperator = "";
                isNewCalculation = true;
            }
        });
    }

    private void handleNumberInput(String number) {
        String currentText = resultTextView.getText().toString();

        if (isNewCalculation || currentText.equals("0")) {
            resultTextView.setText(number);
            isNewCalculation = false;
        } else {
            resultTextView.setText(currentText + number);
        }
    }

    private void handleOperatorInput(String operator) {
        String currentText = resultTextView.getText().toString();

        try {
            firstNumber = Double.parseDouble(currentText);
            currentOperator = operator;
            inputTextView.setText(currentText + " " + operator);
            isNewCalculation = true;
        } catch (NumberFormatException e) {
            showToast("Invalid number");
        }
    }

    private void calculateResult() {
        if (currentOperator.isEmpty()) {
            return;
        }

        String currentText = resultTextView.getText().toString();

        try {
            secondNumber = Double.parseDouble(currentText);
            double result = 0;

            switch (currentOperator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    if (secondNumber == 0) {
                        showToast("Cannot divide by zero!");
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
            }

            // Display the full calculation in input area
            inputTextView.setText(firstNumber + " " + currentOperator + " " + secondNumber + " =");

            if (result == (long) result) {
                resultTextView.setText(String.format("%d", (long) result));
            } else {
                resultTextView.setText(String.format("%s", result));
            }

            currentOperator = "";
            isNewCalculation = true;

        } catch (NumberFormatException e) {
            showToast("Invalid calculation");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}