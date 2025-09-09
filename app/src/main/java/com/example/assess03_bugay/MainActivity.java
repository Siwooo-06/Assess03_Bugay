package com.example.assess03_bugay;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private EditText etname, etbirthdate;
    private Spinner sex;
    private Button btnnext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etname = findViewById(R.id.etname);
        etbirthdate = findViewById(R.id.etbirthdate);
        sex = findViewById(R.id.sex);
        btnnext = findViewById(R.id.btnnext);

        Spinner spinner = (Spinner) findViewById(R.id.sex);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.sex, R.layout.spinneritem);
        adapter.setDropDownViewResource(R.layout.spinneritem);

        sex.setAdapter(adapter);

        btnnext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etname.getText().toString().trim();
                String birthdate = etbirthdate.getText().toString().trim();

                String gender = sex.getSelectedItem().toString();

                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "PLEASE ENTER YOUR NAME", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (birthdate.isEmpty()) {
                    Toast.makeText(MainActivity.this, "PLEASE ENTER YOU BIRTHDAY", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, Second.class);
                intent.putExtra("NAME", name);
                intent.putExtra("BIRTHDATE", birthdate);
                intent.putExtra("SEX", gender);
                startActivity(intent);

            }
        });
    }
}