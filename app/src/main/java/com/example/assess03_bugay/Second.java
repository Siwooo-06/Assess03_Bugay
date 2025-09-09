package com.example.assess03_bugay;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Second extends AppCompatActivity {

    private TextView tvGreetings, tvage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreetings = findViewById(R.id.tvGreetings);
        tvage = findViewById(R.id.tvage);

        String name = getIntent().getStringExtra("NAME");
        String birthdate = getIntent().getStringExtra("BIRTHDATE");
        String gender = getIntent().getStringExtra("SEX");

        String title = gender.equals("Male")? "Hi Mr. " : "Hi Ms. ";
        tvGreetings.setText(title + " " + name + "!");

        int age = calculate(birthdate);
        tvage.setText(String.valueOf("Your age is: " + age));


        Button btnback = findViewById(R.id.btnback);
        btnback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }

    private int calculate(String birthdate) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        try {
            Date birthDate = sdf.parse(birthdate);
            Calendar birthcalendar = Calendar.getInstance();
            birthcalendar.setTime(birthDate);

            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR)- birthcalendar.get(Calendar.YEAR);

            if ( today.get(Calendar.DAY_OF_YEAR) < birthcalendar.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }
            return age;

        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}