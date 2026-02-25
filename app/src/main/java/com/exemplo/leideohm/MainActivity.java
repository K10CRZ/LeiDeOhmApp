package com.exemplo.leideohm;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declarar os componentes
    private EditText etTensao, etResistencia, etCorrente;
    private TextView tvResultado;
    private Button btnCalcularV, btnCalcularR, btnCalcularI, btnLimpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectar o Java com o XML
        etTensao = findViewById(R.id.etTensao);
        etResistencia = findViewById(R.id.etResistencia);
        etCorrente = findViewById(R.id.etCorrente);
        tvResultado = findViewById(R.id.tvResultado);
        btnCalcularV = findViewById(R.id.btnCalcularV);
        btnCalcularR = findViewById(R.id.btnCalcularR);
        btnCalcularI = findViewById(R.id.btnCalcularI);
        btnLimpar = findViewById(R.id.btnLimpar);

        // Configurar o que cada botão faz quando clicado
        btnCalcularV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularTensao();
            }
        });

        btnCalcularR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularResistencia();
            }
        });

        btnCalcularI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularCorrente();
            }
        });

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limparCampos();
            }
        });
    }

    // Função para calcular Tensão (V = R * I)
    private void calcularTensao() {
        String strR = etResistencia.getText().toString();
        String strI = etCorrente.getText().toString();

        // Verificar se os campos estão preenchidos
        if (strR.isEmpty() || strI.isEmpty()) {
            Toast.makeText(this, "Preencha Resistência e Corrente!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Converter texto para número
        double r = Double.parseDouble(strR);
        double i = Double.parseDouble(strI);

        // Calcular
        double v = r * i;

        // Mostrar resultado
        tvResultado.setText("Tensão = " + v + " V");
    }

    // Função para calcular Resistência (R = V / I)
    private void calcularResistencia() {
        String strV = etTensao.getText().toString();
        String strI = etCorrente.getText().toString();

        if (strV.isEmpty() || strI.isEmpty()) {
            Toast.makeText(this, "Preencha Tensão e Corrente!", Toast.LENGTH_SHORT).show();
            return;
        }

        double v = Double.parseDouble(strV);
        double i = Double.parseDouble(strI);

        // Verificar se corrente não é zero
        if (i == 0) {
            Toast.makeText(this, "Corrente não pode ser zero!", Toast.LENGTH_SHORT).show();
            return;
        }

        double r = v / i;
        tvResultado.setText("Resistência = " + r + " Ω");
    }

    // Função para calcular Corrente (I = V / R)
    private void calcularCorrente() {
        String strV = etTensao.getText().toString();
        String strR = etResistencia.getText().toString();

        if (strV.isEmpty() || strR.isEmpty()) {
            Toast.makeText(this, "Preencha Tensão e Resistência!", Toast.LENGTH_SHORT).show();
            return;
        }

        double v = Double.parseDouble(strV);
        double r = Double.parseDouble(strR);

        // Verificar se resistência não é zero
        if (r == 0) {
            Toast.makeText(this, "Resistência não pode ser zero!", Toast.LENGTH_SHORT).show();
            return;
        }

        double i = v / r;
        tvResultado.setText("Corrente = " + i + " A");
    }

    // Função para limpar todos os campos
    private void limparCampos() {
        etTensao.setText("");
        etResistencia.setText("");
        etCorrente.setText("");
        tvResultado.setText("Resultado");
        etTensao.requestFocus(); // Coloca o cursor no primeiro campo
    }
}