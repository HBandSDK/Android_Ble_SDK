package com.timaimee.vpdemo.activity.v2.connection

import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothProfile
import android.content.Intent
import android.graphics.Color
import android.provider.Settings
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import com.inuker.bluetooth.library.Code
import com.inuker.bluetooth.library.model.BleGattProfile
import com.timaimee.vpdemo.R
import com.timaimee.vpdemo.activity.v2.BaseVPBLETestActivity
import com.timaimee.vpdemo.utils.CollapseCardLogView
import com.timaimee.vpdemo.utils.switch
import com.timaimee.vpdemo.utils.toDes
//import com.veepoo.protocol.jl.classic.BluetoothEventCallback
//import com.veepoo.protocol.jl.classic.ClassicBTManager
import com.veepoo.protocol.listener.base.IConnectResponse
import com.veepoo.protocol.listener.base.INotifyResponse
import com.veepoo.protocol.listener.data.IDeviceBTConnectionListener
import com.veepoo.protocol.listener.data.IDeviceBTInfoListener
import com.veepoo.protocol.model.datas.BTInfo

class ConnectionActivity: BaseVPBLETestActivity(), IDeviceBTInfoListener, IDeviceBTConnectionListener {
    companion object {
        const val TAG = "连接控制"
    }

    lateinit var ccvBLE: CollapseCardLogView
    lateinit var ccvBT: CollapseCardLogView
    lateinit var etMacAddress: EditText
    lateinit var btnBLEConnect: Button
    lateinit var btnBLEDisconnect: Button
    lateinit var btnBTConnect: Button
    lateinit var btnBTDisconnect: Button
    lateinit var btnSettingBTStatus: Button
    lateinit var btnReadBTStatus: Button

    lateinit var rgConnectModel: RadioGroup
    lateinit var rgConnectA2dp: RadioGroup
    lateinit var rgOpenBT: RadioGroup
    lateinit var rgDeviceAutoConnect: RadioGroup
    lateinit var rgOpenAudio: RadioGroup
    lateinit var rgClearPairInfo: RadioGroup
    lateinit var tvBtTipSuggestion: TextView

    override fun getLayoutID() = R.layout.activity_connection

    override fun pageTitle() = "BLE/BT🔗控制"

    var macAddress = ""

//    private var systemBtCallback: BluetoothEventCallback? = null
    private var systemBtConnectedNotified = false

    override fun initView() {
        ccvBLE = findViewById(R.id.ccvBLE)
        ccvBT = findViewById(R.id.ccvBT)
        etMacAddress = findViewById(R.id.etMacAddress)
        btnBLEConnect = findViewById(R.id.btnBLEConnect)
        btnBLEDisconnect = findViewById(R.id.btnBLEDisconnect)
        btnBTConnect = findViewById(R.id.btnBTConnect)
        btnBTDisconnect = findViewById(R.id.btnBTDisconnect)
        btnSettingBTStatus = findViewById(R.id.btnSettingBTStatus)
        btnReadBTStatus = findViewById(R.id.btnReadBTStatus)
        rgConnectModel = findViewById(R.id.rgConnectModel)
        rgConnectA2dp = findViewById(R.id.rgConnectA2dp)
        rgOpenBT = findViewById(R.id.rgOpenBT)
        rgDeviceAutoConnect = findViewById(R.id.rgDeviceAutoConnect)
        rgOpenAudio = findViewById(R.id.rgOpenAudio)
        rgClearPairInfo = findViewById(R.id.rgClearPairInfo)
        tvBtTipSuggestion = findViewById(R.id.tvBtTipSuggestion)
    }

    override fun initData() {
        rgConnectModel.check(R.id.rbDefault)
        rgConnectA2dp.check(R.id.rbA2dpOpen)
        setCollapseExpandReciprocity(ccvBLE, ccvBT)
        macAddress = vpBleManager.macAddress
        etMacAddress.setText(macAddress)
        setupBtTipLink()
        showBTPairStatus()
        // 进入页面时同步当前系统BT连接状态，作为断开回调的置位依据（BLE断开时无BD上报）
        systemBtConnectedNotified = vpBleManager.isBTDeviceConnected(macAddress)
        registerSystemBtCallback()
    }

