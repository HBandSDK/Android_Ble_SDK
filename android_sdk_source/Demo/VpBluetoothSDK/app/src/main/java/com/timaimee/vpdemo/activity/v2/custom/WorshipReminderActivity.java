package com.timaimee.vpdemo.activity.v2.custom;

import android.graphics.Color;
import android.text.InputFilter;
import android.text.InputType;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.inuker.bluetooth.library.Code;
import com.timaimee.vpdemo.R;
import com.timaimee.vpdemo.activity.v2.BaseActivity;
import com.veepoo.protocol.listener.data.ICustomDataOptListener;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/**
 * 0x04 0x01 0x00 礼拜提醒演示页
 * <p>
 * 协议帧：0x04（包头）+ 0x01 0x00（功能ID，小端）+ Con + 总包序号 + 当前包序号 + TLV内容区
 * - Con：0x01 设置，0x02 读取
 * - TLV：0x01 CRC16(2字节，小端，7条天记录Value拼接后的CRC16/MODBUS) + 0x02 天数(固定0x07) + 0x03 单天记录(18字节) × 7
 * <p>
 * Demo of the 0x04 0x01 0x00 worship reminder protocol:
 * frame = 0x04(head) + 0x01 0x00(id, little endian) + Con + totalPkg + curPkg + TLV area,
 * Con: 0x01 set, 0x02 read; TLV: 0x01 CRC16, 0x02 day count, 0x03 day record(18 bytes) × 7.
 * <p>
 * SDK 只做 0x04 透传，分帧、CRC、TLV 的组装与解析都在本 Demo 中实现。
 * The SDK only passes 0x04 data through, the fragmentation, CRC and TLV assembly / parsing are implemented here.
 */
public class WorshipReminderActivity extends BaseActivity implements ICustomDataOptListener {

    /**
     * 包头
     * The frame head
     */
    private static final int HEAD = 0x04;

    /**
     * 功能ID：0x0001，小端存储 → 0x01 0x00
     * Function id: 0x0001, stored as little endian → 0x01 0x00
     */
    private static final int FUNC_ID_LOW = 0x01;
    private static final int FUNC_ID_HIGH = 0x00;

    /**
     * Con：设置 / 读取
     * Con: set / read
     */
    private static final int CON_SET = 0x01;
    private static final int CON_READ = 0x02;

    /**
     * TLV 标签
     * The TLV tags
     */
    private static final int TAG_CRC = 0x01;
    private static final int TAG_DAY_COUNT = 0x02;
    private static final int TAG_DAY_RECORD = 0x03;

    /**
     * 天数、时段数、单天记录长度、帧固定长度（包头+ID+Con+总包序号+当前包序号）
     * The day count, slot count, day record length and the fixed frame length
     */
    private static final int DAY_COUNT = 7;
    private static final int SLOT_COUNT = 5;
    private static final int DAY_RECORD_LENGTH = 18;
    private static final int FRAME_FIXED_LENGTH = 6;

    private LinearLayout llDays;
    private Button btnSet;
    private Button btnRead;
    private Button btnClearLog;

    private final List<DayHolder> dayHolders = new ArrayList<>();

    /**
     * 接收分包缓存，key 为当前包序号
     * The receive cache of the sub packages, key is curPkg
     */
    private final SparseArray<byte[]> rxChunks = new SparseArray<>();
    private int rxCon;
    private int rxTotal;
    private int rxReceived;

    @Override
    public int getLayoutID() {
        return R.layout.activity_worship_reminder;
    }

    @Override
    public String pageTitle() {
        return "礼拜提醒(0x04 01 00)";
    }

    @Override
    public void initView() {
        llDays = findViewById(R.id.llDays);
        btnSet = findViewById(R.id.btnSet);
        btnRead = findViewById(R.id.btnRead);
        btnClearLog = findViewById(R.id.btnClearLog);
        buildDayViews();
    }

    @Override
    public void initData() {
        vpBleManager.setCustomDataOptListener(this);
        int maxLength = vpBleManager.getCustomPassthroughMaxLength();
        appendResult("单条指令最大长度：" + maxLength + " 字节，每帧 TLV 上限：" + (maxLength - FRAME_FIXED_LENGTH) + " 字节");
        appendResult("协议：0x04 + 01 00(ID) + Con + 总包序号 + 当前包序号 + TLV");
        //进入页面自动读取设备已保存的配置并回填 / auto read the saved configuration and fill the page on entering
        appendResult("进入页面，自动读取设备礼拜提醒配置");
        sendReadCmd();
    }

