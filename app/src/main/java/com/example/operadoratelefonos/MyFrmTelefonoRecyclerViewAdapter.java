package com.example.operadoratelefonos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.operadoratelefonos.databinding.FragmentTelefonoBinding;

import java.util.List;
import java.util.Locale;

/**
 * {@link RecyclerView.Adapter} que puede mostrar una lista de {@link FrmTelefono}.
 */
public class MyFrmTelefonoRecyclerViewAdapter extends RecyclerView.Adapter<MyFrmTelefonoRecyclerViewAdapter.ViewHolder> {

    private final List<FrmTelefono> mValues;

    public MyFrmTelefonoRecyclerViewAdapter(List<FrmTelefono> items) {
        mValues = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(FragmentTelefonoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        FrmTelefono item = mValues.get(position);
        holder.mItem = item;
        holder.txtViewNumero.setText(String.valueOf(item.getNumId()));

        if (item.isMostrarContadores()) {
            holder.txtViewContadores.setVisibility(View.VISIBLE);
            holder.txtViewContadores.setText(String.format(Locale.getDefault(), "Rec: %d | Sal: %d", item.getNumRecibidas(), item.getNumSalidas()));
        } else {
            holder.txtViewContadores.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView txtViewNumero;
        public final EditText edTxtNumSalida;
        public final TextView txtViewContadores;
        public final ImageButton imgBtn;
        public FrmTelefono mItem;

        public ViewHolder(FragmentTelefonoBinding binding) {
            super(binding.getRoot());
            txtViewNumero = binding.txtViewNumero;
            edTxtNumSalida = binding.edTxtNumSalida;
            txtViewContadores = binding.txtViewContadores;
            imgBtn = binding.imgBtn;
        }

        @NonNull
        @Override
        public String toString() {
            return super.toString() + " '" + txtViewNumero.getText() + "'";
        }
    }
}