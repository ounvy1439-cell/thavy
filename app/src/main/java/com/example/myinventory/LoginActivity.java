package com.example.myinventory;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // ប្រកាស Variable
    private EditText emailEdit, passEdit;
    private Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ត្រូវប្រាកដថាអ្នកមាន file "activity_login.xml"
        setContentView(R.layout.activity_login);

        // ភ្ជាប់ Variable ទៅនឹង ID ក្នុង XML
        emailEdit = findViewById(R.id.emailInput);
        passEdit = findViewById(R.id.passInput);
        loginBtn = findViewById(R.id.loginBtn);

        // កំណត់សកម្មភាពពេលចុចប៊ូតុង
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ការពារករណី User មិនបានវាយអ្វីសោះ
                if (emailEdit.getText() == null || passEdit.getText() == null) {
                    return;
                }

                String email = emailEdit.getText().toString().trim();
                String pass = passEdit.getText().toString().trim();

                if (email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "សូមបំពេញព័ត៌មានឱ្យបានគ្រប់គ្រាន់!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ហៅ AuthService មកប្រើ
                AuthService auth = new AuthService();
                String role = auth.login(email, pass);

                if (!role.equals("INVALID")) {
                    // បើ Login ជោគជ័យ
                    Toast.makeText(LoginActivity.this, "Login ជោគជ័យ (" + role + ")", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    intent.putExtra("USER_ROLE", role); // ផ្ញើតួនាទីទៅ MainActivity
                    startActivity(intent);
                    finish(); // បិទផ្ទាំង Login ចោល ដើម្បីកុំឱ្យចុច Back មកវិញបាន
                } else {
                    Toast.makeText(LoginActivity.this, "អ៊ីមែល ឬ ពាក្យសម្ងាត់មិនត្រឹមត្រូវ!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}