package com.timaimee.vpdemo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.github.iielse.switchbutton.SwitchView;
import com.timaimee.vpdemo.R;
import com.timaimee.vpdemo.bean.AutoMeasureSwitchItem;

import java.util.List;

/**
 * B8协议(个性化设置)自动测量开关列表适配器
 */
public class AutoMeasureSwitchAdapter extends RecyclerView.Adapter<AutoMeasureSwitchAdapter.ViewHolder> {

    private final List<AutoMeasureSwitchItem> data;
    private final OnAutoMeasureSwitchListener listener;

    public AutoMeasureSwitchAdapter(List<AutoMeasureSwitchItem> data, OnAutoMeasureSwitchListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_auto_measure, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.updateUI(data.get(position), listener);
        holder.itemView.setOnClickListener(null);
        holder.itemView.setClickable(false);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvIcon;
        TextView tvAutoMeasureName;
        TextView tvMeasureTime;
        TextView tvMeasureInterval;
        View llLowOxygen;
        SwitchView sv;

        ViewHolder(View itemView) {
            super(itemView);
            tvIcon = itemView.findViewById(R.id.tvIcon);
            tvAutoMeasureName = itemView.findViewById(R.id.tvAutoMeasureName);
            tvMeasureTime = itemView.findViewById(R.id.tvMeasureTime);
            tvMeasureInterval = itemView.findViewById(R.id.tvMeasureInterval);
            llLowOxygen = itemView.findViewById(R.id.llLowOxygen);
            sv = itemView.findViewById(R.id.sv);
        }

        void updateUI(final AutoMeasureSwitchItem item, final OnAutoMeasureSwitchListener listener) {
            tvIcon.setText(AutoMeasureAdapter.getTypeEmoji(item.type));
            tvAutoMeasureName.setText(item.name);
            tvMeasureTime.setText(item.desc);
            //B8协议只有开关，没有时间/间隔编辑和低氧提醒子项
            tvMeasureInterval.setVisibility(View.GONE);
            llLowOxygen.setVisibility(View.GONE);
            sv.setOpened(item.open);
            sv.setOnStateChangedListener(new SwitchView.OnStateChangedListener() {
                @Override
                public void toggleToOn(SwitchView view) {
                    item.open = true;
                    if (listener != null) {
                        listener.onToggleChanged(item, true);
                    }
                }

                @Override
                public void toggleToOff(SwitchView view) {
                    item.open = false;
                    if (listener != null) {
                        listener.onToggleChanged(item, false);
                    }
                }
            });
        }
    }

    public interface OnAutoMeasureSwitchListener {
        void onToggleChanged(AutoMeasureSwitchItem item, boolean isOpen);
    }
}
