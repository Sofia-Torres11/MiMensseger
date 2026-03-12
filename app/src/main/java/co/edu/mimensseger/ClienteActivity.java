package co.edu.mimensseger;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ClienteActivity extends AppCompatActivity {

    EditText mensaje;
    TextView historial;
    Button enviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente);

        mensaje = findViewById(R.id.mensajeCliente);
        historial = findViewById(R.id.historialCliente);
        enviar = findViewById(R.id.enviarCliente);

        actualizarHistorial();

        enviar.setOnClickListener(v -> {

            String texto = mensaje.getText().toString();

            MiMensseger.historialCliente.add("Cliente: " + texto);
            MiMensseger.historialEmpleado.add("Cliente: " + texto);

            Intent intent = new Intent(ClienteActivity.this, EmpleadoActivity.class);
            intent.putExtra("mensaje", texto);
            startActivity(intent);

        });
    }

    private void actualizarHistorial() {

        StringBuilder mensajes = new StringBuilder();

        for(String m : MiMensseger.historialCliente){
            mensajes.append(m).append("\n");
        }

        historial.setText(mensajes.toString());
    }
}