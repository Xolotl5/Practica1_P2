package com.example.tsdmh_7s21_252_p2p1_amm;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuizActivity extends AppCompatActivity {
   private int[] respuestascorrectas = {
            R.id.r1_1,R.id.r2_2,R.id.r3,R.id.r4_1,R.id.r5_1,R.id.r6_2,R.id.r7_1,R.id.r8,R.id.r9,R.id.r10_1,R.id.r11_1,
            R.id.r12_2,R.id.r13,R.id.r14_1,R.id.r15_1,R.id.r16_1,R.id.r17,R.id.r18,R.id.r19_2,R.id.r20
    };
    private int[] gruposDePreguntas = {
        R.id.radio1,R.id.radio2,R.id.radio3,R.id.radio4,R.id.radio5,R.id.radio6,R.id.radio7,R.id.radio8,R.id.radio9,R.id.radio10,
            R.id.radio11,R.id.radio12,R.id.radio13,R.id.radio14,R.id.radio15,R.id.radio16,R.id.radio17,R.id.radio18,R.id.radio19,R.id.radio20
    };
    private Button btn2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn2 = findViewById(R.id.btn2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
                public void onClick (View v) {
                    calcularResultados();
                }
            });
        }
    private void calcularResultados() {
        int respuestasCorrectasCount = 0;

        for (int i = 0; i < gruposDePreguntas.length; i++) {
            RadioGroup grupoActual = findViewById(gruposDePreguntas[i]);
            int idSeleccionado = grupoActual.getCheckedRadioButtonId();
            if (idSeleccionado == respuestascorrectas[i]) {
                respuestasCorrectasCount++;
            }
        }
        double porcentaje = ((double) respuestasCorrectasCount / gruposDePreguntas.length) * 100.0;
        String mensaje = String.format("Puntaje: %.2f%% (%d de %d correctas)", porcentaje, respuestasCorrectasCount, gruposDePreguntas.length);
        Toast.makeText(QuizActivity.this, mensaje, Toast.LENGTH_LONG).show();
    }
}