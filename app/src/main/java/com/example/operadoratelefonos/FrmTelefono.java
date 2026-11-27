package com.example.operadoratelefonos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.operadoratelefonos.placeholder.PlaceholderContent;

import java.util.Locale;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FrmTelefono#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FrmTelefono extends Fragment {

    private static final String ARG_NUM_TELEFONO = "numTelefono";
    private static final String ARG_NUM_RECIBIDAS = "numRecibidas";
    private static final String ARG_NUM_SALIDAS = "numSalidas";
    private static final String ARG_MOSTRAR_CONTADORES = "mostrarContadores";

    private int numTelefono;
    private int id;
    private Estado estado;
    private int numRecibidas;
    private int numSalidas;
    private boolean mostrarContadores;

    private ListeneFrmTelefono listener;

    private TextView txtViewNumero;
    private EditText edTxtNumSalida;
    private TextView txtViewContadores;
    private ImageButton imgBoton;

    public FrmTelefono() {
        // Constructor público requerido por Android
    }

    /**
     * Factoría para crear una nueva instancia con los parámetros requeridos.
     *
     * @param numTelefono       Número de teléfono.
     * @param numRecibidas      Número de llamadas ya recibidas.
     * @param numSalidas        Número de llamadas realizadas.
     * @param mostrarContadores Booleano para decidir si se muestra el contador al lado del botón.
     * @return Una nueva instancia de FrmTelefono.
     */
    public static FrmTelefono newInstance(int numTelefono, int numRecibidas, int numSalidas, boolean mostrarContadores) {
        FrmTelefono fragment = new FrmTelefono();
        Bundle args = new Bundle();
        args.putInt(ARG_NUM_TELEFONO, numTelefono);
        args.putInt(ARG_NUM_RECIBIDAS, numRecibidas);
        args.putInt(ARG_NUM_SALIDAS, numSalidas);
        args.putBoolean(ARG_MOSTRAR_CONTADORES, mostrarContadores);
        fragment.setArguments(args);
        return fragment;
    }

    public static FrmTelefono newInstance(int numTelefono, int numRecibidas, int numSalidas) {
        return newInstance(numTelefono, numRecibidas, numSalidas, true);
    }

    public static FrmTelefono newInstance(int numTelefono, boolean mostrarContadores) {
        return newInstance(numTelefono, 0, 0, mostrarContadores);
    }

    public static FrmTelefono newInstance(int numTelefono) {
        return newInstance(numTelefono, 0, 0, true);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            numTelefono = getArguments().getInt(ARG_NUM_TELEFONO, 0);
            numRecibidas = getArguments().getInt(ARG_NUM_RECIBIDAS, 0);
            numSalidas = getArguments().getInt(ARG_NUM_SALIDAS, 0);
            mostrarContadores = getArguments().getBoolean(ARG_MOSTRAR_CONTADORES, true);
        }
        id = numTelefono;
        estado = null;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_telefonos_list, container, false);

        if (view instanceof RecyclerView) {
            Context context = view.getContext();
            RecyclerView recyclerView = (RecyclerView) view;
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(new MyFrmTelefonoRecyclerViewAdapter(PlaceholderContent.ITEMS));
        } else {
            view = inflater.inflate(R.layout.fragment_telefono, container, false);
        }
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        txtViewNumero = view.findViewById(R.id.txtViewNumero);
        edTxtNumSalida = view.findViewById(R.id.edTxtNumSalida);
        txtViewContadores = view.findViewById(R.id.txtViewContadores);
        imgBoton = view.findViewById(R.id.imgBtn);

        if (imgBoton != null) {
            imgBoton.setOnClickListener(this::onActionButtonClick);
        }

        // Actualizar UI inicial cuando las vistas estén listas
        actualizarUI(null);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (listener == null && context instanceof ListeneFrmTelefono) {
            listener = (ListeneFrmTelefono) context;
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }

    // Getters y Setters
    public void setListener(ListeneFrmTelefono listener) {
        this.listener = listener;
    }

    public ListeneFrmTelefono getListener() {
        return listener;
    }

    public void setNumTelefono(int numTelefono) {
        this.numTelefono = numTelefono;
        if (isViewCreated()) {
            actualizarUI(estado);
        }
    }

    public boolean isMostrarContadores() {
        return mostrarContadores;
    }

    public void setMostrarContadores(boolean mostrarContadores) {
        this.mostrarContadores = mostrarContadores;
        if (isViewCreated()) {
            actualizarUI(estado);
        }
    }

    public void setEstado(Estado newEstado) {
        if (this.estado == newEstado) return;

        Estado estadoPrevio = this.estado;
        this.estado = newEstado;

        actualizarContadores(estadoPrevio, newEstado);

        if (isViewCreated()) {
            actualizarUI(estadoPrevio);
        }

        if (listener != null) {
            listener.onActualizarEstado(this, this.estado, estadoPrevio);
        }
    }

    public int getNumId() {
        return id;
    }

    public int getNumRecibidas() {
        return numRecibidas;
    }

    public int getNumSalidas() {
        return numSalidas;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getNumSalidaIngresado() {
        if (edTxtNumSalida != null && edTxtNumSalida.getText() != null) {
            return edTxtNumSalida.getText().toString().trim();
        }
        return "";
    }

    // Acciones de UI
    private void onActionButtonClick(View view) {
        if (listener == null) return;
        listener.onBtnClick(this, estado);
    }

    private void actualizarContadores(Estado estadoPrevio, Estado nuevoEstado) {
        if (nuevoEstado == Estado.LLAMADA_ACTIVA) {
            if (estadoPrevio == Estado.LLAMADA_ENTRANTE) {
                numRecibidas++;
            } else {
                numSalidas++;
            }
        }
    }

    /**
     * Renderiza la interfaz de usuario de forma limpia y sin efectos secundarios.
     */
    private void actualizarUI(@Nullable Estado estadoPrevio) {
        if (!isViewCreated()) return;

        String estadoTexto = "";
        String numeroSalida = edTxtNumSalida != null && edTxtNumSalida.getText() != null
                ? edTxtNumSalida.getText().toString() : "";
        int iconRes = android.R.drawable.ic_menu_call;

        if (estado != null) {
            switch (estado) {
                case LLAMADA_SALIENTE:
                    estadoTexto = getString(R.string.String_estado_llamada_saliente);
                    desactivarDial();
                    iconRes = android.R.drawable.sym_call_outgoing;
                    break;

                case LLAMADA_ACTIVA:
                    estadoTexto = getString(R.string.String_estado_llamada_saliente);
                    desactivarDial();
                    iconRes = android.R.drawable.sym_call_outgoing;
                    break;

                case LLAMADA_ENTRANTE:
                    estadoTexto = getString(R.string.String_estado_llamada_entrante);
                    desactivarDial();
                    iconRes = android.R.drawable.sym_call_incoming;
                    break;

                case LLAMADA_RECHAZADA:
                    estadoTexto = getString(R.string.String_estado_llamada_rechazada);
                    desactivarDial();
                    iconRes = android.R.drawable.sym_call_missed;
                    break;

                case LLAMADA_FINALIZADA:
                    estadoTexto = getString(R.string.String_estado_llamada_finalizada);
                    activarDial();
                    iconRes = android.R.drawable.stat_sys_phone_call;
                    break;

                case LLAMADA_ERROR:
                    estadoTexto = getString(R.string.String_estado_llamada_error);
                    activarDial();
                    iconRes = android.R.drawable.stat_notify_error;
                    break;

                default:
                    activarDial();
                    break;
            }
        } else {
            activarDial();
        }

        if (txtViewNumero != null) {
            String mensaje = String.format(Locale.getDefault(), "%d %s %s", numTelefono, estadoTexto, numeroSalida);
            txtViewNumero.setText(mensaje);
        }

        if (imgBoton != null) {
            imgBoton.setImageResource(iconRes);
        }

        if (txtViewContadores != null) {
            if (mostrarContadores) {
                txtViewContadores.setVisibility(View.VISIBLE);
                txtViewContadores.setText(String.format(Locale.getDefault(), "Rec: %d | Sal: %d", numRecibidas, numSalidas));
            } else {
                txtViewContadores.setVisibility(View.GONE);
            }
        }
    }

    private void activarDial() {
        if (edTxtNumSalida != null) {
            edTxtNumSalida.setText("");
            edTxtNumSalida.setEnabled(true);
        }
    }

    private void desactivarDial() {
        if (edTxtNumSalida != null) {
            edTxtNumSalida.setText("");
            edTxtNumSalida.setEnabled(false);
        }
    }

    private boolean isViewCreated() {
        return getView() != null && isAdded();
    }

    public boolean recibirLlamada(int numLlamando) {
        if (estado != null) return false;
        if (edTxtNumSalida != null) {
            edTxtNumSalida.setText(String.valueOf(numLlamando));
        }
        setEstado(Estado.LLAMADA_ENTRANTE);
        return true;
    }

    public interface ListeneFrmTelefono {
        void onBtnClick(FrmTelefono frmTelefono, Estado estado);
        default void onActualizarEstado(FrmTelefono frmTelefono, Estado estado, Estado estadoPrevio) { }
    }
}