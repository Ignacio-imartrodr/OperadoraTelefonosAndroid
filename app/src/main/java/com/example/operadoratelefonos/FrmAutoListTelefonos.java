package com.example.operadoratelefonos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Fragmento que gestiona una lista dinámica de teléfonos (FrmTelefono)
 * utilizando un RecyclerView y un FloatingActionButton para regenerarla.
 */
public class FrmAutoListTelefonos extends Fragment {

    private static final Random rnd = new Random();

    private static final String ARG_CANTIDAD_MIN = "cantidadMin";
    private static final String ARG_CANTIDAD_MAX = "cantidadMax";
    private static final String ARG_CONTADORES = "mostrarContadores";

    private int cantidadMin = 1;
    private int cantidadMax = 10;
    private boolean mostrarContadores = true;

    private final List<FrmTelefono> listTelefonos = new ArrayList<>();
    private MyFrmTelefonoRecyclerViewAdapter adapter;
    private FloatingActionButton flBtnReload;

    public FrmAutoListTelefonos() {
        // Constructor público requerido por Android
    }

    /**
     * Factoría principal para crear una nueva instancia especificando cantidad mínima, máxima y visibilidad de contadores.
     */
    public static FrmAutoListTelefonos newInstance(int cantidadMin, int cantidadMax, boolean mostrarContadores) {
        FrmAutoListTelefonos fragment = new FrmAutoListTelefonos();
        Bundle args = new Bundle();
        args.putInt(ARG_CANTIDAD_MIN, cantidadMin);
        args.putInt(ARG_CANTIDAD_MAX, cantidadMax);
        args.putBoolean(ARG_CONTADORES, mostrarContadores);
        fragment.setArguments(args);
        return fragment;
    }

    public static FrmAutoListTelefonos newInstance(int cantidadMin, int cantidadMax) {
        return newInstance(cantidadMin, cantidadMax, true);
    }

    public static FrmAutoListTelefonos newInstance(int cantidadMax) {
        return newInstance(1, cantidadMax, true);
    }

    public static FrmAutoListTelefonos newInstance() {
        return newInstance(1, 10, true);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            cantidadMin = getArguments().getInt(ARG_CANTIDAD_MIN, 1);
            cantidadMax = getArguments().getInt(ARG_CANTIDAD_MAX, 10);
            mostrarContadores = getArguments().getBoolean(ARG_CONTADORES, true);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_telefonos_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.list);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            adapter = new MyFrmTelefonoRecyclerViewAdapter(listTelefonos);
            recyclerView.setAdapter(adapter);
        }

        flBtnReload = view.findViewById(R.id.flBtnReload);
        if (flBtnReload != null) {
            flBtnReload.setOnClickListener(v -> generarTelefonos());
        }

        // Generar lista inicial
        generarTelefonos();
    }

    /**
     * Genera de forma aleatoria entre cantidadMin y cantidadMax teléfonos con números consecutivos.
     */
    public void generarTelefonos() {
        listTelefonos.clear();

        int min = Math.max(1, cantidadMin);
        int max = Math.max(min, cantidadMax);
        int cantidad = min + rnd.nextInt((max - min) + 1);

        for (int i = 0; i < cantidad; i++) {
            int numTelefono = 101 + i;
            FrmTelefono tel = FrmTelefono.newInstance(numTelefono, mostrarContadores);
            if (getActivity() instanceof FrmTelefono.ListeneFrmTelefono) {
                tel.setListener((FrmTelefono.ListeneFrmTelefono) getActivity());
            }
            listTelefonos.add(tel);
        }

        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public List<FrmTelefono> getListaTelefonos() {
        return listTelefonos;
    }

    public int getCantidadMin() {
        return cantidadMin;
    }

    public void setCantidadMin(int cantidadMin) {
        this.cantidadMin = cantidadMin;
    }

    public int getCantidadMax() {
        return cantidadMax;
    }

    public void setCantidadMax(int cantidadMax) {
        this.cantidadMax = cantidadMax;
    }

    public boolean isMostrarContadores() {
        return mostrarContadores;
    }

    public void setMostrarContadores(boolean mostrarContadores) {
        this.mostrarContadores = mostrarContadores;
    }
}