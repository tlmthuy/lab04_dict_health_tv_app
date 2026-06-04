package com.example.lab04.dictionary;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.lab04.R;

public class DictActivity extends AppCompatActivity {

    private EditText etSearch;
    private Button btnLookup;
    private TextView tvResult;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dict);

        etSearch = findViewById(R.id.etSearch);
        btnLookup = findViewById(R.id.btnLookup);
        tvResult = findViewById(R.id.tvResult);

        // Khởi tạo SQLite Database
        initDatabase();

        btnLookup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String keyword = etSearch.getText().toString().trim();
                if (!keyword.isEmpty()) {
                    searchWord(keyword);
                } else {
                    tvResult.setText("Please enter a word to search.");
                }
            }
        });
    }

    private void initDatabase() {
        // Tạo hoặc mở DB
        db = openOrCreateDatabase("MyDictionaryDB", MODE_PRIVATE, null);

        // Tạo bảng
        db.execSQL("CREATE TABLE IF NOT EXISTS words (word VARCHAR, definition VARCHAR);");

        // Xóa data cũ
        db.execSQL("DELETE FROM words;");

        // INSERT dữ liệu mẫu
        db.execSQL("INSERT INTO words (word, definition) VALUES ('android', 'An open-source operating system for mobile devices.');");
        // ĐÃ SỬA: Thay GLOBAL bằng INSERT INTO
        db.execSQL("INSERT INTO words (word, definition) VALUES ('application', 'A software program designed to perform a specific function.');");
        db.execSQL("INSERT INTO words (word, definition) VALUES ('apple', 'A round fruit with red or green skin.');");
        db.execSQL("INSERT INTO words (word, definition) VALUES ('verisimilitude', 'The appearance of being true or real.');");
        db.execSQL("INSERT INTO words (word, definition) VALUES ('api', 'Application Programming Interface.');");
    }

    private void searchWord(String keyword) {
        Cursor exactCursor = db.rawQuery("SELECT definition FROM words WHERE word = ? COLLATE NOCASE", new String[]{keyword});

        if (exactCursor.moveToFirst()) {
            String definition = exactCursor.getString(0);
            tvResult.setText(keyword + ":\n" + definition);
            exactCursor.close();
            return;
        }
        exactCursor.close();

        Cursor subCursor = db.rawQuery("SELECT word FROM words WHERE word LIKE ? COLLATE NOCASE", new String[]{"%" + keyword + "%"});

        if (subCursor.moveToFirst()) {
            StringBuilder results = new StringBuilder("Exact word not found. Similar words:\n\n");
            do {
                String matchedWord = subCursor.getString(0);
                results.append("- ").append(matchedWord).append("\n");
            } while (subCursor.moveToNext());
            tvResult.setText(results.toString());
        } else {
            tvResult.setText("No matches found for '" + keyword + "'.");
        }
        subCursor.close();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}
