package com.faiyaz.androidapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FuelEstimateApp extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fuel_estimate_app);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnCost , backHome ;
        EditText distance , efficiency , price ;
        TextView result;


        btnCost = findViewById(R.id.btnCalc);
        distance = findViewById(R.id.textDist);
        efficiency = findViewById(R.id.textEffi);
        price = findViewById(R.id.textPrice);
        result = findViewById(R.id.calcShow);


        backHome = findViewById(R.id.backHome);


        btnCost.setOnClickListener(v->{


                String dist = distance.getText().toString();
            String effi = efficiency.getText().toString();
            String Price = price.getText().toString();

            int d = Integer.parseInt(dist);
            int e = Integer.parseInt(effi);
            int p = Integer.parseInt(Price);


            int ans = (d/e) * p ;

            result.setText(""+ans+" BDT");


        });

        backHome.setOnClickListener(v->{


            Intent intent = new Intent(FuelEstimateApp.this, MainActivity.class);
            startActivity(intent);


        });










    }
}