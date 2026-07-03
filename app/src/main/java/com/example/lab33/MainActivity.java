package com.example.lab33;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();

        note1.title = "typ";
        note1.content = "dfdw";
        note1.createDate = "ds";
        note1.getSummary();

        note2.title ="share to github";

        user1.name = "Name";
        user1.id = "id";
        user1.gender = "gender";
        user1.getinformation();
        user1.createnote();

    }
}