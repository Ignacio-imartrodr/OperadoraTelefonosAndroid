package com.example.operadoratelefonos;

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

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        return new ViewHolder(FragmentTelefonosBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mIdView.setText(mValues.get(position).id);
        holder.mContentView.setText(mValues.get(position).content);
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView mIdView;
        public final TextView mContentView;
        public FrmTelefono mItem;

        public ViewHolder(FragmentTelefonosBinding binding) {
            super(binding.getRoot());
            mIdView = binding.itemNumber;
            mContentView = binding.content;
        }

        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}