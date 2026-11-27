package com.example.operadoratelefonos;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements FrmTelefono.ListeneFrmTelefono {

    private FrmAutoListTelefonos frmAutoListTelefonos;
    private final Map<FrmTelefono, FrmTelefono> llamadasEnCurso = new HashMap<>();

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

        if (savedInstanceState == null) {
            // Instanciar FrmAutoListTelefonos con cantidadMin=2, cantidadMax=6, mostrarContadores=true
            frmAutoListTelefonos = FrmAutoListTelefonos.newInstance(2, 6, true);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container_list, frmAutoListTelefonos)
                    .commit();
        } else {
            frmAutoListTelefonos = (FrmAutoListTelefonos) getSupportFragmentManager().findFragmentById(R.id.container_list);
        }
    }

    @Override
    public void onBtnClick(FrmTelefono srcTelefono, Estado estadoActual) {
        if (srcTelefono == null) return;

        if (estadoActual == null || estadoActual == Estado.LLAMADA_FINALIZADA || estadoActual == Estado.LLAMADA_ERROR) {
            iniciarLlamada(srcTelefono);
        } else if (estadoActual == Estado.LLAMADA_ENTRANTE) {
            aceptarLlamadaEntrante(srcTelefono);
        } else if (estadoActual == Estado.LLAMADA_SALIENTE || estadoActual == Estado.LLAMADA_ACTIVA) {
            finalizarLlamada(srcTelefono);
        }
    }

    private void iniciarLlamada(FrmTelefono srcTelefono) {
        String numDestinoStr = srcTelefono.getNumSalidaIngresado();

        if (numDestinoStr.isEmpty()) {
            srcTelefono.setEstado(Estado.LLAMADA_ERROR);
            return;
        }

        int targetNum;
        try {
            targetNum = Integer.parseInt(numDestinoStr);
        } catch (NumberFormatException e) {
            srcTelefono.setEstado(Estado.LLAMADA_ERROR);
            return;
        }

        if (targetNum == srcTelefono.getNumId()) {
            srcTelefono.setEstado(Estado.LLAMADA_ERROR);
            return;
        }

        FrmTelefono targetTelefono = buscarTelefono(targetNum);

        if (targetTelefono != null) {
            // CASO A: Teléfono INTERNO en la lista
            Estado estadoTarget = targetTelefono.getEstado();
            boolean estaLibre = (estadoTarget == null || estadoTarget == Estado.LLAMADA_FINALIZADA || estadoTarget == Estado.LLAMADA_ERROR);

            if (estaLibre) {
                srcTelefono.setEstado(Estado.LLAMADA_SALIENTE);
                targetTelefono.recibirLlamada(srcTelefono.getNumId());

                llamadasEnCurso.put(srcTelefono, targetTelefono);
                llamadasEnCurso.put(targetTelefono, srcTelefono);
            } else {
                srcTelefono.setEstado(Estado.LLAMADA_ERROR);
            }
        } else {
            // CASO B: Teléfono EXTERNO no presente en la lista (descuelga automáticamente)
            srcTelefono.setEstado(Estado.LLAMADA_ACTIVA);
        }
    }

    private void aceptarLlamadaEntrante(FrmTelefono receptor) {
        receptor.setEstado(Estado.LLAMADA_ACTIVA);
        FrmTelefono emisor = llamadasEnCurso.get(receptor);
        if (emisor != null) {
            emisor.setEstado(Estado.LLAMADA_ACTIVA);
        }
    }

    private void finalizarLlamada(FrmTelefono srcTelefono) {
        srcTelefono.setEstado(Estado.LLAMADA_FINALIZADA);

        FrmTelefono otroTelefono = llamadasEnCurso.remove(srcTelefono);
        if (otroTelefono != null) {
            llamadasEnCurso.remove(otroTelefono);
            otroTelefono.setEstado(Estado.LLAMADA_FINALIZADA);
        }
    }

    private FrmTelefono buscarTelefono(int numId) {
        if (frmAutoListTelefonos != null) {
            List<FrmTelefono> telefonos = frmAutoListTelefonos.getListaTelefonos();
            for (FrmTelefono tel : telefonos) {
                if (tel != null && tel.getNumId() == numId) {
                    return tel;
                }
            }
        }
        return null;
    }
}