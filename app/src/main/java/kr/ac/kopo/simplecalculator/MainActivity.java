package kr.ac.kopo.simplecalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    EditText edit1, edit2;
    Button btnAdd, btnSub, btnMul, btnDiv, btnRem;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("초간단 계산기(수정)");

        edit1 = findViewById(R.id.edit1);
        edit2 = findViewById(R.id.edit2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnRem = findViewById(R.id.btnRem);
        textResult = findViewById(R.id.textResult);

        btnAdd.setOnClickListener(v -> calculate('+'));
        btnSub.setOnClickListener(v -> calculate('-'));
        btnMul.setOnClickListener(v -> calculate('*'));
        btnDiv.setOnClickListener(v -> calculate('/'));
        btnRem.setOnClickListener(v -> calculate('%'));
    }

    private void calculate(char operator) {
        String s1 = edit1.getText().toString();
        String s2 = edit2.getText().toString();

        if (s1.trim().isEmpty() || s2.trim().isEmpty()) {
            Toast.makeText(getApplicationContext(), "값을 입력해주세요", Toast.LENGTH_SHORT).show();
            return;
        }

        Double d1 = Double.parseDouble(s1);
        Double d2 = Double.parseDouble(s2);
        Double result = 0.0;

        if (operator == '+') result = d1 + d2;
        else if (operator == '-') result = d1 - d2;
        else if (operator == '*') result = d1 * d2;
        else if (operator == '/' || operator == '%') {
            if (d2 == 0) {
                Toast.makeText(getApplicationContext(), "0으로 나눌 수 없습니다.", Toast.LENGTH_SHORT).show();
                textResult.setText("분모가 0이 되는 건 정의되지 않습니다 ");
                return;
            }
        else if (operator == '%') result = d1 % d2;

        textResult.setText("계산 결과 : " + String.format("%.1f", result));
    }
}
}