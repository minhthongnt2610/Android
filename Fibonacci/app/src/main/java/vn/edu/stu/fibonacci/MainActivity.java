package vn.edu.stu.fibonacci;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button btnGuiN;
    EditText txtN;
    TextView txtDSFibo;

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

    private void addEvents() {
        btnGuiN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivity.this,
                        MainActivity2.class
                );
                int n = Integer.parseInt(txtN.getText().toString());
                intent.putExtra("N", n);
                startActivityForResult(intent, 1);
            }
        });
    }

    private void addControls() {
        btnGuiN = findViewById(R.id.btnGuiN);
        txtN = findViewById(R.id.txtN);
        txtDSFibo = findViewById(R.id.txtDSFibo);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            ArrayList<Integer> dsFibo = data.getIntegerArrayListExtra("DSFibo");
            String kq = "";
            for (int fibo : dsFibo) {
                kq += fibo + "\n";
            }
            txtDSFibo.setText(kq);

        }
    }
}