package com.example.relative;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    private TextView jadwalSeninTextView, jadwalSelasaTextView, infoDetailTextView;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);


        jadwalSeninTextView = findViewById(R.id.jadwal_senin);
        jadwalSelasaTextView = findViewById(R.id.jadwal_selasa);
        infoDetailTextView = findViewById(R.id.info_detail);
        btnBack = findViewById(R.id.btnBack);


        setInfoData();


        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, MainActivity.class);

            startActivity(intent);
            finish();
        });
    }

    private void setInfoData() {

        jadwalSeninTextView.setText("Senin:\n08:00 - Matematika Diskrit\n11:00 - Literasi Digital");
        jadwalSelasaTextView.setText("Selasa:\n08:00 - Basis Data\n11:00 - Intermediate English");

        infoDetailTextView.setText(
                "Mata Kuliah: Matematika Diskrit\n" +
                        "Dosen: Prawidya Destarianto\n" +
                        "📌 Melatih kemampuan penalaran matematis, analisis kombinatorial, berpikir algoritmik, dan bekerja dengan struktur diskrit untuk menyelesaikan masalah di berbagai bidang, terutama ilmu komputer.\n" +
                        "👉 Capaian: mahasiswa mampu memahami konsep-konsep dasar seperti logika, himpunan, relasi, fungsi, teori graf, dan kombinatorika, kemampuan menganalisis masalah secara logis dan sistematis."
        );
    }
}
