package io.coderf.arklab.demo.db;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import io.coderf.arklab.demo.R;

/**
 * 人员列表适配器（演示用极简写法）。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class PersonAdapter extends RecyclerView.Adapter<PersonAdapter.VH> {

    private final List<Person> data = new ArrayList<>();

    public void submit(List<Person> persons) {
        data.clear();
        if (persons != null) {
            data.addAll(persons);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_person, parent, false);
        return new VH(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Person person = data.get(position);
        holder.tvName.setText(person.getName());
        holder.tvAge.setText("年龄 " + person.getAge());
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        final TextView tvName;
        final TextView tvAge;

        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvAge = itemView.findViewById(R.id.tv_age);
        }
    }
}
