
package com.example.practical11;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButton;
    TextView txtMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButton = findViewById(R.id.imageButton);
        txtMessage = findViewById(R.id.txtMessage);

        imageButton.setOnClickListener(v -> {
            txtMessage.setText("Image Button Clicked!");

            Toast.makeText(this,
                    "Button Clicked",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
