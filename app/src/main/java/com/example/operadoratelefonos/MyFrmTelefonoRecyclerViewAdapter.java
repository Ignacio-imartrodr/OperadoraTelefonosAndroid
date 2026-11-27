package com.example.operadoratelefonos;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.operadoratelefonos.databinding.FragmentTelefonosBinding;

import java.util.List;

/**
 * {@link RecyclerView.Adapter} that can display a {@link FrmTelefono}.
 * TODO: Replace the implementation with code for your data type.
 */
public class MyFrmTelefonoRecyclerViewAdapter extends RecyclerView.Adapter<MyFrmTelefonoRecyclerViewAdapter.ViewHolder> {

    private final List<FrmTelefono> mValues;

    public MyFrmTelefonoRecyclerViewAdapter(List<FrmTelefono> items) {
        mValues = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        return new ViewHolder(FragmentTelefonosBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mNumLlamadas.setText(mValues.get(position).getNumId());
        holder.mContentView.setText(mValues.get(position));
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView mNumLlamadas;
        public FrmTelefono mItem;

        public ViewHolder(FragmentTelefonosBinding binding) {
            super(binding.getRoot());
            mNumLlamadas = binding.getRoot().;
            mContentView = binding.content;
        }

        @NonNull
        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}