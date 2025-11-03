package com.faiyaz.androidapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class FragmentTest extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fragment_test);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnNews , btnProfile , btnNotice ;



        btnNews = findViewById(R.id.btnNews);
        btnNotice =findViewById(R.id.btnNotice);
        btnProfile = findViewById(R.id.btnProfile);



        btnNotice.setOnClickListener(v->{


            FragmentManager manager = getSupportFragmentManager();

            manager.beginTransaction()
                    .replace(R.id.fragmentContainerView, Notice.class,null)
                    .setReorderingAllowed(true)
                    .addToBackStack("name")
                    .commit();





        });

        btnNews.setOnClickListener(v->{


            FragmentManager manager = getSupportFragmentManager();

            manager.beginTransaction()
                    .replace(R.id.fragmentContainerView, NewsFragment.class,null)
                    .setReorderingAllowed(true)
                    .addToBackStack("name")
                    .commit();





        });

        btnProfile.setOnClickListener(v->{


            FragmentManager manager = getSupportFragmentManager();

            manager.beginTransaction()
                    .replace(R.id.fragmentContainerView, Profile.class,null)
                    .setReorderingAllowed(true)
                    .addToBackStack("name")
                    .commit();





        });










    }
}