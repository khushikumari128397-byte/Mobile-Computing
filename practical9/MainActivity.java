package com.example.practical9;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView result;

    Button btnAdd, btnSub, btnMul;
    Button btnDiv, btnMod, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);

        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnMod = findViewById(R.id.btnMod);
        btnClear = findViewById(R.id.btnClear);

        btnAdd.setOnClickListener(v -> calculate('+'));
        btnSub.setOnClickListener(v -> calculate('-'));
        btnMul.setOnClickListener(v -> calculate('*'));
        btnDiv.setOnClickListener(v -> calculate('/'));
        btnMod.setOnClickListener(v -> calculate('%'));

        btnClear.setOnClickListener(v -> {
            num1.setText("");
            num2.setText("");
            result.setText("Result: ");
        });
    }

    void calculate(char operator) {

        String a = num1.getText().toString().trim();
        String b = num2.getText().toString().trim();

        if (a.isEmpty() || b.isEmpty()) {
            Toast.makeText(this,
                    "Please enter both numbers",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double n1 = Double.parseDouble(a);
            double n2 = Double.parseDouble(b);
            double ans = 0;

            switch (operator) {

                case '+':
                    ans = n1 + n2;
                    break;

                case '-':
                    ans = n1 - n2;
                    break;

                case '*':
                    ans = n1 * n2;
                    break;

                case '/':
                    if (n2 == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    ans = n1 / n2;
                    break;

                case '%':
                    if (n2 == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    ans = n1 % n2;
                    break;
            }

            result.setText("Result: " + ans);

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Invalid Number",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
