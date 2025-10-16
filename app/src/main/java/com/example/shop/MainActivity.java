package com.example.shop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText thingET;
    private EditText madeinET;
    private EditText priceThingET;
    private EditText quantityET;
    private Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        thingET = findViewById(R.id.editThing);
        madeinET = findViewById(R.id.editMadein);
        priceThingET = findViewById(R.id.editPrice);
        quantityET = findViewById(R.id.editQuantity);
        btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (thingET.getText().toString().isEmpty() || madeinET.getText().toString().isEmpty() ||
                        priceThingET.getText().toString().isEmpty() || quantityET.getText().toString().isEmpty()) {
                    return;
                }

                try {
                    Shop shop = new Shop(
                            thingET.getText().toString(),
                            madeinET.getText().toString(),
                            Float.parseFloat(priceThingET.getText().toString()),
                            Integer.parseInt(quantityET.getText().toString())
                    );

                    Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                    intent.putExtra("shop", shop);
                    startActivity(intent);

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}