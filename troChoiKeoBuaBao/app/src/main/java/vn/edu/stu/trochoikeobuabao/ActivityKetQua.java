package vn.edu.stu.trochoikeobuabao;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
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
    TextView txtBanRa, txtMayRa, txtKetQua;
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
        layThongTinBanChon();
    }

    private void layThongTinBanChon() {
        Intent intent = getIntent();
        if (intent.hasExtra("BANRA")) {
            String banRa = intent.getStringExtra("BANRA");
            if (banRa == "") {
                txtBanRa.setText("Bạn không chọn gì!");
            } else {
                txtBanRa.setText("Bạn ra: " + banRa);
                int iBanRa = kbg.indexOf(banRa);
                int iMayRa = new Random().nextInt(kbg.size());
                String mayRa = kbg.get(iMayRa);
                txtMayRa.setText("Máy ra: " + mayRa);
                int kq = iBanRa - iMayRa;
                if (kq == 0) {
                    txtKetQua.setText("Kết quả: HÒA");
                } else if (kq == -1 || kq == 2) {
                    txtKetQua.setText("Kết quả: BẠN THUA");
                } else {
                    txtKetQua.setText("Kết quả: BẠN THẮNG");
                }
            }
        } else {
            txtBanRa.setText("Bạn không chọn gì!");
        }
    }

    private void addEvents() {
        btnTroLai.setOnClickListener(v -> finish());
    }

    private void addControls() {
        txtBanRa = findViewById(R.id.txtBanRa);
        txtMayRa = findViewById(R.id.txtMayRa);
        txtKetQua = findViewById(R.id.txtKetQua);
        btnTroLai = findViewById(R.id.btnTroLai);
    }
}