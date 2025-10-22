package vn.edu.stu.trochoikeobuabao;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView; // THAY ĐỔI: Import ImageView
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class ActivityKetQua extends AppCompatActivity {

    public static ArrayList<String> kbg = new ArrayList<String>() {{
        add("KÉO");
        add("BÚA");
        add("GIẤY");
    }};

    ImageView imgBanRa, imgMayRa;
    TextView txtKetQua;
    Button btnTroLai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ket_qua);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ActivityKetQua), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addControls();
        addEvents();
        xuLyKetQua();
    }

    private void xuLyKetQua() {
        Intent intent = getIntent();
        if (intent.hasExtra("BANRA")) {
            String banRa = intent.getStringExtra("BANRA");
            if (banRa == null || banRa.isEmpty()) {
            } else {
                int iBanRa = kbg.indexOf(banRa);
                int iMayRa = new Random().nextInt(kbg.size());
                datHinhAnh(imgBanRa, iBanRa);
                datHinhAnh(imgMayRa, iMayRa);

                int kq = iBanRa - iMayRa;
                if (kq == 0) {
                    txtKetQua.setText("Kết quả: HÒA");
                } else if (kq == -1 || kq == 2) {
                    txtKetQua.setText("Kết quả: BẠN THUA");
                } else {
                    txtKetQua.setText("Kết quả: BẠN THẮNG");
                }
            }
        }
    }

    private void datHinhAnh(ImageView imageView, int luaChonIndex) {
        switch (luaChonIndex) {
            case 0:
                imageView.setImageResource(R.drawable.keo);
                break;
            case 1:
                imageView.setImageResource(R.drawable.bua);
                break;
            case 2:
                imageView.setImageResource(R.drawable.giay);
                break;
        }
    }


    private void addEvents() {
        btnTroLai.setOnClickListener(v -> finish());
    }

    private void addControls() {
        imgBanRa = findViewById(R.id.imgBanRa);
        imgMayRa = findViewById(R.id.imgMayRa);
        txtKetQua = findViewById(R.id.txtKetQua);
        btnTroLai = findViewById(R.id.btnTroLai);
    }
}
