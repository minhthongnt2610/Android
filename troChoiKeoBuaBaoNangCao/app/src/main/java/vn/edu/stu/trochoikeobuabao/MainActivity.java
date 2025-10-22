package vn.edu.stu.trochoikeobuabao;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton; // THAY ĐỔI: Import ImageButton

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageButton btnKeo, btnBua, btnGiay;
    Button btnNghiChoi;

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
        addControls();
        addEvents();
    }

    private void addControls() {
        btnKeo = findViewById(R.id.btnKeo);
        btnBua = findViewById(R.id.btnBua);
        btnGiay = findViewById(R.id.btnGiay);
        btnNghiChoi = findViewById(R.id.btnNghiChoi);
    }

    private void addEvents() {
        btnKeo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xuLyChuyenActivity("KÉO");
            }
        });

        btnBua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xuLyChuyenActivity("BÚA");
            }
        });

        btnGiay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                xuLyChuyenActivity("GIẤY");
            }
        });

        btnNghiChoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void xuLyChuyenActivity(String banRa) {
        Intent intent = new Intent(MainActivity.this, ActivityKetQua.class);
        intent.putExtra("BANRA", banRa);
        startActivity(intent);
    }
}
