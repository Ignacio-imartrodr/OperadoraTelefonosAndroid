package com.example.operadoratelefonos.placeholder;

import com.example.operadoratelefonos.FrmTelefono;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase auxiliar para proveer datos de prueba.
 */
public class PlaceholderContent {

    /**
     * Lista de elementos de prueba (teléfonos).
     */
    public static final List<FrmTelefono> ITEMS = new ArrayList<FrmTelefono>();

    /**
     * Mapa de elementos de prueba por ID.
     */
    public static final Map<Integer, FrmTelefono> ITEM_MAP = new HashMap<Integer, FrmTelefono>();

    private static final int COUNT = 25;

    static {
        // Añadir elementos de prueba
        for (int i = 1; i <= COUNT; i++) {
            addItem(createPlaceholderItem(i));
        }
    }

    private static void addItem(FrmTelefono item) {
        ITEMS.add(item);
        ITEM_MAP.put(item.getNumId(), item);
    }

    private static FrmTelefono createPlaceholderItem(int position) {
        // Por defecto activamos mostrarContadores = true
        return FrmTelefono.newInstance(position, true);
    }
}