package vn.edu.stu.fibonacci;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


import java.util.ArrayList;


public class MainActivity2 extends AppCompatActivity {
    TextView txtN;
    Button btnTaoDayFibo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        addControls();
        addEvents();
        viewDataFromIntent();
    }

    private void viewDataFromIntent() {
        // Lấy gói tin từ MainActivity gửi đến màn hình này
        Intent intent = getIntent();
        int n = intent.getIntExtra("N", 1);
        txtN.setText(n + "");
    }

    private void addControls() {
        txtN = findViewById(R.id.txtN);
        btnTaoDayFibo = findViewById(R.id.btnTaoDayFibo);
    }

    private void addEvents() {
        btnTaoDayFibo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n = Integer.parseInt(txtN.getText().toString());
                ArrayList<Integer> fibos = new ArrayList<>();
                if (n > 0) fibos.add(1);
                if (n > 1) fibos.add(1);
                if (n > 2) {
                    for (int i = 2; i < n; i++) {
                        fibos.add(fibos.get(i - 1) + fibos.get(i - 2));
                    }
                }

                Intent returnIntent = new Intent();
                returnIntent.putExtra("DSFibo", fibos);

                // Yêu cầu returnIntent sẽ là intent trả về cho MainActivity
                setResult(2, returnIntent);

                // Đóng Activity hiện tại, trở về MainActivity
                finish();
            }
        });
    }
}

