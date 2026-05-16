package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ListView lvHistory = findViewById(R.id.lvHistory);
        DatabaseHelper dbHelper = new DatabaseHelper(this);

        List<Password> passwords = dbHelper.getAllPasswords();
        List<String> displayList = new ArrayList<>();

        for (Password p : passwords) {
            displayList.add(p.getLabel() + ": " + p.getValue());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lvHistory.setAdapter(adapter);
    }
}
