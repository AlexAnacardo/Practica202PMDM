package es.ies.claudiomoyano.dam2.pmdm.practica202_asensio_snchez_alex;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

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

        TextView texto=findViewById(R.id.textoEscrito);
        Button boton=findViewById(R.id.button);
        TextInputEditText textoEditable=findViewById(R.id.campoEscribirTexto);

        boton.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                texto.setText(textoEditable.getText());

                textoEditable.setText("");
            }
        });
    }
}