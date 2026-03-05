package com.example.click;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {

    private EditText etA, etB;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        etA = findViewById(R.id.etA);
        etB = findViewById(R.id.etB);
        txtResult = findViewById(R.id.txtResult);

        Button btnPlus = findViewById(R.id.btnPlus);
        Button btnMinus = findViewById(R.id.btnMinus);
        Button btnMul = findViewById(R.id.btnMul);
        Button btnDiv = findViewById(R.id.btnDiv);
        Button btnClear = findViewById(R.id.btnClear);
        Button btnBack = findViewById(R.id.btnBack);

        btnPlus.setOnClickListener(v -> calculate('+'));
        btnMinus.setOnClickListener(v -> calculate('-'));
        btnMul.setOnClickListener(v -> calculate('*'));
        btnDiv.setOnClickListener(v -> calculate('/'));

        btnClear.setOnClickListener(v -> {
            etA.setText("");
            etB.setText("");
            txtResult.setText("Результат: ");
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void calculate(char op) {
        String aStr = etA.getText().toString().trim();
        String bStr = etB.getText().toString().trim();

        if (TextUtils.isEmpty(aStr) || TextUtils.isEmpty(bStr)) {
            txtResult.setText("Результат: введите оба числа");
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(aStr);
            b = Double.parseDouble(bStr);
        } catch (NumberFormatException e) {
            txtResult.setText("Результат: ошибка ввода");
            return;
        }

        double res;

        switch (op) {
            case '+': res = a + b; break;
            case '-': res = a - b; break;
            case '*': res = a * b; break;
            case '/':
                if (b == 0) {
                    txtResult.setText("Результат: деление на 0 нельзя");
                    return;
                }
                res = a / b;
                break;
            default:
                return;
        }

        txtResult.setText("Результат: " + res);
    }
}