package com.timaimee.vpdemo.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.inuker.bluetooth.library.search.SearchResult;
import com.timaimee.vpdemo.R;

import java.util.List;
import java.util.Locale;


/**
 * Created by timaimee on 2016/7/25.
 */
public class BleScanViewAdapter extends RecyclerView.Adapter<BleScanViewAdapter.DeviceViewHolder> {

    /**
     * 信号强度分档，用于区分展示颜色
     */
    private static final int RSSI_STRONG = -60;
    private static final int RSSI_MEDIUM = -80;

    private final LayoutInflater mLayoutInflater;
    private final Context mContext;
    private final List<SearchResult> itemData;
    private OnRecycleViewClickCallback mBleCallback;
    /**
     * 正在连接的设备地址，用于在列表中展示连接状态
     */
    private String mConnectingAddress;

    public BleScanViewAdapter(Context context, List<SearchResult> data) {
        this.mContext = context;
        this.itemData = data;
        mLayoutInflater = LayoutInflater.from(context);
    }

    @Override
    public DeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new DeviceViewHolder(mLayoutInflater.inflate(R.layout.item_main, parent, false));
    }

    @Override
    public void onBindViewHolder(DeviceViewHolder holder, int position) {
        SearchResult result = itemData.get(position);
        holder.mTvDeviceName.setText(TextUtils.isEmpty(result.getName()) ? "未知设备" : result.getName());
        holder.mTvDeviceMac.setText(result.getAddress());
        holder.mTvDeviceRssi.setText(String.format(Locale.US, "%d dBm", result.rssi));
        holder.mTvDeviceRssi.setTextColor(ContextCompat.getColor(mContext, getRssiColorRes(result.rssi)));

        boolean isConnecting = result.getAddress().equals(mConnectingAddress);
        if (isConnecting) {
            holder.mTvDeviceState.setText("连接中…");
            holder.mTvDeviceState.setTextColor(ContextCompat.getColor(mContext, R.color.device_icon_color));
        } else {
            holder.mTvDeviceState.setText(getRssiLevelText(result.rssi));
            holder.mTvDeviceState.setTextColor(ContextCompat.getColor(mContext, R.color.text_secondary));
        }
        // 有设备正在连接时，弱化其他设备，避免用户重复点击
        holder.itemView.setAlpha(mConnectingAddress == null || isConnecting ? 1f : 0.6f);
        holder.position = position;
    }

    @Override
    public int getItemCount() {
        return itemData == null ? 0 : itemData.size();
    }

    public void setBleItemOnclick(OnRecycleViewClickCallback bleCallback) {
        this.mBleCallback = bleCallback;
    }

    /**
     * 更新正在连接的设备，null 表示当前没有连接中的设备
     */
    public void setConnectingAddress(String address) {
        this.mConnectingAddress = address;
        notifyDataSetChanged();
    }

    private String getRssiLevelText(int rssi) {
        if (rssi >= RSSI_STRONG) {
            return "信号强";
        } else if (rssi >= RSSI_MEDIUM) {
            return "信号中等";
        }
        return "信号弱";
    }

    private int getRssiColorRes(int rssi) {
        if (rssi >= RSSI_STRONG) {
            return R.color.signal_strong;
        } else if (rssi >= RSSI_MEDIUM) {
            return R.color.signal_medium;
        }
        return R.color.signal_weak;
    }

    public class DeviceViewHolder extends RecyclerView.ViewHolder {
        final TextView mTvDeviceName;
        final TextView mTvDeviceMac;
        final TextView mTvDeviceRssi;
        final TextView mTvDeviceState;
        int position;

        DeviceViewHolder(View view) {
            super(view);
            mTvDeviceName = view.findViewById(R.id.tvDeviceName);
            mTvDeviceMac = view.findViewById(R.id.tvDeviceMac);
            mTvDeviceRssi = view.findViewById(R.id.tvDeviceRssi);
            mTvDeviceState = view.findViewById(R.id.tvDeviceState);
            view.setOnClickListener(v -> {
                if (mBleCallback != null) {
                    mBleCallback.OnRecycleViewClick(position);
                }
            });
        }
    }
}