    @Override
    public void initEvent() {
        btnSet.setOnClickListener(v -> sendSetCmd());
        btnRead.setOnClickListener(v -> sendReadCmd());
        btnClearLog.setOnClickListener(v -> clearTestInfo());
    }

    @Override
    public boolean hasCommonMsgUI() {
        return true;
    }

    @Override
    protected void onDestroy() {
        vpBleManager.removeCustomDataOptListener();
        super.onDestroy();
    }

    //========================= UI 构建 / UI building =========================

    /**
     * 构建 7 天 × 5 时段的编辑界面（第 1 天为今天，依次到今天+6）
     * Build the editor of 7 days × 5 slots, day 1 is today and the following 6 days
     */
    private void buildDayViews() {
        llDays.removeAllViews();
        dayHolders.clear();
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        for (int day = 0; day < DAY_COUNT; day++) {
            if (day > 0) {
                calendar.add(Calendar.DAY_OF_MONTH, 1);
            }
            DayHolder holder = new DayHolder();
            holder.calendar.setTimeInMillis(calendar.getTimeInMillis());

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackgroundResource(R.drawable.text_info_bg);
            card.setPadding(dp(10), dp(8), dp(10), dp(8));
            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cardParams.bottomMargin = dp(8);
            card.setLayoutParams(cardParams);

            TextView tvDate = new TextView(this);
            tvDate.setText("第" + (day + 1) + "天  " + dateFormat.format(calendar.getTime()));
            tvDate.setTextColor(Color.WHITE);
            tvDate.setTextSize(14);
            tvDate.getPaint().setFakeBoldText(true);
            card.addView(tvDate);

            for (int slot = 0; slot < SLOT_COUNT; slot++) {
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                rowParams.topMargin = dp(4);
                row.setLayoutParams(rowParams);

                TextView tvSlot = new TextView(this);
                tvSlot.setText("时段" + (slot + 1));
                tvSlot.setTextColor(Color.WHITE);
                tvSlot.setTextSize(13);
                tvSlot.setWidth(dp(48));
                row.addView(tvSlot);

                holder.etHour[slot] = createNumberEditText("");
                row.addView(holder.etHour[slot]);

                TextView tvColon = new TextView(this);
                tvColon.setText(":");
                tvColon.setTextColor(Color.WHITE);
                tvColon.setTextSize(14);
                tvColon.setPadding(dp(4), 0, dp(4), 0);
                row.addView(tvColon);

                holder.etMinute[slot] = createNumberEditText("");
                row.addView(holder.etMinute[slot]);

                CheckBox checkBox = new CheckBox(this);
                checkBox.setText("开");
                checkBox.setTextColor(Color.WHITE);
                checkBox.setTextSize(13);
                checkBox.setChecked(false);
                checkBox.setPadding(dp(12), 0, 0, 0);
                holder.cbOpen[slot] = checkBox;
                row.addView(checkBox);

                card.addView(row);
            }

            llDays.addView(card);
            dayHolders.add(holder);
        }
    }

