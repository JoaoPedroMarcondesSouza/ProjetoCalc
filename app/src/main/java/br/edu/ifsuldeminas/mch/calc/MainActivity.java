package br.edu.ifsuldeminas.mch.calc;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = "ifsuldeminas.mch.calc";


    private TextView textViewResultado;
    private TextView textViewUltimaExpressao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        textViewResultado = findViewById(R.id.textViewResultadoID);
        textViewUltimaExpressao = findViewById(R.id.textViewUltimaExpressaoID);


        vincularEventos();
    }

    private void vincularEventos() {
        int[] ids = {
                R.id.buttonZeroID, R.id.buttonUmID, R.id.buttonDoisID, R.id.buttonTresID,
                R.id.buttonQuatroID, R.id.buttonCincoID, R.id.buttonSeisID, R.id.buttonSeteID,
                R.id.buttonOitoID, R.id.buttonNoveID, R.id.buttonSomaID, R.id.buttonSubtracaoID,
                R.id.buttonMultiplicacaoID, R.id.buttonDivisaoID, R.id.buttonPorcentoID,
                R.id.buttonIgualID, R.id.buttonResetID, R.id.buttonDeleteID, R.id.buttonVirgulaID
        };

        for (int id : ids) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.buttonResetID) {

            textViewResultado.setText("0");
            textViewUltimaExpressao.setText("");
        } else if (id == R.id.buttonDeleteID) {

            String texto = textViewResultado.getText().toString();
            if (texto.length() > 0 && !texto.equals("0")) {
                String novoTexto = texto.substring(0, texto.length() - 1);
                textViewResultado.setText(novoTexto.isEmpty() ? "0" : novoTexto);
            }
        } else if (id == R.id.buttonIgualID) {

            calcular();
        } else {

            Button b = (Button) view;
            String entrada = b.getText().toString();
            adicionarEntrada(entrada);
        }
    }

    private void adicionarEntrada(String valor) {
        String atual = textViewResultado.getText().toString();


        if (atual.equals("0") && !valor.equals(",") && !isOperador(valor)) {
            textViewResultado.setText(valor);
        } else {

            if (valor.equals("÷")) valor = "/";
            if (valor.equals(",")) valor = ".";
            textViewResultado.append(valor);
        }
    }

    private boolean isOperador(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("÷") || s.equals("%");
    }

    private void calcular() {
        String expressaoString = textViewResultado.getText().toString();
        try {

            Expression e = new ExpressionBuilder(expressaoString).build();
            double resultado = e.evaluate();

            textViewUltimaExpressao.setText(expressaoString);
            textViewResultado.setText(String.valueOf(resultado));
        } catch (Exception ex) {
            Log.e(TAG, "Erro no cálculo: " + ex.getMessage());
        }
    }
}