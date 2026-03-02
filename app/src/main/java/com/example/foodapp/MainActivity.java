package com.example.foodapp;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText name;
    CheckBox pizza, burger, dosa;
    Spinner spinner;
    RadioGroup radioGroup;
    ToggleButton toggle;
    Button orderBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.customerName);
        pizza = findViewById(R.id.pizza);
        burger = findViewById(R.id.burger);
        dosa = findViewById(R.id.dosa);
        spinner = findViewById(R.id.spinner);
        radioGroup = findViewById(R.id.radioGroup);
        toggle = findViewById(R.id.toggleExtra);
        orderBtn = findViewById(R.id.orderBtn);

        ArrayAdapter adapter = ArrayAdapter.createFromResource(this,
                R.array.city, android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);

        orderBtn.setOnClickListener(v -> {

            String result = "Customer: " + name.getText().toString() + "\n";
            if (pizza.isChecked()) result += "Pizza\n";
            if (burger.isChecked()) result += "Burger\n";
            if (dosa.isChecked()) result += "Dosa\n";

            result += "City: " + spinner.getSelectedItem().toString() + "\n";

            int selected = radioGroup.getCheckedRadioButtonId();
            RadioButton rb = findViewById(selected);

            result += "Type: " + rb.getText() + "\n";

            if (toggle.isChecked())
                result += "Extra Cheese Added\n";

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("order", result);
            startActivity(intent);
        });
    }
}

