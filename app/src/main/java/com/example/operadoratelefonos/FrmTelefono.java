package com.example.operadoratelefonos;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.operadoratelefonos.placeholder.PlaceholderContent;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FrmTelefono#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FrmTelefono extends Fragment {
    private static int numCreado;
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_NUM_TELEFONO = "numTelefono";
    private static final String ARG_NUM_RECIBIDAS = "numRecibidas";
    private static final String ARG_NUM_SALIDAS = "numSalidas";
    private Integer numTelefono;
    private int id;
    private Estado estado;
    private int numRecibidas;
    private int numSalidas;
    private ListeneFrmTelefono listener;
    private TextView txtViewNumero;
    private EditText edTxtNumSalida;
    private ImageButton imgBoton;

    public FrmTelefono() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param numTelefono numero de teléfono (o null para dejar el id).
     * @return A new instance of fragment FrmTelefono.
     */
    public static FrmTelefono newInstance(Integer numTelefono, Integer numRecibidas, Integer numSalidas) {
        FrmTelefono fragment = new FrmTelefono();
        Bundle args = new Bundle();
        args.putInt(ARG_NUM_TELEFONO, numTelefono);
        args.putInt(ARG_NUM_RECIBIDAS, numRecibidas);
        args.putInt(ARG_NUM_SALIDAS, numSalidas);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id = ++numCreado;
        if (getArguments() != null) {
            numTelefono = getArguments().getInt(ARG_NUM_TELEFONO, id);
            numRecibidas = getArguments().getInt(ARG_NUM_RECIBIDAS, 0);
            numSalidas = getArguments().getInt(ARG_NUM_SALIDAS, 0);
        }
        estado = null;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_telefono, container, false);

        // Set the adapter
        if (view instanceof RecyclerView) {
            Context context = view.getContext();
            RecyclerView recyclerView = (RecyclerView) view;
            if (id <= 1) {
                recyclerView.setLayoutManager(new LinearLayoutManager(context));
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(context, id));
            }
            recyclerView.setAdapter(new MyFrmTelefonoRecyclerViewAdapter(PlaceholderContent.ITEMS));
        }
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Obtener las referencias de los elementos definidos en el XML
        txtViewNumero = view.findViewById(R.id.txtViewNumero);
        edTxtNumSalida = view.findViewById(R.id.edTxtNumSalida);
        imgBoton = view.findViewById(R.id.imgBtn);
        imgBoton.setOnClickListener(this::actiOnClick);
        actualizarEstado(estado);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (listener == null && context instanceof ListeneFrmTelefono) {
            setListener((ListeneFrmTelefono) context);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    //Getters y Setters
    public void setListener(ListeneFrmTelefono listener){
        this.listener = listener;
    }
    public void setNumTelefono(Integer numTelefono) { this.numTelefono = numTelefono; }
    public void setEstado(Estado newEstado) {
        Estado estadoPrevio = estado;
        estado = newEstado;
        actualizarEstado(estadoPrevio);
    }
    public ListeneFrmTelefono getListener() {
        return listener;
    }
    public int getNumId() {
        return id;
    }
    public static int getNumCreado() { return numCreado; }

    public int getNumRecibidas() {
        return numRecibidas;
    }

    public int getNumSalidas() {
        return numSalidas;
    }

    //Metodos
    private void actiOnClick(View view) {
        if (listener == null) return;
        Estado estadoPrevio = estado;
        listener.onBtnClick(this, estado);
        actualizarEstado(estadoPrevio);
    }

    @SuppressLint("DefaultLocale")
    private void actualizarEstado(Estado estadoPrevio) {
        String mensaje = numTelefono.toString();
        String estado = null;
        switch (this.estado) {
            case LLAMADA_SALIENTE:
                estado = getString(R.string.String_estado_idle);
                desactivarDial();
                imgBoton.setImageResource(android.R.drawable.sym_call_outgoing);
                break;
            case LLAMADA_ACTIVA:
                if (estadoPrevio != null && estadoPrevio.equals(Estado.LLAMADA_ENTRANTE)){
                    numRecibidas++;
                } else {
                    numSalidas++;
                }
                estado = getString(R.string.String_estado_llamada_saliente);
                desactivarDial();
                imgBoton.setImageResource(android.R.drawable.sym_call_outgoing);
                break;
            case LLAMADA_ENTRANTE:
                estado = getString(R.string.String_estado_llamada_entrante);
                desactivarDial();
                imgBoton.setImageResource(android.R.drawable.sym_call_incoming);
                break;
            case LLAMADA_RECHAZADA:
                estado = getString(R.string.String_estado_llamada_rechazada);
                desactivarDial();
                imgBoton.setImageResource(android.R.drawable.sym_call_missed);
                break;
            case LLAMADA_FINALIZADA:
                estado = getString(R.string.String_estado_llamada_finalizada);
                activarDial();
                imgBoton.setImageResource(android.R.drawable.stat_sys_phone_call);
                break;
            case LLAMADA_ERROR:
                estado = getString(R.string.String_estado_llamada_error);
                activarDial();
                imgBoton.setImageResource(android.R.drawable.stat_notify_error);
                break;

            default:
                activarDial();
                imgBoton.setImageResource(android.R.drawable.ic_menu_call);
                break;
        }
        if (estado != null) mensaje = String.format("%d %s %s", numTelefono, estado, edTxtNumSalida.getText().toString());
        txtViewNumero.setText(mensaje);
        listener.onActualizarEstado(this, this.estado, estadoPrevio);
    }
    private void activarDial(){
        edTxtNumSalida.setText("");
        edTxtNumSalida.setEnabled(true);
    }

    private void desactivarDial(){
        edTxtNumSalida.setEnabled(false);
    }

    public boolean recibirLlamada(int numLlamando){
        if(estado != null) return false;
        setEstado(Estado.LLAMADA_ENTRANTE);
        return true;
    }
    public interface ListeneFrmTelefono {
        void onBtnClick(FrmTelefono frmTelefono, Estado estado);
        default void onActualizarEstado(FrmTelefono frmTelefono, Estado estado, Estado estadoPrevio) { };
    }
}