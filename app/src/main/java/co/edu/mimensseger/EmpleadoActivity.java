package co.edu.mimensseger;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EmpleadoActivity extends AppCompatActivity {

    EditText mensaje;
    TextView historial;
    Button responder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empleado);

        mensaje = findViewById(R.id.mensajeEmpleado);
        historial = findViewById(R.id.historialEmpleado);
        responder = findViewById(R.id.responderEmpleado);

        actualizarHistorial();

        responder.setOnClickListener(v -> {

            String texto = mensaje.getText().toString();

            MiMensseger.historialEmpleado.add("Empleado: " + texto);
            MiMensseger.historialCliente.add("Empleado: " + texto);

            Intent intent = new Intent(EmpleadoActivity.this, ClienteActivity.class);
            intent.putExtra("mensaje", texto);
            startActivity(intent);

        });
    }

    private void actualizarHistorial() {

        StringBuilder mensajes = new StringBuilder();

        for(String m : MiMensseger.historialEmpleado){
            mensajes.append(m).append("\n");
        }

        historial.setText(mensajes.toString());
    }
}