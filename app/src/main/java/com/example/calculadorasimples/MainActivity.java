package com.example.calculadorasimples;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void acaoBotao(View v) {
        EditText editNum1 = findViewById(R.id.edit_text_num1);
        EditText editNum2 = findViewById(R.id.edit_text_num2);

        String num1 = editNum1.getText().toString();
        String num2 = editNum2.getText().toString();
        TextView resultado = findViewById(R.id.resultado);

        String tag = v.getTag().toString();

        if (num1.isEmpty() || num2.isEmpty()) {
            resultado.setText("Por favor, preencha os dois valores!");
            return;
        }
        double n1 = Double.parseDouble(num1);
        double n2 = Double.parseDouble(num2);

        switch (tag) {
            case "1":
                resultado.setText("O resultado è: " + (n1+n2));
                break;
            case "2":
                resultado.setText("O resultado è: " + (n1-n2));
                break;
            case "3":
                resultado.setText("O resultado è: " + (n1*n2));
                break;
            case "4":
                if(n2 == 0)
                    resultado.setText("Operação indefinida");
                else
                    resultado.setText("O resultado è: " + (n1/n2));
        }
    }
}