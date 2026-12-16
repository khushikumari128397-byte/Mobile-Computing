
package com.example.practical17;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editUsername, editPassword;
    Button btnLogin;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtResult = findViewById(R.id.txtResult);

        btnLogin.setOnClickListener(v -> {

            String username = editUsername.getText().toString();
            String password = editPassword.getText().toString();

            if (!username.isEmpty() && !password.isEmpty()) {
                txtResult.setText("Login Successful!");
            } else {
                txtResult.setText("Please enter username and password");
            }
        });
    }
}
