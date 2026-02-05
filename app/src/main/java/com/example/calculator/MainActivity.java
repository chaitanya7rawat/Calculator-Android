package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Calculator instance
    private Calculator calculator;

    // UI Components
    private TextView textViewResult;
    private TextView textViewHistory;
    private Button buttonToggleMode;

    // Digit Buttons
    private Button button0, button1, button2, button3, button4;
    private Button button5, button6, button7, button8, button9;

    // Operator Buttons
    private Button buttonAdd, buttonSubtract, buttonMultiply, buttonDivide;
    private Button buttonEquals, buttonClear;

    // Current display text
    private String currentDisplay = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Calculator
        calculator = new Calculator();

        // Initialize Views
        initializeViews();

        // Set up listeners
        setupDigitButtonListeners();
        setupOperatorButtonListeners();
        setupControlButtonListeners();
    }

    private void initializeViews() {
        // TextViews
        textViewResult = findViewById(R.id.textViewResult);
        textViewHistory = findViewById(R.id.textViewHistory);

        // Digit Buttons
        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);

        // Operator Buttons
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);

        // Control Buttons
        buttonEquals = findViewById(R.id.buttonEquals);
        buttonClear = findViewById(R.id.buttonClear);
        buttonToggleMode = findViewById(R.id.buttonToggleMode);
    }

    private void setupDigitButtonListeners() {
        View.OnClickListener digitListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                String digit = button.getText().toString();
                handleDigitClick(digit);
            }
        };

        button0.setOnClickListener(digitListener);
        button1.setOnClickListener(digitListener);
        button2.setOnClickListener(digitListener);
        button3.setOnClickListener(digitListener);
        button4.setOnClickListener(digitListener);
        button5.setOnClickListener(digitListener);
        button6.setOnClickListener(digitListener);
        button7.setOnClickListener(digitListener);
        button8.setOnClickListener(digitListener);
        button9.setOnClickListener(digitListener);
    }

    private void setupOperatorButtonListeners() {
        View.OnClickListener operatorListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                String operator = button.getText().toString();
                handleOperatorClick(operator);
            }
        };

        buttonAdd.setOnClickListener(operatorListener);
        buttonSubtract.setOnClickListener(operatorListener);
        buttonMultiply.setOnClickListener(operatorListener);
        buttonDivide.setOnClickListener(operatorListener);
    }

    private void setupControlButtonListeners() {
        // Equals Button
        buttonEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleEqualsClick();
            }
        });

        // Clear Button
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleClearClick();
            }
        });

        // Toggle Mode Button
        buttonToggleMode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleToggleModeClick();
            }
        });
    }

    private void handleDigitClick(String digit) {
        calculator.push(digit);
        currentDisplay += digit + " ";
        textViewResult.setText(currentDisplay);
    }

    private void handleOperatorClick(String operator) {
        calculator.push(operator);
        currentDisplay += operator + " ";
        textViewResult.setText(currentDisplay);
    }

    private void handleEqualsClick() {
        int result = calculator.calculate();

        // Display result
        textViewResult.setText(String.valueOf(result));

        // Add to history if in advance mode
        if (calculator.isAdvanceMode()) {
            String operation = currentDisplay + "= " + result;
            calculator.addToHistory(operation);
            textViewHistory.setText(calculator.getHistoryText());
        }

        // Clear for next calculation
        calculator.clear();
        currentDisplay = "";
    }

    private void handleClearClick() {
        calculator.clear();
        currentDisplay = "";
        textViewResult.setText("0");
    }

    private void handleToggleModeClick() {
        calculator.toggleMode();

        if (calculator.isAdvanceMode()) {
            // Switch to Advance Mode
            buttonToggleMode.setText("Standard - No History");
            textViewHistory.setVisibility(View.VISIBLE);
            textViewHistory.setText(calculator.getHistoryText());
        } else {
            // Switch to Standard Mode
            buttonToggleMode.setText("Advance - With History");
            textViewHistory.setVisibility(View.GONE);
        }
    }
}
