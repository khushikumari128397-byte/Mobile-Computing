
package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNumber;
    Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber = findViewById(R.id.etNumber);
        btnCall = findViewById(R.id.btnCall);

        btnCall.setOnClickListener(v -> {

            String number = etNumber.getText().toString();

            if (number.isEmpty()) {
                Toast.makeText(this,
                        "Please Enter Number",
                        Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:" + number)
                );
                startActivity(intent);
            }
        });
    }
}
