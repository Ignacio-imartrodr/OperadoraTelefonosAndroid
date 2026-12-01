package com.example.operadoratelefonos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Fragmento que gestiona una lista dinámica de teléfonos (FrmTelefono)
 * utilizando un LinearLayout (ScrollView) y un FloatingActionButton para regenerarla.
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
    private LinearLayout listContainer;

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

        listContainer = view.findViewById(R.id.listContainer);
        FloatingActionButton flBtnReload = view.findViewById(R.id.flBtnReload);

        if (flBtnReload != null) {
            flBtnReload.setOnClickListener(v -> generarTelefonos());
        }

        // Generar lista inicial
        if (savedInstanceState == null) {
            generarTelefonos();
        } else {
            // Recuperar fragmentos ya existentes tras rotar pantalla
            listTelefonos.clear();
            for (Fragment fragment : getChildFragmentManager().getFragments()) {
                if (fragment instanceof FrmTelefono) {
                    listTelefonos.add((FrmTelefono) fragment);
                }
            }
        }
    }

    /**
     * Genera de forma aleatoria entre cantidadMin y cantidadMax teléfonos con números consecutivos.
     */
    public void generarTelefonos() {
        if (listContainer == null) return;

        listTelefonos.clear();
        listContainer.removeAllViews();

        FragmentManager childFm = getChildFragmentManager();
        FragmentTransaction ft = childFm.beginTransaction();

        // Eliminar fragmentos anteriores del FragmentManager para no acumular memoria
        for (Fragment fragment : childFm.getFragments()) {
            if (fragment instanceof FrmTelefono) {
                ft.remove(fragment);
            }
        }

        int min = Math.max(1, cantidadMin);
        int max = Math.max(min, cantidadMax);
        int cantidad = min + rnd.nextInt((max - min) + 1);

        for (int i = 0; i < cantidad; i++) {
            int numTelefono = 101 + i;
            FrmTelefono tel = FrmTelefono.newInstance(numTelefono, mostrarContadores);
            
            // Crear contenedor dinámico para alojar al FrmTelefono
            FragmentContainerView fcv = new FragmentContainerView(requireContext());
            fcv.setId(View.generateViewId());
            fcv.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));
            
            listContainer.addView(fcv);
            ft.add(fcv.getId(), tel);
            listTelefonos.add(tel);
        }

        ft.commit();
    }

    public List<FrmTelefono> getListaTelefonos() {
        return listTelefonos;
    }
}