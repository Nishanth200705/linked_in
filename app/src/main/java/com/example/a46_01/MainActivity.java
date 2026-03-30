package com.example.a46_01;



import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText email, password, dob;
    RadioGroup genderGroup;
    Button signUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link XML views with IDs
        email = findViewById(R.id.editTextEmail);
        password = findViewById(R.id.editTextPassword);
        dob = findViewById(R.id.editTextDob);
        genderGroup = findViewById(R.id.radioGroupGender);
        signUp = findViewById(R.id.buttonSignUp);

        // Handle button click
        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String userEmail = email.getText().toString().trim();
                String userPass = password.getText().toString().trim();
                String userDob = dob.getText().toString().trim();

                // Get selected gender
                int selectedId = genderGroup.getCheckedRadioButtonId();
                RadioButton selectedGender = findViewById(selectedId);

                String gender = "";
                if (selectedGender != null) {
                    gender = selectedGender.getText().toString();
                }

                // Validate inputs
                if (userEmail.isEmpty() || userPass.isEmpty() || userDob.isEmpty() || gender.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Please fill in all fields",
                            Toast.LENGTH_SHORT).show();

                } else {

                    Toast.makeText(MainActivity.this,
                            "Successfully Registered",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}