package com.faiyaz.androidapp;

import android.Manifest;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int count = 0 ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //1 create Object
        Button btnCount;

        TextView txtCount;

        Button resetBtn,fuelApp ,userForm , btnFragment ;

        //Bind UI with the java

        btnCount = findViewById(R.id.countbtn);
        txtCount =findViewById(R.id.counter);
        resetBtn = findViewById(R.id.resetbtn);
        fuelApp = findViewById(R.id.fuel);
        userForm = findViewById(R.id.userForm);
        btnFragment = findViewById(R.id.btnFragment);

        //On ClickListener

        btnCount.setOnClickListener(v->{

                count++;
                txtCount.setText("" + count);


        });

        resetBtn.setOnClickListener(v->{


                count = 0 ;
            txtCount.setText("" + count);


        });


        fuelApp.setOnClickListener(v->{

            Intent intent = new Intent(MainActivity.this, FuelEstimateApp.class);
            startActivity(intent);



        });

        userForm.setOnClickListener(v->{

            Intent intent = new Intent(MainActivity.this, myLinear.class);
            startActivity(intent);



        });

        btnFragment.setOnClickListener(v->{

            Intent intent = new Intent(MainActivity.this, FragmentTest.class);
            startActivity(intent);



        });







    }
}