    /**
     * 监听系统经典蓝牙的配对/连接状态。
     * BLE 未连接时设备无法通过 BD 指令上报 BT 连接结果，这里用系统蓝牙回调兜底，保证页面能及时反馈成功/失败
     */
    private fun registerSystemBtCallback() {
//        val callback = object : BluetoothEventCallback() {
//            override fun onBondStatus(device: BluetoothDevice?, status: Int) {
//                if (!isCurrentBtDevice(device)) return
//                when (status) {
//                    BluetoothDevice.BOND_BONDING -> ccvBT.appendBlueMiddleText("▶ 系统BT配对中...")
//                    BluetoothDevice.BOND_BONDED -> ccvBT.appendResult("✅️系统BT已配对（BOND_BONDED）")
//                    BluetoothDevice.BOND_NONE -> {
//                        // 兜底：断开BT时SDK会同时解除配对，若未收到profile断开回调，这里补一次断开提示
//                        if (systemBtConnectedNotified) {
//                            systemBtConnectedNotified = false
//                            ccvBT.appendRedLargeText("⛔系统BT已断开")
//                        }
//                    }
//                }
//            }
//
//            override fun onBtDeviceConnectStatus(device: BluetoothDevice?, status: Int) {
//                if (!isCurrentBtDevice(device)) return
//                when (status) {
//                    BluetoothProfile.STATE_CONNECTING -> ccvBT.appendBlueMiddleText("▶ 系统BT连接中...")
//                    BluetoothProfile.STATE_CONNECTED -> {
//                        if (!systemBtConnectedNotified) {
//                            systemBtConnectedNotified = true
//                            ccvBT.appendResult("✅️系统BT连接成功（经典蓝牙已连接）")
//                        }
//                    }
//                    BluetoothProfile.STATE_DISCONNECTED -> {
//                        if (systemBtConnectedNotified) {
//                            systemBtConnectedNotified = false
//                            ccvBT.appendRedLargeText("⛔系统BT已断开")
//                        }
//                    }
//                }
//            }
//        }
//        systemBtCallback = callback
//        ClassicBTManager.getInstance().registerBluetoothCallback(callback)
    }

    private fun isCurrentBtDevice(device: BluetoothDevice?): Boolean {
        return device != null && macAddress.isNotBlank() && device.address.equals(macAddress, ignoreCase = true)
    }

    override fun onDestroy() {
//        systemBtCallback?.let { ClassicBTManager.getInstance().unregisterBluetoothCallback(it) }
//        systemBtCallback = null
        super.onDestroy()
    }

    /**
     * 进入页面时展示当前设备的BT配对状态：已配对则在ccvBT显示「BT已配对」
     */
    private fun showBTPairStatus() {
        if (macAddress.isBlank() || macAddress == "NULL") {
            return
        }
        if (vpBleManager.isBTDevicePaired(macAddress)) {
            ccvBT.appendResult("✅️BT已配对")
        } else {
            ccvBT.appendBlueMiddleText("⏳BT未配对")
        }
    }

