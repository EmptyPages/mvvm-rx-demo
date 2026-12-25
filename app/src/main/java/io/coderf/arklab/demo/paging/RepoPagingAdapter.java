package io.coderf.arklab.demo.paging;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import io.coderf.arklab.demo.R;
import io.coderf.arklab.demo.network.RepoBean;

/**
 * 仓库列表 PagingDataAdapter。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class RepoPagingAdapter extends PagingDataAdapter<RepoBean, RepoPagingAdapter.VH> {

    private static final DiffUtil.ItemCallback<RepoBean> DIFF =
            new DiffUtil.ItemCallback<RepoBean>() {
                @Override
                public boolean areItemsTheSame(@NonNull RepoBean a, @NonNull RepoBean b) {
                    return a.getId() == b.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull RepoBean a, @NonNull RepoBean b) {
                    return a.equals(b);
                }
            };

    public RepoPagingAdapter() {
        super(DIFF);
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_repo, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        RepoBean repo = getItem(position);
        if (repo == null) {
            return;
        }
        holder.tvName.setText(repo.getFullName() != null ? repo.getFullName() : "");
        holder.tvDesc.setText(repo.getDescription() != null ? repo.getDescription() : "");
    }

    static class VH extends RecyclerView.ViewHolder {

        final TextView tvName;
        final TextView tvDesc;

        VH(@NonNull android.view.View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDesc = itemView.findViewById(R.id.tv_desc);
        }
    }
}