    /**
     * 创建只允许输入两位数字的输入框
     * Create a two digits number input
     */
    private EditText createNumberEditText(String text) {
        EditText editText = new EditText(this);
        editText.setInputType(InputType.TYPE_CLASS_NUMBER);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(2)});
        editText.setText(text);
        editText.setTextColor(Color.WHITE);
        editText.setTextSize(14);
        editText.setGravity(Gravity.CENTER);
        editText.setWidth(dp(44));
        editText.setSelectAllOnFocus(true);
        return editText;
    }

    private int dp(float value) {
        return (int) (getResources().getDisplayMetrics().density * value + 0.5f);
    }

    //========================= 发送 / sending =========================

    /**
     * 下发近 7 天（含今天）的礼拜提醒设置（Con=0x01）
     * Send the worship reminder settings of the coming 7 days (Con=0x01)
     */
    private void sendSetCmd() {
        byte[] recordArea = new byte[DAY_COUNT * DAY_RECORD_LENGTH];
        for (int day = 0; day < DAY_COUNT; day++) {
            DayHolder holder = dayHolders.get(day);
            int offset = day * DAY_RECORD_LENGTH;
            //年（实际年份-2000）、月、日 / year(actual year - 2000), month, day
            recordArea[offset] = (byte) ((holder.calendar.get(Calendar.YEAR)) - 2000);
            recordArea[offset + 1] = (byte) (holder.calendar.get(Calendar.MONTH) + 1);
            recordArea[offset + 2] = (byte) holder.calendar.get(Calendar.DAY_OF_MONTH);
            for (int slot = 0; slot < SLOT_COUNT; slot++) {
                Integer hour = parseNumber(holder.etHour[slot].getText().toString(), 23);
                Integer minute = parseNumber(holder.etMinute[slot].getText().toString(), 59);
                if (hour == null || minute == null) {
                    appendRedLargeText("第" + (day + 1) + "天 时段" + (slot + 1) + " 时间不合法(时0-23，分0-59)");
                    return;
                }
                int slotOffset = offset + 3 + slot * 3;
                recordArea[slotOffset] = (byte) hour.intValue();
                recordArea[slotOffset + 1] = (byte) minute.intValue();
                recordArea[slotOffset + 2] = (byte) (holder.cbOpen[slot].isChecked() ? 0x01 : 0x00);
            }
        }

        //TLV 内容区：0x01 CRC16 + 0x02 天数 + 0x03 天记录 × 7 / TLV area
        ByteArrayOutputStream tlv = new ByteArrayOutputStream();
        int crc = crc16(recordArea);
        tlv.write(TAG_CRC);
        tlv.write(2);
        //CRC16 小端 / CRC16 little endian
        tlv.write(crc & 0xFF);
        tlv.write((crc >> 8) & 0xFF);
        tlv.write(TAG_DAY_COUNT);
        tlv.write(1);
        tlv.write(DAY_COUNT);
        for (int day = 0; day < DAY_COUNT; day++) {
            tlv.write(TAG_DAY_RECORD);
            tlv.write(DAY_RECORD_LENGTH);
            tlv.write(recordArea, day * DAY_RECORD_LENGTH, DAY_RECORD_LENGTH);
        }

        byte[] tlvData = tlv.toByteArray();
        appendResult("准备下发设置：TLV " + tlvData.length + " 字节，CRC16=0x" + String.format("%04X", crc));
        sendFrames(buildFrames(CON_SET, tlvData));
    }

    /**
     * 读取设备当前保存的礼拜提醒配置（Con=0x02）
     * Read the worship reminder configuration saved in the device (Con=0x02)
     */
    private void sendReadCmd() {
        appendResult("准备读取设备礼拜提醒配置");
        sendFrames(buildFrames(CON_READ, new byte[0]));
    }

    /**
     * 按单包上限把 TLV 拆分为多帧
     * Split the TLV area into several frames by the single command limit
     *
     * @param con Con：0x01 设置 / 0x02 读取
     * @param tlv TLV 内容区 / the TLV area
     * @return 组装好的指令列表 / the assembled command list
     */
    private List<byte[]> buildFrames(int con, byte[] tlv) {
        int maxLength = vpBleManager.getCustomPassthroughMaxLength();
        int capacity = maxLength - FRAME_FIXED_LENGTH;
        if (capacity <= 0) {
            capacity = 14;
        }
        int totalPkg = tlv.length == 0 ? 1 : (tlv.length + capacity - 1) / capacity;
        List<byte[]> frames = new ArrayList<>();
        for (int i = 0; i < totalPkg; i++) {
            int offset = i * capacity;
            int length = tlv.length == 0 ? 0 : Math.min(capacity, tlv.length - offset);
            byte[] frame = new byte[FRAME_FIXED_LENGTH + length];
            frame[0] = (byte) HEAD;
            frame[1] = (byte) FUNC_ID_LOW;
            frame[2] = (byte) FUNC_ID_HIGH;
            frame[3] = (byte) con;
            frame[4] = (byte) totalPkg;
            frame[5] = (byte) (i + 1);
            if (length > 0) {
                System.arraycopy(tlv, offset, frame, FRAME_FIXED_LENGTH, length);
            }
            frames.add(frame);
        }
        return frames;
    }

    /**
     * 通过 SDK 的自定义透传接口发送指令列表（SDK 内部按 30ms 间隔排队写入）
     * Send the commands by the SDK custom pass-through interface (queued with a 30ms interval)
     */
    private void sendFrames(List<byte[]> frames) {
        appendResult("拆分为 " + frames.size() + " 包：" + byte2Hex(frames.get(0)) + (frames.size() > 1 ? " ..." : ""));
        vpBleManager.sendCustomData(code -> runOnUiThread(() -> {
            if (code != Code.REQUEST_SUCCESS) {
                appendRedLargeText("单包写入失败,code=" + code);
            }
        }), frames);
    }

    private Integer parseNumber(String text, int max) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            int value = Integer.parseInt(text.trim());
            return value >= 0 && value <= max ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    //========================= 接收 / receiving =========================

    @Override
    public void onPassthroughData(byte[] data) {
        runOnUiThread(() -> {
            if (data == null || data.length < FRAME_FIXED_LENGTH || data[0] != (byte) HEAD) {
                appendRedLargeText("数据不合法，忽略");
                return;
            }
            appendBlueMiddleText("收到数据(" + data.length + "字节)：" + byte2Hex(data));
            if (data[1] != (byte) FUNC_ID_LOW || data[2] != (byte) FUNC_ID_HIGH) {
                appendResult("非礼拜提醒(0x04 01 00)数据，忽略");
                return;
            }
            handleWorshipFrame(data);
        });
    }

    @Override
    public void onAdcData(byte[] data) {
        //礼拜提醒只走标准数据通道，ADC 通道数据仅打印长度 / the worship reminder only uses the standard channel
        runOnUiThread(() -> appendResult("收到ADC数据(" + (data == null ? 0 : data.length) + "字节)，礼拜提醒不使用ADC通道"));
    }

    @Override
    public void onError(int errorCode, String errorMsg) {
        runOnUiThread(() -> appendRedLargeText("发送失败[" + errorCode + "]：" + errorMsg));
    }

    @Override
    public void onSendComplete() {
        runOnUiThread(() -> appendResult("礼拜提醒指令全部发送成功"));
    }

    /**
     * 处理应答分包并重组
     * Handle and reassemble the response sub packages
     */
    private void handleWorshipFrame(byte[] data) {
        int con = data[3] & 0xFF;
        int totalPkg = data[4] & 0xFF;
        int curPkg = data[5] & 0xFF;
        if (totalPkg <= 0 || curPkg <= 0 || curPkg > totalPkg) {
            appendRedLargeText("包序号不合法：总包=" + totalPkg + "，当前包=" + curPkg);
            return;
        }
        if (curPkg == 1) {
            rxChunks.clear();
            rxReceived = 0;
            rxTotal = totalPkg;
            rxCon = con;
        }
        byte[] chunk = new byte[data.length - FRAME_FIXED_LENGTH];
        System.arraycopy(data, FRAME_FIXED_LENGTH, chunk, 0, chunk.length);
        rxChunks.put(curPkg, chunk);
        rxReceived++;
        if (rxReceived < rxTotal) {
            appendResult("已收到 " + rxReceived + "/" + rxTotal + " 包");
            return;
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        for (int i = 1; i <= rxTotal; i++) {
            byte[] value = rxChunks.get(i);
            if (value == null) {
                appendRedLargeText("分包丢失：未收到第 " + i + " 包");
                rxChunks.clear();
                rxReceived = 0;
                return;
            }
            outputStream.write(value, 0, value.length);
        }
        rxChunks.clear();
        rxReceived = 0;
        parseTlvFrame(rxCon, outputStream.toByteArray());
    }

    /**
     * 解析 TLV 内容区（0x01 CRC16 / 0x02 天数 / 0x03 天记录）
     * Parse the TLV area (0x01 CRC16 / 0x02 day count / 0x03 day record)
     */
    private void parseTlvFrame(int con, byte[] tlv) {
        appendBlueMiddleText("礼拜提醒应答 Con=" + con + (con == CON_SET ? "（设置应答）" : "（读取应答）")
                + "，TLV " + tlv.length + " 字节");
        int index = 0;
        int crc = -1;
        int dayCount = -1;
        List<byte[]> records = new ArrayList<>();
        while (index + 2 <= tlv.length) {
            int tag = tlv[index] & 0xFF;
            int length = tlv[index + 1] & 0xFF;
            int valueOffset = index + 2;
            if (valueOffset + length > tlv.length) {
                appendRedLargeText("TLV 长度越界：Tag=0x" + String.format("%02X", tag) + "，Len=" + length);
                return;
            }
            switch (tag) {
                case TAG_CRC:
                    if (length == 2) {
                        crc = (tlv[valueOffset] & 0xFF) | ((tlv[valueOffset + 1] & 0xFF) << 8);
                    }
                    break;
                case TAG_DAY_COUNT:
                    if (length == 1) {
                        dayCount = tlv[valueOffset] & 0xFF;
                    }
                    break;
                case TAG_DAY_RECORD:
                    if (length == DAY_RECORD_LENGTH) {
                        byte[] record = new byte[DAY_RECORD_LENGTH];
                        System.arraycopy(tlv, valueOffset, record, 0, DAY_RECORD_LENGTH);
                        records.add(record);
                    } else {
                        appendRedLargeText("天记录长度异常：" + length);
                    }
                    break;
                default:
                    appendResult("未知Tag：0x" + String.format("%02X", tag) + "，Len=" + length);
                    break;
            }
            index = valueOffset + length;
        }

        appendResult("CRC16=0x" + (crc < 0 ? "无" : String.format("%04X", crc)) + "，天数=" + dayCount + "，天记录=" + records.size());
        if (dayCount == 0 && records.isEmpty()) {
            appendRedLargeText("设备暂无礼拜提醒数据");
            return;
        }
        checkCrc(crc, records);
        for (int i = 0; i < records.size(); i++) {
            appendDayRecord(i, records.get(i));
        }
        if (!records.isEmpty()) {
            fillDayViews(records);
        }
    }

    /**
     * 把设备返回的天记录回填到页面（时、分、开关）
     * Fill the day records returned by the device into the page (hour, minute, switch)
     */
    private void fillDayViews(List<byte[]> records) {
        int fillCount = Math.min(records.size(), dayHolders.size());
        for (int day = 0; day < fillCount; day++) {
            byte[] record = records.get(day);
            DayHolder holder = dayHolders.get(day);
            for (int slot = 0; slot < SLOT_COUNT; slot++) {
                int offset = 3 + slot * 3;
                holder.etHour[slot].setText(String.format(Locale.getDefault(), "%02d", record[offset] & 0xFF));
                holder.etMinute[slot].setText(String.format(Locale.getDefault(), "%02d", record[offset + 1] & 0xFF));
                holder.cbOpen[slot].setChecked(record[offset + 2] == 0x01);
            }
        }
        appendResult("已回填 " + fillCount + " 天数据到页面");
    }

    /**
     * 校验 CRC16：对 7 条天记录的 Value 顺序拼接后计算
     * Verify the CRC16 over the concatenated values of the day records
     */
    private void checkCrc(int crc, List<byte[]> records) {
        if (crc < 0 || records.isEmpty()) {
            return;
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        for (byte[] record : records) {
            outputStream.write(record, 0, record.length);
        }
        int calcCrc = crc16(outputStream.toByteArray());
        if (calcCrc == crc) {
            appendResult("CRC校验通过，计算值=0x" + String.format("%04X", calcCrc));
        } else {
            appendRedLargeText("CRC校验不匹配，收到=0x" + String.format("%04X", crc) + "，计算=0x" + String.format("%04X", calcCrc));
        }
    }

    /**
     * 打印单天记录：日期 + 5 个时段的 时:分 开关
     * Print one day record: date + time and switch of 5 slots
     */
    private void appendDayRecord(int dayIndex, byte[] record) {
        int year = 2000 + (record[0] & 0xFF);
        int month = record[1] & 0xFF;
        int day = record[2] & 0xFF;
        StringBuilder sb = new StringBuilder();
        sb.append("第").append(dayIndex + 1).append("天 ").append(year).append("-")
                .append(String.format(Locale.getDefault(), "%02d", month)).append("-")
                .append(String.format(Locale.getDefault(), "%02d", day)).append("：");
        for (int slot = 0; slot < SLOT_COUNT; slot++) {
            int offset = 3 + slot * 3;
            int hour = record[offset] & 0xFF;
            int minute = record[offset + 1] & 0xFF;
            boolean open = record[offset + 2] == 0x01;
            sb.append(String.format(Locale.getDefault(), "%02d:%02d", hour, minute))
                    .append(open ? "开" : "关");
            if (slot != SLOT_COUNT - 1) {
                sb.append(" / ");
            }
        }
        appendBlueMiddleText(sb.toString());
    }

    //========================= 工具 / utils =========================

    /**
     * CRC16/MODBUS：多项式 0xA001（反向），初值 0xFFFF
     * CRC16/MODBUS: polynomial 0xA001 (reversed), initial value 0xFFFF
     */
    private int crc16(byte[] data) {
        int crc = 0xFFFF;
        for (byte b : data) {
            crc ^= (b & 0xFF);
            for (int i = 0; i < 8; i++) {
                if ((crc & 0x0001) != 0) {
                    crc = (crc >> 1) ^ 0xA001;
                } else {
                    crc >>= 1;
                }
            }
        }
        return crc & 0xFFFF;
    }

    private String byte2Hex(byte[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString().trim();
    }

    @Override
    public void onClick(View view) {
    }

    /**
     * 单天的编辑控件
     * The editor of one day
     */
    private static class DayHolder {
        private final Calendar calendar = Calendar.getInstance();
        private final EditText[] etHour = new EditText[SLOT_COUNT];
        private final EditText[] etMinute = new EditText[SLOT_COUNT];
        private final CheckBox[] cbOpen = new CheckBox[SLOT_COUNT];
    }
}