    /**
     * BT连接失败固定提示：把「[蓝牙设置]」做成可点击，点击跳转系统蓝牙设置页
     */
    private fun setupBtTipLink() {
        val raw = "建议：前往[蓝牙设置]，先取消该设备配对，再重新配对重试。"
        val key = "[蓝牙设置]"
        val start = raw.indexOf(key)
        if (start < 0) {
            tvBtTipSuggestion.text = raw
            return
        }
        val spannable = SpannableString(raw)
        spannable.setSpan(object : ClickableSpan() {
            override fun onClick(widget: View) {
                openSystemBluetoothSettings()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.color = Color.parseColor("#1E88E5")
                ds.isUnderlineText = false
                ds.isFakeBoldText = true
            }
        }, start, start + key.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        tvBtTipSuggestion.text = spannable
        tvBtTipSuggestion.movementMethod = LinkMovementMethod.getInstance()
        tvBtTipSuggestion.highlightColor = Color.TRANSPARENT
    }

    private fun openSystemBluetoothSettings() {
        try {
            val intent = Intent(Settings.ACTION_BLUETOOTH_SETTINGS)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (e: Exception) {
            showToast("无法打开系统蓝牙设置")
        }
    }

    override fun initEvent() {
        btnBLEConnect.setOnClickListener {
            val macAddress = etMacAddress.text.toString()
            if(macAddress == "NULL" || macAddress.isBlank()) {
                showToast("连接地址不能为空")
            }
            if (vpBleManager.isCurrentDeviceConnected && vpBleManager.macAddress == macAddress) {
                ccvBLE.appendRedLargeText("⚠️当前设备已连接！")
                return@setOnClickListener
            }
            setWriteCmdTAG(0)
            ccvBLE.clearTestInfo()
            ccvBLE.appendBlueMiddleText("▶ 开始连接🔗...")

            vpBleManager.connectDevice(macAddress, object : IConnectResponse {
                override fun connectState(code: Int, profile: BleGattProfile?, isOadModel: Boolean) {
                    if (code == Code.REQUEST_SUCCESS) {
                        ccvBLE.appendResult("✅️【${macAddress}】连接成功，${isOadModel.toDes("处于OTA模式", "未处于OTA模式")}")
                    } else {
                        ccvBLE.appendRedLargeText("❌️【${macAddress}】连接失败！")
                    }
                }

            }, object : INotifyResponse {
                override fun notifyState(state: Int) {
                    if (state == Code.REQUEST_SUCCESS) {
                        ccvBLE.appendResult("✅️【${macAddress}】通知打开成功>>>请进行密码校验")
                    } else {
                        ccvBLE.appendRedLargeText("❌️【${macAddress}】通知打开失败！")
                    }
                }

            })
        }
        btnBLEDisconnect.setOnClickListener {
            setWriteCmdTAG(1)
            ccvBLE.appendBlueMiddleText("\uD83E\uDDF7 断开连接...")
            vpBleManager.disconnectWatch { defaultResponse }
        }
        btnSettingBTStatus.setOnClickListener {
            setWriteCmdTAG(2)
            val isAutoConnect = rgDeviceAutoConnect.checkedRadioButtonId == R.id.rbDACNo
            val isBTOpen = rgOpenBT.checkedRadioButtonId == R.id.rbBTOpen
            val isAudioOpen = rgOpenAudio.checkedRadioButtonId == R.id.rbAudioOpen
            val isClearPairInfo = rgClearPairInfo.checkedRadioButtonId == R.id.rbCPIYes
            ccvBT.appendBlueMiddleText("▶ 开始设置BT状态...")
            ccvBT.appendBlueMiddleText("▶ 设备是否自动回连:${isAutoConnect.toDes("回连", "不回连")}")
            ccvBT.appendBlueMiddleText("▶ 设备BT开关:${isBTOpen.toDes("打开", "关闭")}")
            ccvBT.appendBlueMiddleText("▶ 多媒体开关:${isAudioOpen.toDes("打开", "关闭")}")
            ccvBT.appendBlueMiddleText("▶ 是否清除设备配对信息:${isClearPairInfo.toDes("清除", "不清除")}")
            vpBleManager.setBTStatus(isAutoConnect, isBTOpen, isAudioOpen, isClearPairInfo, defaultResponse)
        }
        btnReadBTStatus.setOnClickListener {
            setWriteCmdTAG(3)
            vpBleManager.readBTInfo(defaultResponse, this)
        }
        btnBTConnect.setOnClickListener {
            // 已配对且已连接：无需再次配对/连接，直接提示
            if (vpBleManager.isBTDevicePaired(macAddress) && vpBleManager.isBTDeviceConnected(macAddress)) {
                systemBtConnectedNotified = true
                ccvBT.appendOrangeText("⚠️设备BT已配对连接，无需重复连接")
                return@setOnClickListener
            }
            val isDefault = rgConnectModel.checkedRadioButtonId == R.id.rbDefault
            val isConnectA2dp = rgConnectA2dp.checkedRadioButtonId == R.id.rbA2dpOpen
            systemBtConnectedNotified = false
            ccvBT.appendBlueMiddleText("▶ 开始BT${isDefault.switch("默认",
                (rgConnectModel.checkedRadioButtonId == R.id.rbDual).switch("双模", "单模"))}连接，A2DP:${isConnectA2dp.toDes("连接", "不连接")}...")
            if(isDefault) {
                // 差异化连接：由调用方决定是否连接A2DP协议
                vpBleManager.connectBT(macAddress, isConnectA2dp, this)
            } else {
                vpBleManager.setBTConnectA2dpEnable(isConnectA2dp)
                vpBleManager.connectBT(macAddress, (rgConnectModel.checkedRadioButtonId == R.id.rbDual).switch(0, 1),this)
            }
        }
        btnBTDisconnect.setOnClickListener {
            // 断开前先确保已连接状态已置位，保证系统断开回调能输出提示（BLE未连接时无BD上报）
            systemBtConnectedNotified = systemBtConnectedNotified || vpBleManager.isBTDeviceConnected(macAddress)
            ccvBT.appendBlueMiddleText("▶ 开始断开BT连接...")
            vpBleManager.disconnectBT(macAddress, this)
        }
    }

    override fun onDeviceBTFunctionNotSupport() {
        ccvBT.appendRedLargeText("⚠️当前设备不支持BT功能")
    }

    override fun onDeviceBTInfoSettingSuccess(btInfo: BTInfo) {
        ccvBT.appendResult("✅️BT状态设置成功")
        ccvBT.appendResult(">>> 设备是否自动回连:${btInfo.isAutoCon.toDes("回连", "不回连")}")
        ccvBT.appendResult(">>> 设备BT开关:${btInfo.isBTOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 多媒体开关:${btInfo.isAudioOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 是有设备配对信息:${btInfo.isHavePairInfo.toDes("有", "无")}")
    }

    override fun onDeviceBTInfoSettingFailed() {
        ccvBT.appendRedLargeText("❌️BT状态设置失败")
    }

    override fun onDeviceBTInfoReadSuccess(btInfo: BTInfo) {
        ccvBT.appendResult("✅️BT状态读取成功")
        ccvBT.appendResult(">>> 设备是否自动回连:${btInfo.isAutoCon.toDes("回连", "不回连")}")
        ccvBT.appendResult(">>> 设备BT开关:${btInfo.isBTOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 多媒体开关:${btInfo.isAudioOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 是有设备配对信息:${btInfo.isHavePairInfo.toDes("有", "无")}")
    }

    override fun onDeviceBTInfoReadFailed() {
        ccvBT.appendRedLargeText("❌️BT状态读取失败")
    }

    override fun onDeviceBTInfoReport(btInfo: BTInfo) {
        ccvBT.appendResult("✅️BT状态上报成功")
        ccvBT.appendResult(">>> 设备是否自动回连:${btInfo.isAutoCon.toDes("回连", "不回连")}")
        ccvBT.appendResult(">>> 设备BT开关:${btInfo.isBTOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 多媒体开关:${btInfo.isAudioOpen.toDes("打开", "关闭")}")
        ccvBT.appendResult(">>> 是有设备配对信息:${btInfo.isHavePairInfo.toDes("有", "无")}")
    }


    /**
     * 开始连接BT
     */
    override fun onDeviceBTConnecting() {
        ccvBT.appendBlueMiddleText("BT连接中...")
    }

    /**
     * 设备BT已连接
     */
    override  fun onDeviceBTConnected() {
        ccvBT.appendResult("✅️BT连接成功")
    }

    /**
     * 设备BT已断开
     */
    override fun onDeviceBTDisconnected() {
        ccvBT.appendRedLargeText("\uD83D\uDED1BT已断开")
    }

    /**
     * 设备BT连接超时
     */
    override  fun onDeviceBTConnectTimeout() {
        ccvBT.appendRedLargeText("☣️BT连接超时")
    }

    override fun onCMDWriteFailed(cmdTag: Int) {
        super.onCMDWriteFailed(cmdTag)
        when(cmdTag) {
            1 -> {
                ccvBLE.appendRedLargeText("⚠️[断开BLE]指令写入失败！")
            }
            2 -> {
                ccvBT.appendRedLargeText("⚠️[设置BT状态]指令写入失败！")
            }
            3 -> {
                ccvBT.appendRedLargeText("⚠️[读取BT状态]指令写入失败！")
            }
        }
    }

    override fun onCMDWriteSuccess(cmdTag: Int) {
        super.onCMDWriteSuccess(cmdTag)
        when(cmdTag) {
            1 -> {
                ccvBLE.appendBlueMiddleText("✅[断开BLE]指令写入成功！")
            }
            2 -> {
                ccvBT.appendBlueMiddleText("✅[设置BT状态]指令写入成功！")
            }
            3 -> {
                ccvBT.appendBlueMiddleText("✅[读取BT状态]指令写入成功！")
            }
        }
    }

}
