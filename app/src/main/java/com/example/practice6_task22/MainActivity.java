package com.example.practice6_task22;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnRead  = findViewById(R.id.btnReadBooks);
        TextView txtBooks = findViewById(R.id.txtBooks);

        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // URI первого приложения
                Uri contentUri = Uri.parse("content://com.example.app.provider/books");

                // Запрашиваем данные
                Cursor cursor = getContentResolver().query(
                        contentUri,
                        new String[]{"_id", "title", "author"},
                        null, null, "title ASC"
                );

                if (cursor != null) {
                    StringBuilder result = new StringBuilder();
                    try {
                        int idCol     = cursor.getColumnIndex("_id");
                        int titleCol  = cursor.getColumnIndex("title");
                        int authorCol = cursor.getColumnIndex("author");

                        while (cursor.moveToNext()) {
                            result.append("ID: ").append(cursor.getInt(idCol)).append("\n");
                            result.append("Книга: ").append(cursor.getString(titleCol)).append("\n");
                            result.append("Автор: ").append(cursor.getString(authorCol)).append("\n\n");
                        }
                    } finally {
                        cursor.close();
                    }
                    txtBooks.setText(result.toString());
                } else {
                    txtBooks.setText("Данные не получены. Убедись что первое приложение установлено.");
                }
            }
        });
    }
}