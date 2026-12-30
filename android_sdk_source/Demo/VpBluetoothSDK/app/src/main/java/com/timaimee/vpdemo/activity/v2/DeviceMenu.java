package com.timaimee.vpdemo.activity.v2;

public interface DeviceMenu {

    String[] HealthMenu = {Health.HealthData, Health.HeartRate, Health.BloodPress, Health.BloodGlucose, Health.BloodOxygen, Health.HRV,
            Health.BodyComponent, Health.BloodComponent, Health.BodyTemperature, Health.Sleep, Health.MiniCheckUp, Health.GSR, Health.ECG, Health.PRESSURE,
            Health.ECG_MULTI, Health.Step, Health.DeviceManualTestData, Health.Fatigue, Health.Female, Health.SEDENTARY_REMIND, Health.HEALTH_REMIND,
            Health.REMIND_EVENT, Health.AUTO_MEASURE};

    interface Health {
        String HealthData = "健康数据📋";
        String HeartRate = "心率❤️";
        String BloodPress = "血压🩸\uD83E\uDE7A";
        String BloodGlucose = "血糖🍬";
        String BloodOxygen = "血氧🌬️";
        String HRV = "HRV💓";
        String BodyComponent = "身体成分⚖️";
        String BloodComponent = "血液成分\uD83E\uDE78🧪";
        String BodyTemperature = "体温🌡️";
        String MiniCheckUp = "微体检🩺";
        String GSR = "皮电⚡";
        String ECG = "ECG📈";
        String PRESSURE = "压力😰";
        String ECG_MULTI = "多导心电\uD83D\uDCDF";
        String Sleep = "睡眠🌙";
        String Step = "计步👟";
        String Fatigue = "疲劳度😵‍💫";
        String Female = "女性🌸";
        String DeviceManualTestData = "手动测量数据✍️";
        String SEDENTARY_REMIND = "久坐提醒🪑";
        String HEALTH_REMIND = "健康提醒💚";
        String REMIND_EVENT = "提醒事件⏰";
        String AUTO_MEASURE = "自动测量🔄";
    }

    String[] CustomMenu = {Custom.TCM, Custom.PSAIM, Custom.ZT163_DEVICE_ALWAYS_OFF_SCREEN, Custom.G15_IMG, Custom.QX17_DATA_ACQUISITION,
        Custom.G08W_HEALTH_ALARM_INTERVAL, Custom.G15_QR_CODE, Custom.JH58_PPG, Custom.JH76_SN_CODE, Custom.YM23PRO_WEAR_TEST, Custom.QH15_SAFETY_PROTECTION, Custom.JH151_ECG_SINGLE_LEAD_DURATION,
        Custom.CUSTOM_PASSTHROUGH, Custom.WORSHIP_REMINDER};

    interface Custom {
        String TCM = "秋果中医诊断";
        String PSAIM = "QH15[PSAIM]健康数据";
        String ZT163_DEVICE_ALWAYS_OFF_SCREEN = "合镁ZT163设备常灭屏";
        String G15_IMG = "G15图片传输";
        String QX17_DATA_ACQUISITION = "QX17数据采集";
        String G08W_HEALTH_ALARM_INTERVAL = "G08W-健康报警区间";
        String G15_QR_CODE = "G15医疗二维码";
        String JH58_PPG = "JH58PPG相关";
        String JH76_SN_CODE = "JH76 SN码设置";
        String YM23PRO_WEAR_TEST = "YM23PRO佩戴上报与测试状态";
        String QH15_SAFETY_PROTECTION = "QH15亲情守护";
        String JH151_ECG_SINGLE_LEAD_DURATION = "JH151 ECG单导测量时长";
        String CUSTOM_PASSTHROUGH = "客户自定义透传(0x04)";
        String WORSHIP_REMINDER = "礼拜提醒(0x04 01 00)";
    }

    String[] OtherMenu = {Other.CONTACT, Other.ALARM, Other.MUSIC, Other.MESSAGE_PUSH, Other.IMG_TXT_PUSH, Other.WORLD_CLOCK,
            Other.WEATHER, Other.PHOTOGRAPH, Other.LANGUAGE_BATTER, Other.CHECK_WEAR, Other.DEVICE_ANTI_LOSS, Other.DEVICE_4G,
            Other.LOW_POWER, Other.DEVICE_4G_READ_IMEI, Other.MAGNETIC, Other.HEALTH_LIGHT,Other.AI_FUNCTION, Other.GPS_EPHEMERIS,Other.WEAR_HAND,Other.MOTOR_LEVEL,
            Other.GAME_CLOCK, Other.RESET_DEVICE, Other.POWER_OFF, Other.FACTORY_RESET};

    interface Other {
        String CONTACT = "️联系人☎️";
        String ALARM = "闹钟⏰️";
        String MUSIC = "音乐🎶";
        String MESSAGE_PUSH = "消息推送📩";
        String IMG_TXT_PUSH = "图文推送\uD83D\uDDBC\uFE0F\uD83D\uDCC4";
        String WORLD_CLOCK = "世界时钟⏰️";
        String WEATHER = "☀️⛈️❄️☔️\uD83C\uDF0A\uD83C\uDF2A\uD83C\uDF08 ☃天气";
        String PHOTOGRAPH = "拍照📷";
        String LANGUAGE_BATTER = "语言&电量🔋";
        String CHECK_WEAR = "佩戴检测⌚️";
        String DEVICE_ANTI_LOSS = "设备防丢📍";
        String LOW_POWER = "低功耗⚡️";
        String DEVICE_4G = "4G功能-网络配置🌐";
        String MAGNETIC = "磁疗\uD83E\uDDF2";
        String DEVICE_4G_READ_IMEI = "4G功能-读取IMEI";
        String HEALTH_LIGHT = "健康灯💡✨";
        String WEAR_HAND = "左右手佩戴🤚";
        String MOTOR_LEVEL = "震动强度📳";
        String GAME_CLOCK = "游戏控制🎮";
        String AI_FUNCTION = "AI功能🤖";
        String GPS_EPHEMERIS = "GPS星历🛰️";
        String RESET_DEVICE = "复位🔄";
        String POWER_OFF = "关机⏻";
        String FACTORY_RESET = "恢复出厂设置♻️";
    }

    String[] SwitchMenu = {Switch.MSG_PUSH, Switch.CUSTOM_SETTNG, Switch.HEALTH_SUPPORT, Switch.SWITCH_STATUS_LISTENER};

    interface Switch {
        String MSG_PUSH = "消息推送\uD83D\uDCE9";
        String CUSTOM_SETTNG = "功能开关&单位\uD83D\uDCCF";
        String HEALTH_SUPPORT = "健康辅助";
        String SWITCH_STATUS_LISTENER = "开关状态监听";
    }

    String[] ConnectionMenu = {Connection.BLE, Connection.BT};
    interface Connection {
        String BLE = "蓝牙低功耗";
        String BT = "经典蓝牙";
    }

}
