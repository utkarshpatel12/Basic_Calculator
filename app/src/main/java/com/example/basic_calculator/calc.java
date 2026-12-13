
package com.example.basic_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.basic_calculator.R;

public class calc extends AppCompatActivity {

    EditText inputNum;
    Button equals, clear, add, sub, mul, div, num0, num1, num2, num3, num4, num5, num6, num7, num8, num9;

    double n1, n2, result;
    String operator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculator);

        inputNum = findViewById(R.id.inNum);

        equals = findViewById(R.id.equbtn);
        clear = findViewById(R.id.clrbtn);

        add = findViewById(R.id.plusbtn);
        sub = findViewById(R.id.minusbtn);
        mul = findViewById(R.id.mulbtn);
        div = findViewById(R.id.divbtn);

        num0 = findViewById(R.id.n0);
        num1 = findViewById(R.id.n1);
        num2 = findViewById(R.id.n2);
        num3 = findViewById(R.id.n3);
        num4 = findViewById(R.id.n4);
        num5 = findViewById(R.id.n5);
        num6 = findViewById(R.id.n6);
        num7 = findViewById(R.id.n7);
        num8 = findViewById(R.id.n8);
        num9 = findViewById(R.id.n9);

        num0.setOnClickListener(v -> inputNum.append("0"));
        num1.setOnClickListener(v -> inputNum.append("1"));
        num2.setOnClickListener(v -> inputNum.append("2"));
        num3.setOnClickListener(v -> inputNum.append("3"));
        num4.setOnClickListener(v -> inputNum.append("4"));
        num5.setOnClickListener(v -> inputNum.append("5"));
        num6.setOnClickListener(v -> inputNum.append("6"));
        num7.setOnClickListener(v -> inputNum.append("7"));
        num8.setOnClickListener(v -> inputNum.append("8"));
        num9.setOnClickListener(v -> inputNum.append("9"));

        add.setOnClickListener(v -> setOperator("+"));
        sub.setOnClickListener(v -> setOperator("-"));
        mul.setOnClickListener(v -> setOperator("*"));
        div.setOnClickListener(v -> setOperator("/"));

        equals.setOnClickListener(v -> calculate());

        clear.setOnClickListener(v -> {
            inputNum.setText("");
            operator = "";
            n1 = 0;
            n2 = 0;
        });
    }

    void setOperator(String op) {
        if (inputNum.getText().toString().isEmpty()) return;

        n1 = Double.parseDouble(inputNum.getText().toString());
        operator = op;
        inputNum.setText("");
    }

    void calculate() {

        if (operator.isEmpty() ||
                inputNum.getText().toString().isEmpty()) return;

        n2 = Double.parseDouble(inputNum.getText().toString());

        switch (operator) {
            case "+":
                result = n1 + n2;
                break;

            case "-":
                result = n1 - n2;
                break;

            case "*":
                result = n1 * n2;
                break;

            case "/":
                if (n2 == 0) {
                    Toast.makeText(this, "Cannot divide by zero",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                result = n1 / n2;
                break;
        }

        inputNum.setText(String.valueOf(result));
        operator = "";
    }
}
 