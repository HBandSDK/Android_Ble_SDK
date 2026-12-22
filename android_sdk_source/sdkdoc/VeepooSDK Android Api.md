# Android SDK API文档


| 版本  | 修改内容                                                     | 修改日期   |
| ----- | ------------------------------------------------------------ | ---------- |
| 1.0.0 | SDK初版                                                      | 2023.05.15 |
| 1.0.1 | 添加K系列的表盘与OTA文档                                     | 2023.05.26 |
| 1.0.2 | 添加语言设置功能api                                          | 2023.05.26 |
| 1.0.3 | 增加联系人功能                                               | 2023.06.25 |
| 1.0.4 | 1. 新增运动枚举，新增语言枚举<br />2. 30分钟日常数据增加date返回<br />3. 联系人批量添加，手机音量控制功能<br />4. 完善ota升级相关流程说明 | 2023.09.08 |
| 1.0.5 | 增加ota、表盘传输时电量说明                                  | 2023.09.11 |
| 1.0.6 | 增加血糖多校准模式的读取和设置                               | 2023.09.19 |
| 1.0.7 | 1.推特改名为X(原推特)<br />2.增加身体成分、血液成分相关功能说明<br />3.增加血液成分检测开关、尿酸/血脂单位功能设置<br />4.增加ecg上报接口 | 2023.09.27 |
| 1.0.8 | 1.身体成分增加单位显示                                       | 2023.10.25 |
| 1.0.9 | 读取身体成分数据接口返回增加测量时间、测量秒数等说明         | 2023.11.24 |
| 1.1.0 | 1.增加获取血糖风险等级相关说明；<br/>2.体温读取增加05标志位判断。 | 2024.04.15 |
| 1.1.1 | 1.同步个人信息api补充体重参数说明；<br />2.肤色多档位设置(需设备支持)。 | 2024.11.30 |
| 1.1.2 | 1.读取运动模式数据删除需要记录包位置的相关注释               | 2024.12.12 |
| 1.1.3 | 1.增加自动测量读取/设置接口(0xB3)说明;<br />2.增加读取手动测量数据(血压)相关接口 | 2025.06.10 |
| 1.1.4 | 修正血糖功能-血糖测量-停止测量接口有误问题                   | 2025.06.16 |
| 1.1.5 | 增加图文推送功能                                             | 2025.10.27 |
| 1.1.6 | 增加JH58 PPG测量功能                                         | 2025.10.31 |
| 1.1.7 | 增加微体检功能                                               | 2025.11.04 |
| 1.1.8 | 新增新的设备功能上报接口，舍弃旧版onFunctionSupportDataChange方法 | 2025.11.19 |
| 1.1.9 | 新增皮电测量开始/结束接口                                    | 2025.11.24 |
| 1.2.0 | 新增ZT163设备常灭屏功能                                      | 2025.12.27 |
| 1.2.1 | 微体检v2版本数据返回，新增健康提醒、4G功能相关接口           | 2026.01.09 |
| 1.2.2 | 新增手动测量的12个返回数据文档以及设备支持的手动测量类型列表 | 2026.04.08 |
| 1.2.3 | 新增连接确认功能                                             | 2026.04.16 |
| 1.2.4 | 新增Nordic OTA 固件升级功能                                  | 2026.04.1 |
|1.2.5|新增导入SDK指引模块|2026.04.21|
| 1.2.6 | 新增运动控制（设置/读取/上报监听）及蓝牙设备重命名接口       | 2026.04.22 |
| 1.2.7 | 新增ECG多诊断测量回调                                        | 2026.04.22 |
| 1.2.8 | 新增app测量hrv功能 | 2026.04.23 |
| 1.2.9 | 新增QX17数据采集流控功能（IMU/GPS/心率实时采集）及振动马达控制接口 | 2026.04.29 |
| 1.3.0 | 新增中科ota文档 | 2026.05.21 |
| 1.3.1 | 新增QH15健康数据相关接口 | 2026.05.28 |
| 1.3.2 | 新增提醒事件以及运动状态 | 2026.06.16 |
| 1.3.3 | 新增读取设备IMEI号 | 2026.06.18 |
|1.3.4|新增健康灯功能|2026.06.30|
| 1.3.5 | 修改“读取设备手动测量数据”支持的判断条件，新增梅脱、情绪、疲劳度相关功能api | 2026.07.02 |
| 1.3.6 | JH58新增主动测量相关接口，读取PPG原始信号新增数据采集上报（MODE3） | 2026.07.27 |
| 1.3.7 | 新增AI功能相关接口和流程说明 | 2026.08.18 |
| 1.3.8 | 1.新增gps星历相关流程和接口<br/>2.完善运动功能-读取运动模式数据相关回调说明 | 2026.08.27 |
| 1.3.9 | 新增日志模块接入说明 | 2026.09.15 |
| 1.4.0 | 1.新增压力测量开始/结束接口<br />2.新增设备控制功能：复位、关机、恢复出厂设置（清除数据） | 2026.09.18 |
| 1.4.1 | 新增JH76定制SN码设置功能（读取/设置/修改/删除） | 2026.09.23 |
| 1.4.2 | 新增YM23PRO定制佩戴状态上报与测试状态功能 | 2026.09.24 |
| 1.4.3 | 新增QH15定制亲情守护功能接口 | 2026.09.29 |
| 1.4.4 | 新增JH151定制ECG单导测量时长功能（设置/读取） | 2026.10.22 |
| 1.4.5 | 1.新增左右手佩戴配置功能（设置/读取）<br />2.新增振动强度控制功能（设置/读取/设备上报监听）<br />3.自动测量设置增加低氧提醒开关（仅血氧测量项）<br />4.自动测量新增跌倒提醒测量类型（FALL_DETECTION）与灵敏度设置（低/标准/高） | 2026.10.27 |
| 1.4.6 | 1.新增ZT79游戏功能 | 2026.11.06 |
| 1.4.7 | 1.新增自定义指令功能 | 2026.11.12 |
| 1.4.8 | 1.个性化设置新增异常心率趋势、开关机语音、手动测量提示音开关<br />2.消息通知新增APP自定义消息、VK、MAX、OK、VK Messenger类型<br />3.语言枚举新增朝鲜语、菲律宾语、孟加拉语等多国语言<br />4.设备功能状态补充daSportTag、pttControlTag等功能字段<br />5.微体检数据模型补充bloodGlucoseRisk与funSp字段 | 2026.11.26 |
| 1.4.9 | 新增天气相对湿度 | 2026.12.22 |

## 导入SDK
添加依赖

```groovy
/*汇顶协议库----需要可加*/
implementation files('libs/libcomx-0.5.jar')
/*VPSDK 核心依赖-----Start*/
implementation files('libs/vpbluetooth-1.20.aar') 
implementation files('libs/vpprotocol-2.3.55.15.aar') 
implementation files('libs/gson-2.2.4.jar')
/*VPSDK 核心依赖-----End*/

implementation files('libs/AMap2DMap_6.0.0_AMapSearch_9.4.5_AMapLocation_6.2.0_20221026.jar')

/*杰理BLE平台相关库-----Start*/
implementation files('libs/JL_Watch_V1.13.1_11214-release.aar')
implementation files('libs/jl_rcsp_V0.7.2_527-release.aar')
implementation files('libs/jl_bt_ota_V1.10.0_10931-release.aar')
implementation files('libs/BmpConvert_V1.6.0_10604-release.aar')
/*杰理BLE平台相关库-----End*/

/*中科BLE平台相关库-----Start*/
implementation files('libs/abpartool-release.aar')
/*中科BLE平台相关库-----End*/

/*Nordic平台相关库-----Start*/
implementation 'no.nordicsemi.android:mcumgr-core:2.7.4'
implementation 'no.nordicsemi.android:mcumgr-ble:2.7.4'
implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.1.0'
implementation 'no.nordicsemi.android.support.v18:scanner:1.4.2'
/*Nordic平台相关库-----Start*/
```



## 通用接口类

**VPOperateManager**（SDK主入口）  
主要操作类

**获取实例**

```kotlin
VPOperateManager.getInstance()
```
获取单例对象，SDK接口以单例形式存在

注：**设备不支持异步操作,当多个耗时操作同时进行时,可能会导致数据异常;因此在与设备进行交互时,尽可能避免多个操作同时进行**



## SDK初始化

```kotlin
init(context)
```
| 参数名  | 类型    | 备注                        |
| ------- | ------- | --------------------------- |
| context | Context | 配置选项ApplicactionContext |

注:所有接口仅在sdk初始化后才能调用,App运行期间，只需要初始化一次，无需重复初始



## 日志监听与分享

**开启日志监听有助于我司帮助分析当用户在手表或手环同步数据出现异常或连接出现异常时出现问题的原因，以便于排查和解决问题。反馈问题需以日志提供为依据**。

#### 开启日志监听（推荐在sdk初始化时调用）

###### 接口

```
VPLocalLogger.startMonitor(this);
```

#### 关闭日志监听（推荐在app退出时调用）

###### 接口

```
VPLocalLogger.stopMonitor();
```

#### 日志保存路径

Android\data\你的应用包名\files\VpSDK\....

#### 分享日志  

###### 接口

```
 /**
     * 分享SDK日志 | share sdk log
     * @param activity  点击分享的当前页面
     *                  The activity page when your share log
     * @param authority 在应用清单文件的 `<provider>` 元素中定义的 FileProvider 授权（authority）
     *                  The authority of a FileProvider defined in a <provider> element in your app's manifest.
     */
    public void shareLogFile(Activity activity, @NonNull String authority)
```



## 扫描

#### 开始扫描

###### 接口

```kotlin
startScanDevice(searchResponse)
```
开始蓝牙扫描,会过滤掉非本公司的设备,如需停止扫描，则调用stopScan停止扫描。    

注:蓝牙关闭的情况下，扫描接口不生效

###### 参数解释

| 参数名         | 类型           | 备注           |
| -------------- | -------------- | -------------- |
| searchResponse | SearchResponse | 扫描结果的回调 |
###### 返回数据

**SearchResponse**--扫描结果的回调

```kotlin
/**
 * 开始扫描设备
 */
fun onSearchStarted()

/**
 * 发现扫描设备
 *
 * @param device 当前发现的设备
 */
fun onDeviceFounded(device:SearchResult)

/**
 * 停止扫描设备回调
 */
fun onSearchStopped()

/**
 * 取消扫描设备回调
 */
fun onSearchCanceled()
```

**SearchResult**--当前发现的设备

| 变量       | 类型            | 备注                 |
| ---------- | --------------- | -------------------- |
| device     | BluetoothDevice | 蓝牙设备（系统）     |
| rssi       | Int             | 蓝牙信号值rssi       |
| scanRecord | byteArray       | 扫描到的设备广播数据 |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance()
            .startScanDevice(object : SearchResponse {
                override fun onSearchStarted() {

                }

                override fun onDeviceFounded(p0: SearchResult) {
                    
                }

                override fun onSearchStopped() {
                    
                }

                override fun onSearchCanceled() {
                }
            })
```



#### 结束扫描

###### 接口

```kotlin
stopScanDevice()
```
###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().stopScanDevice()
```





## 连接

#### 连接设备

```kotlin
connectDevice(mac,connectResponse,bleNotifyResponse)
```
###### 参数解释

| 参数名            | 类型             | 备注                                                         |
| ----------------- | ---------------- | ------------------------------------------------------------ |
| mac               | String           | 需要连接的设备地址                                           |
| connectResponse   | IConnectResponse | 连接状态的回调,先返回连接状态，连接成功后，会返回蓝牙通信状态的回调 |
| bleNotifyResponse | INotifyResponse  | 蓝牙通信状态的回调,此回调在connectResponse之后被调用         |

###### 返回数据

**IConnectResponse** -- 连接状态的回调

```kotlin
/**
 * 连接状态的返回
 *
 * @param code       连接状态，只有当值为Code.REQUEST_SUCCESS表示连接成功
 * @param profile    设备的蓝牙属性
 * @param isOadModel 设备包含两种模式[正常模式/固件升级模式]，大多情况下是正常模式，只有当设备进行固件升级操作失败时，才会进入固件升级模式
 */
fun connectState(code:Int, profile:BleGattProfile, isOadModel:boolean);
```

**INotifyResponse** - 设置数据监听的回调

```kotlin
/**
 * 设置数据监听的返回
 *
 * @param state 只有值等于Code.REQUEST_SUCCESS时才成功
 */
fun notifyState(state:Int);
```

#### 连接确认设置

默认设备连接 deviceShowConfirm确认为true, 当为true时如果设备支持连接确认时需要用户在设备上手动点击确认连接。当该值为false时 无论设备是否支持连接确认功能都会直接连接

###### 接口

```java
    /**
     * Whether the device requires connection confirmation
     * 设备是否需要连接确认
     * @return whether to display connection confirmation on the device
     *         设备是否显示连接确认
     */
    public boolean isDeviceShowConfirm() {
        return deviceShowConfirm;
    }

    /**
     * Set whether the device needs to display a connection confirmation
     * 设置设备是否需要显示连接确认
     * User manual connection: set to true, device displays connection confirmation
     * 用户手动连接：设置为 true，设备显示连接确认
     * Automatic reconnection: set to false, device connects directly without confirmation
     * 回连：设置为 false，设备直接连接，无需显示连接确认
     * @param deviceShowConfirm whether to display connection confirmation on the device
     *                          设备是否显示连接确认
     */
    public void setDeviceShowConfirm(boolean deviceShowConfirm) {
        this.deviceShowConfirm = deviceShowConfirm;
    }

/**
 * Get the connection confirmation timeout (default 12 seconds)
 * 获取连接确认超时时间（默认12秒）
 * @return connection confirmation timeout
 *         连接确认超时时间
 */
public int getConnectionConfirmTimeout() {
    return connectionConfirmTimeout;
}

/**
 * Set the connection confirmation timeout
 * 设置连接确认超时时间
 * If the set value is less than or equal to 10, it will be forced to 10
 * 若设置值小于等于10，将强制设置为10
 * @param connectionConfirmTimeout connection confirmation timeout
 *                                  连接确认超时时间
 */
public void setConnectionConfirmTimeout(int connectionConfirmTimeout) {
    if (connectionConfirmTimeout <= 10) {
        connectionConfirmTimeout = 10;
    }
    this.connectionConfirmTimeout = connectionConfirmTimeout;
}
```



#### 验证密码操作

###### 接口

```kotlin
confirmDevicePwd(bleWriteResponse,pwdDataListener,deviceFuctionDataListener，socialMsgDataListener，customSettingDataListener，pwd，mModelIs24)  
```

```kotlin
confirmDevicePwd(bleWriteResponse,pwdDataListener,deviceFuctionDataListener，socialMsgDataListener，customSettingDataListener，pwd，mModelIs24,deviceTimeSetting)
```

注：**连接成功后第一步就要执行的操作，需要在[连接成功]并且[可以进行蓝牙通信]的情况下才可以进行其他蓝牙操作** 

###### 参数解释 


| 参数名                    | 类型                       | 备注                                                         |
| ------------------------- | -------------------------- | ------------------------------------------------------------ |
| bleWriteResponse          | IBleWriteResponse          | code 返回Code.REQUEST_SUCCESS表示向设备发送命令成功，但是发送命令成功不一定会有数据返回，返回成功只能说明设备接收到了命令，如果设备处理不了命令，则有可能没有数据返回，此接口用于开发人员查找问题 |
| pwdDataListener           | IPwdDataListener           | 密码操作的数据返回监听，此处返回的数据包含:设备号，设备发布版本号，设备测试版本号，饮酒数据状态，翻腕亮屏状态，查找手机功能状态，佩戴检测功能状态 |
| deviceFuctionDataListener | IDeviceFuctionDataListener | 设备包含的功能的返回监听，此处返回的数据包含: 各个设备功能状态[是否支持]：血压、饮酒、久坐、心率过高提醒、微信运动、摇-摇拍照、疲劳度、血氧 |
| socialMsgDataListener     | ISocialMsgDataListener     | 电话、短信、社交软件消息的返回监听，此处返回的数据包含:是否支持接收社交软件的提醒，是否打开电话、短信、社交软件的提醒 |
| customSettingDataListener | ICustomSettingDataListener | 个性化设置操作的监听                                         |
| pwd                       | String                     | 密码长度为4，初使值为0000，传入密码前，请先确保是4位的数字   |
| mModelIs24                | boolean                    | 时间制式，若是选择显示24小时制则传入true,选择12小时制则传入false |
| deviceTimeSetting         | DeviceTimeSetting          | 默认为手机系统时间，可自定义时间，精确到秒                   |

###### 数据返回

**IPwdDataListener** -- 密码操作的数据返回监听

```java
  /**
     * 密码操作数据发生变化时回调
     * Callback when password operation data changes
     *
     * @param pwdData 密码操作相关数据
     *                Password operation related data
     */
    void onPwdDataChange(PwdData pwdData);

    /**
     * 连接确认超时回调
     * 设备在规定时间内未完成连接确认，用户需在此回调中手动断开蓝牙连接
     *
     * Callback for connection confirmation timeout
     * The device does not complete connection confirmation within the specified time,
     * the user needs to manually disconnect the Bluetooth connection in this callback
     */
    void onConnectionConfirmTimeout();
```



**PwdData** -- 密码操作的数据

| 变量                  | 类型            | 备注                                                         |
| --------------------- | --------------- | ------------------------------------------------------------ |
| mStatus               | EPwdStatus      | 返回当前密码操作的状态                                       |
| pwd                   | String          | 当前密码                                                     |
| deviceNumber          | Int             | 设备编号                                                     |
| deviceVersion         | String          | 设备正式版本，正式版本号仅于APP上显示                        |
| deviceTestVersion     | String          | 设备测试版本，测试版本号将用于固件升级，固件升级要用到设备号跟测试版本号 |
| isHaveDrinkData       | Boolean         | 是否有饮酒数据                                               |
| isOpenNightTurnWriste | EFunctionStatus | 夜间抬腕亮屏功能，支持/不支持/开启/关闭/未知                 |
| findPhoneFunction     | EFunctionStatus | 查找手机功能,支持/不支持/开启/关闭/未知                      |
| wearDetectFunction    | EFunctionStatus | 佩戴监测功能,支持/不支持/开启/关闭/未知                      |

**EFunctionStatus** -- 功能状态

| 变量          | 备注   |
| ------------- | ------ |
| UNSUPPORT     | 不支持 |
| SUPPORT       | 支持   |
| SUPPORT_OPEN  | 开启   |
| SUPPORT_CLOSE | 关闭   |
| UNKONW        | 未知   |

**IDeviceFuctionDataListener** -- 设备功能状态监听, 监听一次,onFunctionSupportDataChange可能会被回调多次, 且以最后一次为准，依设备而定，建议直接监听对应的设备功能包上报接口：第一包设备功能包上报onDeviceFunctionPackage1Report、第二包设备功能包上报（如果设备支持第二包功能则会上报，否则不会有该方法的回调）onDeviceFunctionPackage2Report、第三包设备功能包上报（如果设备支持第三包功能则会上报，否则不会有该方法的回调）onDeviceFunctionPackage3Report、第四包设备功能包上报（如果设备支持第四包功能则会上报，否则不会有该方法的回调）onDeviceFunctionPackage4Report、第五包设备功能包上报（如果设备支持第五包功能则会上报，否则不会有该方法的回调）onDeviceFunctionPackage5Report。

```java
/**
 * 设备功能状态上报监听
 * Device function status report
 */
public interface IDeviceFuctionDataListener extends IListener {
    /**
     * 设备功能的上报 (Device function data report)
     *
     * @param functionSupport 设备所支持的所有功能列表，因为设备功能比较多，该方法会一次性回调多次，以最后一次为准（非最后一次则有部分功能数据还未初始化）。
     * The list of all functions supported by the device. Since there are many functions, this method
     * may be called back multiple times; the last call should be considered final (non-final calls mean
     * some function data has not yet been initialized).
     *
     * 建议直接监听{@link #onDeviceFunctionPackage1Report}
     * It is recommended to directly listen to {@link #onDeviceFunctionPackage1Report}
     * {@link #onDeviceFunctionPackage2Report}
     * {@link #onDeviceFunctionPackage3Report}
     * {@link #onDeviceFunctionPackage4Report}
     * {@link #onDeviceFunctionPackage5Report}分别监听对应的功能包数据上报
     * to monitor the reporting of the corresponding function package data separately.
     */
    @Deprecated
    void onFunctionSupportDataChange(FunctionDeviceSupportData functionSupport);

    /**
     * 设备功能第一包上报 (Device function Package 1 report)
     * @param functionPackage1 第一包的设备功能详情。 (Details of the device functions in the first package.)
     */
    void onDeviceFunctionPackage1Report(DeviceFunctionPackage1 functionPackage1);

    /**
     * 设备功能第二包上报 (Device function Package 2 report)
     * @param functionPackage2 第二包的设备功能详情。（如果设备支持第二包功能则会上报，否则不会有该方法的回调）
     * Details of the device functions in the second package. (If the device supports the second package
     * of functions, this will be reported; otherwise, this method will not be called back.)
     */
    void onDeviceFunctionPackage2Report(DeviceFunctionPackage2 functionPackage2);

    /**
     * 设备功能第三包上报 (Device function Package 3 report)
     * @param functionPackage3 第三包的设备功能详情。（如果设备支持第三包功能则会上报，否则不会有该方法的回调）
     * Details of the device functions in the third package. (If the device supports the third package
     * of functions, this will be reported; otherwise, this method will not be called back.)
     */
    void onDeviceFunctionPackage3Report(DeviceFunctionPackage3 functionPackage3);

    /**
     * 设备功能第四包上报 (Device function Package 4 report)
     * @param functionPackage4 第四包的设备功能详情。（如果设备支持第四包功能则会上报，否则不会有该方法的回调）
     * Details of the device functions in the fourth package. (If the device supports the fourth package
     * of functions, this will be reported; otherwise, this method will not be called back.)
     */
    void onDeviceFunctionPackage4Report(DeviceFunctionPackage4 functionPackage4);

    /**
     * 设备功能第五包上报 (Device function Package 5 report)
     * @param functionPackage5 第五包的设备功能详情。（如果设备支持第五包功能则会上报，否则不会有该方法的回调）
     * Details of the device functions in the fifth package. (If the device supports the fifth package
     * of functions, this will be reported; otherwise, this method will not be called back.)
     */
    void onDeviceFunctionPackage5Report(DeviceFunctionPackage5 functionPackage5);
}
```

**FunctionDeviceSupportData** -- 各个设备功能状态[是否支持]

| 变量                  | 类型            | 备注                     |
| --------------------- | --------------- | ------------------------ |
| Bp                    | EFunctionStatus | 血压功能状态             |
| Drink                 | EFunctionStatus | 饮酒功能状态             |
| Longseat              | EFunctionStatus | 久坐功能状态             |
| HeartWaring           | EFunctionStatus | 心率警告功能状态         |
| WeChatSport           | EFunctionStatus | 微信运动功能状态         |
| Camera                | EFunctionStatus | 拍照功能状态             |
| Fatigue               | EFunctionStatus | 疲劳度功能状态           |
| SpoH                  | EFunctionStatus | 血氧功能状态             |
| SpoHAdjuster          | EFunctionStatus | 血氧校准功能状态         |
| SpoHBreathBreak       | EFunctionStatus | 血氧呼吸暂停提醒功能状态 |
| Woman                 | EFunctionStatus | 女性功能状态             |
| Alarm2                | EFunctionStatus | 新闹钟功能状态           |
| newCalcSport          | EFunctionStatus | 计步计算使用新功能       |
| CountDown             | EFunctionStatus | 倒计时功能状态           |
| AngioAdjuster         | EFunctionStatus | 动态血压调整功能状态     |
| SreenLight            | EFunctionStatus | 屏幕亮度调节功能状态     |
| HeartDetect           | EFunctionStatus | 心率检测功能状态，默认有 |
| SportModel            | EFunctionStatus | 运动模式功能状态         |
| NightTurnSetting      | EFunctionStatus | 翻腕亮屏设置功能状态     |
| hidFuction            | EFunctionStatus | HID功能状态              |
| screenStyleFunction   | EFunctionStatus | 屏幕样式功能             |
| beathFunction         | EFunctionStatus | 呼吸率功能               |
| hrvFunction           | EFunctionStatus | HRV功能状态              |
| weatherFunction       | EFunctionStatus | 天气功能状态             |
| screenLightTime       | EFunctionStatus | 亮屏时长功能状态         |
| precisionSleep        | EFunctionStatus | 精准睡眠功能状态         |
| resetData             | EFunctionStatus | 重置设备/数据功能状态    |
| ecg                   | EFunctionStatus | ECG功能状态              |
| multSportModel        | EFunctionStatus | 多运动功能状态           |
| lowPower              | EFunctionStatus | 低功耗功能状态           |
| findDeviceByPhone     | EFunctionStatus | 手机查找设备功能状态     |
| agps                  | EFunctionStatus | AGPS功能状态             |
| temperatureFunction   | EFunctionStatus | 体温功能状态             |
| textAlarm             | EFunctionStatus | 文字闹钟功能状态         |
| bloodGlucose          | EFunctionStatus | 血糖功能状态             |
| bloodGlucoseAdjusting | EFunctionStatus | 血糖校准功能             |
| sleepTag              | Int             | 睡眠标志位               |
| musicStyle            | Int             | 音乐带信息0x99，值为1    |
| WathcDay              | Int             | 手表保存的最大天数       |
| contactMsgLength      | Int             | 联系人消息长度           |
| allMsgLength          | Int             | 消息提醒最大包数         |
| sportmodelday         | Int             | 运动模式的最大天数       |
| screenstyle           | Int             | 屏幕样式的选择           |
| weatherStyle          | Int             | 天气的类型               |
| originProtcolVersion  | Int             | 原始数据的协议版本       |
| bitDataTranType       | Int             | 大块数据传输类型         |
| watchUiServerCount    | Int             | 表盘市场的个数           |
| watchUiCoustomCount   | Int             | 自定义表盘个数           |
| temptureType          | Int             | 温度类型                 |
| cpuType               | Int             | cpu类型                  |
| ecgType               | Int             | ecg类型                  |



**DeviceFunctionPackage1** -- 第一包设备功能状态[是否支持]

| 变量                   | 类型            | 备注                     |
| ---------------------- | --------------- | ------------------------ |
| bloodPressure          | EFunctionStatus | 血压功能状态             |
| drinking               | EFunctionStatus | 饮酒功能状态             |
| sedentaryRemind        | EFunctionStatus | 久坐功能状态             |
| heartRateWarning       | EFunctionStatus | 心率警告功能状态         |
| WeChatSport            | EFunctionStatus | 微信运动功能状态         |
| camera                 | EFunctionStatus | 拍照功能状态             |
| fatigue                | EFunctionStatus | 疲劳度功能状态           |
| spoH                   | EFunctionStatus | 血氧功能状态             |
| spo2HAdjustment        | EFunctionStatus | 血氧校准功能状态         |
| spoHBreathBreak        | EFunctionStatus | 血氧呼吸暂停提醒功能状态 |
| woman                  | EFunctionStatus | 女性功能状态             |
| alarm                  | EFunctionStatus | 新闹钟功能状态           |
| newCalcSport           | EFunctionStatus | 计步计算使用新功能       |
| ambulatoryBPAdjustment | EFunctionStatus | 动态血压调整功能状态     |
| screenLight            | EFunctionStatus | 屏幕亮度调节功能状态     |
| heartRateDetect        | EFunctionStatus | 心率检测功能状态，默认有 |
| nightTurnSetting       | EFunctionStatus | 翻腕亮屏设置功能状态     |
| textAlarm              | EFunctionStatus | 文字闹钟功能状态         |
| screenLight            | EFunctionStatus | 屏幕亮度调节功能状态     |

**DeviceFunctionPackage2** -- 第二包设备功能状态[是否支持]

| 变量                  | 类型            | 备注               |
| --------------------- | --------------- | ------------------ |
| countDown             | EFunctionStatus | 倒计时功能状态     |
| sportModelFunction    | EFunctionStatus | 运动模式功能状态   |
| hidFunction           | EFunctionStatus | HID功能状态        |
| screenStyleFunction   | EFunctionStatus | 屏幕样式功能       |
| breathFunction        | EFunctionStatus | 呼吸率功能         |
| hrvFunction           | EFunctionStatus | HRV功能状态        |
| weatherFunction       | EFunctionStatus | 天气功能状态       |
| screenLightTime       | EFunctionStatus | 亮屏时长功能状态   |
| precisionSleep        | EFunctionStatus | 精准睡眠功能状态   |
| ecgFunction           | EFunctionStatus | ECG功能状态        |
| multSportMode         | EFunctionStatus | 多运动功能状态     |
| lowPower              | EFunctionStatus | 低功耗功能状态     |
| sleepTag              | Int             | 睡眠标志位         |
| watchDataDayNumber    | Int             | 手表保存的最大天数 |
| contactMsgLength      | Int             | 联系人消息长度     |
| allMsgLength          | Int             | 消息提醒最大包数   |
| sportModelDay         | Int             | 运动模式的最大天数 |
| screenstyle           | Int             | 屏幕样式的选择     |
| weatherStyle          | Int             | 天气的类型         |
| originProtocolVersion | Int             | 原始数据的协议版本 |
| ecgType               | Int             | ecg类型            |

**DeviceFunctionPackage3** -- 第三包设备功能状态[是否支持]

| 变量                          | 类型            | 备注             |
| ----------------------------- | --------------- | ---------------- |
| bigDataTranType               | Int             | 大块传输类型     |
| watchUiServerCount            | Int             | 表盘市场的个数   |
| watchUiCustomCount            | Int             | 自定义表盘的个数 |
| temperatureFunction           | EFunctionStatus | 体温功能         |
| temperatureType               | Int             | 体温类型         |
| cpuType                       | Int             | CPU类型          |
| stressFunction                | EFunctionStatus | 压力功能         |
| stressType                    | Int             | 压力类型         |
| contactFunction               | EFunctionStatus | 联系人功能       |
| contactType                   | Int             | 联系人类型       |
| musicStyle                    | Int             | 音乐类型         |
| screenStyleFunction           | EFunctionStatus | 屏幕样式功能     |
| findDeviceByPhoneFunction     | EFunctionStatus | 手机查找设备功能 |
| agpsFunction                  | EFunctionStatus | 星历功能         |
| bloodGlucoseTag               | Int             | 血糖标志位       |
| bloodGlucose                  | Int             | 血糖功能         |
| bloodGlucoseAdjusting         | EFunctionStatus | 血糖校准功能     |
| bloodGlucoseMultipleAdjusting | EFunctionStatus | 血糖多校准功能   |
| bloodGlucoseRiskAssessment    | EFunctionStatus | 血糖分析评估功能 |

**DeviceFunctionPackage4** -- 第四包设备功能状态[是否支持]

| 变量                            | 类型            | 备注                   |
| ------------------------------- | --------------- | ---------------------- |
| bloodComponent                  | EFunctionStatus | 血液成分功能           |
| bloodComponentSingleCalibration | EFunctionStatus | 血液成分单次校准功能   |
| bodyComponent                   | EFunctionStatus | 身体成分功能           |
| worldClock                      | EFunctionStatus | 世界时钟功能           |
| autoMeasure                     | EFunctionStatus | 自动测量功能           |
| temperatureAlarm                | EFunctionStatus | 体温报警功能           |
| wallet                          | EFunctionStatus | 钱包收款码功能         |
| postcard                        | EFunctionStatus | 名片功能               |
| gameSetting                     | EFunctionStatus | 游戏功能               |
| aiQA                            | EFunctionStatus | ai问答功能             |
| aiDial                          | EFunctionStatus | ai表盘功能             |
| distanceCalorieGoal             | EFunctionStatus | 距离卡路里目标设置功能 |
| videoDial                       | EFunctionStatus | 视频表盘功能           |
| photoAlbum                      | EFunctionStatus | 相册功能               |
| miniCheckup                     | EFunctionStatus | 微体检                 |
| daSportTag                      | int             | DA运动控制协议支持类型（0x00不支持/0x01支持/0x02支持+获取设备心率，可通过 `VpSpGetUtil.getDaSportType()` 获取） |

**DeviceFunctionPackage5** -- 第五包设备功能状态[是否支持]

| 变量                         | 类型            | 备注                                                         |
| ---------------------------- | --------------- | ------------------------------------------------------------ |
| textImagePush                | EFunctionStatus | 图文推送功能                                                 |
| GSR                          | EFunctionStatus | 皮电功能                                                     |
| safetyProtection             | EFunctionStatus | 安全守护功能                                                 |
| screenType                   | Int             | 屏幕类型* * 0x01 无屏手环 * * 0x02 戒指 * * 0x03 方屏 * * 0x04 圆屏 |
| barometer                    | EFunctionStatus | 气压计                                                       |
| touchICType                  | EFunctionStatus | 触摸IC类型功能                                               |
| newProductionTestProtocolTag | EFunctionStatus | 触摸IC类型功能                                               |
| pttControl                   | EFunctionStatus | PTT 控制功能                                                 |
| sportStatus                  | EFunctionStatus | 运动状态功能                                                 |
| remindEvent                  | EFunctionStatus | 提醒事件功能                                                 |
| pttControlTag                | int             | PTT 控制功能支持类型原始值                                   |
| emotion                      | EFunctionStatus | 情绪功能                                                     |
| healthLight                  | EFunctionStatus | 健康灯功能                                                   |
| motor                        | EFunctionStatus | 马达-振动强度功能                                            |
| motorTag                     | int             | 马达-振动强度支持类型原始值                                  |
| wearHand                     | EFunctionStatus | 左右手佩戴配置功能                                           |
| wearHandTag                  | int             | 左右手佩戴配置支持类型原始值                                 |



**ISocialMsgDataListener** --消息通知开关状的回调监听 具体返回查看【[消息通知](#消息通知)】

**ICustomSettingDataListener** -- 个性化设置的回调监听 具体查看【[个性化设置](#个性化设置)】

###### 示例代码

```kotlin
// kotlin code
VPOperateManager.getInstance()
    .confirmDevicePwd({
        //                连接失败
        if (it != Code.REQUEST_SUCCESS) {
            Log.e("TAG", "confirmDevicePwd fail:check fail")
        }
    },
        {
            val message =
                "PwdData:$it"
            if (it.getmStatus() != EPwdStatus.CHECK_FAIL) {
               Log.e("TAG", "confirmDevicePwd fail:check fail")
            } else {
                Log.e("TAG", "confirmDevicePwd fail:check fail")
                VPOperateManager.getInstance()
                    .disconnectWatch { }
            }
        },
        {
            val message =
                "FunctionSupport:$it"
            Log.e("TAG", message)
        }, object : ISocialMsgDataListener {
            override fun onSocialMsgSupportDataChange(p0: FunctionSocailMsgData?) {
                val message =
                    "FunctionSocailMsgData:${p0.toString()}"
                Log.e("TAG", message)
            }

            override fun onSocialMsgSupportDataChange2(p0: FunctionSocailMsgData?) {
                val message =
                    "FunctionSocailMsgData2:${p0.toString()}"
                Log.e("TAG", message)
            }

        }, customSettingDataListener, "0000", false
    )
```



## 断开连接

###### 接口

```
disconnectWatch(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().disconnectWatch {

}
```





## 同步个人信息

身高体重的设置，会影响卡路里的计算结果

###### 接口

```kotlin
syncPersonInfo(bleWriteResponse, personInfoDataListener, personInfoData)
```

###### 参数解释

| 参数名                 | 类型                    | 备注                                           |
| ---------------------- | ----------------------- | ---------------------------------------------- |
| bleWriteResponse       | IBleWriteResponse       | 写入操作的监听                                 |
| personInfoDataListener | IPersonInfoDataListener | 个人信息操作的回调，返回的数据只包含操作的状态 |
| personInfoData         | PersonInfoData          | 个人信息数据                                   |

**PersonInfoData** -- 个人信息数据

| 参数名   | 类型 | 备注                 |
| -------- | ---- | -------------------- |
| ESex     | ESex | 性别                 |
| height   | Int  | 身高                 |
| weight   | Int  | 体重                 |
| age      | Int  | 年龄                 |
| stepAim  | Int  | 目标步数             |
| sleepAim | Int  | 目标睡眠时间（分钟） |

###### 返回数据

**IPersonInfoDataListener** -- 个人信息操作的回调

```kotlin
/**
 * 返回操作的状态
 *
 * @param EOprateStauts:OPRATE_SUCCESS:操作成功，OPRATE_FAIL:操作失败,UNKNOW:未知
 */
fun OnPersoninfoDataChange(eOprateStauts:EOprateStauts)
```

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().syncPersonInfo(writeResponse,
    { EOprateStauts ->
        val message = "syncPersonInfo:\n$EOprateStauts"

    }, PersonInfoData(ESex.MAN, 178, 60, 20, 8000)
)
```





## 语言设置功能

###### 接口

```kotlin
settingDeviceLanguage(bleWriteResponse, languageDataListener, language)
```

###### 参数解释

| 参数名               | 类型                  | 备注           |
| -------------------- | --------------------- | -------------- |
| bleWriteResponse     | IBleWriteResponse     | 写入操作的监听 |
| languageDataListener | ILanguageDataListener | 设置语言回调   |
| language             | ELanguage             | 语言的种类     |

**ELanguage** 语言种类枚举

| 变量              | 备注       |
| ----------------- | ---------- |
| CHINA             | 中文简体   |
| CHINA_TRADITIONAL | 中文繁体   |
| ENGLISH           | 英语       |
| JAPAN             | 日语       |
| KOREA             | 韩语       |
| DEUTSCH           | 德语       |
| RUSSIA            | 俄语       |
| SPANISH           | 西班牙语   |
| ITALIA            | 意大利语   |
| FRENCH            | 法语       |
| VIETNAM           | 越南语     |
| PORTUGUESA        | 葡萄牙语   |
| THAI              | 泰语       |
| POLISH            | 波兰语     |
| SWEDISH           | 瑞典语     |
| TURKISH           | 土耳其语   |
| DUTCH             | 荷兰语     |
| CZECH             | 捷克语     |
| ARABIC            | 阿拉伯语   |
| HUNGARY           | 匈牙利语   |
| GREEK             | 希腊语     |
| ROMANIAN          | 罗马尼亚   |
| SLOVAK            | 斯洛伐克语 |
| INDONESIAN        | 印尼语     |
| BRAZIL_PORTUGAL   | 巴西葡萄牙 |
| CROATIAN          | 克罗地亚语 |
| LITHUANIAN        | 立陶宛语   |
| UKRAINE           | 乌克兰     |
| HINDI             | 印地语     |
| HEBREW            | 希伯来语   |
| DANISH            | 丹麦语     |
| PERSIAN           | 波斯语     |
| FINNISH           | 芬兰语     |
| MALAY             | 马来语     |
| KOREA_NORTH       | 朝鲜语     |
| FILIPINO          | 菲律宾语   |
| BENGALI           | 孟加拉语   |
| BULGARIAN         | 保加利亚语 |
| ESTONIAN          | 爱沙尼亚语 |
| SLOVENIAN         | 斯洛文尼亚语 |
| LATVIAN           | 拉脱维亚语 |
| NORWEGIAN         | 挪威语     |
| URDU              | 乌尔都语   |
| NIGERIAN          | 尼日利亚语 |
| MARATHI           | 马拉地语   |
| SERBIAN           | 塞尔维亚语 |
| ICELANDIC         | 冰岛语     |
| MOLDOVAN          | 摩尔多瓦语 |
| KAZAKH            | 哈萨克语   |
| GEORGIAN          | 格鲁吉亚语 |
| AZERBAIJANI       | 阿塞拜疆语 |
| ALBANIAN          | 阿尔巴尼亚语 |
| MONGOLIAN         | 蒙古语     |
| UZBEK             | 乌兹别克语 |
| MALTESE           | 马耳他语   |
| MONTENEGRIN       | 黑山语     |
| AFRIKAANS         | 阿非利卡语 |
| KYRGYZ            | 吉尔吉斯语 |
| MACEDONIAN        | 马其顿语   |
| DHIVEHI           | 迪维希语   |
| SINHALA           | 僧伽罗语   |
| UNKONW            | 未知       |

###### 返回数据

**ILanguageDataListener** --设置语言回调

```kotlin
/**
 * 返回语言的状态
 *
 * @param languageData 语言数据
 */
fun onLanguageDataChange( languageData:LanguageData)
```

**languageData ** -- 语言数据

| 变量名   | 类型          | 备注               |
| -------- | ------------- | ------------------ |
| stauts   | EOprateStauts | 操作的状态         |
| language | ELanguage     | 获取当前设备的语言 |

**注意：**

[系统语言]&&[女性功能的提示语言]在设备上并不是一致的，女性功能支持多国语言，而系统语言只有中英文。所以可能出现以下正常情况（在[系统语言]只支持设置中英文的设备，进行设置日语，设备会提示设置日语成功，而[系统语言]依然显示为英文，但[女性功能提示语言]为日语）





## 读取当前计步

读取当前计步,计步的功能涉及到距离及卡路里的计算,而这两者的计算与身高有关系，所以在读取计步前应该先调用【[同步个人信息](#同步个人信息)】来设置个人信息

**注**：指的是设备的计步、距离和卡路里，本接口返回的数据是实时的，与日常数据中的步数有差别，日常数据中的步数是每5分钟的汇总体现，存在滞后性。如果应用层需要同步获取设备端的步数，需要固定频率调用本接口获取数据。

###### 接口

```kotlin
readSportStep(bleWriteResponse, sportDataListener)
```

###### 参数解释

| 参数名            | 类型               | 备注             |
| ----------------- | ------------------ | ---------------- |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听   |
| sportDataListener | ISportDataListener | 读取运动数据监听 |

###### 返回数据

**ISportDataListener** -- 读取运动数据监听

```kotlin
/**
 * 返回计步的数据
 *
 * @param sportData 当前的运动数据
 */
fun onSportDataChange(sportData:SportData)
```

**SportData** -- 当前的运动数据

| 变量                            | 类型   | 备注                                                         |
| ------------------------------- | ------ | ------------------------------------------------------------ |
| step                            | Int    | 当前的计步数                                                 |
| dis                             | Double | 当前的距离km                                                 |
| kcal                            | Double | 当前的卡路里kcal                                             |
| calcType                        | Int    | 计算方式， 0 表示传统算法，1 表示新算法公式，2表示运动模式表的表 |
| triaxialX, triaxialY, triaxialZ | Int    | 三轴位置                                                     |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readSportStep({
    if (it != Code.REQUEST_SUCCESS) {
        Log.e("Test", "write cmd failed")
    }
}) { sportData ->  }
```





## 读取设备电量

1.特别注意⚠️：表盘传输和OTA过程会有较大功耗，需要增加电量限制。手表电量很低时，如果发起表盘传输，在传输过程中手表可能会因低电关机，重新充电后，表盘会变黑。 建议每次传输前，先读取一遍手表当前电量，如果电量状态为低电，则禁止传输。

OTA过程较长，建议电池电量在30%以上，才允许升级。

###### 前提

设备已连接

###### 接口

```kotlin
readBattery(bleWriteResponse, batteryDataListener)
```

###### 参数解释

| 参数名              | 类型                 | 备注           |
| ------------------- | -------------------- | -------------- |
| bleWriteResponse    | IBleWriteResponse    | 写入操作的监听 |
| batteryDataListener | IBatteryDataListener | 读取电量监听   |

###### 返回数据

**IBatteryDataListener** -- 读取电量监听

```kotlin
/**
 * 返回电量的数据
 */
fun onDataChange(batteryData:BatteryData)
```

**BatteryData** -- 电量数据

| 参数名         | 类型    | 备注                                                         |
| -------------- | ------- | ------------------------------------------------------------ |
| batteryLevel   | Int     | 设备当前的电量[1-4],4表示满电                                |
| batteryPercent | Int     | 电量百分比[1-100]                                            |
| powerModel     | Int     | 电源模式：0x00 正常 ，0x01 充电状态，0x02 低压状态，0x03 充满状态 |
| state          | Int     | 睡眠状态：0清醒  1睡眠                                       |
| bat            | Byte    | BAT当前电量                                                  |
| isLowBattery   | Boolean | 是否低电： 0x01表示正常，0x02表示低电                        |
| isPercent      | Boolean | 是否可以显示电量百分比，true表示电量用batteryPercent表示，false表示电量用batteryLevel显示 |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readBattery({
    if (it != Code.REQUEST_SUCCESS) {
        
    }
}, {
    
})
```





## 读取日常数据功能

#### 读取健康数据（睡眠数据+5分钟原始数据)

###### 接口

假如手表存储的数据是3天 读取所有的健康数据,读取的顺序为 [睡眠数据（今天-昨天-前天）]-[5分钟原始数据(今天-昨天-前天)],便针对原始数据可以进行自定义天的位置，以及条数的位置 ,比如传入[昨天，150]，那么读取顺序为 [睡眠数据（今天-昨天-前天）]-[5分钟原始数据(昨天（150）-前天)]

```
readAllHealthDataBySettingOrigin(allHealthDataListener,day,position,watchday)
```

###### 参数解释

| 参数名                | 类型                   | 备注                                                         |
| --------------------- | ---------------------- | ------------------------------------------------------------ |
| allHealthDataListener | IAllHealthDataListener | 读取所有数据的回调，返回读取的进度以及健康数据：睡眠数据，计步数据[5分钟、30分钟]，心率数据[5分钟、30分钟]，血压数据[5分钟、30分钟] |
| watchday              | Int                    | 手表可存储的数据容量(单位:天),依设备而定,验证密码后,在IDeviceFuctionDataListener回调数据FunctionDeviceSupportData中,可通过getWatchday()获取返回值 |
| day                   | Int                    | 读取哪天，0表示今天，1表示昨天，2表示前天，以此类推。        |
| position              | Int                    | 读取条数的位置，一天最多288(5分钟每条)条，你可以定义读取的条数位置，此参数的值必须大于等于1 |

###### 返回数据

IAllHealthDataListener

```kotlin
/**
 * 读取的进度回调
 *
 * @param progress 进度值，范围[0-1]
 */
void onProgress(float progress);

/**
 * 返回睡眠的数据
 *
 * @param day       表示正在读取第几天的数据 0：今天，1：昨天，2：前天。
 * @param sleepData 睡眠的数据
 */
void onSleepDataChange(String day, SleepData sleepData);

/**
 * 读取睡眠结束的回调
 */
void onReadSleepComplete();

/**
 * 读取5分钟原始数据的回调
 *
 * @param originData 5分钟的原始数据
 */
void onOringinFiveMinuteDataChange(OriginData originData);

/**
 * 30分钟原始数据的回调,来自5分钟的原始数据，只是在内部进行了数据处理
 *
 * @param originHalfHourData
 */
void onOringinHalfHourDataChange(OriginHalfHourData originHalfHourData);

/**
 * 读取所有数据结束
 */
void onReadOriginComplete();
```

**SleepData** -- 睡眠数据

| 变量          | 类型     | 备注                                                         |
| ------------- | -------- | ------------------------------------------------------------ |
| Date          | String   | 睡眠日期                                                     |
| cali_flag     | Int      | 睡眠定标值，目前这个值没有什么用                             |
| sleepQulity   | Int      | 睡眠质量                                                     |
| wakeCount     | Int      | 睡眠中起床的次数                                             |
| deepSleepTime | Int      | 深睡时长(单位min)                                            |
| lowSleepTime  | Int      | 浅睡时长(单位min)                                            |
| allSleepTime  | Int      | 睡眠总时长                                                   |
| sleepLine     | String   | 睡眠曲线，主要用于更具象化的UI来显示睡眠状态，如果您睡眠界面对UI没有特殊要求，可不理会,睡眠曲线分为普通睡眠和精准睡眠，普通睡眠是一组由0,1,2组成的字符串，每一个字符代表时长为5分钟，其中0表示浅睡，1表示深睡，2表示苏醒,比如“201112”，长度为6，表示睡眠阶段共30分钟，头尾各苏醒5分钟，中间浅睡5分钟，深睡15分钟;若是精准睡眠，睡眠曲线是一组由0,1,2，3,4组成的字符串，每一个字符代表时长为1分钟，其中0表示深睡，1表示浅睡，2表示快速眼动,3表示失眠,4表示苏醒 |
| sleepDown     | TimeData | 入睡时间                                                     |
| sleepUp       | TimeData | 起床时间                                                     |

**OriginData** -- 5分钟的原始数据

| 变量            | 类型     | 备注                                                         |
| --------------- | -------- | ------------------------------------------------------------ |
| date            | String   | 睡眠日期                                                     |
| allPackage      | Int      | 当天数据的总包数                                             |
| packageNumber   | Int      | 此数据在当天的位置                                           |
| mTime           | TimeData | 精准时间                                                     |
| rateValue       | Int      | 心率值，范围[30-200]                                         |
| sportValue      | Int      | 运动量值[0-65536],值越大代表运动越剧烈共分为5个等级，分别是[0-220],[201-700],[701-1400],[1401-3200],[3201-65535] |
| stepValue       | Int      | 计步值                                                       |
| highValue       | Int      | 高压值，范围[60-300]                                         |
| lowValue        | Int      | 低压值，范围[20-200]                                         |
| wear            | Int      | 佩戴标志位                                                   |
| tempOne         | Int      | 预留值                                                       |
| tempTwo         | Int      | 预留值                                                       |
| calValue        | Double   | 消耗的卡路里值                                               |
| disValue        | Double   | 运动的总距离km                                               |
| calcType        | Int      | 计算方式：0 表示传统算法，1 表示新算法公式，2表示运动模式的设备 |
| drankPartOne    | String   | 暂预留                                                       |
| baseTemperature | Double   | 体表温度，当VpSpGetUtil.isSupportReadTempture && VpSpGetUtil.getTemperatureType == 时值有效 |
| temperature     | Double   | 体温，当VpSpGetUtil.isSupportReadTempture && VpSpGetUtil.getTemperatureType == 时值有效 |

**OriginHalfHourData** -- 30分钟数据

| 变量               | 类型                    | 备注                                          |
| ------------------ | ----------------------- | --------------------------------------------- |
| halfHourRateDatas  | List<HalfHourRateData>  | 30分钟的心率数据                              |
| halfHourBps        | List<HalfHourBpData>    | 30分钟的血压数据                              |
| halfHourSportDatas | List<HalfHourSportData> | 30分钟的运动数据                              |
| allStep            | Int                     | 当前读取到的30分钟内（5*6）原始数据的总计步数 |
| date               | String                  | 日期（"yyyy-MM-dd HH:mm:ss）                  |

**HalfHourRateData** -- 30分钟的心率数据

| 变量      | 类型     | 备注                                                         |
| --------- | -------- | ------------------------------------------------------------ |
| date      | String   | 所属日期                                                     |
| time      | TimeData | 具体的时间，最多的可以准确到分钟,如10:00表示的是10:00-10:30这段区间的均值 |
| rateValue | Int      | 心率值                                                       |
| ecgCount  | Int      | ecg总数                                                      |
| ppgCount  | Int      | ppg总数                                                      |

**HalfHourBpData**-- 30分钟血压数据

| 变量      | 类型     | 备注                                                         |
| --------- | -------- | ------------------------------------------------------------ |
| date      | String   | 所属日期                                                     |
| time      | TimeData | 具体的时间，最多的可以准确到分钟,如10:00表示的是10:00-10:30这段区间的均值 |
| highValue | Int      | 血压最高值                                                   |
| lowValue  | Int      | 血压最低值                                                   |

**HalfHourSportData** -- 30分钟的运动数据

| 变量       | 类型     | 备注                                                         |
| ---------- | -------- | ------------------------------------------------------------ |
| date       | String   | 所属日期                                                     |
| time       | TimeData | 具体的时间，最多的可以准确到分钟,如10:00表示的是10:00-10:30这段区间的均值 |
| sportValue | Int      | 30分钟内的总运动量                                           |
| disValue   | Double   | 30分钟内的总距离                                             |
| calValue   | Double   | 30分钟内的总卡路里                                           |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readAllHealthData(object :IAllHealthDataListener{
    override fun onProgress(progress: Float) {
		
    }

    override fun onSleepDataChange(day: String?, sleepData: SleepData?) {

    }

    override fun onReadSleepComplete() {

    }

    override fun onOringinFiveMinuteDataChange(originData: OriginData?) {

    }

    override fun onOringinHalfHourDataChange(originHalfHourData: OriginHalfHourData?) {

    }

    override fun onReadOriginComplete() {

    }

},3)
```



#### 读取日常数据(5分钟原始数据)

###### 接口

假如手表存储的数据是3天 读取原始数据，每5分钟一条，数据包含计步，心率，血压，运动量，读取顺序为 今天-昨天-前天，理论上一天的数据共288条

```kotlin
readOriginData(bleWriteResponse, originDataListener, watchday)
```

读取原始数据，此方法可以自定义要读取的哪天以及从当天第几条开始读取，是否只读当天

```
readOriginDataBySetting(bleWriteResponse, originDataListener,readOriginSetting)
```

读取原始数据，此方法可以自定义要读取的哪天以及从当天第几条开始读取，避免重复读取 ,比如设置了[昨天,150],那么读取顺序为[昨天{150}-昨天结束-前天]

```kotlin
readOriginDataFromDay(bleWriteResponse, originDataListener, day, position, watchday)
```

读取单天原始数据，此方法可以自定义要读取的哪天以及从当天第几条开始读取，并只读当天 ,比如设置了[昨天,150],那么读取顺序为[昨天{150}-昨天结束]

```kotlin
readOriginDataSingleDay(bleWriteResponse, originDataListener, day, position, watchday)
```

###### 参数解释

| 参数名             | 类型                                     | 备注                                                         |
| ------------------ | ---------------------------------------- | ------------------------------------------------------------ |
| bleWriteResponse   | IBleWriteResponse                        | 写入操作的监听                                               |
| originDataListener | IOriginDataListener/IOriginData3Listener | 原始数据的回调，返回的数据包含计步，心率，血压，运动量       |
| watchday           | Int                                      | 手表可存储的数据容量(单位:天)                                |
| day                | Int                                      | 读取位置，0表示今天，1表示昨天，2表示前天，以此类推。 读取顺序为 今天-昨天- 前天 |
| position           | Int                                      | 读取的条数位置,此值要求必须大于等于1                         |
| readOriginSetting  | ReadOriginSetting                        | 读取原始数据的设置                                           |

注：**读取日常数据时需做设备协议版本判断，当设备协议版本为3或5时，需传入IOriginData3Listener，其他情况使用IOriginDataListener**

判定条件如下：

```kotlin
val originProtocolVersion = VpSpGetUtil.getVpSpVariInstance(mContext).getOriginProtocolVersion()
if(originProtocolVersion==3 || originProtocolVersion == 5){
    //读取日常数据使用IOriginData3Listener做数据监听
}else{
    //读取日常数据使用IOriginDataListener做数据监听
}
```

**ReadOriginSetting** -- 读取原始数据的设置

| 参数名         | 类型    | 备注                                                         |
| -------------- | ------- | ------------------------------------------------------------ |
| day            | Int     | 读取位置，0表示今天，1表示昨天，2表示前天，以此类推。 读取顺序为 今天-昨天- 前天 |
| position       | Int     | 读取的条数位置,此值要求必须大于等于1                         |
| onlyReadOneDay | Boolean | true表示只读今天，false表示按顺序读取                        |
| watchday       | Int     | 手表存储的天数                                               |

###### 返回数据

**IOriginDataListener** -- 日常数据返回监听

```kotlin
/**
 * 返回5分钟原始数据
 *
 * @param originData 5分钟一条的原始数据
 */
fun onOringinFiveMinuteDataChange(originData:OriginData)

/**
 * 返回30分钟的原始数据，数据来自5分钟原始数据，只是在内部进行了处理后返回
 *
 * @param originHalfHourData 30分钟一条的原始数据
 */
fun onOringinHalfHourDataChange(originHalfHourData:OriginHalfHourData )

/***
 * 返回读取的细节，此包的位置需要记住，下次读取数据时，传入此包的位置，可以避免重复读取
 *
 * @param day            数据在手表中的标志位[0=今天，1=昨天，2=前天]
 * @param date           数据的日期,格式为yyyy-mm-dd
 * @param allPackage     当天数据的总包数
 * @param currentPackage 此包的位置
 */
fun onReadOriginProgressDetail(day: Int,date: String?,allPackage: Int,currentPackage: Int)

/**
 * 返回读取的进度
 *
 * @param progress 进度值，范围[0-1]
 */
fun onReadOriginProgress(progress:Float)

/**
 * 读取结束
 */
fun onReadOriginComplete();
```

**IOriginData3Listener** -- 日常数据返回监听（继承自IOriginDataListener）

```kotlin
/**
 * 该接口会在该天数据读取结束后回调。（一个OriginData3数据表示一个五分钟原始数据，一天最多24小时*60分钟/5分钟 = 288块五分钟原始数据）
 * 例如读取三天的原始数据则会依次返回今天-昨天-前天的五分钟原始数据列表，
 * 具体看读取几天的原始数据，读几天则会调用几次该接口
 *
 * @param originDataList 返回一个5分钟数据的列表，心率值是一个数组，其对应字段的是getPpgs()，不是getRateValue()
 */
fun onOriginFiveMinuteListDataChange(originDataList:List<OriginData3>)


/**
 * 当该天原始数据读取结束后去统计五分钟原始数据局列表生产30分钟数据列表
 *
 * @param originHalfHourDataList 返回一个30分钟数据的对象
 */
fun onOriginHalfHourDataChange(originHalfHourDataList:OriginHalfHourData)

/**
 * 读取该天的原始数据结束后统计产生当天的HRV数据列表
 *
 * @param originHrvDataList 返回一个hrv数据的列表
 */
fun onOriginHRVOriginListDataChange(originHrvDataList:List<HRVOriginData>)

/**
 * 读取该天的原始数据结束后统计产生当天的血氧数据列表
 *
 * @param originSpo2hDataList 返回一个血氧数据的列表
 */
fun onOriginSpo2OriginListDataChange(originSpo2hDataList:List<Spo2hOriginData>)
```

**OriginData3** -- 5分钟日常数据(继承OriginData，原基础上增加多了一下数据返回)

| 变量               | 类型           | 备注                                                         |
| ------------------ | -------------- | ------------------------------------------------------------ |
| gesture            | IntArray       | 佩戴姿态类型                                                 |
| ppgs               | IntArray       | 5分钟脉率值                                                  |
| ecgs               | IntArray       | 5分钟心率值                                                  |
| resRates           | IntArray       | 5分钟呼吸率值                                                |
| sleepStates        | IntArray       | 5分钟睡眠状态值                                              |
| oxygens            | IntArray       | 5分钟血氧值                                                  |
| apneaResults       | IntArray       | 呼吸暂停次数数组                                             |
| hypoxiaTimes       | IntArray       | 缺氧时间数组                                                 |
| cardiacLoads       | IntArray       | 心脏负荷数组                                                 |
| isHypoxias         | IntArray       | 呼吸暂停结果数组                                             |
| corrects           | IntArray       | 血氧矫正值字符串数组                                         |
| bloodGlucose       | Int            | 血糖值                                                       |
| bloodComponent     | BloodComponent | 血液成分                                                     |
| sportStatusVersion | Int            | 运动状态版本，默认为1， 0表示不支持                          |
| sportStatus        | IntArray       | 5分钟运动状态.  `0x00` 未知，0x01` 走路， `0x02` 跑步， `0x03 静息 |

**BloodComponent** --血液成分

| 变量     | 类型  | 备注                                                         |
| -------- | ----- | ------------------------------------------------------------ |
| uricAcid | Float | 尿酸值：单位μmol/L，值域[90.0, 1000.0]，上报值域[900, 10000] |
| tCHO     | Float | 总胆固醇：单位mmol/L，值域[0.01, 100.00]，上报值域[1, 10000] |
| tAG      | Float | 甘油三酯：单位mmol/L，值域[0.01, 100.00]                     |
| hDL      | Float | 高密度脂蛋白：单位mmol/L，值域[0.01, 100.00]                 |
| lDL      | Float | 低密度脂蛋白：单位mmol/L，值域[0.01, 100.00]                 |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readOriginData({
                                              
},object :IOriginDataListener{
    override fun onReadOriginProgressDetail(
        day: Int,
        date: String?,
        allPackage: Int,
        currentPackage: Int
    ) {
    }

    override fun onReadOriginProgress(progress: Float) {
    }

    override fun onReadOriginComplete() {
    }

    override fun onOringinFiveMinuteDataChange(originData: OriginData?) {
    }

    override fun onOringinHalfHourDataChange(originHalfHourData: OriginHalfHourData?) {
    }

},3)
```





## 个性化设置

#### 读取个性化设置

读取个性化设置,个性化设置包含公英制的功能,公英的开关状态,时间制式的状态,自动检测心率的开关状态,自动检测血压的开关状态等

```kotlin
readCustomSetting(bleWriteResponse,customSettingDataListener)
```

###### 参数解释

| 参数名                    | 类型                       | 备注                                      |
| ------------------------- | -------------------------- | ----------------------------------------- |
| bleWriteResponse          | IBleWriteResponse          | 写入操作的监听                            |
| customSettingDataListener | ICustomSettingDataListener | 个性化设置操作的监听,返回个性化设置的数据 |

###### 返回数据

ICustomSettingDataListener

```kotlin
/**
 * 返回个性化设置的数据
 *
 * @param customSettingData 个性化设置的数据
 */
fun OnSettingDataChange(customSettingData: CustomSettingData?)
```

**CustomSettingData**

| 变量                  | 类型              | 备注                                                         |
| --------------------- | ----------------- | ------------------------------------------------------------ |
| status                | ECustomStatus     | 获取操作的状态                                               |
| is24Hour              | boolean           | 时间格式是否是24小时                                         |
| metricSystem          | EFunctionStatus   | 公英制：[SUPPORT_OPEN表示公制,SUPPORT_CLOSE表示英制,UNSOUPRT表示不支持] |
| autoHeartDetect       | EFunctionStatus   | 心率自动测量                                                 |
| autoBpDetect          | EFunctionStatus   | 血压自动检测                                                 |
| sportOverRemain       | EFunctionStatus   | 运动过量提醒                                                 |
| voiceBpHeart          | EFunctionStatus   | 血压/心率播报                                                |
| findPhoneUi           | EFunctionStatus   | 控制查找手机UI                                               |
| secondsWatch          | EFunctionStatus   | 秒表                                                         |
| lowSpo2hRemain        | EFunctionStatus   | 低氧报警                                                     |
| skin                  | EFunctionStatus   | 肤色功能                                                     |
| autoHrv               | EFunctionStatus   | HRV自动检测                                                  |
| autoIncall            | EFunctionStatus   | 自动接听来电                                                 |
| disconnectRemind      | EFunctionStatus   | 断连提醒                                                     |
| SOS                   | EFunctionStatus   | 求救                                                         |
| ppg                   | EFunctionStatus   | ppg功能：脉率自动监测-->科学睡眠-->ppg                       |
| musicControl          | EFunctionStatus   | 音乐控制                                                     |
| longClickLockScreen   | EFunctionStatus   | 长按锁屏                                                     |
| messageScreenLight    | EFunctionStatus   | 消息亮屏功能                                                 |
| autoTemperatureDetect | EFunctionStatus   | 体温自动检测                                                 |
| temperatureUnit       | ETemperatureUnit  | 体温单位设置                                                 |
| ecgAlwaysOpen         | EFunctionStatus   | ecg常开                                                      |
| bloodGlucoseDetection | EFunctionStatus   | 血糖检测                                                     |
| METDetect             | EFunctionStatus   | 梅托检测                                                     |
| stressDetect          | EFunctionStatus   | 压力检测                                                     |
| bloodGlucoseUnit      | EBloodGlucoseUnit | 血糖单位                                                     |
| skinLevel             | Int               | 肤色等级                                                     |
| bloodComponentDetect  | EFunctionStatus   | 血液成分开关                                                 |
| uricAcidUnit          | EUricAcidUnit     | 尿酸单位                                                     |
| bloodFatUnit          | EBloodFatUnit     | 血脂单位                                                     |
| isOpenAbnormalHeartRateTrend | EFunctionStatus | 异常心率趋势开关（可通过 `VpSpGetUtil.isSupportAbnormalHeartRateTrend()` 判断是否支持） |
| isOpenPowerOnOffVoice | EFunctionStatus   | 开关机语音设置（可通过 `VpSpGetUtil.isSupportPowerOnOffVoice()` 判断是否支持） |
| isOpenManualMeasureTone | EFunctionStatus | 手动测量检测提示音（可通过 `VpSpGetUtil.isSupportManualMeasureTone()` 判断是否支持） |

**EBloodGlucoseUnit**

| 参数名 | 备注                       |
| ------ | -------------------------- |
| NONE   | 无单位，表示不支持单位设置 |
| mmol_L | mmol/L                     |
| mg_dl  | mg/dl                      |

**EUricAcidUnit**

| 参数名 | 备注                       |
| ------ | -------------------------- |
| NONE   | 无单位，表示不支持单位设置 |
| umol_L | umol/L                     |
| mg_dl  | mg/dl                      |

**EBloodFatUnit**

| 参数名 | 备注                       |
| ------ | -------------------------- |
| NONE   | 无单位，表示不支持单位设置 |
| mmol_L | mmol/L                     |
| mg_dl  | mg/dl                      |

**ETemperatureUnit**

| 参数名     | 备注                       |
| ---------- | -------------------------- |
| NONE       | 无单位，表示不支持单位设置 |
| CELSIUS    | 摄氏度                     |
| FAHRENHEIT | 华氏度                     |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().readCustomSetting({

},object :ICustomSettingDataListener{
    override fun OnSettingDataChange(customSettingData: CustomSettingData?) {

    }

})
```



#### 修改个性化设置

修改个性化设置,个性化设置包含公英制的功能,公英的开关状态,时间制式的状态,自动检测心率的开关状态,自动检测血压的开关状态等

```kotlin
changeCustomSetting(bleWriteResponse, customSettingDataListener, customSetting)
```

###### 参数解释

| 参数名                    | 类型                       | 备注                                      |
| ------------------------- | -------------------------- | ----------------------------------------- |
| bleWriteResponse          | IBleWriteResponse          | 写入操作的监听                            |
| customSettingDataListener | ICustomSettingDataListener | 个性化设置操作的监听,返回个性化设置的数据 |
| customSetting             | CustomSetting              | 个性化的设置数据                          |

**CustomSetting**

| 参数名                      | 类型              | 备注                                                         |
| --------------------------- | ----------------- | ------------------------------------------------------------ |
| isHaveMetricSystem          | boolean           | 设置公英制的功能状态，返回true表示有此功能，可以设置公英制；返回false表示无此功能，不可以设置公英制 |
| isMetricSystem              | boolean           | 设置公英制的值，返回true表示公制，返回false表示英制,设备语言设置成[英语或繁体]才能体现英制 |
| is24Hour                    | boolean           | 设置时间制的值，返回ture表示24小时制，false表示12小时制      |
| isOpenAutoHeartDetect       | boolean           | 设置自动测量心率的状态，返回true表示打开了自动测量心率功能，返回false表示关闭自动测量心率功能 |
| isOpenAutoBpDetect          | boolean           | 设置自动测量血压的状态，返回true表示打开了自动测量血压功能，返回false表示关闭自动测量血压功能 |
| temperatureUnit             | ETemperatureUnit  | 设置温度单位                                                 |
| isOpenSportRemain           | EFunctionStatus   | 设置运动过量的状态，SUPPORT_OPEN 表示打开了运动过量提醒功能，SUPPORT_CLOSE 表示关闭运动过量提醒功能; UNSUPPORT表示不支持 |
| isOpenVoiceBpHeart          | EFunctionStatus   | 设置心率/血氧/血压的状态,SUPPORT_OPEN 表示打开了心率/血氧/血压播报功能，SUPPORT_CLOSE 表示关闭心率/血氧/血压播报功能; UNSUPPORT表示不支持 |
| isOpenFindPhoneUI           | EFunctionStatus   | 设置手机查找的状态，SUPPORT_OPEN 表示打开了手机查找功能，SUPPORT_CLOSE 表示关闭手机查找功能; UNSUPPORT表示不支持 |
| isOpenStopWatch             | EFunctionStatus   | 设置是否打开秒表功能，SUPPORT_OPEN 表示打开了秒表功能，SUPPORT_CLOSE 表示关闭秒表功能; UNSUPPORT表示不支持 |
| isOpenSpo2hLowRemind        | EFunctionStatus   | 设置低氧提醒，SUPPORT_OPEN 表示打开了低氧提醒功能，SUPPORT_CLOSE 表示关闭低氧提醒功能; UNSUPPORT表示不支持 |
| isOpenWearDetectSkin        | EFunctionStatus   | 设置打开肤色佩戴监测，SUPPORT_OPEN 表示偏白色肤色 ，SUPPORT_CLOSE 表示偏黑色肤色; UNSUPPORT表示不支持 |
| skinType                    | Int               | 肤色档位设置，范围0-6，从白色肤色-偏黑色肤色逐步递增，仅VpSpGetUtil.getVpSpVariInstance(mContext).getSkinType() == 2时设置，其他肤色类型设置无效 |
| isOpenAutoHRV               | EFunctionStatus   | 设置HRV自动检测功能                                          |
| isOpenAutoInCall            | EFunctionStatus   | 设置自动接听来电功能                                         |
| isOpenDisconnectRemind      | EFunctionStatus   | 设置断连提醒功能                                             |
| isOpenSOS                   | EFunctionStatus   | 设置求救功能                                                 |
| isOpenAutoTemperatureDetect | EFunctionStatus   | 设置体温自动检测功能                                         |
| ecgAlwaysOpen               | EFunctionStatus   | 设置ecg常开功能                                              |
| METDetect                   | EFunctionStatus   | 设置梅托检测功能                                             |
| stressDetect                | EFunctionStatus   | 设置压力检测功能                                             |
| isOpenPPG                   | EFunctionStatus   | 设置ppg功能，ppg开关也是精准睡眠开关                         |
| isOpenMusicControl          | EFunctionStatus   | 设置音乐控制功能                                             |
| isOpenLongClickLockScreen   | EFunctionStatus   | 设置长按锁屏                                                 |
| isOpenMessageScreenLight    | EFunctionStatus   | 设置消息亮屏                                                 |
| isOpenBloodGlucoseDetect    | EFunctionStatus   | 设置血糖自动检测功能                                         |
| bloodGlucoseUnit            | EBloodGlucoseUnit | 设置血糖单位                                                 |
| isOpenBloodComponentDetect  | EFunctionStatus   | 血液成分自动检测功能                                         |
| uricAcidUnit                | EUricAcidUnit     | 尿酸单位设置                                                 |
| bloodFatUnit                | EBloodFatUnit     | 血脂单位设置                                                 |
| isOpenAbnormalHeartRateTrend | EFunctionStatus  | 设置异常心率趋势开关（SUPPORT_OPEN 开启 / SUPPORT_CLOSE 关闭 / UNSUPPORT 不支持） |
| isOpenPowerOnOffVoice       | EFunctionStatus   | 设置开关机语音（SUPPORT_OPEN 开启 / SUPPORT_CLOSE 关闭 / UNSUPPORT 不支持） |
| isOpenManualMeasureTone     | EFunctionStatus   | 设置手动测量检测提示音（SUPPORT_OPEN 开启 / SUPPORT_CLOSE 关闭 / UNSUPPORT 不支持） |

注意：**如果要设置某个功能的开关，需先读取个性化设置，判断该功能是否支持，如果支持才能设置开关状态，如果不支持，仍需下发不支持指令。**

###### 返回数据

ICustomSettingDataListener  同【[读取个性化设置](#读取个性化设置-readCustomSetting)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().changeCustomSetting({

},object :ICustomSettingDataListener{
    override fun OnSettingDataChange(customSettingData: CustomSettingData?) {

    }

},customSetting)
```





## 翻腕亮屏功能

#### 前提

设备需支持翻腕亮屏功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportNightturnSetting
```

#### 读取翻腕亮屏

设备需支持翻腕亮屏功能

###### 接口

```
readNightTurnWriste(bleWriteResponse, nightTurnWristeDataListener)
```

###### 参数解释

| 参数名                      | 类型                         | 备注             |
| --------------------------- | ---------------------------- | ---------------- |
| bleWriteResponse            | IBleWriteResponse            | 写入操作的监听   |
| nightTurnWristeDataListener | INightTurnWristeDataListener | 翻腕亮屏数据监听 |

###### 返回数据

**INightTurnWristeDataListener** -- 翻腕亮屏数据监听

```kotlin
/**
 * 返回翻腕亮屏[也称抬手亮屏]的数据
 *
 * @param nightTurnWristeData 抬手亮屏的数据
 */
fun onNightTurnWristeDataChange(nightTurnWristeData:NightTurnWristeData)
```

**NightTurnWristeData** -- 抬手亮屏的数据

| 变量                       | 类型                   | 备注                               |
| -------------------------- | ---------------------- | ---------------------------------- |
| OprateStauts               | ENightTurnWristeStatus | 操作翻腕亮屏状态                   |
| isSupportCustomSettingTime | Boolean                | 是否支持自定义时间设置，true为支持 |
| nightTureWirsteStatusOpen  | Boolean                | 翻腕亮屏是否打开                   |
| startTime                  | TimeData               | 开始时间                           |
| endTime                    | TimeData               | 结束时间                           |
| level                      | Int                    | 敏感等级                           |
| defaultLevel               | Int                    | 默认等级                           |

**ENightTurnWristeStatus** -- 状态

| 变量    | 备注     |
| ------- | -------- |
| SUCCESS | 成功     |
| FAIL    | 失败     |
| UNKONW  | 未知状态 |

###### 示例代码

```kotlin
VPOperateManager.getInstance().readNightTurnWriste({
    if (it != Code.REQUEST_SUCCESS) {
        // "write cmd failed"
    }
}, { nightTurnWristeData ->
    //success
})
```



#### 设置翻腕亮屏

需设备支持翻腕亮屏功能

###### 接口

```
settingNightTurnWriste(IBleWriteResponse bleWriteResponse, INightTurnWristeDataListener nightTurnWristeDataListener, NightTurnWristSetting nightTurnWristSetting)
```

###### 参数解释

| 参数名                      | 类型                         | 备注             |
| --------------------------- | ---------------------------- | ---------------- |
| bleWriteResponse            | IBleWriteResponse            | 写入操作的监听   |
| nightTurnWristeDataListener | INightTurnWristeDataListener | 翻腕亮屏数据监听 |
| nightTurnWristSetting       | NightTurnWristSetting        | 翻腕亮屏设置     |

**NightTurnWristSetting** -- 翻腕亮屏设置

| 参数名    | 类型     | 备注                             |
| --------- | -------- | -------------------------------- |
| isOpen    | Boolean  | 是否打开                         |
| startTime | TimeData | 开始时间                         |
| endTime   | TimeData | 结束时间                         |
| level     | Int      | 翻腕等级：范围【1-10.】，默认是5 |

###### 返回数据

同【[读取夜间翻腕](#读取夜间翻腕)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
val nightTurnWristSetting = NightTurnWristSetting(
    true,
    TimeData(20, 0), TimeData
        (8, 0), 5
)
VPOperateManager.getInstance().settingNightTurnWriste({
    if (it != Code.REQUEST_SUCCESS) {

    }
}, {

}, nightTurnWristSetting)
```





## 屏幕调节功能

#### 前提

需设备支持屏幕调节功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportScreenlight
```



#### 读取屏幕调节数据

需支持屏幕调节功能

###### 接口

```kotlin
readScreenLight(bleWriteResponse, screenLightListener)
```

###### 参数解释

| 参数名              | 类型                 | 备注             |
| ------------------- | -------------------- | ---------------- |
| bleWriteResponse    | IBleWriteResponse    | 写入操作的监听   |
| screenLightListener | IScreenLightListener | 屏幕调节数据监听 |

###### 返回数据

**IScreenLightListener** -- 屏幕调节数据监听

```kotlin
/**
 * 屏幕亮度调节的回调
 *
 * @param screenLightData
 */
fun onScreenLightDataChange(screenLightData:ScreenLightData);
```

**ScreenLightData** -- 屏幕调节数据

| 变量          | 类型          | 备注         |
| ------------- | ------------- | ------------ |
| status        | EScreenLight  | 操作状态     |
| screenSetting | ScreenSetting | 屏幕亮度设置 |

**EScreenLight** -- 操作状态

| 变量            | 备注     |
| --------------- | -------- |
| SETTING_SUCCESS | 设置成功 |
| SETTING_FAIL    | 设置失败 |
| READ_SUCCESS    | 读取成功 |
| READ_FAIL       | 读取失败 |
| UNKONW          | 未知状态 |

**ScreenSetting** -- 屏幕设置

| 变量        | 类型 | 备注                          |
| ----------- | ---- | ----------------------------- |
| startHour   | Int  | 第一个档位作用开始小时        |
| startMinute | Int  | 第一个档位作用开始分钟        |
| endHour     | Int  | 第一个档位作用结束小时        |
| endMinute   | Int  | 第一个档位作用结束分钟        |
| level       | Int  | 设置时间段的第一个档位        |
| otherLeverl | Int  | 其他时间段亮度档位            |
| auto        | Int  | 自动调节：1自动 2手动 0旧协议 |
| maxLevel    | Int  | 最大的亮度调节档位            |

###### 示例代码

```kotlin
VPOperateManager.getInstance().readScreenLight(
    writeResponse
) { screenLightData ->
    val message = "屏幕调节数据-读取:$screenLightData"
}
```



#### 设置屏幕调节数据

需设备支持屏幕调节

###### 接口

```kotlin
settingScreenLight(bleWriteResponse, screenLightListener, screensetting)
```

###### 参数解释

| 参数名              | 类型                 | 备注             |
| ------------------- | -------------------- | ---------------- |
| bleWriteResponse    | IBleWriteResponse    | 写入操作的监听   |
| screenLightListener | IScreenLightListener | 屏幕调节数据监听 |
| screensetting       | ScreenSetting        | 屏幕设置参数     |

###### 返回数据

同【[读取屏幕调节数据](#读取屏幕调节数据)】返回的数据一致

###### 示例代码

```kotlin
//默认的是【22:00-07:00】设置成2档，其他时间设置成4档，用户可以自定义
VPOperateManager.getInstance().settingScreenLight(writeResponse,
    { screenLightData ->
        val message = "屏幕调节数据-设置:$screenLightData"
    }, ScreenSetting(22, 0, 7, 0, 2, 4)
)
```





## 屏幕亮度时长功能

#### 前提

需设备支持屏幕亮度时长调节功能，判断代码如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportScreenlightTime
```

#### 读取屏幕亮屏时长

设备需支持屏幕亮屏时长调节功能

###### 接口

```kotlin
readScreenLightTime(bleWriteResponse, screenLightTimeListener)
```

###### 参数解释

| 参数名                  | 类型                     | 备注             |
| ----------------------- | ------------------------ | ---------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听   |
| screenLightTimeListener | IScreenLightTimeListener | 屏幕亮屏时长监听 |

###### 返回数据

**IScreenLightTimeListener** -- 屏幕亮屏时长监听

```kotlin
/**
 * 屏幕亮屏时长的回调
 *
 * @param screenLightTimeData
 */
fun onScreenLightTimeDataChange(screenLightTimeData:ScreenLightTimeData)
```

**screenLightTimeData** -- 屏幕亮屏时长数据

| 变量              | 类型             | 备注     |
| ----------------- | ---------------- | -------- |
| screenLightState  | EScreenLightTime | 回调状态 |
| currentDuration   | Int              | 当前时长 |
| recommendDuration | Int              | 推荐时长 |
| maxDuration       | Int              | 最大时长 |
| minDuration       | Int              | 最小时长 |

**EScreenLightTime** -- 回调状态

| 变量            | 备注     |
| --------------- | -------- |
| SETTING_SUCCESS | 设置成功 |
| SETTING_FAIL    | 设置失败 |
| READ_SUCCESS    | 读取成功 |
| READ_FAIL       | 读取失败 |
| UNKONW          | 未知状态 |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance()
    .readScreenLightTime(writeResponse, object : IScreenLightTimeListener {
        override fun onScreenLightTimeDataChange(screenLightTimeData: ScreenLightTimeData?) {
        
        }
    }
    )
```



#### 设置屏幕亮屏时长

需设备支持屏幕亮度时长调节功能

###### 接口

```kotlin
setScreenLightTime(IBleWriteResponse bleWriteResponse, IScreenLightTimeListener screenLightTimeListener, int time) 
```

###### 参数解释

| 参数名                  | 类型                     | 备注               |
| ----------------------- | ------------------------ | ------------------ |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听     |
| screenLightTimeListener | IScreenLightTimeListener | 屏幕亮屏时长监听   |
| time                    | Int                      | 亮屏时长，单位：秒 |

###### 返回数据

同【[读取屏幕亮屏时长](#读取屏幕亮屏时长)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance()
    .setScreenLightTime(
        writeResponse, object : IScreenLightTimeListener {
            override fun onScreenLightTimeDataChange(screenLightTimeData: ScreenLightTimeData?) {

            }
        }, 10
    )
```





## 健康提醒

#### 读取健康提醒

###### 接口

```kotlin
readHealthRemind(healthRemindType, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                  | 备注             |
| ---------------- | --------------------- | ---------------- |
| healthRemindType | HealthRemindType      | 健康提醒类型     |
| listener         | IHealthRemindListener | 健康提醒数据监听 |
| bleWriteResponse | IBleWriteResponse     | 写入操作监听     |

**HealthRemindType** --- 健康提醒类型

| 参数名        | 备注     |
| ------------- | -------- |
| ALL           | 所有提醒 |
| SEDENTARY     | 久坐     |
| DRINK_WATER   | 喝水     |
| OVERLOOK      | 远眺     |
| SPORTS        | 运动     |
| TAKE_MEDICINE | 吃药     |
| READING       | 看书     |
| GOING_OUT     | 出行     |
| WASH          | 洗手     |

###### 返回数据

**IHealthRemindListener** -- 健康提醒数据监听

```kotlin
/**
 * 该功能不支持
 */
fun functionNotSupport()

/**
 * 健康提醒读取回调
 * @param healthRemind 健康提醒
 */
fun onHealthRemindRead(healthRemind: HealthRemind)

/**
 * 健康提醒读取失败
 */
fun onHealthRemindReadFailed()

/**
 * 健康提醒主动上报回调
 * @param healthRemind 健康提醒
 */
fun onHealthRemindReport(healthRemind: HealthRemind)

/**
 * 健康提醒主动上报失败
 */
fun onHealthRemindReportFailed()

/**
 * 健康提醒设置成功
 * @param healthRemind 健康提醒
 */
fun onHealthRemindSettingSuccess(healthRemind: HealthRemind)

/**
 * 健康提醒设置失败
 * @param healthRemindType 设置失败的健康提醒类型
 */
fun onHealthRemindSettingFailed(healthRemindType: HealthRemindType)
```

**HealthRemind** -- 健康提醒

| 参数名     | 类型             | 备注         |
| ---------- | ---------------- | ------------ |
| remindtype | HealthRemindType | 健康提醒类型 |
| startTime  | TimeData         | 提醒开始时间 |
| endTime    | TimeData         | 提醒结束时间 |
| interval   | Int              | 提醒间隔     |
| status     | Boolean          | 状态         |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance()
    .readHealthRemind(HealthRemindType.ALL, object : IHealthRemindListener {
        override fun functionNotSupport() {
        }

        override fun onHealthRemindRead(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindReadFailed() {
        }

        override fun onHealthRemindReport(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindReportFailed() {
        }

        override fun onHealthRemindSettingSuccess(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindSettingFailed(healthRemindType: HealthRemindType) {
        }

    }, {
        
    })
```



#### 设置健康提醒

###### 接口

```kotlin
settingHealthRemind(healthRemind, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                  | 备注             |
| ---------------- | --------------------- | ---------------- |
| healthRemind     | HealthRemind          | 健康提醒         |
| listener         | IHealthRemindListener | 健康提醒数据监听 |
| bleWriteResponse | IBleWriteResponse     | 写入操作监听     |

###### 返回数据

**IHealthRemindListener** 同【[读取健康提醒](#读取健康提醒)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
val healthRemind =
    HealthRemind(HealthRemindType.ALL, TimeData(8, 0), TimeData(20, 0), 20, true)
VPOperateManager.getInstance()
    .settingHealthRemind(healthRemind, object : IHealthRemindListener {
        override fun functionNotSupport() {
        }

        override fun onHealthRemindRead(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindReadFailed() {
        }

        override fun onHealthRemindReport(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindReportFailed() {
        }

        override fun onHealthRemindSettingSuccess(healthRemind: HealthRemind) {
        }

        override fun onHealthRemindSettingFailed(healthRemindType: HealthRemindType) {
        }

    }) {
        
    }
```





## 心率功能

#### 开始手动测量心率-startDetectHeart

```kotlin
startDetectHeart(bleWriteResponse,heartDataListener)
```

###### 参数解释

| 参数名            | 类型               | 备注               |
| ----------------- | ------------------ | ------------------ |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听     |
| heartDataListener | IHeartDataListener | 心率数据返回的监听 |

###### 返回数据

**IHeartDataListener**

```kotlin
/**
 * 返回心率数据
 *
 * @param heartData 心率数据
 */
fun onDataChange(heartData:HeartData);
```

**HeartData**

| 变量        | 类型         | 备注                           |
| ----------- | ------------ | ------------------------------ |
| data        | Int          | 获取心率值,范围[20-300]        |
| heartStatus | EHeartStatus | 测量心率时，设备可能返回的状态 |

**EHeartStatus**

| 变量                   | 备注               |
| ---------------------- | ------------------ |
| STATE_INIT             | 初使化             |
| STATE_HEART_BUSY       | 设备正忙           |
| STATE_HEART_DETECT     | 设备正在检测       |
| STATE_HEART_WEAR_ERROR | 检测中，但佩戴有误 |
| STATE_HEART_NORMAL     | 检测中             |

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().startDetectHeart({

},object :IHeartDataListener{
    override fun onDataChange(heartData: HeartData?) {
        
    }

})
```



#### 结束手动测量心率-stopDetectHeart

```
stopDetectHeart(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 返回数据

无

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().stopDetectHeart(){
    
}
```



#### 设置心率报警-settingHeartWarning

```kotlin
settingHeartWarning(bleWriteResponse, heartWaringDataListener, heartWaringSetting)
```

###### 参数解释

| 参数名                  | 类型                     | 备注           |
| ----------------------- | ------------------------ | -------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听 |
| heartWaringDataListener | IHeartWaringDataListener | 心率报警的回调 |
| heartWaringSetting      | HeartWaringSetting       | 心率报警的设置 |

**HeartWaringSetting**

| 参数名    | 类型    | 备注                        |
| --------- | ------- | --------------------------- |
| heartHigh | Int     | 心率报警的上限              |
| heartLow  | Int     | 心率报警的下限              |
| isOpen    | boolean | true表示打开，false表示关闭 |

###### 返回数据

IHeartWaringDataListener

```kotlin
/**
 * 返回心率报警的数据
 *
 * @param heartWaringData 心率报警的数据
 */
fun onHeartWaringDataChange(heartWaringData:HeartWaringData);
```

**HeartWaringData**

| 变量   | 类型               | 备注                                 |
| ------ | ------------------ | ------------------------------------ |
| status | EHeartWaringStatus | 心率报警的上限                       |
| ...    | --                 | 其它参数与**HeartWaringSetting**相同 |

**EHeartWaringStatus**

| 变量          | 备注     |
| ------------- | -------- |
| OPEN_SUCCESS  | 打开成功 |
| OPEN_FAIL     | 打开失败 |
| CLOSE_SUCCESS | 关闭成功 |
| CLOSE_FAIL    | 关闭失败 |
| READ_SUCCESS  | 读取成功 |
| READ_FAIL     | 读取失败 |
| UNSUPPORT     | 不支持   |
| UNKONW        | 未知     |

###### 示例代码

```kotlin
// kotlin code
val heartWaringSetting = HeartWaringSetting(120,40,true)
VPOperateManager.getInstance().settingHeartWarning({

},object :IHeartWaringDataListener{
    override fun onHeartWaringDataChange(heartWaringData: HeartWaringData?) {
        
    }

},heartWaringSetting)
```



#### 读取心率报警-readHeartWarning

```kotlin
readHeartWarning(bleWriteResponse,heartWaringDataListener)
```

###### 参数解释

| 参数名                  | 类型                     | 备注           |
| ----------------------- | ------------------------ | -------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听 |
| heartWaringDataListener | IHeartWaringDataListener | 心率报警的回调 |

###### 返回数据

IHeartWaringDataListener  与[设置心率报警-settingHeartWarning](#设置心率报警-settingHeartWarning)相同

###### 示例代码

```kotlin
// kotlin code
VPOperateManager.getInstance().readHeartWarning({

},object :IHeartWaringDataListener{
    override fun onHeartWaringDataChange(heartWaringData: HeartWaringData?) {

    }

})
```



#### 心率日常数据读取

在[读取日常数据功能](#读取日常数据功能)中，会返回心率日常数据。



#### 心率检测开关

在[修改个性化设置](#修改个性化设置-changeCustomSetting)中，可以设置心率检测的开关。





## 体温功能

#### 前提

在使用体温功能之前，需判断设备是否支持体温功能，在确认设置支持体温功能后方可使用体温功能相关接口

判断条件：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportReadTempture
```



#### 开始手动测量温度

###### 前提

1.需设备支持体温；
2.设备支持体温测量。

```kotlin
1.VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportReadTempture 2.VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportCheckTemptureByApp
```

###### 接口

```kotlin
startDetectTempture(bleWriteResponse, responseListener)
```

###### 参数解释

| 参数名           | 类型                        | 备注               |
| ---------------- | --------------------------- | ------------------ |
| bleWriteResponse | IBleWriteResponse           | 写入操作的监听     |
| responseListener | ITemptureDetectDataListener | 温度数据的返回监听 |

###### 返回数据

**ITemptureDetectDataListener**

```kotlin
/**
 * 返回温度数据
 *
 * @param temptureDetectData 温度数据
 */
fun onDataChange(temptureDetectData:TemptureDetectData)
```

**TemptureDetectData**

| 变量         | 类型  | 备注                                                         |
| ------------ | ----- | ------------------------------------------------------------ |
| oprate       | Int   | 0x00 不支持此功能，0x01 开启，0x02关闭                       |
| deviceState  | Int   | 0x00 可用，0x01-0x07 设备正忙，0x08 设备低电，0x09 传感器异常 |
| progress     | Int   | 读取进度                                                     |
| tempture     | Float | 体温值                                                       |
| temptureBase | Float | 体温原始值,基准值                                            |

###### 示例代码

```kotlin
//        kotlin code
        VPOperateManager.getInstance().startDetectTempture({

        },object :ITemptureDetectDataListener{
            override fun onDataChange(temptureDetectData: TemptureDetectData?) {

            }
        })
```



#### 结束手动测量温度

###### 前提

需设备支持温度且支持体温测量且已经开启手动测量温度

###### 接口

```
stopDetectTempture(bleWriteResponse, responseListener) 
```

###### 参数解释

| 参数名           | 类型                        | 备注                               |
| ---------------- | --------------------------- | ---------------------------------- |
| bleWriteResponse | IBleWriteResponse           | 写入操作的监听                     |
| responseListener | ITemptureDetectDataListener | 温度数据的返回监听，此接口可传null |

###### 返回数据

无

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().stopDetectTempture({

},null)
```



#### 日常体温数据读取

###### 前提

设备需支持体温，且需打开体温自动检测功能才会有数据返回（通过[个性化设置](#修改个性化设置-changeCustomSetting)打开）

```kotlin
VpSpGetUtil.getVpSpVariInstance(requireContext()).isSupportReadTempture
```

**注意：**当设备支持体温读取，且设备体温类型为5时，设备通过[读取日常数据功能](#读取日常数据功能)获取，无需调用以下readTemptureDataBySetting接口，判断如下：

```
VpSpGetUtil.getVpSpVariInstance(requireContext()).isSupportReadTempture && VpSpGetUtil.getVpSpVariInstance(requireContext()).getTemperatureType == 5
```

###### 接口

```kotlin
readTemptureDataBySetting(bleWriteResponse, temptureDataListener, readOriginSetting)
```

假如手表存储的数据是3天，读取所有的温度数据,读取的顺序为 [温度数据（今天-昨天-前天）],针对温度数据可以进行自定义天的位置,以及条数的位置
###### 参数解释

| 参数名               | 类型                  | 备注                                      |
| -------------------- | --------------------- | ----------------------------------------- |
| bleWriteResponse     | IBleWriteResponse     | 写入操作的监听                            |
| temptureDataListener | ITemptureDataListener | 读取温度数据的回调,返回读取的进度温度数据 |
| readOriginSetting    | ReadOriginSetting     | 读取日常数据设置                          |

**ReadOriginSetting** 同[读取日常数据](#接口-读取原始健康数据(5分钟原始数据)readOriginDataBySetting)参数一样

###### 返回数据

**ITemptureDataListener**

```kotlin
//kotlin code
/**
 * 读取温度日常数据回调
 * 
 * @param temptureDataList 温度数据列表
 */
fun onTemptureDataListDataChange(temptureDataList:List<TemptureData>)

/***
 * 返回读取的细节，此包的位置需要记住，下次读取数据时，传入此包的位置，可以避免重复读取
 *
 * @param day            数据在手表中的标志位[0=今天，1=昨天，2=前天]
 * @param date           数据的日期,格式为yyyy-mm-dd
 * @param allPackage     当天数据的总包数
 * @param currentPackage 此包的位置
 */
fun onReadOriginProgressDetail(day:Int, date:String, allPackage:Int, currentPackage：Int)

/**
 * 返回读取的进度
 *
 * @param progress 进度值，范围[0-1]
 */
fun onReadOriginProgress(progress:Float)

/**
 * 读取结束
 */
fun onReadOriginComplete()
```

**TemptureData**

| 变量          | 类型     | 备注              |
| ------------- | -------- | ----------------- |
| allPackage    | Int      | 总的包数          |
| packageNumber | Int      | 当前包数          |
| mTime         | TimeData | 时间              |
| isFromHandler | Boolean  | 是否是手动测量    |
| tempture      | Float    | 温度值            |
| baseTempture  | Float    | 温度原始值,基准值 |

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportReadTempture){
    return
}
VPOperateManager.getInstance().readTemptureDataBySetting({

},object :ITemptureDataListener{
    override fun onReadOriginProgressDetail(
        day: Int,
        date: String?,
        allPackage: Int,
        currentPackage: Int
    ) {
    }

    override fun onReadOriginProgress(progress: Float) {
    }

    override fun onReadOriginComplete() {
    }

    override fun onTemptureDataListDataChange(temptureDataList: MutableList<TemptureData>?) {
    }

}, readOriginSetting)
```



#### 体温检测开关

在[修改个性化设置](#修改个性化设置-changeCustomSetting)中，可以设置体温检测的开关。





## ECG功能

#### 前提

需设备支持ECG功能，且设备处于空闲，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG
```

以下所有的接口均在设备支持ECG功能的前提下调用。

#### 开始手动测量ECG

###### 前提

设备支持ECG功能

###### 接口

```kotlin
startDetectECG(bleWriteResponse, isNeedCurve, ecgDetectListener) 
```

###### 参数解释

| 参数名            | 类型               | 备注               |
| ----------------- | ------------------ | ------------------ |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听     |
| isNeedCurve       | Boolean            | 是否要返回曲线数据 |
| ecgDetectListener | IECGDetectListener | ecg测量的回调      |

###### 返回数据

**IECGDetectListener**

```java
/**
     * ECG测量基本信息(波形频率,采样频率)
     *
     * @param ecgDetectInfo ecg测量信息
     */
void onEcgDetectInfoChange(EcgDetectInfo ecgDetectInfo);

/**
     * ECG测量过程中的状态
     *
     * @param ecgDetectState
     */
void onEcgDetectStateChange(EcgDetectState ecgDetectState);

/**
     * ECG测量的最终结果,异常时,即存在疾病,才会出值
     * 当且仅当ecgType不为6时会在测量结束后回调改方法
     *
     * @param ecgDetectResult ecg常规诊断结果
     */
void onEcgDetectResultChange(EcgDetectResult ecgDetectResult);

/**
     * ECG测量的多诊断结果,异常时,即存在疾病,才会出值
     * 当且仅当ecgType为6时会在测量结束后回调改方法
     *
     * @param ecgDiagnosis ecg多诊断结果
     */
void onEcgDetectDiagnosisChange(EcgDiagnosis ecgDiagnosis);

/**
     * ECG的波形数据
     *
     * @param data <ul>
     *             <li>界面上绘制ecg波形图使用该数据进行绘制，绘制时需要将#data转换成电压值,
     *             转换方法参考{@link com.veepoo.protocol.util.EcgUtil#convertToMvWithValue(int, int, boolean, int)}
     *             如果数组data没有值则表示还没有生成合理的波形数据，测量ecg时会不停的谁更新数据，
     *             当数据为Int.MAX_VALUE 即2147483647 （16进制为0x7FFFFFFF）时需要过滤不画该点</li>
     *             <li>疲劳度操作的回调,返回疲劳度的数据:是否支持,开/关状态,进度,疲劳度值</li>
     *             </ul>
     */
void onEcgADCChange(int[] data,int[] power);
```

**EcgDetectInfo**

| 变量          | 类型 | 备注     |
| ------------- | ---- | -------- |
| frequency     | Int  | 采样频率 |
| drawFrequency | Int  | 波形频率 |

**EcgDetectState**

| 变量        | 类型          | 备注                                                         |
| ----------- | ------------- | ------------------------------------------------------------ |
| ecgType     | Int           | ECG测量类型,通过VpSpGetUtil.getVpSpVariInstance(applicationContext).ecgType获取 |
| con         | Int           | ECG操作值                                                    |
| dataType    | Int           | 数据类型(0-采样频率)(1-设备实时状态)(2-诊断结果)(3-测试失败)(4-测试正常结束),这时只会出现1 |
| deviceState | EDeviceStatus | 设备状态                                                     |
| hr1         | Int           | 每秒心率                                                     |
| hr2         | Int           | 每秒 平均心率                                                |
| hrv         | Int           | hrv值，其中255为无效值,无需显示                              |
| rr1         | Int           | 每秒RR值                                                     |
| rr2         | Int           | 每6秒平均RR值                                                |
| br1         | Int           | 每秒呼吸率值                                                 |
| br2         | Int           | 每分钟平均呼吸率值                                           |
| wear        | Int           | 导联佩戴值,0表示佩戴通过,1表示佩戴不通过,若佩戴不通过，app应当关闭测量 |
| mid         | Int           | mid值                                                        |
| qtc         | Int           | qtc值                                                        |
| progress    | Int           | 进度                                                         |

**EDeviceStatus**

| 变量             | 备注                            |
| ---------------- | ------------------------------- |
| FREE             | 设备空闲                        |
| BUSY             | 设备正忙                        |
| DETECT_BP        | 设备正忙，正在测量血压          |
| DETECT_HEART     | 设备正忙，正在测量心率          |
| DETECT_AUTO_FIVE | 设备正忙，正在自动测量5分钟数据 |
| DETECT_SP        | 设备正忙，正在测量血氧          |
| DETECT_FTG       | 设备正忙，正在测量疲劳度        |
| DETECT_PPG       | 设备正忙，正在测脉率            |
| CHARGING         | 设备正在充电                    |
| CHARG_LOW        | 设备低电                        |
| UNPASS_WEAR      | 设备佩戴不通过                  |
| UNKONW           | 未知                            |

**EcgDetectResult**

| 变量                | 类型           | 备注               |
| ------------------- | -------------- | ------------------ |
| isSuccess           | Boolean        | 是否测量成功       |
| type                | EECGResultType | ECG结果的数据来向  |
| timeBean            | TimeData       | 测量日期           |
| frequency           | Int            | 采样频率           |
| drawfrequency       | Int            | 波形频率           |
| duration            | Int            | 总的秒数           |
| leadSign            | Int            | 导联信号           |
| originSign          | IntArray       | 原始信号           |
| powers              | IntArray       | 原始信号对应的增益 |
| filterSignals       | IntArray       | 原始信号           |
| result8             | IntArray       | 8个诊断数据        |
| diseaseResult       | IntArray       | 诊断结果           |
| aveHeart            | Int            | 平均心率           |
| aveResRate          | Int            | 平均呼吸率         |
| aveHrv              | Int            | 平均HRV            |
| aveQT               | Int            | 平均QT             |
| progress            | Int            | 进度               |
| detectHeartIntArray | IntArray       | 测量的心率数据     |
| detectBreath        | IntArray       | 呼吸率数据         |
| detectHrv           | IntArray       | HRV数据            |
| detectQT            | IntArray       | 测量的QT值数组     |

**EcgDiagnosis**

| 变量               | 类型     | 备注                                                         |
| ------------------ | -------- | ------------------------------------------------------------ |
| isSuccess          | Boolean  | 是否测量成功                                                 |
| type               | Int      | 2: ECG手环手动测量。 3：ECG手环自动测量 。4：App端手动测试   |
| timeBean           | TimeData | 测量日期                                                     |
| frequency          | Int      | 采样频率                                                     |
| drawfrequency      | Int      | 波形频率                                                     |
| duration           | Int      | 总的秒数                                                     |
| leadOffType        | Int      | 导联类型。0：I导联，1：V1导联                                |
| state              | Int      | 0代表用户已经删除，1代表用户正常使用                         |
| powers             | IntArray | 原始信号对应的增益                                           |
| filterSignals      | IntArray | 原始信号                                                     |
| diagnosis8         | IntArray | 疾病诊断结果，2bit表示一种疾病的等级[0, 3], 即无疾病、轻度、中度、重度 |
| diseaseResult      | IntArray | 诊断结果                                                     |
| heartRate          | Int      | 心率                                                         |
| respRate           | Int      | 平均呼吸率                                                   |
| hrv                | Int      | 平均HRV                                                      |
| qtTime             | Int      | 平均QT                                                       |
| diseaseRisk        | Int      | 疾病风险，[1,99]                                             |
| pressureIndex      | Int      | 压力指数，[1,99]                                             |
| fatigueIndex       | Int      | 疲劳指数，[1,99]                                             |
| myocarditisRisk    | Int      | 心肌炎风险，[1,99]                                           |
| chdRisk            | Int      | 冠心病风险，[1,99]                                           |
| angioscleroticRisk | Int      | 血管硬化风险，[1,99]                                         |
| qrsTime            | Int      | QRS振幅 ，单位mv 【float 软件乘100取整】                     |
| qrsAmp             | Int      | QRS振幅 ，单位mv 【float 软件乘100取整】                     |
| pwvMeanVal         | Int      | pwv的实时均值，测量范围[6,20]m/s,动脉粥样硬化指标，异常范围 > 15m/s 【float 软件乘100取整】 |
| stMeanAmp          | Int      | 平均st段振幅 ，单位mv，[-0.05,0.1]mv为正常范围 【float 软件乘100取整】 |
| diseaseSdnn        | Int      | SDNN 窦性心搏间标准差,正常值为(141±39)ms                     |
| diseaseRmssd       | Int      | RMSSD 相邻正常心动周期差值的均方根，正常值范围为（27±12）ms  |
| detectHeart        | IntArray | 测量的心率值数组                                             |
| detectBreath       | IntArray | 测量的呼吸频率数组                                           |
| detectHrv          | IntArray | 测量的Hrv值数组                                              |
| detectQT           | IntArray | 测量的QT值数组                                               |
| risk32             | IntArray | 32种疾病风险等级                                             |



###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().startDetectECG({

},true,object :IECGDetectListener{
    override fun onEcgDetectInfoChange(ecgDetectInfo: EcgDetectInfo?) {
    }

    override fun onEcgDetectStateChange(ecgDetectState: EcgDetectState?) {
    }

    override fun onEcgDetectResultChange(ecgDetectResult: EcgDetectResult?) {
    }

    override fun onEcgADCChange(data: IntArray?) {
    }
})
```



#### 结束手动测量ECG

###### 前提
1.设备支持ecg
2.设备空闲
3.设备已经开始手动测量ECG

###### 接口

```kotlin
stopDetectECG(bleWriteResponse, isNeedCurve, ecgDetectListener)
```

###### 参数解释

所需参数与[开始手动测量ECG-startDetectECG](#开始手动测量ECG-startDetectECG)相同

###### 返回数据

返回数据与[开始手动测量ECG-startDetectECG](#开始手动测量ECG-startDetectECG)相同

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance()
    .stopDetectECG(bleWriteResponse, isNeedCurve, ecgDetectListener)
```



#### ECG新数据上报监听

###### 前提

设备支持ecg功能

###### 接口

```
setNewEcgDataReportListener(listener)
```

###### 参数解释

| 参数名   | 类型                      | 备注              |
| -------- | ------------------------- | ----------------- |
| listener | INewECGDataReportListener | 新ecg数据上报回调 |

###### 返回数据

**INewECGDataReportListener** -- 新ecg数据上报回调

```java
/**
 * 新的ECG测量数据 上报数据监听接口
 * 只要设备端有新的测量数据诞生时触发，触发时通过{@link VPOperateManager#readECGData(BleWriteResponse bleWriteResponse, TimeData timeData, EEcgDataType eEcgDataType, IECGReadDataListener onReadDataIdFinishCallBack)}接口读取ecg数据详情
 */
void onNewECGDetectDataReport();
```

###### 示例代码

```java
VPOperateManager.getInstance().setNewEcgDataReportListener(new INewECGDataReportListener() {
                @Override
                public void onNewECGDetectDataReport() {
                    showToast("监听到设备有新的ecg测量数据上报，请读取ECG数据获取详细信息");
                }
            });
```



#### ECG数据读取

###### 前提

1.设备支持ecg

###### 接口

```kotlin
readECGData(bleWriteResponse, timeData, eEcgDataType, onReadDataIdFinishCallBack)
```

###### 参数解释

| 参数名                     | 类型                 | 备注                                                         |
| -------------------------- | -------------------- | ------------------------------------------------------------ |
| bleWriteResponse           | IBleWriteResponse    | 写入操作的监听                                               |
| timeData                   | TimeData             | 数据开始读取的时间,当eEcgDataType==ALL的时候,年月日时分秒传0 |
| eEcgDataType               | EEcgDataType         | ECG数据的类型                                                |
| onReadDataIdFinishCallBack | IECGReadDataListener | 读取ECG数据的数据回调                                        |

**EEcgDataTypeEEcgDataType**

| 参数名   | 备注              |
| -------- | ----------------- |
| MANUALLY | 设备手动测量      |
| AUTO     | 设备主动测量      |
| ALL      | 设备手动+设备主动 |

###### 返回数据

**IECGReadDataListener**

```kotlin
/**
 * 数据读取完毕
 *
 * @param resultList ecg测量数组
 */
fun readDataFinish(resultList:List<EcgDetectResult>)
```

**EcgDetectResult**

同[开始手动测量ECG-startDetectECG](#开始手动测量ECG-startDetectECG)返回的EcgDetectResult一样

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
val timedata = TimeData(0,0,0,0,0,0,0)
VPOperateManager.getInstance().readECGData({

},timedata,EEcgDataType.ALL,object :IECGReadDataListener{
    override fun readDataFinish(resultList: MutableList<EcgDetectResult>?) {

    }

})
```



#### 读取ECG数据的ID

###### 前提

1.设备支持ecg

###### 接口

```kotlin
readECGId(bleWriteResponse, timeData, eEcgDataType, onReadIdFinishCallBack)
```

###### 参数解释

| 参数名                 | 类型               | 备注                                                         |
| ---------------------- | ------------------ | ------------------------------------------------------------ |
| bleWriteResponse       | IBleWriteResponse  | 写入操作的监听                                               |
| timeData               | TimeData           | 数据开始读取的时间,当eEcgDataType==ALL的时候,年月日时分秒传0 |
| eEcgDataType           | EEcgDataType       | ECG数据的类型                                                |
| onReadIdFinishCallBack | IECGReadIdListener | 读取数据ID结束的回调                                         |

###### 返回数据

IECGReadIdListener

```kotlin
/**
 * 读取数据ID结束的回调
 * @param ids ecg数据id列表
 */
fun readIdFinish(ids:IntArray?)
```

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
val timedata = TimeData(0,0,0,0,0,0,0)
VPOperateManager.getInstance().readECGId({

},timedata,EEcgDataType.ALL,object :IECGReadIdListener{
    override fun readIdFinish(ids: IntArray?) {

    }
})
```



#### ECG胸口功能读取

###### 前提

1.设备支持ecg

###### 接口

```
readECGSwitchStatus(bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型               | 备注           |
| ---------------- | ------------------ | -------------- |
| bleWriteResponse | IBleWriteResponse  | 写入操作的监听 |
| listener         | IECGSwitchListener | ECG开关监听    |

###### 返回数据

**IECGSwitchListener**

```kotlin
/**
 * ECG开关状态改变
 *
 * @param ecgFunctionStatus ecg的功能状态:UNSUPPORT不支持，SUPPORT支持，SUPPORT_OPEN开，SUPPORT_CLOSE关，UNKONW未知
 */
fun onECGSwitchStatusChanged(ecgFunctionStatus:EFunctionStatus)
```

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().readECGSwitchStatus({

},object :IECGSwitchListener{
    override fun onECGSwitchStatusChanged(ecgFunctionStatus: EFunctionStatus?) {

    }
})
```



#### 打开ECG胸口功能

###### 前提

1.设备支持ecg
2.设备支持胸口功能：通过【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】判断是否支持

###### 接口

```
openECGSwitch(bleWriteResponse, listener)
```

###### 参数解释

同【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】参数一致

###### 返回数据

同【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().openECGSwitch({

},object :IECGSwitchListener{
    override fun onECGSwitchStatusChanged(ecgFunctionStatus: EFunctionStatus?) {

    }
})
```



#### 关闭ECG胸口功能

###### 前提

1.设备支持ecg
2.设备支持胸口功能：通过【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】判断是否支持

###### 接口

```
openECGSwitch(bleWriteResponse, listener)
```

###### 参数解释

同【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】参数一致

###### 返回数据

同【[读取ECG胸口功能](#ECG胸口功能读取-readECGSwitchStatus)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().closeECGSwitch({

},object :IECGSwitchListener{
    override fun onECGSwitchStatusChanged(ecgFunctionStatus: EFunctionStatus?) {

    }
})
```



#### 开始读取PTT数据

###### 前提

1.设备支持ecg；
2.设备支持ECG胸口功能；
3.设备已打开ECG胸口功能。

###### 接口

```
startReadPttSignData(bleWriteResponse, isNeedCurve, ecgDetectListener)
```

###### 参数解释

同【[开始手动测量ECG-startDetectECG](#开始手动测量ECG-startDetectECG)】参数一致

###### 返回数据

同【[开始手动测量ECG-startDetectECG](#开始手动测量ECG-startDetectECG)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().startReadPttSignData({

},true,object :IECGDetectListener{
    override fun onEcgDetectInfoChange(ecgDetectInfo: EcgDetectInfo?) {
    }

    override fun onEcgDetectStateChange(ecgDetectState: EcgDetectState?) {
    }

    override fun onEcgDetectResultChange(ecgDetectResult: EcgDetectResult?) {
    }

    override fun onEcgADCChange(data: IntArray?) {
    }
})
```



#### 结束读取PTT数据-stopReadPttSignData

###### 前提

1.设备支持ecg；
2.设备支持ECG胸口功能；
3.设备已打开ECG胸口功能;
4.设备已经开始读取PTT数据。

###### 接口

```
stopReadPttSignData(bleWriteResponse, isNeedCurve, ecgDetectListener)
```

###### 参数解释

同【[结束手动测量ECG-stopDetectECG](#结束手动测量ECG-stopDetectECG)】参数一致

###### 返回数据

同【[结束手动测量ECG-stopDetectECG](#结束手动测量ECG-stopDetectECG)】返回数据一致

###### 示例代码

```kotlin
if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportECG){
    return
}
VPOperateManager.getInstance().stopReadPttSignData({

},true,object :IECGDetectListener{
    override fun onEcgDetectInfoChange(ecgDetectInfo: EcgDetectInfo?) {
    }

    override fun onEcgDetectStateChange(ecgDetectState: EcgDetectState?) {
    }

    override fun onEcgDetectResultChange(ecgDetectResult: EcgDetectResult?) {
    }

    override fun onEcgADCChange(data: IntArray?) {
    }
})
```





## HRV功能

#### 前提

需设备支持HRV功能，且设备处于空闲，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportHRV
```

以下所有的接口均在设备支持HRV功能的前提下调用。

#### 读取HRV日常数据

HRV日常数据通过【[读取日常数据功能](#读取日常数据功能)】获取

#### HRV APP 测量

需设备支持HRV app测量功能，且设备处于空闲，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportHrvAppDetect
```

##### 开始测量

```java
public void startDetectHrv(BleWriteResponse bleWriteResponse, IHrvDetectListener detectListener)
```

##### 结束测量

```java
public void stopDetectHrv(BleWriteResponse bleWriteResponse, IHrvDetectListener detectListener)
```

###### 参数解释

| 参数名                | 类型                 | 备注           |
| --------------------- | -------------------- | -------------- |
| bleWriteResponse      | IBleWriteResponseInt | 写入操作的监听 |
| sleepReadDatalistener | IHrvDetectListener   | hrv测量的监听  |

###### IHrvDetectListener  hrv app测量监听

```
    /**
     * HRV 测量值回调
     * * Callback for HRV (Heart Rate Variability) measurement values.
     * * @param hrv 本次的 HRV 测量数值 (ms) / The current HRV measurement value in milliseconds.
     */
    fun onHrvDetect(hrv: Int)

    /**
     * 测量失败回调
     * * Callback for measurement failure.
     * * @param detectState 失败的具体原因状态 / The specific state indicating the reason for failure.
     */
    fun onDetectFailed(detectState: HrvDetectState)

    /**
     * 停止测量回调
     * * Callback when the measurement is stopped.
     * * This is triggered when the measurement process is manually or automatically terminated.
     */
    fun onDetectStop()
```



## 睡眠功能

#### 读取睡眠数据

###### 接口

读取睡眠数据,从头开始读取,一直读取到结束

```kotlin
readSleepData(bleWriteResponse, sleepReadDatalistener, watchday)
```

读取睡眠数据,此方法表示可以定义你的读取位置,并按读取的顺序往下读

```kotlin
readSleepDataFromDay(bleWriteResponse, sleepReadDatalistener, day, watchday)
```

读取睡眠数据,此方法表示可以定义你的读取位置,并只读当天

```kotlin
readSleepDataSingleDay(bleWriteResponse, sleepReadDatalistener, day, watchday)
```

读取睡眠数据,此方法表示可以设置你的读取位置以及是否只读当天

```kotlin
readSleepDataBySetting(bleWriteResponse, sleepReadDatalistener, readSleepSetting)
```

###### 参数解释

| 参数名                | 类型                 | 备注                                                 |
| --------------------- | -------------------- | ---------------------------------------------------- |
| bleWriteResponse      | IBleWriteResponseInt | 写入操作的监听                                       |
| sleepReadDatalistener | ISleepDataListener   | 睡眠数据的监听,返回睡眠读取的进度,以及相应的睡眠数据 |
| day                   | Int                  | 读取哪天,0表示今天,1表示昨天,2表示前天,以此类推      |
| watchday              | Int                  | 手表存储的天数                                       |
| readSleepSetting      | ReadSleepSetting     | 睡眠的读取设置                                       |

**ReadSleepSetting**

| 参数名         | 类型    | 备注                                            |
| -------------- | ------- | ----------------------------------------------- |
| dayInt         | Int     | 读取哪天,0表示今天,1表示昨天,2表示前天,以此类推 |
| watchDataDay   | Int     | 手表存储的天数                                  |
| onlyReadOneDay | Boolean | true表示只读今天，false表示按顺序读取           |

###### 返回数据

**ISleepDataListener**

```kotlin
/**
 * 返回数据,睡眠可能是普通睡眠，也可能是精准睡眠，
 * 若为精准睡眠的则需要强制转换为SleepPrecisionData
 * 判断的方式有两种:
 * 1.根据密码通过后的功能标志位;
 * 2.根据instanceof关键字,if(sleepData instanceof SleepPrecisionData)
 *
 * @param day       表示正在读取第几天的数据 0：今天，1：昨天，2：前天。
 * @param sleepData 睡眠数据
 */
fun onSleepDataChange(day: String?, sleepData: SleepData?)

/**
 * 返回睡眠读取的进度,范围[0-1]
 *
 * @param progress 进度
 */
fun onSleepProgress(progress: Float)

/**
 * 返回读取睡眠的细节，此接口仅用于测试，方便开发人员查看读取进度
 *
 * @param day           表示正在读取第几天的数据，一天三天的数据，读取的顺序是今天-昨天-前天
 * @param packagenumber 表示第几包，一天的数据返回从最大包开始，依次递减
 */
fun onSleepProgressDetail(day: String?, packagenumber: Int)

/**
 * 睡眠读取结束
 */
fun onReadSleepComplete()
```

**SleepData**

| 变量          | 类型     | 备注                                                         |
| ------------- | -------- | ------------------------------------------------------------ |
| Date          | String   | 睡眠日期                                                     |
| cali_flag     | Int      | 睡眠定标值，目前这个值没有什么用                             |
| sleepQulity   | Int      | 睡眠质量                                                     |
| wakeCount     | Int      | 睡眠中起床的次数                                             |
| deepSleepTime | Int      | 深睡时长(单位min)                                            |
| lowSleepTime  | Int      | 浅睡时长(单位min)                                            |
| allSleepTime  | Int      | 睡眠总时长                                                   |
| sleepLine     | String   | 睡眠曲线，主要用于更具象化的UI来显示睡眠状态，如果您睡眠界面对UI没有特殊要求，可不理会,睡眠曲线分为普通睡眠和精准睡眠，普通睡眠是一组由0,1,2组成的字符串，每一个字符代表时长为5分钟，其中0表示浅睡，1表示深睡，2表示苏醒,比如“201112”，长度为6，表示睡眠阶段共30分钟，头尾各苏醒5分钟，中间浅睡5分钟，深睡15分钟;若是精准睡眠，睡眠曲线是一组由0,1,2，3,4组成的字符串，每一个字符代表时长为1分钟，其中0表示深睡，1表示浅睡，2表示快速眼动,3表示失眠,4表示苏醒 |
| sleepDown     | TimeData | 入睡时间                                                     |
| sleepUp       | TimeData | 起床时间                                                     |

**SleepPrecisionData**

| 变量                 | 类型                   | 备注                                                         |
| -------------------- | ---------------------- | ------------------------------------------------------------ |
| Date                 | String                 | 睡眠日期                                                     |
| cali_flag            | Int                    | 睡眠定标值，目前这个值没有什么用                             |
| sleepQulity          | Int                    | 睡眠质量                                                     |
| wakeCount            | Int                    | 睡眠中起床的次数                                             |
| deepSleepTime        | Int                    | 深睡时长(单位min)                                            |
| lowSleepTime         | Int                    | 浅睡时长(单位min)                                            |
| allSleepTime         | Int                    | 睡眠总时长                                                   |
| sleepLine            | String                 | 睡眠曲线，主要用于更具象化的UI来显示睡眠状态，如果您睡眠界面对UI没有特殊要求，可不理会,睡眠曲线分为普通睡眠和精准睡眠，普通睡眠是一组由0,1,2组成的字符串，每一个字符代表时长为5分钟，其中0表示浅睡，1表示深睡，2表示苏醒,比如“201112”，长度为6，表示睡眠阶段共30分钟，头尾各苏醒5分钟，中间浅睡5分钟，深睡15分钟;若是精准睡眠，睡眠曲线是一组由0,1,2，3,4组成的字符串，每一个字符代表时长为1分钟，其中0表示深睡，1表示浅睡，2表示快速眼动,3表示失眠,4表示苏醒 |
| sleepDown            | TimeData               | 入睡时间                                                     |
| sleepUp              | TimeData               | 起床时间                                                     |
| sleepTag             | int                    | 睡眠标志                                                     |
| getUpScore           | int                    | 起夜得分                                                     |
| deepScore            | int                    | 深睡得分                                                     |
| sleepEfficiencyScore | int                    | 睡眠效率得分，起夜到深睡的效率得分                           |
| fallAsleepScore      | int                    | 入睡效率得分，从开始睡眠到第一次进入深睡的效率               |
| sleepTimeScore       | int                    | 睡眠时长得分                                                 |
| exitSleepMode        | int                    | 退出睡眠的模式                                               |
| deepAndLightMode     | int                    | 深浅睡眠模式                                                 |
| otherDuration        | int                    | 其他睡眠时间长，单位分钟                                     |
| firstDeepDuration    | int                    | 第一次进入深睡时间                                           |
| getUpDuration        | int                    | 起夜总时长，单位分钟                                         |
| getUpToDeepAve       | int                    | 起夜到深睡时间的平均值                                       |
| onePointDuration     | int                    | 曲线上一个点代表的时间，单位秒，现在是60s                    |
| accurateType         | int                    | 睡眠类型                                                     |
| insomniaTag          | int                    | 失眠标志                                                     |
| insomniaScore        | int                    | 失眠标志                                                     |
| insomniaTimes        | int                    | 失眠次数                                                     |
| insomniaLength       | int                    | 失眠长度                                                     |
| insomniaBeanList     | List<InsomniaTimeData> | 失眠列表                                                     |
| startInsomniaTime    | String                 | 失眠开始时间                                                 |
| stopInsomniaTime     | String                 | 失眠结束时间                                                 |
| insomniaDuration     | int                    | 通过睡眠曲线3的个数来计算,单位是分钟                         |
| sleepSourceStr       | String                 | 睡眠原始字符串（一般不用关注）                               |
| laster               | int                    | 上一段标志位，默认为0(表示肯定没有上一段)，如果为1，则表示有上一段睡眠,否则表示没有上一段睡眠 |
| next                 | int                    | 下一段睡眠标志位，默认为255(表示不确定是否有下一段)，如果为1，则表示有下一段睡眠,否则表示没有下一段睡眠 |



###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readSleepData({

},object :ISleepDataListener{
    override fun onSleepDataChange(day: String?, sleepData: SleepData?) {
    }

    override fun onSleepProgress(progress: Float) {
    }

    override fun onSleepProgressDetail(day: String?, packagenumber: Int) {
    }

    override fun onReadSleepComplete() {
    }

},3)
```





## 杰理设备认证

#### 前提

需为杰理设备，判断条件如下：

```java
VpSpGetUtil.getVpSpVariInstance(mContext).isJieLiDevice()
或者
VPOperateManager.getInstance().isJLDevice()
```

当设备芯片平台为杰理时，有以下功能需要通过杰理SDK实现（维亿魄手表SDK也集成了杰理SDK）：

1. 照片表盘传输（只传输表盘照片和预览照片，不包含表盘元素设置）
2. 市场表盘传输
3. OTA升级

注：**操作这些功能的前提是需先进行杰理设备认证，App启动后，只需完成一次杰理设备认证即可。**

完成杰理设备认证需先打开杰理服务通知，再进行设备认证。

#### 打开杰理服务通知

###### 示例代码

```java
private void openJLNotify() {
    VPOperateManager.getInstance().openJLDataNotify(new BleNotifyResponse() {
        @Override
        public void onNotify(UUID service, UUID character, byte[] value) {

        }

        @Override
        public void onResponse(int code) {
            tvOpenInfo.setText("已开启通知");
            VPOperateManager.getInstance().changeMTU(247, new IMtuChangeListener() {
                @Override
                public void onChangeMtuLength(int cmdLength) {

                }
            });

        }
    });
}
```



#### 开始杰理设备认证

###### 示例代码

```java
private void startDeviceAuth() {
    VPOperateManager.getInstance().startJLDeviceAuth(new RcspAuthResponse() {
        @Override
        public void onRcspAuthStart() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loadingDialog.showNoTips();
                    tvAuthInfo.setText("开始设备认证");
                }
            });
        }

        @Override
        public void onRcspAuthSuccess() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loadingDialog.disMissDialog();
                    tvAuthInfo.setText("设备认证已通过");
                }
            });
        }

        @Override
        public void onRcspAuthFailed() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loadingDialog.disMissDialog();
                    tvAuthInfo.setText("设备认证未通过");
                }
            });
        }
    });
}
```





## 打开杰理文件系统

当设备芯片平台为杰理时，**每次操作以下功能实现之前需先操作打开杰理文件系统**：

1. 照片表盘传输（只传输表盘照片和预览照片，不包含表盘元素设置）
2. 市场表盘传输
3. OTA升级

#### 前提

需先完成【[杰理设备认证](#杰理设备认证)】，完成认证后，方可打开杰理文件系统

###### 示例代码

```java
private void getJLFileSystem() {
        //杰理文件系统
        VPOperateManager.getInstance().listJLWatchList(new JLWatchFaceManager.OnWatchDialInfoGetListener() {
            @Override
            public void onGettingWatchDialInfo() {
                //获取表盘信息中... 此时请勿做其他蓝牙操作
                loadingDialog.showNoTips();//弹出加载框，如需要用户自己实现
            }

            @Override
            public void onWatchDialInfoGetStart() {
                //开始获取手表表盘信息
                loadingDialog.showNoTips();//弹出加载框，如需要用户自己实现
            }

            @Override
            public void onWatchDialInfoGetComplete() {
                //获取表盘信息流程完成
                loadingDialog.disMissDialog();//关闭加载框，如需要用户自己实现
            }

            @Override
            public void onWatchDialInfoGetSuccess(List<FatFile> systemFatFiles, List<FatFile> serverFatFiles, FatFile picFatFile) {
                //获取杰理平台的表盘信息成功
                StringBuilder sb = new StringBuilder("杰理表盘系统更新=============================Start");
                sb.append("\t\t\t\n").append("[照片表盘] picFatFile = ").append(picFatFile == null ? "NULL" : picFatFile.getPath());
                for (FatFile serverFatFile : serverFatFiles) {
                    sb.append("\t\t\t\n").append("[服务器表盘] serverFatFile = ").append(serverFatFile == null ? "NULL" : serverFatFile.getPath());
                }
                for (FatFile systemFatFile : systemFatFiles) {
                    sb.append("\t\t\t\n").append("[系统表盘] systemFatFile = ")
                            .append(systemFatFile == null ? "NULL" : systemFatFile.getPath());
                }
                sb.append("\t\t\t\n").append("[当前的服务器表盘] serverFatFile = ")
                        .append(serverFatFiles.isEmpty() ? "【还未设置】" : serverFatFiles.get(0).getPath())
                        .append("\n")
                        .append("杰理表盘系统更新=============================End");
                Log.e(TAG, sb.toString());
                tvFileSystemInfo.setText(sb.toString());
                for (FatFile systemFatFile : systemFatFiles) {
                    Logger.t(TAG).e("系统表盘--->" + systemFatFile.toString());

                }
                for (FatFile serverFatFile : serverFatFiles) {
                    Logger.t(TAG).e("服务器表盘--->" + serverFatFile.toString());
                }
                Logger.t(TAG).e("照片表盘--->" + picFatFile.toString());
                loadingDialog.disMissDialog();
            }

            @Override
            public void onWatchDialInfoGetFailed(BaseError error) {
                //获取表盘信息失败
                tvFileSystemInfo.setText("获取文件系统列表-失败:\n" + error.toString());
                loadingDialog.disMissDialog();
            }
        });
    }
```

文件系统获取监听

```java
public interface OnWatchDialInfoGetListener {

    /**
     * 正在获取表盘信息
     * （一般在还未获取完成时再次调用则会回调该方法）
     */
    void onGettingWatchDialInfo();

    /**
     * 开始获取表盘信息
     */
    void onWatchDialInfoGetStart();

    /**
     * 获取表盘信息完成
     */
    void onWatchDialInfoGetComplete();

    /**
     * 获取手表表盘信息成功
     *
     * @param systemFatFiles 系统表盘
     * @param serverFatFiles 服务器表盘
     * @param picFatFile     照片表盘
     */
    void onWatchDialInfoGetSuccess(List<FatFile> systemFatFiles, List<FatFile> serverFatFiles, FatFile picFatFile);

    /**
     * 获取表盘失败
     */
    void onWatchDialInfoGetFailed(BaseError error);
}
```

### 



## 表盘功能

#### 前提

设备需支持屏幕样式读取

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportScreenStyle
```

表盘所有指令均需设备支持屏幕样式读取之后才可下发

#### 读取屏幕样式-readScreenStyle

获取当前屏幕的表盘风格和表盘下标。

###### 接口

```
readScreenStyle(bleWriteResponse, screenStyleListener)
```

###### 参数解释

| 参数名              | 类型                 | 备注                          |
| ------------------- | -------------------- | ----------------------------- |
| bleWriteResponse    | IBleWriteResponse    | 写入操作的监听                |
| screenStyleListener | IScreenStyleListener | 屏幕样式的监听,返回操作的状态 |

###### 返回数据

**IScreenStyleListener**

```kotlin
/**
 * 屏幕样式设置的回调
 *
 * @param screenStyleData 屏幕样式的数据
 */
fun onScreenStyleDataChange(screenStyleData:ScreenStyleData);
```

**ScreenStyleData**

| 变量        | 类型         | 备注                                                         |
| ----------- | ------------ | ------------------------------------------------------------ |
| status      | EScreenStyle | 操作状态                                                     |
| screenIndex | Int          | 表盘下标  默认表盘从0开始,最多七个默认表盘。 表盘市场以及自定义表盘都是从1开始 |
| screenType  | EUIFromType  | * 表盘风格 * 0x00 设备默认表盘 * 0x01 表盘市场(需设备支持) * 0x02 自定义表盘(需设备支持) |

**EScreenStyle**

| 变量            | 备注     |
| --------------- | -------- |
| SETTING_SUCCESS | 设置成功 |
| SETTING_FAIL    | 设置失败 |
| READ_SUCCESS    | 读取成功 |
| READ_FAIL       | 读取失败 |
| UNKONW          | 未知状态 |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().readScreenStyle({

}, object : IScreenStyleListener {
    override fun onScreenStyleDataChange(screenStyleData: ScreenStyleData?) {

    }
}
)
```



#### 设置屏幕样式-settingScreenStyle

设置当前设备屏幕的表盘风格和表盘下标。

###### 接口

设置默认表盘的下标

```kotlin
settingScreenStyle(IBleWriteResponse bleWriteResponse, IScreenStyleListener screenStyleListener, int style)
```

  设置当前设备屏幕的表盘风格和表盘下标

```
settingScreenStyle(IBleWriteResponse bleWriteResponse, IScreenStyleListener screenStyleListener, int style, EUIFromType uiFromType)
```

###### 参数解释

| 参数名              | 类型                 | 备注                          |
| ------------------- | -------------------- | ----------------------------- |
| bleWriteResponse    | IBleWriteResponse    | 写入操作的监听                |
| screenStyleListener | IScreenStyleListener | 屏幕样式的监听,返回操作的状态 |
| style               | Int                  | 表盘的下标                    |
| uiFromType          | EUIFromType          | 表盘类型                      |

**EUIFromType**

| 参数名  | 备注               |
| ------- | ------------------ |
| DEFAULT | 手表自带的表盘     |
| CUSTOM  | 自定义可编辑的表盘 |
| SERVER  | 服务器的表盘       |
| ...     | 其余类型无需关注   |

###### 返回数据

**IScreenStyleListener**  同【[读取屏幕样式-readScreenStyle](#读取屏幕样式-readScreenStyle)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
val uiFromType = EUIFromType.DEFAULT
val style = 2
VPOperateManager.getInstance().settingScreenStyle(
    {
        if (it != Code.REQUEST_SUCCESS) {
//                    Log.e("Test", "write cmd failed")
        }
    }, screenStyleListener, style, uiFromType
)
```



### 本地表盘

###### 前提

先获取本地表盘数量，本地表盘数量获取方式

```
val defaultUiCount = SpUtil.getInt(applicationContext, SputilVari.COUNT_SCREEN_STYLE_TYPE, 1)
```

defaultUiCount>1才可以设置本地表盘

###### 接口

调用【[设置屏幕样式-settingScreenStyle](#设置屏幕样式-settingScreenStyle)】方法设置，uiFromType = EUIFromType.DEFAULT，style = 0 -（defaultUiCount - 1）

###### 示例代码

```kotlin
//kotlin code
val uiFromType = EUIFromType.DEFAULT
val style = 2
VPOperateManager.getInstance().settingScreenStyle(
    {
        if (it != Code.REQUEST_SUCCESS) {
//                    Log.e("Test", "write cmd failed")
        }
    }, screenStyleListener, style, uiFromType
)
```



### 服务器表盘

#### 前提

1.设备UI传输方式为2；
2.服务器表盘数量大于0.

```kotlin
val bigTranType = VpSpGetUtil.getVpSpVariInstance(applicactionContext).bigTranType
val serverUICount = VpSpGetUtil.getVpSpVariInstance(applicactionContext).watchuiServer
var isSupport = (bigTranType == 2 && serverUICount > 0)
```

**注意⚠️ **：表盘传输需要增加一个异常保护场景：手表电量很低时，如果发起表盘传输，在传输过程中手表可能会因低电关机，重新充电后，表盘会变黑。 我们建议每次传输前，先读取一遍手表当前电量，如果电量状态为低电，则禁止传输。

#### 流程

设置来自服务器表盘UI的步骤大致分为以下几步:

>第1步.判断是否支持表盘市场
>第2步.获取基本信息
>第3步.获取支持的服务器UI列表
>第4步.下载对应的UI文件
>第5步.设置UI

#### 类名

注：**该功能操作使用的类名与前面类名不一样**

```kotlin
val mUiUpdateUtil = UiUpdateUtil.getInstance();
val uiUpdateCheckOprate = UiServerHttpUtil();
```

#### 第1步.判断是否支持表盘市场

```kotlin
//支持服务器表盘
if (mUiUpdateUtil.isSupportChangeServerUi()) {
    mUiUpdateUtil.init(context)
} else {
//不支持服务器表盘
    
}
```

#### 第2步.获取基本信息

###### 类名

UiUpdateUtil

###### 接口

```
getServerWatchUiInfo(uiBaseInfoFormServerListener)
```

###### 参数解释

| 参数名                       | 类型                          | 备注                 |
| ---------------------------- | ----------------------------- | -------------------- |
| uiBaseInfoFormServerListener | IUIBaseInfoFormServerListener | 获取基本的UI信息回调 |

###### 返回数据

**IUIBaseInfoFormServerListener**

```kotlin
/**
 * 返回ui基本信息-服务器，
 *
 * @param uiDataServer ui基本信息-服务器的ui
 */
fun onBaseUiInfoFormServer(uiDataServer:UIDataServer);
```

**UIDataServer**

| 变量               | 类型 | 备注                           |
| ------------------ | ---- | ------------------------------ |
| useType            | Int  | 数据使用类型                   |
| oprateType         | Int  | 操作类型                       |
| oprateState        | Int  | 操作状态                       |
| dataReceiveAddress | Int  | UI数据的接收起始地址           |
| dataCanSendLength  | Int  | 可接收的数据长度               |
| binDataType        | Int  | 文件类型，请求服务器要传的字段 |
| deviceAialShape    | Int  | 屏幕类型，请求服务器要传的字段 |
| imgCrcId           | Int  | 表盘CRC校验值                  |
| dataFileLength     | Long | 要发送的文件长度               |
| packageIndex       | Int  | 第几包                         |

###### 示例代码

```kotlin
UiUpdateUtil.getInstance().getServerWatchUiInfo { uiDataServer ->
    //"2.服务器的表盘基本信息 uiDataServer:$uiDataServer"
}
```



#### 第3步.获取支持的服务器UI列表

###### 类名

UiServerHttpUtil

###### 接口

```kotlin
getThemeInfo(uiDataServer, deviceNumber, deviceTestVersion, appPackName, appVersion):List<TUiTheme>
```

注：**此接口为网络请求，不能运行在主线程中**

###### 参数解释

| 参数名            | 类型         | 备注                 |
| ----------------- | ------------ | -------------------- |
| uiDataServer      | UIDataServer | 服务器的表盘基本信息 |
| deviceNumber      | String       | 设备编号             |
| deviceTestVersion | String       | 设备测试版本         |
| appPackName       | String       | app包名              |
| appVersion        | String       | app版本              |

其中，deviceNumber在【[连接设备确认密码时](#验证密码操作)】会返回，返回的类名为PwdData，字段为deviceNumber，deviceTestVersion为PwdData里面的deviceTestVersion值。

###### 返回数据

**List<TUiTheme>**

**TUiTheme**

| 变量        | 类型   | 备注                 |
| ----------- | ------ | -------------------- |
| crc         | String | 服务器表盘CRC        |
| binProtocol | String | 固件（此处无需关注） |
| dialShape   | String | 表盘形状             |
| fileUrl     | String | 文件下载路径         |
| previewUrl  | String | 表盘预览图路径       |

###### 示例代码

```kotlin
Thread {
    val appPackName = "com.timaimee.watch"
    val appVersion = "3.1.9"
    val themeInfoList = uiUpdateCheckOprate.getThemeInfo(
        mUiDataServer,
        deviceNumber,
        deviceTestVersion,
        appPackName,
        appVersion
    )
    //拿到themeInfoList 页面做展示
    
}.start()
```



#### 第4步.下载对应的UI文件

###### 类名

UiServerHttpUtil

###### 接口

```
downloadFile(downUrl, fileSave, onDownLoadListener)
```

注：**此接口为网络请求，不能运行在主线程中**

###### 参数解释

| 参数名             | 类型               | 备注                                     |
| ------------------ | ------------------ | ---------------------------------------- |
| downUrl            | String             | 下载的表盘文件链接（第3步返回的fileUrl） |
| fileSave           | String             | 保存的本地路径                           |
| onDownLoadListener | OnDownLoadListener | 下载回调                                 |

###### 返回数据

OnDownLoadListener

```kotlin
/**
 * 返回下载固件进度值,范围[0-1]
 * @param progress
 */
fun onProgress(progress:Float);

/**
 * 下载结束
 */
fun onFinish();
```

###### 示例代码

```kotlin
Thread {
    uiUpdateCheckOprate.downloadFile(
        fileUrl,
        fileSave,
        object : OnDownLoadListener {
            override fun onProgress(progress: Float) {
                Logger.t(TAG).i("下载进度:$progress")
            }

            override fun onFinish() {
                Logger.t(TAG).i("下载完成")
            }
        })
}.start()
```



#### 第5步.设置UI

注：**设置服务器表盘需注意设备是什么平台，杰理平台需单独走杰理的设置UI流程**

##### 非杰理平台设置UI

###### 类名

UiUpdateUtil

###### 接口

```
startSetUiStream(euiFromType, inputStream, uiUpdateListener) 
```

###### 参数解释

| 参数名           | 类型              | 备注                                  |
| ---------------- | ----------------- | ------------------------------------- |
| euiFromType      | EUIFromType       | UI类型 此处默认为：EUIFromType.SERVER |
| inputStream      | InputStream       | 表盘文件输入流                        |
| uiUpdateListener | IUiUpdateListener | UI升级回调                            |

###### 返回数据

**IUiUpdateListener**

```kotlin
/**
 * UI升级开始回调
 */
fun onUiUpdateStart()

/**
 * 开始UI擦除
 * @param sumCount 擦除总大小
 */
fun onStartClearCache(sumCount: Int)

/**
 * UI擦除进度回调
 * @param currentCount  当前擦除数
 * @param sumCount  擦除总大小
 * @param progress  擦除进度
 */
fun onClearCacheProgress(currentCount: Int, sumCount: Int, progress: Int)

/**
 * UI擦除完成
 */
fun onFinishClearCache()

/**
 * UI升级进度
 * @param currentBlock 当前包
 * @param sumBlock  总包
 * @param progress  升级进度
 */
fun onUiUpdateProgress(currentBlock: Int, sumBlock: Int, progress: Int)

/**
 * UI升级成功
 */
fun onUiUpdateSuccess()

/**
 * UI升级失败
 * @param eUiUpdateError 升级失败原因
 */
fun onUiUpdateFail(eUiUpdateError: EUiUpdateError?)
```

**EUiUpdateError**

| 变量                    | 备注                    |
| ----------------------- | ----------------------- |
| LISTENTER_IS_NULL       | 没有设置监听            |
| NEED_READ_BASE_INFO     | 没有先执行读取表盘信息  |
| FILE_UNEXIST            | 文件不存在              |
| LOW_BATTERY             | 电量过低                |
| INTO_UPDATE_MODE_FAIL   | 进入UI模式失败          |
| FILE_LENGTH_NOT_4_POWER | 文件没有4字节对齐       |
| CHECK_CRC_FAIL          | crc校验失败             |
| APP_CRC_SAME_DEVICE_CRC | app的CRC跟设备的CRC一致 |

注：当要传输的表盘CRC跟设备的CRC一致时，无需走服务器表盘传输逻辑，可以直接通过【[设置屏幕样式](#设置屏幕样式-settingScreenStyle)】接口直接设置服务器表盘。

###### 示例代码

```kotlin
al mUritempFile = Uri.fromFile(mUpdatefile)
val inputStream: InputStream =
    getContentResolver().openInputStream(mUritempFile)

/**
 * 升级ui步骤：开始升级-清除缓存数据-发送UI数据-结束发送
 */
UiUpdateUtil.getInstance().startSetUiStream(
    EUIFromType.SERVER,
    inputStream, object : IUiUpdateListener {
        override fun onUiUpdateStart() {
        }

        override fun onStartClearCache(sumCount: Int) {
        }

        override fun onClearCacheProgress(
            currentCount: Int,
            sumCount: Int,
            progress: Int
        ) {
        }

        override fun onFinishClearCache() {
        }

        override fun onUiUpdateProgress(
            currentBlock: Int,
            sumBlock: Int,
            progress: Int
        ) {
        }

        override fun onUiUpdateSuccess() {
        }

        override fun onUiUpdateFail(eUiUpdateError: EUiUpdateError?) {
        }

    }
)
```

##### 杰理平台设置UI

###### 前提

需设备为杰理设备且已完成【[打开杰理文件系统](#打开杰理文件系统)】

###### 接口	

```
VPOperateManager.getInstance().setJLWatchDial(localServerDialPath, listener)
```

###### 参数解释

| 参数名              | 类型                                   | 描述                   |
| ------------------- | -------------------------------------- | ---------------------- |
| localServerDialPath | String                                 |                        |
| listener            | JLWatchHolder.OnSetJLWatchDialListener | 杰理照片表盘的传输监听 |

###### 返回数据

OnSetJLWatchDialListener ： 杰理服务器表盘传输监听

```java
/**
     * 传输市场表盘的监听
     */
    public interface OnSetJLWatchDialListener {
        /**
         * 开始传输表盘
         */
        void onStart();

        /**
         * 表盘传输进度
         *
         * @param progress 进度[0-100]
         */
        void onProgress(int progress);

        /**
         * 表盘传输完成
         *
         * @param watchPath 表盘在杰理文件系统中的路径 e.g /WATCH088
         */
        void onComplete(String watchPath);

        /**
         * 表盘传输失败
         *
         * @param code     失败code
         * @param errorMsg 失败原因
         */
        void onFiled(int code, String errorMsg);
    }
```





### 照片表盘

#### 前提

设备需支持照片表盘

**注意⚠️ **：表盘传输需要增加一个异常保护场景：手表电量很低时，如果发起表盘传输，在传输过程中手表可能会因低电关机，重新充电后，表盘会变黑。 我们建议每次传输前，先读取一遍手表当前电量，如果电量状态为低电，则禁止传输。

#### 流程

>第1步.判断是否支持照片表盘
>第2步.读取基本信息
>第3步.选中元素及元素对应的方位
>第4步.背景使用自选图片

#### 类名

**UiUpdateUtil**

#### 第1步.判断是否支持照片表盘

```kotlin
if (mUiUpdateUtil.isSupportChangeCustomUi()) {
  	//支持自定义表盘
    mUiUpdateUtil.init(context);
} else {
	//不支持自定义表盘
 	
}
```

#### 第2步.读取基本信息

###### 接口

```
getCustomWatchUiInfo( uiBaseInfoFormCustomListener)
```

###### 参数解释

| 参数名                       | 类型                          | 备注                     |
| ---------------------------- | ----------------------------- | ------------------------ |
| uiBaseInfoFormCustomListener | IUIBaseInfoFormCustomListener | 读取照片表盘基本信息回调 |

###### 返回数据

**IUIBaseInfoFormCustomListener**

```kotlin
/**
 * 返回ui基本信息-自定义
 *
 * @param uiDataCustom ui基本信息-自定义ui
 */
fun onBaseUiInfoFormCustom(uiDataCustom:UIDataCustom);
```

**UIDataCustom**

| 变量               | 类型                    | 备注                     |
| ------------------ | ----------------------- | ------------------------ |
| dataReceiveAddress | Int                     | UI数据的接收起始地址     |
| dataCanSendLength  | Int                     | 可接收的数据长度         |
| fileLength         | Long                    | 要发送的文件长度         |
| customUIType       | EWatchUIType            | 设备屏幕类型             |
| isDefalutUI        | Boolean                 | 是否是自定义中的默认表盘 |
| timePosition       | EWatchUIElementPosition | 元素的位置               |
| upTimeType         | EWatchUIElementType     | 时间上方的元素类型       |
| downTimeType       | EWatchUIElementType     | 时间下方的元素类型       |
| color888           | Int                     | 字体的显示颜色           |
| crc                | Int                     | 表盘的crc值              |
| packageIndex       | Int                     | 第几包，从1开始          |

###### 示例代码

```kotlin
mUiUpdateUtil.getCustomWatchUiInfo(IUIBaseInfoFormCustomListener { uiDataCustom ->
	
})
```



#### 第3步.选中元素及元素对应的方位

###### 接口

```
setCustomWacthUi(UICustomSetData uiCustomSetData, final IUIBaseInfoFormCustomListener uiBaseInfoFormCustomListener)
```



###### 参数解释

| 参数名                       | 类型                          | 备注             |
| ---------------------------- | ----------------------------- | ---------------- |
| uiCustomSetData              | UICustomSetData               | 照片表盘设置     |
| uiBaseInfoFormCustomListener | IUIBaseInfoFormCustomListener | 照片表盘设置回调 |

**UICustomSetData**

| 参数名imePosition | 类型EWatchUIElementPosition | 备注元素的位置     |
| ----------------- | --------------------------- | ------------------ |
| timePosition      | EWatchUIElementPosition     | 元素的位置         |
| upTimeType        | EWatchUIElementType         | 时间上方的元素类型 |
| downTimeType      | EWatchUIElementType         | 时间下方的元素类型 |
| color888          | Int                         | 字体的显示颜色     |
| isDefalutUI       | Boolean                     | 是否是默认的照片   |

通过查询接口返回customUIType来获取设备的WatchUIType，可以知道设备支持的元素位置、默认图片、照片比例等信息。

###### 返回数据

**IUIBaseInfoFormCustomListener**

```kotlin
/**
 * 返回ui基本信息-自定义
 *
 * @param uiDataCustom ui基本信息-自定义ui
 */
fun onBaseUiInfoFormCustom(uiDataCustom:UIDataCustom);
```

###### 示例代码

```kotlin
val timePosition: EWatchUIElementPosition = EWatchUIElementPosition.LEFT_TOP
val upTimeType: EWatchUIElementType = EWatchUIElementType.HEART
val downTimeType: EWatchUIElementType = EWatchUIElementType.STEP
val fontColor: Int = 0xffffff
val uiCustomSetData =
    UICustomSetData(isDefalutUI, timePosition, upTimeType, downTimeType, fontColor)
UiUpdateUtil.getInstance().setCustomWacthUi(uiCustomSetData,
    IUIBaseInfoFormCustomListener { uiDataCustom ->
        val watchColor = uiDataCustom.color888
        val hexColor = ColorUtil.intColorToHexStr(watchColor)
        /**
         * app上颜色跟设备的颜色虽然是同一个颜色值，但是显示上会有差别
         * 因为App上可以显示RCG_888,设备只能显示RGB_565
         * 所以为了显示效果，最好是自己做一个映射表，
         * 比如app上的A1和设备上的A2颜色相近,那么在app上显示A1颜色，下发给设备的是A2颜色。
         */
    })
```

#### 第4步.背景使用自选图片

##### 非杰理平台设置

###### 接口

通过查询接口返回customUIType来获取设备的WatchUIType，可以知道设备支持的元素位置、默认图片、照片宽高等信息

注：选择的图片裁剪宽高需与设备基本信息返回的图片宽高一致。

```
startSetUiStream(euiFromType, inputStream, uiUpdateListener) 
```

###### 参数解释

| 参数名           | 类型              | 备注                                  |
| ---------------- | ----------------- | ------------------------------------- |
| euiFromType      | EUIFromType       | UI类型 此处默认为：EUIFromType.CUSTOM |
| inputStream      | InputStream       | 表盘文件输入流                        |
| uiUpdateListener | IUiUpdateListener | UI升级回调                            |

###### 返回数据

**IUiUpdateListener**

同【[服务器表盘-设置Ui](#第5步.设置UI)】返回一致

###### 示例代码

```kotlin
inputStream = resources.assets.open(fileName)
val bmp = BitmapFactory.decodeStream(inputStream) //原图
val sendInputStream: InputStream =
    mWatchUIType.getSendInputStream(context, bmp)
UiUpdateUtil.getInstance().startSetUiStream(
    EUIFromType.CUSTOM,
    sendInputStream,
    object : IUiUpdateListener {
        override fun onUiUpdateStart() {
        }

        override fun onStartClearCache(sumCount: Int) {
        }

        override fun onClearCacheProgress(
            currentCount: Int,
            sumCount: Int,
            progress: Int
        ) {
        }

        override fun onFinishClearCache() {
        }

        override fun onUiUpdateProgress(
            currentBlock: Int,
            sumBlock: Int,
            progress: Int
        ) {
        }

        override fun onUiUpdateSuccess() {
        }

        override fun onUiUpdateFail(eUiUpdateError: EUiUpdateError) {
        }
    })
```



##### 杰理平台设置

###### 前提

需设备为杰理设备且已完成【[打开杰理文件系统](#打开杰理文件系统)】

###### 接口	

```
VPOperateManager.getInstance().setJLWatchPhotoDial(dialPhotoPath, listener)
```

###### 参数解释

| 参数名        | 类型                                         | 描述                                                         |
| ------------- | -------------------------------------------- | ------------------------------------------------------------ |
| dialPhotoPath | String                                       | 裁剪好尺寸的照片文件路径。（建议保存在固定的文件夹目录下。且裁剪的尺寸保持和当前的表盘尺寸一致，否则将无法传输 如 240x280的表盘则改图片需要宽高为240x280的尺寸） |
| listener      | JLWatchFaceManager.JLTransferPicDialListener | 杰理照片表盘的传输监听                                       |

###### 返回数据

JLTransferPicDialListener ： 杰理照片表盘传输监听

```java
/**
 * 杰理照片表盘传输监听
 */
public interface JLTransferPicDialListener {
    /**
     * 开始传输照片表盘
     */
    void onJLTransferPicDialStart();

    /**
     * 表盘传输进度监听
     *
     * @param progress 进度[0-100]
     */
    void onTransferPicDialProgress(int progress);

    /**
     * 预览图传输完成,该方法可以不用关心
     */
    void onScaleBGPFileTransferComplete();

    /**
     * 表盘照片大图传输完成,该方法可以不用关心
     */
    void onBigBGPFileTransferComplete();

    /**
     * 照片表盘传输完成【传输时会先传输预览图再传输表盘大图】
     */
    void onTransferComplete();

    /**
     * 照片表盘传输异常
     *
     * @param code     异常代码
     * @param errorMsg 错误原因
     */
    void onTransferError(int code, String errorMsg);
}
```

###### 示例代码

```java
private void setPhotoDial() {
    String dialPhotoPath = "/storage/emulated/0/Android/data/com.timaimee.vpdemo/files/hband/jlDail/20230413093755.png";
    tvDialInfo.setText(dialPhotoPath);
    VPOperateManager.getInstance().setJLWatchPhotoDial(dialPhotoPath, new JLWatchFaceManager.JLTransferPicDialListener() {
        @Override
        public void onJLTransferPicDialStart() {
            tvDialInfo.setText("开始传输照片表盘");
            Logger.t(TAG).e("【杰理表盘传输】onJLTransferPicDialStart--->" + Thread.currentThread().toString());
        }

        @Override
        public void onTransferPicDialProgress(int progress) {
            Logger.t(TAG).e("【杰理表盘传输】--->progress = " + progress + " : Thread = " + Thread.currentThread().toString());
            pbPhotoDial.setProgress(progress);
            tvDialProgress.setText(progress + " %");
            tvDialInfo.setText("表盘文件传输中");
        }

        @Override
        public void onScaleBGPFileTransferComplete() {
            Logger.t(TAG).e("【杰理表盘传输】--->缩略图传输完成" + " : Thread = " + Thread.currentThread().toString());
            tvDialInfo.setText("表盘缩略图传输完成");
        }

        @Override
        public void onBigBGPFileTransferComplete() {
            Logger.t(TAG).e("【杰理表盘传输】--->大图传输完成" + " : Thread = " + Thread.currentThread().toString());
            tvDialInfo.setText("表盘大图传输完成");
        }

        @Override
        public void onTransferComplete() {
            Logger.t(TAG).e("【杰理表盘传输】--->表盘传输完成" + " : Thread = " + Thread.currentThread().toString());
            tvDialInfo.setText("照片表盘传输成功");
        }

        @Override
        public void onTransferError(int code, String errorMsg) {
            Logger.t(TAG).e("【杰理表盘传输】--->表盘传输失败 code = " + code + ", errorMsg = " + errorMsg + " : Thread = " + Thread.currentThread().toString());
            tvDialInfo.setText("照片表盘传输失败，code = " + code + " , errorMsg = " + errorMsg);
        }
    });
}
```





## 查找设备功能

#### 前提

设备需支持手机查找设备功能，该功能所有接口均需设备支持才可调用，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportFindDeviceByPhone
```

#### 手机主动开始查找设备-startFindDeviceByPhone

###### 接口

```
startFindDeviceByPhone(bleWriteResponse, findDevicelistener)
```

###### 参数解释

| 参数名             | 类型                 | 备注           |
| ------------------ | -------------------- | -------------- |
| bleWriteResponse   | IBleWriteResponseInt | 写入操作的监听 |
| findDevicelistener | IFindDevicelistener  | 查找设备监听   |

###### 返回数据

**IFindDevicelistener**

```kotlin
/**
 * 不支持通过手机找
 */
fun unSupportFindDeviceByPhone()
/**
 * 设备已经被找到
 */
fun findedDevice()
/**
 * 查找超时
 */
fun unFindDevice()
/**
 * 设备正在震动亮屏，处于查找状态中
 */
fun findingDevice()
```

###### 示例代码

```kotlin
//        kotlin code
        if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportFindDevice){
            return
        }
        VPOperateManager.getInstance().startFindDeviceByPhone({

        },object :IFindDevicelistener{
            override fun unSupportFindDeviceByPhone() {
            }

            override fun findedDevice() {
            }

            override fun unFindDevice() {
            }

            override fun findingDevice() {
            }
        })
```



#### 手机停止查找设备-stopFindDeviceByPhone

###### 接口

```
stopFindDeviceByPhone(bleWriteResponse, findDevicelistener)
```

###### 参数解释

同【[手机主动开始查找设备-startFindDeviceByPhone](#手机主动开始查找设备-startFindDeviceByPhone)】参数一致

###### 返回数据

同【[手机主动开始查找设备-startFindDeviceByPhone](#手机主动开始查找设备-startFindDeviceByPhone)】返回数据

###### 示例代码

```kotlin
//        kotlin code
        if (!VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportFindDevice){
            return
        }
        VPOperateManager.getInstance().stopFindDeviceByPhone({

        },object :IFindDevicelistener{
            override fun unSupportFindDeviceByPhone() {
            }

            override fun findedDevice() {
            }

            override fun unFindDevice() {
            }

            override fun findingDevice() {
            }
        })
```






## 消息通知

当设备调用密码校验时会触发社交消息功能状态的上报回调 请参考[ 验证密码操作](\#验证密码操作)


消息通知功能主要包括

1. 消息通知开关状态的读取和设置
2. 发送消息通知

### 消息通知开关状态的读取和设置

#### 消息通知开关状态读取

```
VPOperateManager.getInstance().readSocialMsg(writeResponse, listener)
```

| 参数名        | 类型                   | 备注                     |
| ------------- | ---------------------- | ------------------------ |
| writeResponse | IBleWriteResponse      | 写入操作的监听           |
| listener      | ISocialMsgDataListener | 消息通知开关状的回调监听 |

#### 或者通过以下方法获取SDK缓存的消息开关状态

```
VPOperateManager.getInstance().getFunctionSocailMsgData()
```

此方法会返回消息通知的开关状态FunctionSocailMsgData，如果此方法获取的实体为null，请调用readSocialMsg方法。

#### 消息通知开关状态设置

```
 VPOperateManager.getInstance().settingSocialMsg(writeResponse, listener, socailMsgData);
```

| 参数名        | 类型                   | 备注                     |
| ------------- | ---------------------- | ------------------------ |
| writeResponse | IBleWriteResponse      | 写入操作的监听           |
| listener      | ISocialMsgDataListener | 消息通知开关状的回调监听 |
| socailMsgData | FunctionSocailMsgData  | 需要设置的开关状态       |

#### 开关状态和监听回调

ISocialMsgDataListener：消息通知开关状态改变监听，当读取或设置时该监听会被调用。**注意：部分手表可能支持的社交消息类型小于17种，则该方法不会被回调**

```
/**
 * 社交消息状态监听
 */
public interface ISocialMsgDataListener extends IListener {
    /**
     * 社交消息状态改变监听，第一包
     * 注意：部分手表可能支持的社交消息类型小于17种，则
     *
     * @param socailMsgData 社交消息开关
     */
    void onSocialMsgSupportDataChange(FunctionSocailMsgData socailMsgData);

    /**
     * 社交消息状态改变监听，第一包
     * 注意：部分手表可能支持的社交消息类型小于17种，则该方法不会被回调
     *
     * @param socailMsgData 社交消息开关
     */
    void onSocialMsgSupportDataChange2(FunctionSocailMsgData socailMsgData);
}
```

FunctionSocailMsgData：消息通知状态

| 成员名        | 类型            | 描述             |
| ------------- | --------------- | ---------------- |
| phone         | EFunctionStatus | 电话             |
| msg           | EFunctionStatus | 短信             |
| wechat        | EFunctionStatus | 微信             |
| qq            | EFunctionStatus | QQ               |
| sina          | EFunctionStatus | 新浪             |
| facebook      | EFunctionStatus | Facebook         |
| twitter       | EFunctionStatus | X(原推特twitter) |
| flickr        | EFunctionStatus | Flickr           |
| Linkin        | EFunctionStatus | 领克 Linkin      |
| whats         | EFunctionStatus | Whats            |
| line          | EFunctionStatus | Line             |
| instagram     | EFunctionStatus | Instagram        |
| snapchat      | EFunctionStatus | Snapchat         |
| skype         | EFunctionStatus | Skype            |
| gmail         | EFunctionStatus | Gmail            |
| dingding      | EFunctionStatus | 钉钉 dingding    |
| wxWork        | EFunctionStatus | 企业微信 wxWork  |
| tikTok        | EFunctionStatus | 抖音 TikTok      |
| telegram      | EFunctionStatus | Telegram         |
| connected2_me | EFunctionStatus | Connected2Me     |
| kakaoTalk     | EFunctionStatus | KakaoTalk        |
| messenger     | EFunctionStatus | Messenger        |
| other         | EFunctionStatus | 其他消息         |
| shieldPolice  | EFunctionStatus | 警右             |
| zalo          | EFunctionStatus | Zalo             |
| viber         | EFunctionStatus | Viber            |
| appCustomMsg  | EFunctionStatus | APP自定义消息    |
| vk            | EFunctionStatus | VK(ВКонтакте)    |
| max           | EFunctionStatus | MAX(MAKC)        |
| ok            | EFunctionStatus | OK(Одноклассники)|
| vkMessenger   | EFunctionStatus | VK Messenger     |

EFunctionStatus：功能状态（枚举类型）

| 类型          | 描述         |
| ------------- | ------------ |
| UNSUPPORT     | 该功能不支持 |
| SUPPORT       | 支持         |
| SUPPORT_OPEN  | 支持且打开   |
| SUPPORT_CLOSE | 支持且关闭   |
| UNKONW        | 未知状态     |

### 发送消息通知

消息通知分为三类消息通知

1. 手机来电消息通知
2. 手机短信消息通知
3. 社交消息通知（各类app的通知消息如微信，QQ，X(原推特)等）

#### 消息发送

```
VPOperateManager.getInstance().sendSocialMsgContent(writeResponse, contentSetting)
```

| 参数名         | 类型              | 描述           |
| -------------- | ----------------- | -------------- |
| writeResponse  | IBleWriteResponse | 写入操作的监听 |
| contentSetting | ContentSetting    | 消息内容       |

ContentSetting：消息内容 其中ESocailMsg为信息类型

```
public abstract class ContentSetting {
   /**
    * 信息推送的枚举
    */
   private ESocailMsg eSocailMsg;
  ....
```

ESocailMsg：社交消息类型枚举

```
G15MSG((byte) 0XFE), //G15项目专属，可以不用理会

/**
 * 电话
 */
PHONE((byte) 0x00),
/**
 * 短信
 */
SMS((byte) 0x01),
/**
 * 微信
 */
WECHAT((byte) 0x02),
/**
 * QQ【正式版，轻聊版，国际版】
 */
QQ((byte) 0x03),
/**
 * 新浪微博
 */
SINA((byte) 0x04),
/**
 * facebook脸谱
 */
FACEBOOK((byte) 0x05),
/**
 * X(原推特twitter)
 */
TWITTER((byte) 0x06),
/**
 * filck
 */
FLICKR((byte) 0x07),
/**
 * linkin领英
 */
LINKIN((byte) 0x08),
/**
 * whatapp
 */
WHATS((byte) 0x09),
/**
 * line
 */
LINE((byte) 0x0A),
/**
 * instagram
 */
INSTAGRAM((byte) 0x0B),
/**
 * snapchat
 */
SNAPCHAT((byte) 0x0C),
/**
 * skype
 */
SKYPE((byte) 0x0D),
/**
 * gmail邮箱
 */
GMAIL((byte) 0x0E),
/**
 * 钉钉
 */
DINGDING((byte) 0x0F),
/**
 * 企业微信
 */
WXWORK((byte) 0x10),

/**
 * 非以上的其他通知
 */
OTHER((byte) 0x11),
/**
 * com.zhiliaoapp.musically
 */
TIKTOK((byte) 0x12),
/**
 * org.telegram.messenger
 */
TELEGRAM((byte) 0x13),
/**
 * com.connected2.ozzy.c2m
 */
CONNECTED2_ME((byte) 0x14),
/**
 * kakao talk
 */
KAKAO_TALK((byte) 0x15),
/**
 * 警右
 */
SHIELD_POLICE((byte) 0x16),//专属项目不用理会
/**
 * facebook下的Messenger
 */
MESSENGER((byte) 0x17),
/**
 * Zalo
 */
ZALO((byte) 0x18),
/**
 * Viber
 */
VIBER((byte) 0x19),
/**
 * APP自定义消息
 */
APP_CUSTOM_MSG((byte) 0x1A),
/**
 * VK(ВКонтакте)
 */
VK((byte) 0x1B),
/**
 * MAX(MAKC)
 */
MAX((byte) 0x1C),
/**
 * OK(Одноклассники)
 */
OK((byte) 0x1D),
/**
 * VK Messenger
 */
VK_MESSENGER((byte) 0x1E),
```

#### 手机来电消息通知类型

手机来电消息使用的是 ContentPhoneSetting，继承自ContentSetting，如果同时传入名字跟电话，手表会显示名字，联系人姓名可以传null
ContentPhoneSetting

| 成员名             | 类型   | 备注       |
| ------------------ | ------ | ---------- |
| contactName        | String | 联系人名称 |
| contectPhoneNumber | String | 联系人号码 |

推荐使用以下构造方法

```
ContentPhoneSetting contentSetting = new ContentPhoneSetting(ESocailMsg.PHONE, "张三", "010-6635214");
```

#### 手机短信消息通知类型

手机短信消息使用的是 ContentSmsSetting，继承自ContentSetting，如果同时传入名字跟电话，手表会显示名字
ContentSmsSetting

| 成员名             | 类型   | 备注       |
| ------------------ | ------ | ---------- |
| contactName        | String | 联系人名称 |
| contectPhoneNumber | String | 联系人号码 |
| content            | String | 信息内容   |

推荐使用以下构造方法

```
ContentPhoneSetting contentSetting = new ContentSmsSetting(ESocailMsg.SMS, "李四", "010-6635214", "今天手气如何？");
```

#### 社交消息类型 

社交消息类型 使用的是 ContentSocailSetting，继承自ContentSetting

```
/**
 * @param eSocailMsg 信息的类型
 * @param title      信息的标题
 * @param content    信息的内容
 */
public ContentSocailSetting(ESocailMsg eSocailMsg, String title, String content) {
    super(eSocailMsg);
    this.title = title;
    this.content = content;
}
```





## 音乐控制

#### 前提

需设备支持音乐控制，判断条件如下：

```kotlin
val musicType ==  VpSpGetUtil.getVpSpVariInstance(applicationContext).musicType
if(musicType == 1){
    //设备支持音乐控制
}else{
    //设备不支持音乐控制
}
```

#### 设置音乐数据

需设备支持音乐控制

###### 接口

```kotlin
settingMusicData(bleWriteResponse, musicData, iMusicControlListener)
```

###### 参数解释

| 参数名                | 类型                  | 备注                   |
| --------------------- | --------------------- | ---------------------- |
| bleWriteResponse      | IBleWriteResponse     | 写入操作的监听         |
| musicData             | MusicData             | 音乐数据(歌名、开关等) |
| iMusicControlListener | IMusicControlListener | 音乐控制监听           |

**MusicData** -- 音乐数据

| 参数名          | 类型   | 备注                       |
| --------------- | ------ | -------------------------- |
| musicAppId      | String | 音乐appid                  |
| musicAlbum      | String | 音乐专辑                   |
| musicName       | String | 音乐名                     |
| singerName      | String | 歌手名                     |
| palyStatus      | Int    | 状态：1 播放状态 2暂停状态 |
| musicVoiceLevel | Int    | 音量等级[1-100]            |

###### 返回数据

**IMusicControlListener** -- 音乐控制数据的返回监听，音乐控制功能存在标志位

```kotlin
/**
 * 下一曲,请执行相关的操作
 */
fun nextMusic()

/**
 * 上一曲,请执行相关的操作
 */

fun previousMusic()

/**
 * 暂停和播放,请执行相关的操作
 */
fun pauseAndPlayMusic()

/**
 * 暂停,请执行相关的操作
 */
fun pauseMusic()

/**
 * 播放,请执行相关的操作
 */
fun playMusic()

/**
 * 调高音量请执行相关的操作
 */
fun voiceUp()

/**
 * 音量下降请执行相关的操作
 */
fun voiceDown()

/**
 * 操作成功
 */
fun oprateMusicSuccess()

/**
 * 操作失败
 */
fun oprateMusicFail()
```

###### 示例代码

```kotlin
val play = 1 //播放状态
val pause = 2 //暂停状态
val musicData = MusicData("周杰伦", "上海一九四三", "范特西", 80, play )
VPOperateManager.getInstance()
    .settingMusicData(writeResponse, musicData, object : IMusicControlListener {
        override fun oprateMusicSuccess() {
            Logger.t(OperaterActivity.TAG).i("Music-oprateMusicSuccess")
        }

        override fun oprateMusicFail() {
            Logger.t(OperaterActivity.TAG).i("Music-oprateMusicFail")
        }

        override fun nextMusic() {
            Logger.t(OperaterActivity.TAG).i("Music-nextMusic")
        }

        override fun previousMusic() {
            Logger.t(OperaterActivity.TAG).i("Music-previousMusic")
        }

        override fun pauseAndPlayMusic() {
            Logger.t(OperaterActivity.TAG).i("Music-pauseAndPlayMusic")
        }

        override fun pauseMusic() {
            Logger.t(OperaterActivity.TAG).i("Music-pauseMusic")
        }

        override fun playMusic() {
            Logger.t(OperaterActivity.TAG).i("Music-playMusic")
        }

        override fun voiceUp() {
            Logger.t(OperaterActivity.TAG).i("Music-voiceUp")
        }

        override fun voiceDown() {
            Logger.t(OperaterActivity.TAG).i("Music-voiceDown")
        }
    })
```

#### 设置设备音量

需设备支持音乐控制

###### 接口

```kotlin
settingVolume(volumeLevel,bleWriteResponse,iMusicControlListener)
```

###### 参数解释

| 参数名                | 类型                  | 备注                             |
| --------------------- | --------------------- | -------------------------------- |
| bleWriteResponse      | IBleWriteResponse     | 写入操作的监听                   |
| volumeLevel           | Int                   | 需要设置的音量值，范围是从0到100 |
| iMusicControlListener | IMusicControlListener | 音乐控制监听                     |

###### 返回数据

同【[设置音乐数据](#设置音乐数据返回)】返回数据一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().settingVolume(50,bleWriteResponse,iMusicControlListener)
```



## 蓝牙通话功能

#### 注册设备蓝牙通话功能监听-registerBTInfoListener

###### 接口 

```
registerBTInfoListener(iDeviceBTInfoListener)
```

###### 参数解释

| 参数名                | 类型                  | 备注                 |
| --------------------- | --------------------- | -------------------- |
| iDeviceBTInfoListener | IDeviceBTInfoListener | 设备蓝牙通话功能监听 |

###### 返回数据

**IDeviceBTInfoListener**

```kotlin
/**
 * 设备不支持BT（蓝牙3.0功能）,无此回调代表设备支持BT
 */
fun onDeviceBTFunctionNotSupport()

/**
 * 设备经典蓝牙设置回调
 *
 * @param btInfo       BT状态详情
 */
fun onDeviceBTInfoSettingSuccess(btInfo: BTInfo)

/**
 * 设备BT状态设置失败
 */
fun onDeviceBTInfoSettingFailed()

/**
 * 设备经典蓝牙读取回调
 *
 * @param btInfo       BT状态详情
 */
fun onDeviceBTInfoReadSuccess(btInfo: BTInfo)

/**
 * 读取设备BT状态失败
 */
fun onDeviceBTInfoReadFailed()

/**
 * 设备经典蓝牙上报回调
 *
 * @param btInfo       BT状态详情
 */
fun onDeviceBTInfoReport(btInfo: BTInfo)
```

**BTInfo**

| 变量           | 类型    | 备注                                             |
| -------------- | ------- | ------------------------------------------------ |
| status         | Int     | 设备蓝牙通话状态 0：断开， 1：连接， 2：配对中。 |
| isBTOpen       | Boolean | 设备蓝牙通话是否打开                             |
| isAutoCon      | Boolean | 设备蓝牙通话是否会自动回连                       |
| isAudioOpen    | Boolean | 多媒体音频是否打开                               |
| isHavePairInfo | Boolean | 是否有配对信息                                   |

###### 示例代码

```kotlin
//        kotlin code
        VPOperateManager.getInstance().registerBTInfoListener(object :IDeviceBTInfoListener{
            override fun onDeviceBTFunctionNotSupport() {
            }

            override fun onDeviceBTInfoSettingSuccess(btInfo: BTInfo) {
            }

            override fun onDeviceBTInfoSettingFailed() {
            }

            override fun onDeviceBTInfoReadSuccess(btInfo: BTInfo) {
            }

            override fun onDeviceBTInfoReadFailed() {
            }

            override fun onDeviceBTInfoReport(btInfo: BTInfo) {
            }

        })
```



#### 注册设备蓝牙通话连接状态监听-registerBTConnectionListener

###### 接口

```
registerBTConnectionListener(iDeviceBTConnectionListener)
```

###### 参数解释

| 参数名                      | 类型                        | 备注                     |
| --------------------------- | --------------------------- | ------------------------ |
| iDeviceBTConnectionListener | IDeviceBTConnectionListener | 设备蓝牙通话连接状态监听 |

###### 返回数据

**IDeviceBTConnectionListener**

```kotlin
/**
 * 开始连接BT
 */
fun onDeviceBTConnecting() {}

/**
 * 设备BT已连接
 */
fun onDeviceBTConnected() {}

/**
 * 设备BT已断开
 */
fun onDeviceBTDisconnected() {}

/**
 * 设备BT连接超时
 */
fun onDeviceBTConnectTimeout() {}
```

###### 示例代码

```kotlin
//        kotlin code
        VPOperateManager.getInstance().registerBTConnectionListener(object :IDeviceBTConnectionListener{
            override fun onDeviceBTConnectTimeout() {
                super.onDeviceBTConnectTimeout()
            }

            override fun onDeviceBTConnected() {
                super.onDeviceBTConnected()
            }

            override fun onDeviceBTConnecting() {
                super.onDeviceBTConnecting()
            }

            override fun onDeviceBTDisconnected() {
                super.onDeviceBTDisconnected()
            }
        })
```



#### 手动连接BT-connectBT

###### 前提

注册设备蓝牙通话功能监听后，没有onDeviceBTFunctionNotSupport回调（即设备支持BT功能）

###### 接口

```
connectBT(mac, listener)
```

###### 参数解释

| 参数名   | 类型                        | 备注                |
| -------- | --------------------------- | ------------------- |
| mac      | String                      | 要连接的设备蓝牙mac |
| listener | IDeviceBTConnectionListener | 设备连接监听回调    |

###### 返回数据

**IDeviceBTConnectionListener** 

###### 代码示例

```kotlin
//        kotlin code
        val mac = "F1:F2:F3:F4:F5"
        VPOperateManager.getInstance().connectBT(mac,object :IDeviceBTConnectionListener{
            
        })
```



#### 手动断开BT连接-disconnectBT

###### 前提

设备支持BT且已经连上了BT

###### 接口

```
disconnectBT(String mac, IDeviceBTConnectionListener listener)
```

###### 参数解释

同【[手动连接BT-connectBT](#手动连接BT-connectBT)】参数一致

###### 返回数据

同【[手动连接BT-connectBT](#手动连接BT-connectBT)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
        val mac = "F1:F2:F3:F4:F5"
        VPOperateManager.getInstance().disconnectBT(mac,object :IDeviceBTConnectionListener{

        })
```



#### 读取BT信息-readBTInfo

```
readBTInfo(bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型                  | 备注             |
| ---------------- | --------------------- | ---------------- |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听   |
| listener         | IDeviceBTInfoListener | 设备连接监听回调 |

###### 返回数据

同【[手动连接BT-connectBT](#手动连接BT-connectBT)】返回数据一致

###### 示例代码

```kotlin
//kotlin code
VPOperateManager.getInstance().readBTInfo(
    {
        if (it != Code.REQUEST_SUCCESS) {
            Log.e("Test","write cmd failed")
        }
    }, btInfoListener
)
```



#### 设置BT状态-setBTStatus

###### 前提

设备支持BT，且设备BT连接成功

###### 接口

```kotlin
setBTStatus(boolean isAutoConnect, boolean isBTOpen, boolean isAudioOpen, isClearPairInfo, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注                 |
| ---------------- | ----------------- | -------------------- |
| isAutoConnect    | Boolean           | 设备是否自动回连     |
| isBTOpen         | Boolean           | 设备BT是否开启       |
| isAudioOpen      | Boolean           | 多媒体开关是否打开   |
| isClearPairInfo  | Boolean           | 是否清除设备配对信息 |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听       |

###### 返回数据

无

###### 代码示例

```kotlin
//kotlin code
VPOperateManager.getInstance().setBTStatus(false, isBTOpen, isAudioOpen, false) {
    if (it != Code.REQUEST_SUCCESS) {
        Log.e("Test", "write cmd failed")
    }
}
```



#### 设置BT开关状态-setBTSwitchStatus

###### 前提

设备支持BT，且设备BT连接成功

###### 接口

```kotlin
setBTSwitchStatus(isBTOpen, bleWriteResponse)
```

######  参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| isBTOpen         | Boolean           | 是否打开BT     |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 返回数据

无

###### 示例代码

```kotlin
//        kotlin code
        VPOperateManager.getInstance().setBTSwitchStatus(true){
            
        }
```





## 运动功能

#### 读取运动模式数据

###### 前提

设备需支持运动模式

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportSportModel
```

###### 接口

```kotlin
readSportModelOrigin(bleWriteResponse, sportModelOriginListener)
```

###### 参数解释

| 参数名                   | 类型                      | 备注                 |
| ------------------------ | ------------------------- | -------------------- |
| bleWriteResponse         | IBleWriteResponse         | 写入操作的监听       |
| sportModelOriginListener | ISportModelOriginListener | 读取运动模式数据监听 |

###### 返回数据

**ISportModelOriginListener**

```kotlin
/**
 * 返回读取的进度
 *
 * @param progress 进度值，范围[0-1]
 */
fun onReadOriginProgress(progress: Float)

/***
 * 返回读取的细节
 *
 * @param day            数据在手表中的标志位[0=今天，1=昨天，2=前天]
 * @param date           数据的日期,格式为yyyy-mm-dd
 * @param allPackage     当天数据的总包数
 * @param currentPackage 此包的位置
 */
fun onReadOriginProgressDetail(day: Int, date: String?, allPackage: Int, currentPackage: Int)

/**
 * 运动模式原始数据[头部信息]的回调
 *
 * @param sportModelHeadData 运动模式原始数据[头部信息]
 */
fun onHeadChangeListListener(sportModelHeadData: SportModelOriginHeadData?)

/**
 * 运动模式原始类型4[头部信息]的回调，只有当手表是支持GPS运动时则会回调该接口，否则回调的是 onHeadChangeListListener接口
 *
 * @param sportModelGPSWatchOriginHeadData 运动模式类型4的原始数据[头部信息]
 */
fun onGPSWatchSportModeHeadChange(sportModelGPSWatchOriginHeadData: SportModelGPSWatchOriginHeadData?)

/**
 * 运动模式原始数据[详细信息]的回调
 *
 * @param sportModelItemDatas 运动模式原始数据[详细信息]
 */
fun onItemChangeListListener(sportModelItemDatas: List<SportModelOriginItemData?>?)

/**
 * 读取结束
 */
fun onReadOriginComplete()
```

**SportModelOriginHeadData**--运动模式的头部信息

| 变量         | 类型     | 备注                     |
| ------------ | -------- | ------------------------ |
| date         | String   | 运动日期                 |
| startTime    | TimeData | 开始时间                 |
| stopTime     | TimeData | 停止时间                 |
| sportTime    | Int      | 运动总时长               |
| stepCount    | Int      | 运动总步数               |
| sportCount   | Int      | 总运动量                 |
| kcals        | Double   | 运动消耗的千卡           |
| distance     | Double   | 运动距离                 |
| recordCount  | Int      | 总记录条数               |
| pauseCount   | Int      | 暂停次数                 |
| pauseTime    | Int      | 暂停的时长               |
| crc          | Int      | 数据校验码               |
| peisu        | Int      | 配速                     |
| oxsporttimes | Int      | 有氧运动时间             |
| averRate     | Int      | 平均心率                 |
| sportType    | Int      | 运动类型，详见ESportType |

**SportModelOriginItemData**--运动模式的详细信息

| 变量       | 类型     | 备注     |
| ---------- | -------- | -------- |
| date       | String   | 运动日期 |
| startTime  | TimeData | 开始时间 |
| minute     | Int      | 运动分钟 |
| allMinute  | Int      | 总分钟   |
| rate       | Int      | 心率     |
| stepCount  | Int      | 总步数   |
| sportCount | Int      | 总运动量 |
| distance   | Int      | 运动距离 |
| kcal       | Int      | 消耗千卡 |
| beathPause | Int      | 暂停标志 |
| crc        | Int      | 校验码   |

**SportModelGPSWatchOriginHeadData**--GPS运动模式的头部信息（仅支持GPS运动的手表回调）

| 变量            | 类型     | 备注                                                         |
| --------------- | -------- | ------------------------------------------------------------ |
| date            | String   | 运动日期                                                     |
| startTime       | TimeData | 开始精准时间                                                 |
| stopTime        | TimeData | 停止精准时间                                                 |
| sportTime       | Int      | 运动总时长(已扣除暂停时长)                                   |
| stepCount       | Int      | 总步数                                                       |
| sportCount      | Int      | 总运动量                                                     |
| distance        | Double   | 运动距离，单位 m                                             |
| calories        | Double   | 运动消耗卡路里，单位 cal                                     |
| recordCount     | Int      | 总记录条数                                                   |
| pauseCount      | Int      | 暂停次数                                                     |
| pauseTime       | Int      | 暂停的时长                                                   |
| crc             | Int      | 数据校验码                                                   |
| oxSportDuration | Int      | 有氧运动时间                                                 |
| averRate        | Int      | 平均心率                                                     |
| sportType       | Int      | 运动类型，详见 ESportType                                    |
| hasGpsInfo      | Boolean  | 是否有 GPS 信息                                              |
| dataType        | Int      | 数据展示类型：0未知；1有GPS+有步数；2有GPS+无步数；3无GPS+有步数；4无GPS+无步数 |


ESportType--运动类型枚举

```java
public enum ESportType {
    /**
     * 默认的运动
     */
    NONE(0),
    /**
     * 户外跑步
     */
    OUTDOOR_RUNNING(1),
    /**
     * 户外步行
     */
    OUTDOOR_WALK(2),
    /**
     * 室内跑步
     */
    INDOOR_RUNNING(3),
    /**
     * 室内步行
     */
    INDOOR_WALK(4),
    /**
     * 徒步
     */
    HIKE(5),
    /**
     * 踏步机
     */
    TREADMILLS(6),
    /**
     * 户外骑行
     */
    OUTDOOR_RIDING(7),
    /**
     * 室内骑行
     */
    INDOOR_RIDING(8),
    /**
     * 椭圆机
     */
    ELLIPTICAL(9),
    /**
     * 划船器
     */
    ROWING_MACHINE(10),
    /**
     * 登山
     */
    Mountaineering(11),
    /**
     * 游泳
     */
    SWIM(12),
    /**
     * 仰卧起坐
     */
    Sit_Ups(13),
    /**
     * 滑雪
     */
    SKI(14),
    /**
     * 跳绳
     */
    JUMP_ROPE(15),
    /**
     * 瑜伽
     */
    YOGA(16),
    /**
     * 乒乓球
     */
    PING_PONG(17),
    /**
     * 篮球
     */
    BASKETBALL(18),
    /**
     * 排球
     */
    VOLLEYBALL(19),
    /**
     * 足球
     */
    FOOTBALL(20),
    /**
     * 羽毛球
     */
    BADMINTON(21),
    /**
     * 网球
     */
    TENNIS(22),
    /**
     * 爬楼梯
     */
    CLIMB_STAIRS(23),
    /**
     * 健身
     */
    FITNESS(24),
    /**
     * 举重
     */
    WEIGHTLIFTING(25),
    /**
     * 潜水
     */
    DIVING(26),
    /**
     * 拳击
     */
    BOXING(27),
    /**
     * 健身球
     */
    GYM_BALL(28),
    /**
     * 深蹲训练
     */
    SQUAT_TRAINING(29),
    /**
     * 铁人三项
     */
    TRIATHLON(30),
    /**
     * 舞蹈
     */
    DANCE(31),
    /**
     * HIIT
     */
    HIIT(32),
    /**
     * 攀岩
     */
    ROCK_CLIMBING(33),
    /**
     * 竞技
     */
    SPORTS(34),
    /**
     * 球类
     */
    BALLS(35),
    /**
     * 健身游戏
     */
    FITNESS_GAME(36),
    /**
     * 自由活动
     */
    FREE_TIME(37),
    /**
     * 健美操
     */
    AEROBICS(38),
    /**
     * 体操
     */
    GYMNASTICS(39),
    /**
     * 自由体操
     */
    FLOOR_EXERCISE(40),
    /**
     * 单杠
     */
    HORIZONTALBAR(41),
    /**
     * 双杠
     */
    PARALLELBARS(42),
    /**
     * 蹦床
     */
    TRAMPOLINE(43),
    /**
     * 田径
     */
    TRACKANDFIELD(44),
    /**
     * 马拉松
     */
    MARATHON(45),
    /**
     * 俯卧撑
     */
    PUSH_UPS(46),
    /**
     * 哑铃
     */
    DUMBBELL(47),
    /**
     * 橄榄球
     */
    RUGBY_FOOTBALL(48),
    /**
     * 手球
     */
    HANDBALL(49),
    /**
     * 棒垒球
     */
    BASEBALL_SOFTBALL(50),
    /**
     * 棒球
     */
    BASEBALL(51),
    /**
     * 曲棍球
     */
    HOCKEY(52),
    /**
     * 高尔夫球
     */
    GOLF(53),
    /**
     * 保龄球
     */
    BOWLING(54),
    /**
     * 台球
     */
    BILLIARDS(55),
    /**
     * 赛艇
     */
    ROWING(56),
    /**
     * 帆船
     */
    SAILBOAT(57),
    /**
     * 滑冰
     */
    SKATE(58),
    /**
     * 冰壶
     */
    CURLING(59),
    /**
     * 冰球
     */
    PUCK(60),
    /**
     * 雪橇
     */
    SLEIGH(61),
    /**
     * 健走
     */
    StrongWalk(62),
    /**
     * 跑步机
     */
    Treadmill(63),
    /**
     * 越野跑
     */
    TrailRunning(64),
    /**
     * 竞走
     */
    RaceWalking(65),
    /**
     * 山地骑行
     */
    MountainBiking(66),
    /**
     * 小轮车
     */
    Bmx(67),
    /**
     * 定向越野
     */
    Orienteering(68),
    /**
     * 钓鱼
     */
    Fishing(69),
    /**
     * 打猎
     */
    Hunt(70),
    /**
     * 滑板
     */

    Skateboard(71),
    /**
     * 轮滑
     */
    RollerSkating(72),
    /**
     * 跑酷
     */
    Parkour(73),
    /**
     * 沙滩车
     */
    Atv(74),
    /**
     * 越野摩托
     */
    Motocross(75),
    /**
     * 爬楼机
     */
    ClimbingMachine(76),
    /**
     * 动感单车
     */
    SpinningBike(77),
    /**
     * 室内健身
     */
    IndoorFitness(78),
    /**
     * 混合有氧
     */
    MixedAerobic(79),
    /**
     * 交叉训练
     */

    CrossTraining(80),
    /**
     * 健身操
     */
    BodybuildingExercise(81),
    /**
     * 团体操
     */
    GroupGymnastics(82),
    /**
     * 搏击操
     */
    Kickboxing(83),
    /**
     * 力量训练
     */
    StrengthTraining(84),
    /**
     * 踏步训练
     */
    SteppingTraining(85),
    /**
     * 核心训练
     */
    CoreTraining(86),
    /**
     * 柔韧训练
     */
    FlexibilityTraining(87),
    /**
     * 自由训练
     */
    FreeTraining(88),
    /**
     * 普拉提
     */
    Pilates(89),
    /**
     * 战绳
     */

    BattleRope(90),
    /**
     * 拉伸
     */
    Stretch(91),
    /**
     * 广场舞
     */
    SquareDance(92),
    /**
     * 交际舞
     */
    BallroomDancing(93),
    /**
     * 肚皮舞
     */
    BellyDance(94),
    /**
     * 芭蕾舞
     */
    Ballet(95),
    /**
     * 街舞
     */
    HipHop(96),
    /**
     * 尊巴
     */
    Zumba(97),
    /**
     * 拉丁舞
     */
    LatinDance(98),
    /**
     * 爵士舞
     */
    Jazz(99),
    /**
     * 嘻哈舞
     */

    HipHopDance(100),
    /**
     * 钢管舞
     */
    PoleDancing(101),
    /**
     * 霹雳舞
     */
    BreakDance(102),
    /**
     * 民族舞
     */
    NationalDance(103),
    /**
     * 现代舞
     */
    ModernDance(104),
    /**
     * 迪斯科
     */
    Disco(105),
    /**
     * 踢踏舞
     */
    TapDance(106),
    /**
     * 摔跤
     */
    Wrestling(107),
    /**
     * 武术
     */
    MartialArts(108),
    /**
     * 太极
     */
    TaiChi(109),
    /**
     * 泰拳
     */

    MuayThai(110),
    /**
     * 柔道
     */
    Judo(111),
    /**
     * 跆拳道
     */
    Taekwondo(112),
    /**
     * 空手道
     */
    Karate(113),
    /**
     * 自由搏击
     */
    FreeSparring(114),
    /**
     * 剑术
     */
    Swordsmanship(115),
    /**
     * 柔术
     */
    Jujitsu(116),
    /**
     * 击剑
     */
    Fencing(117),
    /**
     * 沙滩足球
     */
    BeachSoccer(118),
    /**
     * 沙滩排球
     */
    BeachVolleyball(119),
    /**
     * 垒球
     */

    Softball(120),
    /**
     * 壁球
     */
    Squash(121),
    /**
     * 门球
     */
    Croquet(122),
    /**
     * 板球
     */
    Cricket(123),
    /**
     * 马球
     */
    Polo(124),
    /**
     * 墙球
     */
    Wallball(125),
    /**
     * 藤球
     */
    TakrawBall(126),
    /**
     * 躲避球
     */
    Dodgeball(127),
    /**
     * 水球
     */
    WaterPolo(128),
    /**
     * 毽球
     */
    Shuttlecock(129),
    /**
     * 室内足球
     */

    IndoorSoccer(130),
    /**
     * 沙包球
     */
    SandbagBall(131),
    /**
     * 地掷球
     */
    BocceBall(132),
    /**
     * 回力球
     */
    Jaileyball(133),
    /**
     * 地板球
     */
    Floorball(134),
    /**
     * 户外划船
     */
    OutdoorBoating(135),
    /**
     * 皮划艇
     */
    Kayak(136),
    /**
     * 龙舟
     */
    DragonBoat(137),
    /**
     * 桨板冲浪
     */
    PaddleBoard(138),
    /**
     * 室内充浪
     */
    IndoorFillingWaves(139),
    /**
     * 漂流
     */

    Drifting(140),
    /**
     * 滑水
     */
    WaterSkiing(141),
    /**
     * 双板滑雪
     */
    Snowboarding(142),
    /**
     * 单板滑雪
     */
    Snowboard(143),
    /**
     * 高山滑雪
     */
    AlpineSkiing(144),
    /**
     * 越野滑雪
     */
    CrossCountrySkiing(145),
    /**
     * 定向滑雪
     */
    OrienteeringSki(146),
    /**
     * 冬季两项
     */
    Bathlon(147),
    /**
     * 户外滑冰
     */
    OutdoorSkating(148),
    /**
     * 室内滑冰
     */
    IndoorSkating(149),
    /**
     * 雪车
     */

    SnowCar(150),
    /**
     * 雪地摩托
     */
    Snowmobile(151),
    /**
     * 雪鞋健行
     */
    Snowshoeing(152),
    /**
     * 呼啦圈
     */
    HulaHoop(153),
    /**
     * 飞盘
     */
    Frisbee(154),
    /**
     * 飞镖
     */
    Dart(155),
    /**
     * 放风筝
     */
    FlyAKite(156),
    /**
     * 拔河
     */
    TugOfWar(157),
    /**
     * 踢毽子
     */
    ShuttlecockKicking(158),
    /**
     * 电子竞技
     */
    ESports(159),
    /**
     * 漫步机
     */

    WanderingMachine(160),
    /**
     * 秋千
     */
    Swing(161),
    /**
     * 沙狐球
     */
    Shuffleboard(162),
    /**
     * 桌上足球
     */
    TableSoccer(163),
    /**
     * 体感游戏
     */
    SomatosensoryGame(164),
    /**
     * 国际象棋
     */
    InternationalChess(165),
    /**
     * 国际跳棋
     */
    Draughts(166),
    /**
     * 围棋
     */
    Go(167),
    /**
     * 桥牌
     */
    Bridge(168),
    /**
     * 桌游
     */
    BoardGame(169),
    /**
     * 射箭
     */

    Archery(170),
    /**
     * 马术运动
     */
    EquestrianSports(171),
    /**
     * 爬楼
     */
    ClimbingTheStairs(172),
    /**
     * 驾车
     */
    Drive(173),
    /**
     * 坐姿推举
     */
    SeatedPush(174),
    /**
     * 坐姿胸部推举
     */
    SeatedChestPress(175),
    /**
     * 杠铃
     */
    Barbell(176),
    /**
     * 长跑
     */
    LongDistanceRunning(177),
    /**
     * 全速跑
     */
    FullSpeedRun(178),
    /**
     * 变速跑
     */
    VariableSpeedRun(179),
    /**
     * 赛场骑行
     */

    RaceRiding(180),
    /**
     * 军棋
     */
    MilitaryChess(181),
    /**
     * 麻将
     */
    Mahjong(182),
    /**
     * 扑克
     */
    Poker(183),
    /**
     * 五子棋
     */
    Gobang(184),
    /**
     * 中国象棋
     */
    ChineseChess(185),
    /**
     * 跳高
     */
    HighJump(186),
    /**
     * 跳远
     */
    LongJump(187),
    /**
     * 打陀螺
     */
    SpinningTop(188),
    ;

    private int value;

    ESportType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}

```



###### 示例代码

```kotlin
VPOperateManager.getInstance().readSportModelOrigin({
            if (it != Code.REQUEST_SUCCESS) {
                Log.e("Test", "write cmd failed")
            }
        }, object : ISportModelOriginListener {
            override fun onReadOriginProgress(progress: Float) {

            }

            override fun onReadOriginProgressDetail(
                day: Int,
                date: String?,
                allPackage: Int,
                currentPackage: Int
            ) {

            }
    
    		override fun onGPSWatchSportModeHeadChange(sportModelGPSWatchOriginHeadData: SportModelGPSWatchOriginHeadData?){
            	Log.e("Test", "sportModelGPSWatchOriginHeadData:${sportModelGPSWatchOriginHeadData.toString()}")
        	}

            override fun onHeadChangeListListener(sportModelHeadData: SportModelOriginHeadData?) {
                Log.e("Test", "sportModelHeadData:${sportModelHeadData.toString()}")
                
            }

            override fun onItemChangeListListener(sportModelItemDatas: MutableList<SportModelOriginItemData>?) {
                Log.e("Test", "sportModelItemDatas:${sportModelItemDatas.toString()}")
               
            }

            override fun onReadOriginComplete() {
                Log.e("Test", "readSportModelOrigin onReadOriginComplete")
            }

        })
```



#### 读取运动模式状态

###### 前提

设备需支持运动模式

###### 接口

```
readSportModelState(IBleWriteResponse bleWriteResponse, ISportModelStateListener sportModelStateListener)
```

###### 参数解释

| 参数名                  | 类型                     | 备注                 |
| ----------------------- | ------------------------ | -------------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听       |
| sportModelStateListener | ISportModelStateListener | 读取运动模式状态监听 |

###### 返回数据

**ISportModelStateListener**--运动模式状态的监听

```kotlin
/**
 * 返回运动模式状态数据
 *
 * @param sportModelStateData
 */
fun onSportModelStateChange(sportModelStateData:SportModelStateData)

/**
 * 运动结束监听
 */
fun onSportStopped()
```

**SportModelStateData**--运动模式状态数据

| 变量          | 类型                   | 备注               |
| ------------- | ---------------------- | ------------------ |
| oprateStauts  | ECheckWear             | 运动模式的操作状态 |
| deviceStauts  | ESportModelStateStauts | 运动模式的设备状态 |
| sportModeType | Int                    | 运动模式的类型     |

**ECheckWear**--运动模式的操作状态

| 变量          | 备注     |
| ------------- | -------- |
| OPEN_SUCCESS  | 打开成功 |
| OPEN_FAIL     | 打开失败 |
| CLOSE_SUCCESS | 关闭成功 |
| CLOSE_FAIL    | 关闭失败 |
| READ_SUCCESS  | 读取成功 |
| READ_FAIL     | 读取失败 |
| UNKONW        | 未知状态 |

**ESportModelStateStauts**--运动模式的设备状态

| 变量                    | 备注       |
| ----------------------- | ---------- |
| DEVICE_FREE             | 设备空闲   |
| DEVICE_BUSY             | 设备繁忙   |
| DEVICE_HAD_START_BEFORE | 设备开启过 |
| UNKNOW                  | 未知       |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance()
    .readSportModelState({

    }, object : ISportModelStateListener {
        override fun onSportModelStateChange(sportModelStateData: SportModelStateData) {
        }

        override fun onSportStopped() {
        }
    })
```



#### 开启运动模式

###### 前提

设备需支持运动模式

###### 接口

```
startSportModel(bleWriteResponse, sportModelStateListener)
```

###### 参数解释

| 参数名                  | 类型                     | 备注                 |
| ----------------------- | ------------------------ | -------------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听       |
| sportModelStateListener | ISportModelStateListener | 读取运动模式状态监听 |

###### 返回数据

同【[读取运动模式状态](#读取运动模式状态)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance()
    .startSportModel({

    }, object : ISportModelStateListener {
        override fun onSportModelStateChange(sportModelStateData: SportModelStateData) {
        }

        override fun onSportStopped() {
        }
    })
```



#### 结束运动模式

###### 前提

设备需支持运动模式且已开启运动模式

###### 接口

```
stopSportModel(bleWriteResponse, sportModelStateListener)
```

###### 参数解释

| 参数名                  | 类型                     | 备注                 |
| ----------------------- | ------------------------ | -------------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听       |
| sportModelStateListener | ISportModelStateListener | 读取运动模式状态监听 |

###### 返回数据

同【[读取运动模式状态](#读取运动模式状态)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance()
    .stopSportModel({

    }, object : ISportModelStateListener {
        override fun onSportModelStateChange(sportModelStateData: SportModelStateData) {
        }

        override fun onSportStopped() {
        }
    })
```



#### 开始多运动模式

###### 前提

设备需支持运动模式

开始多运动模式到结束多运动模式之间要超过1分钟,不足1分钟的运动是无运动数据保存的

###### 接口

```
startMultSportModel(bleWriteResponse, sportModelStateListener, sportType)
```

###### 参数解释

| 参数名                  | 类型                     | 备注                 |
| ----------------------- | ------------------------ | -------------------- |
| bleWriteResponse        | IBleWriteResponse        | 写入操作的监听       |
| sportModelStateListener | ISportModelStateListener | 读取运动模式状态监听 |
| sportType               | ESportType               | 运动类型             |

###### 返回数据

同【[读取运动模式状态](#读取运动模式状态)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance()
    .startMultSportModel({

    }, object : ISportModelStateListener {
        override fun onSportModelStateChange(sportModelStateData: SportModelStateData) {
        }

        override fun onSportStopped() {
        }
    }, ESportType.INDOOR_WALK)
```



#### 设置运动控制

通过App向设备发送运动控制指令（开始/暂停/继续/停止）

###### 前提

设备需支持app运动控制功能，判定条件下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAppOpenSport
```

###### 接口

```kotlin
setSportControlInfo(bleWriteResponse, controlType, sportType, optListener)
```

###### 参数解释

| 参数名           | 类型                     | 备注                                                         |
| ---------------- | ------------------------ | ------------------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse        | 写入操作的监听                                               |
| controlType      | ESportControlType        | 运动控制类型，包括：START(开始)、PAUSE(暂停)、RESUME(继续)、STOP(停止) |
| sportType        | ESportType               | 运动类型，详见ESportType                                     |
| optListener      | ISportControlOptListener | 运动操作回调监听                                             |

###### 返回数据

**ISportControlOptListener**

```kotlin
/**
 * 运动控制操作失败
 */
fun onSportControlOptFail()

/**
 * 运动控制操作成功
 */
fun onSportControlOptSuccess()

/**
 * 运动控制数据变化回调
 *
 * @param dataInfo 运动控制数据信息
 */
fun onSportControlDataChange(dataInfo: SportControlDataInfo)
```

**ESportControlType** -- 运动控制类型枚举

```java
public enum ESportControlType {
    START(1),   // 开始运动
    PAUSE(2),   // 暂停运动
    RESUME(3),  // 继续运动
    STOP(4);    // 停止运动
}
```

**SportControlDataInfo** -- 运动控制数据信息

| 变量          | 类型        | 备注                                                         |
| ------------- | ----------- | ------------------------------------------------------------ |
| sportType     | ESportType  | 运动类型                                                     |
| opCode        | SportOpCode | 操作指令：START(0x01)、PAUSE(0x02)、RESUME(0x03)、STOP(0x04) |
| con           | Int         | 上下文标识                                                   |
| runState      | RunState    | 运动运行状态                                                 |
| deviceState   | DeviceState | 设备硬件状态                                                 |
| sportDuration | Int         | 运动时长，单位：秒                                           |
| distance      | Int         | 运动距离，单位：米                                           |
| heartRate     | Int         | 心率，单位：bpm                                              |
| calories      | Int         | 卡路里，单位：卡                                             |
| pace          | Int         | 配速，单位：秒/公里                                          |
| speed         | Int         | 速度，单位：米/小时                                          |

**RunState** -- 运动运行状态枚举

| 枚举值      | 值   | 备注     |
| ----------- | ---- | -------- |
| NOT_STARTED | 0x00 | 未开始   |
| RUNNING     | 0x01 | 运动中   |
| PAUSED      | 0x02 | 暂停中   |
| RESUMING    | 0x03 | 继续运动 |
| FINISHED    | 0x04 | 结束     |

**DeviceState** -- 设备硬件状态枚举

| 枚举值         | 值   | 备注                           |
| -------------- | ---- | ------------------------------ |
| NORMAL         | 0x00 | 正常                           |
| LOW_POWER      | 0x01 | 设备低电                       |
| CHARGING       | 0x02 | 设备充电中                     |
| MAX_LIMIT      | 0x03 | 设备单次运动时长已达到最大限制 |
| LOW_BATTERY_10 | 0x04 | 电量小于等于10%                |

###### 示例代码

```kotlin
VPOperateManager.getInstance().setSportControlInfo({
}, ESportControlType.START, ESportType.OUTDOOR_RUNNING, object : ISportControlOptListener {
    override fun onSportControlOptFail() {
    }

    override fun onSportControlOptSuccess() {
    }

    override fun onSportControlDataChange(dataInfo: SportControlDataInfo) {
    }
})
```



#### 设置运动控制主动上报监听

设置设备运动控制主动上报数据的监听器，当设备主动上报运动数据时触发回调

###### 前提

设备需支持app运动控制功能，判定条件下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAppOpenSport
```

###### 接口

```kotlin
setSportControlReportListener(reportListener)
```

###### 参数解释

| 参数名         | 类型                       | 备注                 |
| -------------- | -------------------------- | -------------------- |
| reportListener | IDeviceSportReportListener | 设备运动上报回调监听 |

###### 返回数据

**IDeviceSportReportListener**

```kotlin
/**
 * 设备运动数据上报回调
 *
 * @param dataInfo 运动控制数据信息
 */
fun onSportControlDataChange(dataInfo: SportControlDataInfo)
```

**SportControlDataInfo** -- 同【[设置运动控制](#设置运动控制)】返回数据一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().setSportControlReportListener(object : IDeviceSportReportListener {
    override fun onSportControlDataChange(dataInfo: SportControlDataInfo) {
    }
})
```



#### 读取运动控制信息

通过App读取设备当前运动控制信息

###### 前提

设备需支持app运动控制功能，判定条件下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAppOpenSport
```

###### 接口

```kotlin
readSportControlInfo(bleWriteResponse, sportType, optListener)
```

###### 参数解释

| 参数名           | 类型                     | 备注             |
| ---------------- | ------------------------ | ---------------- |
| bleWriteResponse | IBleWriteResponse        | 写入操作的监听   |
| sportType        | ESportType               | 运动类型         |
| optListener      | ISportControlOptListener | 运动操作回调监听 |

###### 返回数据

同【[设置运动控制](#设置运动控制)】返回数据一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().readSportControlInfo({
}, ESportType.OUTDOOR_RUNNING, object : ISportControlOptListener {
    override fun onSportControlOptFail() {
    }

    override fun onSportControlOptSuccess() {
    }

    override fun onSportControlDataChange(dataInfo: SportControlDataInfo) {
    }
})
```



## 血氧功能

#### 前提

需设备支持血氧功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportSpo2h
```



####  开始测量血氧-startDetectSPO2H

需设备支持血氧功能

###### 接口

```
startDetectSPO2H(IBleWriteResponse bleWriteResponse, ISpo2hDataListener spo2HDataListener, ILightDataCallBack lightDataCallBack)
```

###### 参数解释

| 参数名            | 类型               | 备注                                                    |
| ----------------- | ------------------ | ------------------------------------------------------- |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听                                          |
| spo2HDataListener | ISpo2hDataListener | 血氧操作的回调,返回血氧的数据:是否支持,开/关状态,血氧值 |
| lightDataCallBack | ILightDataCallBack | 原始的光信号监听                                        |

###### 返回数据

**ISpo2hDataListener**--血氧操作的回调

```kotlin
/**
 * 返回血氧操作的数据
 * @param spo2HData 血氧操作的数据
 */
fun onSpO2HADataChange(spo2HData:Spo2hData)
```

**spo2HData**--血氧操作的数据

| 变量             | 类型          | 备注           |
| ---------------- | ------------- | -------------- |
| spState          | ESPO2HStatus  | 血氧功能状态   |
| deviceState      | EDeviceStatus | 设备状态       |
| value            | Int           | 血氧值         |
| isChecking       | Boolean       | 是否正在检测中 |
| checkingProgress | Int           | 血氧检测进度   |
| rateValue        | Int           | 心率值         |

**ESPO2HStatus**--血氧功能状态

| 变量        | 备注         |
| ----------- | ------------ |
| NOT_SUPPORT | 不支持此功能 |
| CLOSE       | 关闭状态     |
| OPEN        | 打开状态     |
| UNKONW      | 未知         |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().startDetectSPO2H({

}, { spo2HData ->
        val message = "血氧-开始:\n$spo2HData"
    }) { data ->
    val message = "血氧-光电信号:${Arrays.toString(data)}".trimIndent()
}
```



#### 结束测量血氧-stopDetectSPO2H

设备需支持血氧功能

###### 接口

```kotlin
stopDetectSPO2H(bleWriteResponse, spo2HDataListener) 
```

###### 参数解释

| 参数名            | 类型               | 备注                                                    |
| ----------------- | ------------------ | ------------------------------------------------------- |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听                                          |
| spo2HDataListener | ISpo2hDataListener | 血氧操作的回调,返回血氧的数据:是否支持,开/关状态,血氧值 |

###### 返回数据

同【[开始测量血氧-startDetectSPO2H](#开始测量血氧-startDetectSPO2H)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().stopDetectSPO2H({

}) { spo2HData ->
    val message = "血氧-结束:\n$spo2HData"
}
```



#### 读取血氧自动检测开关状态

需设备支持血氧功能

###### 接口

```
readSpo2hAutoDetect(bleWriteResponse, allSetDataListener)
```

###### 参数解释

| 参数名             | 类型                | 备注                   |
| ------------------ | ------------------- | ---------------------- |
| bleWriteResponse   | IBleWriteResponse   | 写入操作的监听         |
| allSetDataListener | IAllSetDataListener | 血氧自动检测开关的回调 |

###### 返回数据

**IAllSetDataListener**--血氧自动检测开关的回调

```kotlin
/**
 * 返回多设置数据
 *
 * @param alarmData 多设置数据
 */
fun onAllSetDataChangeListener(alarmData:AllSetData);
```

**AllSetData**--多设置数据

| 变量         | 类型          | 备注                           |
| ------------ | ------------- | ------------------------------ |
| type         | EAllSetType   | 设置的类型0x00代表血氧自动检测 |
| startHour    | Int           | 开始小时                       |
| startMinute  | Int           | 开始分钟                       |
| endHour      | Int           | 结束小时                       |
| endMinute    | Int           | 结束分钟                       |
| oprate       | Int           | 操作：0设置，1读取             |
| openState    | Int           | 开关状态：0关1开               |
| oprateResult | EAllSetStatus | 设置状态                       |
| isOpen       | Int           | 是否打开检测                   |

###### 示例代码

```kotlin
// kotlin code
VPOperateManager.getInstance().readSpo2hAutoDetect({
    if (it != Code.REQUEST_SUCCESS) {
        Log.e("Test", "write cmd failed")
    }
}, {allSetData->
    
})
```



#### 设置血氧自动检测开关状态

需设备支持血氧功能

###### 接口

```kotlin
settingSpo2hAutoDetect(bleWriteResponse, allSetDataListener, allSetSetting)
```

###### 参数解释

| 参数名             | 类型                | 备注                   |
| ------------------ | ------------------- | ---------------------- |
| bleWriteResponse   | IBleWriteResponse   | 写入操作的监听         |
| allSetDataListener | IAllSetDataListener | 血氧自动检测开关的回调 |
| allSetSetting      | AllSetSetting       | 相关设置               |

**AllSetSetting**--相关设置

| 变量        | 类型        | 备注                           |
| ----------- | ----------- | ------------------------------ |
| type        | EAllSetType | 设置的类型0x00代表血氧自动检测 |
| startHour   | Int         | 开始小时                       |
| startMinute | Int         | 开始分钟                       |
| endHour     | Int         | 结束小时                       |
| endMinute   | Int         | 结束分钟                       |
| oprate      | Int         | 操作：0设置，1读取             |
| openState   | Int         | 开关状态：0关1开               |

###### 返回数据

同【[读取血氧自动检测开关状态](#读取血氧自动检测开关状态)】返回的数据一致。

###### 示例代码

```kotlin
//        kotlin code
val setting = 0
val open = 1
val startHour = 22
val startMinute = 0
val endHour = 8
val endMinute  = 0
val allSetSetting = AllSetSetting(EAllSetType.SPO2H_NIGHT_AUTO_DETECT,startHour,startMinute,endHour,endMinute,setting,open)
VPOperateManager.getInstance().settingSpo2hAutoDetect({
    if (it != Code.REQUEST_SUCCESS) {
        Log.e("Test", "write cmd failed")
    }
}, { allSetData ->

}, allSetSetting)
```

#### 读取血氧日常数据

血氧日常数据的读写在【[读取日常数据功能](#读取日常数据功能)】中返回





## 血糖功能

血糖功能主要包括

1. 血糖监测开关和单位设置
2. 日常佩戴手表产生的血糖数据读取
3. 手动血糖测量
4. 血糖私人校准模式读取和设置
5. 血糖多校准模式读取和设置



#### 血糖监测开关和单位设置

###### 血糖开关和单位设置

```
VPOperateManager.getInstance().changeCustomSetting(writeResponse, ICustomSettingDataListener, customSetting)
```

###### 血糖单位开关状态和单位读取

```
VPOperateManager.getInstance().readCustomSetting(writeResponse,ICustomSettingDataListener);
```

| 参数名                     | 类型                       | 描述                 |
| -------------------------- | -------------------------- | -------------------- |
| writeResponse              | IBleWriteResponse          | 命令写入回调         |
| ICustomSettingDataListener | ICustomSettingDataListener | 设置成功或失败的回调 |
| customSetting              | CustomSetting              | 相关功能的开关设置   |

个性化设置回调 ICustomSettingDataListener，

当设置改变的时候OnSettingDataChange方法会被回调，将返回当前手表的所有参数设置状态，具体包含那些查看customSettingData中各个开关状态。

```
public interface ICustomSettingDataListener extends IListener {
    /**
     * 返回个性化设置的数据
     *
     * @param customSettingData 个性化设置的数据
     */
    void OnSettingDataChange(CustomSettingData customSettingData);
}
```

CustomSetting

| 属性名                | 类型              | 描述                               |
| :-------------------- | ----------------- | ---------------------------------- |
| bloodGlucoseDetection | EFunctionStatus   | 血糖功能状态：是否支持，是否打开。 |
| bloodGlucoseUnit      | EBloodGlucoseUnit | 血糖单位：默认mmol/L , 或者mgdl    |



#### 日常血糖数据读取

血糖日常数据读取在日常数据读取接口中以下四个接口均可获取日常产生的血糖数据，在血糖监测开关开启且佩戴的情况下最多可以读取三天的日常血糖数据。血糖数据在接口IOriginData3Listener.onOriginFiveMinuteListDataChange(originDataList)中获取

1. 读取多少(入参 watchday)天的日常数据

   ```
    /***
        * 假如手表存储的数据是3天
        * 读取原始数据,每5分钟一条,数据包含计步,心率,血压,运动量,读取顺序为 今天-昨天-前天,理论上一天的数据共288条
        *
        * @param bleWriteResponse   写入操作的监听
        * @param originDataListener 原始数据的回调,返回的数据包含计步,心率,血压,运动量
        * @param watchday           手表可存储的数据容量(单位:天),依设备而定,密码验证后,在onFunctionSupportDataChange回调中,可通过getWatchday()获取返回值
        */
       public void readOriginData(IBleWriteResponse bleWriteResponse, IOriginData3Listener originDataListener, int watchday)
   ```

2. 自定义差异化读取日常数据

   ```
    /**
        * 读取原始数据,此方法可以自定义要读取的哪天以及从当天第几条开始读取,避免重复读取
        * ,比如设置了[昨天,150],那么读取顺序为[昨天{150}-昨天结束-前天]
        *
        * @param bleWriteResponse   写入操作的监听
        * @param originDataListener 原始数据的回调,返回的数据包含计步,心率,血压,运动量
        * @param day                读取哪天,0表示今天,1表示昨天,2表示前天,以此类推。如果传入的值为昨天,那么读取顺序为 昨天-前天-...,
        * @param position           读取条数的位置,一天最多288(5分钟每条)条,你可以定义读取的条数位置,此参数的值必须大于等于1
        * @param watchday           手表可存储的数据容量(单位:天),依设备而定,密码验证后,在onFunctionSupportDataChange回调中,可通过getWatchday()获取返回值
        */
       public void readOriginDataFromDay(IBleWriteResponse bleWriteResponse, IOriginData3Listener originDataListener, int day, int position, int watchday)
   ```

3. 自定义要读取的哪天以及从当天第几条开始读取,并只读当天

   ```
    /***
        * 读取原始数据,此方法可以自定义要读取的哪天以及从当天第几条开始读取,并只读当天
        * ,比如设置了[昨天,150],那么读取顺序为[昨天{150}-昨天结束]
        *
        * @param bleWriteResponse   写入操作的监听
        * @param originDataListener 原始数据的回调,返回的数据包含计步,心率,血压,运动量
        * @param day                读取哪天,0表示今天,1表示昨天,2表示前天,以此类推。
        * @param position           读取条数的位置,一天最多288(5分钟每条)条,你可以定义读取的条数位置,此参数的值必须大于等于1
        * @param watchday           手表可存储的数据容量(单位:天),依设备而定,密码验证后,在onFunctionSupportDataChange回调中,可通过getWatchday()获取返回值
        */
       public void readOriginDataSingleDay(IBleWriteResponse bleWriteResponse, IOriginData3Listener originDataListener, int day, int position, int watchday)
   ```

4. 自定义要读取的哪天以及从当天第几条开始读取,是否只读当天

```
 /***
     * 读取原始数据,此方法可以自定义要读取的哪天以及从当天第几条开始读取,是否只读当天
     *
     * @param bleWriteResponse   写入操作的监听
     * @param originDataListener 原始数据的回调,返回的数据包含计步,心率,血压,运动量
     * @param readOriginSetting  读取原始数据的设置
     */
    public void readOriginDataBySetting(IBleWriteResponse bleWriteResponse, IOriginProgressListener originDataListener, ReadOriginSetting readOriginSetting)
```

##### 日常血糖数据获取回调

该接口会在该天数据读取结束后回调。（一个OriginData3数据表示一个五分钟原始数据，一天最多24小时*60分钟/5分钟 = 288块五分钟原始数据），所以一天中最多会产生288个血糖数据。

```
public interface IOriginData3Listener extends IOriginProgressListener {

    /**
     * 该接口会在该天数据读取结束后回调。（一个OriginData3数据表示一个五分钟原始数据，一天最多24小时*60分钟/5分钟 = 288块五分钟原始数据）
     * 例如读取三天的原始数据则会依次返回今天-昨天-前天的五分钟原始数据列表，
     * 具体看读取几天的原始数据，读几天则会调用几次该接口
     *
     * @param originDataList 返回一个5分钟数据的列表，心率值是一个数组，其对应字段的是getPpgs()，不是getRateValue()
     */
    void onOriginFiveMinuteListDataChange(List<OriginData3> originDataList);
    ...
}
```

OriginData3为原数数据，日常血糖值可以在数据结构中获取

```

public class OriginData3 extends OriginData {
    ...
    
    /**
     * 血糖值
     */
    public float bloodGlucose;
    
    /**
    * 血糖风险等级
 	*/
    public EBloodGlucoseRiskLevel bloodGlucoseRiskLevel;


  ...
}

```

| 参数名                | 类型                   | 默认单位 |
| --------------------- | ---------------------- | -------- |
| bloodGlucose          | float                  | mmol/L   |
| bloodGlucoseRiskLevel | EBloodGlucoseRiskLevel | 无       |

```java
public enum EBloodGlucoseRiskLevel {
    /**
     * 低风险
     */
    LOW,
    /**
     * 中风险
     */
    MIDDLE,
    /**
     * 高风险
     */
    HIGH,
    /**
     * 无等级
     */
    NONE,
}
```

注意：只有设备支持血糖风险评估时，bloodGlucoseRiskLevel才有效，其他情况下level无用，设备是否支持血糖风险评估判断如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportBloodGlucoseRiskAssessment
```



#### 血糖测量

##### 开启血糖测量

```
VPOperateManager.getInstance().startBloodGlucoseDetect(writeResponse,listener)
```
| 参数名        | 类型                        | 备注             |
| ------------- | --------------------------- | ---------------- |
| writeResponse | IBleWriteResponse           | 命令写入回调     |
| listener      | IBloodGlucoseChangeListener | 血糖测量结果回调 |
##### 停止血糖监测

```
VPOperateManager.getInstance().startBloodGlucoseDetect(writeResponse,listener)
```
| 参数名        | 类型                        | 备注             |
| :------------ | --------------------------- | ---------------- |
| writeResponse | IBleWriteResponse           | 命令写入回调     |
| listener      | IBloodGlucoseChangeListener | 血糖测量结果回调 |

##### 血糖测量结果回调  

###### 血糖测量中

```java
 /**
     * 血糖测量出值
     *
     * @param progress     测量进度
     * @param bloodGlucose 血糖值
     * @param bloodGlucose 血糖风险等级，只有设备支持血糖风险评估时，该值才有效，其他情况下无效
     */
    void onBloodGlucoseDetect(int progress, float bloodGlucose,EBloodGlucoseRiskLevel level);

```

###### 血糖测量停止

```
 /**
     * 血糖测量停止
     */
    void onBloodGlucoseStopDetect();
```

###### 血糖测量异常

```
    /**
     * 血糖测量失败
     *
     * @param opt    操作码
     * @param status 错误状态
     */
    void onDetectError(int opt, EBloodGlucoseStatus status);
```

***血糖测量状态枚举***

```
EBloodGlucoseStatus
```

| 定义          | 描述           |
| ------------- | -------------- |
| NONSUPPORT    | 不支持         |
| ENABLE        | 可用           |
| DETECTING     | 测量中         |
| LOW_POWER     | 低电量不可测量 |
| BUSY          | 设备正忙       |
| WEARING_ERROR | 佩戴错误       |



#### 血糖私人模式

##### 血糖私人模式读取

```
VPOperateManager.getInstance().readBloodGlucoseAdjustingData(writeResponse,listener)
```

| 参数名        | 类型                        | 备注                 |
| ------------- | --------------------------- | -------------------- |
| writeResponse | IBleWriteResponse           | 命令写入回调         |
| listener      | IBloodGlucoseChangeListener | 血糖私人模式读取回调 |

###### 读取成功回调

```
   /**
     * 血糖私人模式设置读取回调
     *
     * @param isOpen         是否开启
     * @param adjustingValue 私人模式血糖校准值
     */
    void onBloodGlucoseAdjustingReadSuccess(boolean isOpen, float adjustingValue);
```

###### 读取失败回调

```
    /**
     * 血糖私人模式校准读取失败回调
     */
    void onBloodGlucoseAdjustingReadFailed();
```

##### 血糖私人模式设置

```
VPOperateManager.getInstance().setBloodGlucoseAdjustingData(fValue, isOpen, writeResponse, AbsBloodGlucoseChangeListener)
```

| 参数名                        | 类型                        | 描述                 |
| ----------------------------- | --------------------------- | -------------------- |
| fValue                        | float                       | 私人模式血糖校准值   |
| isOpen                        | boolean                     | 是否开启血糖私人模式 |
| writeResponse                 | IBleWriteResponse           | 命令写入回调         |
| AbsBloodGlucoseChangeListener | IBloodGlucoseChangeListener | 血糖操作回调         |

###### 设置成功回调

```
/**
     * 血糖私人模式设置成功回调
     *
     * @param isOpen         是否开启
     * @param adjustingValue 私人模式血糖校准值
     */
    void onBloodGlucoseAdjustingSettingSuccess(boolean isOpen, float adjustingValue);
```

###### 设置失败回调

```
    /**
     * 血糖私人模式校准设置失败回调
     */
    void onBloodGlucoseAdjustingSettingFailed();
```



#### 血糖多校准模式

###### 前提

需设备支持血糖多校准模式，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportBloodGlucoseMultipleAdjusting
```

##### 读取血糖多校准模式数据

需设备支持血糖多校准模式

###### 接口

```kotlin
readMultipleCalibrationBGValue(bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型                          | 备注           |
| ---------------- | ----------------------------- | -------------- |
| bleWriteResponse | IBleWriteResponse             | 写入操作的监听 |
| listener         | AbsBloodGlucoseChangeListener | 血糖操作回调   |

###### 读取成功回调

```java
 /**
     * 多校准模式读取成功
     *
     * @param isOpen    是否打开
     * @param breakfast 早餐
     * @param lunch     中餐
     * @param dinner    晚餐
     */
    void onBGMultipleAdjustingReadSuccess(boolean isOpen, MealInfo breakfast, MealInfo lunch, MealInfo dinner);
```

###### 读取失败回调

```java
/**
     * 多校准模式读取失败
     */
    void onBGMultipleAdjustingReadFailed();
```

**MealInfo** -- 多校准模式数据

| 变量              | 类型    | 备注                                              |
| ----------------- | ------- | ------------------------------------------------- |
| index             | Int     | 当前餐的tag。 1：早餐，2：中餐，3：晚餐。         |
| bgBeforeMeal      | Float   | 餐前血糖校准值，单位mmol/L                        |
| bgAfterMeal       | Float   | 餐后血糖校准值，单位mmol/L                        |
| bgBeforeMeal_mgDL | Int     | 餐前血糖校准值，单位mg/dL                         |
| bgAfterMeal_mgDL  | Int     | 餐后血糖校准值，单位mg/dL                         |
| beforeMealTime    | Int     | 餐前时间(分钟)：小时+分钟，例如：08:30  = 8*60+30 |
| afterMealTime     | Int     | 餐后时间(分钟)：小时+分钟                         |
| isUnitMmolL       | Boolean | 单位是否是mmol/L ，优先设置                       |

##### 设置血糖多校准模式数据

需设备支持血糖多校准模式

###### 接口

```kotlin
settingMultipleCalibrationBGValue(isOpen, breakfast, lunch, dinner, bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型                          | 备注               |
| ---------------- | ----------------------------- | ------------------ |
| isOpen           | Boolean                       | 是否打开多校准模式 |
| breakfast        | MealInfo                      | 早餐多校准数据     |
| lunch            | MealInfo                      | 午餐多校准数据     |
| dinner           | MealInfo                      | 晚餐多校准数据     |
| bleWriteResponse | IBleWriteResponse             | 写入操作的监听     |
| listener         | AbsBloodGlucoseChangeListener | 血糖操作的回调     |

###### 设置成功回调

```java
/**
 * 多校准模式设置成功
 *
 */
void onBGMultipleAdjustingSettingSuccess();
```

###### 设置失败回调

```java
/**
 * 多校准模式设置失败
 */
void onBGMultipleAdjustingSettingFailed();
```

**注意：**

1. 两餐之间时间间隔必须大于2小时；
2. 餐后时间必须大于餐前时间





## 女性功能

#### 前提

需设备支持女性功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportWomenSetting
```

#### 设置女性功能

需设备支持女性功能

###### 接口

```kotlin
settingWomenState(bleWriteResponse, womenDataListener, womenSetting)
```

###### 参数解释

| 参数名            | 类型               | 备注                                                         |
| ----------------- | ------------------ | ------------------------------------------------------------ |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听                                               |
| womenDataListener | IWomenDataListener | 女性状态操作的监听,返回操作的状态                            |
| womenSetting      | WomenSetting       | 女性状态的设置类,总共包含4种状态[月经期,备孕期,怀孕期,妈咪期] |

**WomenSetting**--女性状态的设置

| 参数名         | 类型         | 备注                            |
| -------------- | ------------ | ------------------------------- |
| menseLength    | Int          | 女性的月经长度,范围是[4-28天]   |
| menesInterval  | Int          | 月经持续的周期长度              |
| menesLasterday | TimeData     | 最后一次月经的时间,精确到天就行 |
| babyBirthday   | TimeData     | 孩子的出生日,精确到天就行       |
| confinementDay | TimeData     | 孕妇的预产期,精确到天就行       |
| womenStatus    | EWomenStatus | 女性的状态                      |
| babySex        | ESex         | 孩子的性别：MAN男，WOMAN女      |

>1.当女性的状态为[月经期]以及[备孕期]时，使用此构造方法WomenSetting(womenStatus, menseLength, menesInterval, menesLasterday) 
>2.当女性的状态为[妈咪期]，使用此构造方法WomenSetting(womenStatus, menseLength, menesInterval, menesLasterday, babySex, babyBirthday)
>3.当女性的状态为[怀孕期]，使用此构造方法WomenSetting(womenStatus, menesLasterday, confinementDay)

**EWomenStatus**

| 参数名   | 备注     |
| -------- | -------- |
| NONE     | 无状态   |
| MENES    | 月经状态 |
| PREREADY | 备孕状态 |
| PREING   | 怀孕状态 |
| MAMAMI   | 妈咪状态 |

###### 返回数据

**IWomenDataListener**--女性状态操作的监听

```kotlin
/**
 * 返回女性的数据
 *
 * @param womenData 女性数据
 */
fun onWomenDataChange(womenData:WomenData)
```

**WomenData**--女性状态数据

| 变量         | 类型               | 备注             |
| ------------ | ------------------ | ---------------- |
| oprateStatus | EWomenOprateStatus | 女性状态设置状态 |

**EWomenOprateStatus**--设置状态

| 变量            | 备注             |
| --------------- | ---------------- |
| SETTING_SUCCESS | 设置女性状态成功 |
| SETTING_FAIL    | 设置女性状态失败 |
| READ_SUCCESS    | 读取女性状态成功 |
| READ_FAIL       | 读取女性状态失败 |
| UNKONW          | 未知状态         |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().settingWomenState(
    {

    },
    { womenData ->
        val message = "女性状态-设置:\n$womenData"
    }, WomenSetting(EWomenStatus.PREING, TimeData(2016, 3, 1), TimeData(2017, 1, 14))
)
```

#### 读取女性功能

设备需支持女性功能

###### 接口

```kotlin
readWomenState(IBleWriteResponse bleWriteResponse, IWomenDataListener womenDataListener)
```

###### 参数解释

| 参数名            | 类型               | 备注                              |
| ----------------- | ------------------ | --------------------------------- |
| bleWriteResponse  | IBleWriteResponse  | 写入操作的监听                    |
| womenDataListener | IWomenDataListener | 女性状态操作的监听,返回操作的状态 |

###### 返回数据

同【[设置女性功能](#设置女性功能)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().readWomenState(
    writeResponse
) { womenData ->
    val message = "女性状态-读取:\n$womenData"
}
```






## 血压功能

血压功能主要包括

1. 血压自动监测开关设置和读取
2. 日常佩戴手表产生的血压数据读取
3. 手动血压测量
4. 血压模式设置
5. 血压功能设置和读取

### 血压自动监测开关设置和读取

血压功能开关的读取和设置位于个性化设置中，请参考文档模块【[个性化设置](#个性化设置)】

### 日常血压数据读取

日常血压数据读取位于日常数据读取中，请参考文档模块 【[读取日常数据功能](## 读取日常数据功能)】

#### 五分钟原始数据中血压数据

OriginData为五分钟产生原数数据，日常血压值可以在数据结构中获取。改数据在日常读取接口中会被回调

```
public interface IOriginData3Listener extends IOriginProgressListener {

    /**
     * 该接口会在该天数据读取结束后回调。（一个OriginData3数据表示一个五分钟原始数据，一天最多24小时*60分钟/5分钟 = 288块五分钟原始数据）
     * 例如读取三天的原始数据则会依次返回今天-昨天-前天的五分钟原始数据列表，
     * 具体看读取几天的原始数据，读几天则会调用几次该接口
     *
     * @param originDataList 返回一个5分钟数据的列表，心率值是一个数组，其对应字段的是getPpgs()，不是getRateValue()
     */
    void onOriginFiveMinuteListDataChange(List<OriginData3> originDataList);
    
 	...   
 }
```

血压值位于类OriginData中

```
public class OriginData {
    ...
    
    /**
     * 高压值,范围[60-300]
     */
    private int highValue;
    /**
     * 低压值,范围[20-200]
     */
    private int lowValue;
    
  ...
}

```

| 参数名    | 类型 | 描述                           |
| --------- | ---- | ------------------------------ |
| highValue | int  | 高压值，范围在60-300内（包含） |
| lowValue  | int  | 低压值，范围在20-200内（包含） |

#### 三十分钟统计血压数据

OriginHalfHourData为30分钟原始数据,包含计步，心率，血压，是对原始五分钟数据的每30分钟进行汇总。

OriginHalfHourData

| 成员               | 类型                    | 描述                 |
| ------------------ | ----------------------- | -------------------- |
| halfHourRateDatas  | List<HalfHourRateData>  | 三十分钟心率数据数组 |
| halfHourBps        | List<HalfHourBpData>    | 三十分钟血压数据数组 |
| halfHourSportDatas | List<HalfHourSportData> | 三十分钟运动数据数组 |
| allStep            | int                     | 三十分钟总步数汇总   |

HalfHourBpData

| 成员      | 类型     | 描述                                                         |
| --------- | -------- | ------------------------------------------------------------ |
| highValue | int      | 高压值，范围在60-300内（包含）                               |
| lowValue  | int      | 低压值，范围在20-200内（包含）                               |
| date      | String   | 所属日期，日期格式为 yyyy-mm-dd                              |
| time      | TimeDate | 具体的时间，最多的可以准确到分钟,如10:00表示的是10:00-10:30这段区间的均值 |



### 血压手动测量

#### 开启血压手动测量

```
VPOperateManager.getInstance().startDetectBP(writeResponse, listener, detectModel);
```

| 参数名        | 类型                  | 备注                                                         |
| ------------- | --------------------- | ------------------------------------------------------------ |
| writeResponse | IBleWriteResponse     | 写入操作的监听                                               |
| listener      | IBPDetectDataListener | 血糖测量结果回调                                             |
| detectModel   | EBPDetectModel        | 血压测量模式：<br />私人模式：DETECT_MODEL_PRIVATE<br />通用模式：DETECT_MODEL_PUBLIC |

#### 停止血压手动测量

```
VPOperateManager.getInstance().stopDetectBP(writeResponse, detectModel)
```

| 参数名        | 类型              | 备注                                                         |
| :------------ | ----------------- | ------------------------------------------------------------ |
| writeResponse | IBleWriteResponse | 写入操作的监听                                               |
| detectModel   | EBPDetectModel    | 血压测量模式：<br />私人模式：DETECT_MODEL_PRIVATE<br />通用模式：DETECT_MODEL_PUBLIC |

#### 血压测量相关回调和数据

血压手动测量回调接口

```
/**
 * 血压数据返回的监听
 */
public interface IBPDetectDataListener extends IListener {
    /**
     * 返回血压数据
     *
     * @param bpData 血压数据
     */
    void onDataChange(BpData bpData);
}

```

血压数据  BpData

| 成员           | 类型            | 描述                                                         |
| -------------- | --------------- | ------------------------------------------------------------ |
| status         | EBPDetectStatus | 血压检测状态<br />STATE_BP_BUSY：设备正忙，表示无法进行测量血压,收到此返回时，请调用 结束测量血压<br />STATE_BP_NORMAL：表示可以进行测量血压 |
| progress       | int             | 血压测量进度,范围[0-100]                                     |
| highPressure   | int             | 高压值,范围[60-300],如果不在此范围，请提示用用户测量无效     |
| lowPressure    | int             | 低压值,范围[20-200]，,如果不在此范围，请提示用用户测量无效   |
| isHaveProgress | boolean         | true表示手表有返回进度，false表示没有进度，无进度的手表会在开始测量后的55秒返回数据 |



### 血压模式设置

#### 血压测量模式设置

```
VPOperateManager.getInstance().settingDetectBP(writeResponse, listener, bpSetting)
```

| 参数名        | 类型                   | 描述                     |
| ------------- | ---------------------- | ------------------------ |
| writeResponse | IBleWriteResponse      | 写入操作的监听           |
| listener      | IBPSettingDataListener | 血压模式设置回调         |
| bpSetting     | BpSetting              | 血压私人模式设置参数相关 |

血压设置类 BpSetting

| 成员               | 类型    | 描述                             |
| ------------------ | ------- | -------------------------------- |
| isOpenPrivateModel | boolean | 自动测量是否打开私人模式是否开启 |
| high               | int     | 用户私人的高压值                 |
| low                | int     | 用户私人的低压值                 |
| isAngioAdjuste     | boolean | 是否开启动态血压校准             |

**当isOpenPrivateModel设置为true,isAngioAdjuste设置为false时表示此时为设置开启*血压私人模式***

**当isOpenPrivateModel设置为false,isAngioAdjuste设置为true时表示此时为设置开启*血压动态调整模式***

#### 血压测量模式读取

```
VPOperateManager.getInstance().readDetectBP(writeResponse, listener)
```

| 参数名        | 类型                   | 描述             |
| ------------- | ---------------------- | ---------------- |
| writeResponse | IBleWriteResponse      | 写入操作的监听   |
| listener      | IBPSettingDataListener | 血压模式读取回调 |

#### 血压动态调试模式取消

```
boolean isOpenPrivateModel = false;
boolean isAngioAdjuste = true;
BpSetting bpSetting = new BpSetting(isOpenPrivateModel, 111, 88);
//是否开启动态血压调整模式，功能标志位在密码验证的返回
bpSetting.setAngioAdjuste(isAngioAdjuste);
VPOperateManager.getInstance().cancelAngioAdjust(writeResponse, new IBPSettingDataListener() {
    @Override
    public void onDataChange(BpSettingData bpSettingData) {
        String message = "BpSettingData:\n" + bpSettingData.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
}, bpSetting);
```

血压模式设置读取监听，当设置或读取成功时IBPSettingDataListener.onDataChange方法将会被回调

```
/**
 * 设备保存私人血压的数据返回的监听
 */
public interface IBPSettingDataListener extends IListener {
    /**
     * 私人保存的血压数据返回
     *
     * @param bpSettingData 私人保存的血压数据
     */
    void onDataChange(BpSettingData bpSettingData);
}
```

BpSettingData

| 成员                  | 类型           | 描述                                                         |
| --------------------- | -------------- | ------------------------------------------------------------ |
| status                | EBPStatus      | 操作动态血压校准的状态：                                     |
| model                 | EBPDetectModel | 血压测量模式：<br />DETECT_MODEL_PRIVATE：私人模式<br />DETECT_MODEL_PUBLIC：通用模式 |
| highPressure          | int            | 设备保存的私人高压值，如果为0，说明在进行私人模式进行测量时,需要先设置私人数据 |
| lowPressure           | int            | 设备保存的私人低压值,范围[20-200]                            |
| angioAdjusterProgress | int            | 动态血压调整的进度[0-100]                                    |
| isAngioAdjuster       | boolean        | 动态血压调整的状态，true表示当前是动态血压调整的状态         |

血压校准状态 ：

EBPStatus

| SETTING_NORMAL_SUCCESS        | 关闭私人模式[也称设置通用模式]成功 |
| ----------------------------- | ---------------------------------- |
| SETTING_NORMAL_FAIL           | 关闭私人模式[也称设置通用模式]失败 |
| SETTING_PRIVATE_SUCCESS       | 设置私人模式成功                   |
| SETTING_PRIVATE_FAIL          | 设置私人模式失败                   |
| READ_SUCCESS                  | 读取血压模式成功                   |
| READ_FAIL                     | 读取血压模式失败                   |
| CANCLE_ANGIO_ADJUSTER_SUCCESS | 取消动态血压调整成功               |
| CANCLE_ANGIO_ADJUSTER_FAIL    | 设置私人模式失败                   |
| ANGIO_ADJUSTER_ING            | 血压动态校准中                     |
| ANGIO_ADJUSTER_FAIL           | 血压动态校准失败                   |
| ANGIO_ADJUSTER_SUCCESS        | 血压动态校准成功                   |
| ANGIO_ADJUSTER_DEVICE_BUSY    | 血压动态校准过程中设备忙           |
| UNKONW                        | 未知状态                           |



### 血压功能设置和读取

#### 读取血压功能

```
VPOperateManager.getInstance().readBpFunctionState(writeResponse, IBPFunctionListener)
```

#### 设置血压功能

```
VPOperateManager.getInstance().settingBpFunctionState(writeResponse, IBPFunctionListener, isOpen)
```

功能接口以及参数说明

| 参数名              | 类型                | 描述                             |
| ------------------- | ------------------- | -------------------------------- |
| writeResponse       | IBleWriteResponse   | 写入操作的监听                   |
| IBPFunctionListener | IBPFunctionListener | 血压功能读取设置回调监听         |
| isOpen              | boolean             | 是否开启 true：打开， false:关闭 |

IBPFunctionListener

```
/**
 * 血压功能的状态返回
 */
public interface IBPFunctionListener extends IListener {
    /**
     * 返回血压功能的状态
     *
     * @param bpFunctionData 血压功能的状态
     */
    void onDataChange(BpFunctionData bpFunctionData);
}
```

BpFunctionData：血压功能状态

| 成本名    | 类型    | 描述             |
| --------- | ------- | ---------------- |
| isSupport | boolean | 是否支持血压检测 |
| isOpen    | boolean | 血压功能是否打开 |





## 闹钟功能

闹钟分为三大类闹钟：

1. 普通闹钟（仅支持3个）
2. 场景闹钟（支持20个）
3. 文字闹钟（支持10个）

连接成功的设备当且只支持一种闹钟。当用户进行设备密码校验操作，设备会更新上报设备的设备功能支持类型，其中就包括闹钟类型。（当设备进行密码校验时传入的监听【IDeviceFuctionDataListener】会上报闹钟类型 [请参考 密码校验](\#验证密码操作)）
闹钟包含对闹钟的增删改查功能。

### 普通闹钟

AlarmSetting：闹钟实体类

```
public class AlarmSetting {
    private int alarmTime;
    private boolean isOpen;

    /**
     * 时，分，是否开关
     *
     * @param alarmHour
     * @param alarmMinute
     * @param isOpen
     */
    public AlarmSetting(int alarmHour, int alarmMinute, boolean isOpen) {
        this.alarmTime = alarmHour * 60 + alarmMinute;
        this.isOpen = isOpen;
    }
```

| 成员名    | 类型    | 描述                                              |
| --------- | ------- | ------------------------------------------------- |
| alarmTime | int     | 闹钟时间 = （小时*60 + 分钟）                     |
| isOpen    | boolean | 是否打开，true为闹钟开启状态，false为闹钟关闭状态 |

#### 读取闹钟列表

使用举例：

```
VPOperateManager.getInstance().readAlarm(writeResponse, new IAlarmDataListener() {
                @Override
                public void onAlarmDataChangeListener(AlarmData alarmData) {
                    String message = "读取闹钟:\n" + alarmData.toString();
                    Logger.t(TAG).i(message);
                    sendMsg(message, 1);
                }
            });
```

| 参数名        | 类型               | 描述                                                         |
| ------------- | ------------------ | ------------------------------------------------------------ |
| writeResponse | IBleWriteResponse  | 命令写入回调                                                 |
| listener      | IAlarmDataListener | 闹钟数据的回调，当读、设置以及闹钟状态改变的时候该方法会被回调 |

AlarmData：闹钟列表封装类

| 成员名           | 类型               | 描述                                                         |
| ---------------- | ------------------ | ------------------------------------------------------------ |
| status           | EAalarmStatus      | 操作闹钟后的状态：<br />SETTING_SUCCESS：操作成功<br />SETTING_FAIL：操作失败<br />READ_SUCCESS：读取成功<br />READ_FAIL：读取失败<br />UNKONW：未知异常 |
| alarmSettingList | List<AlarmSetting> | 闹钟列表                                                     |

#### 设置闹钟

使用举例：

```
List<AlarmSetting> alarmSettingList = new ArrayList<>(3);

AlarmSetting alarmSetting1 = new AlarmSetting(14, 10, true);
AlarmSetting alarmSetting2 = new AlarmSetting(15, 20, true);
AlarmSetting alarmSetting3 = new AlarmSetting(16, 30, true);

alarmSettingList.add(alarmSetting1);
alarmSettingList.add(alarmSetting2);
alarmSettingList.add(alarmSetting3);

VPOperateManager.getInstance().settingAlarm(writeResponse, new IAlarmDataListener() {
    @Override
    public void onAlarmDataChangeListener(AlarmData alarmData) {
        String message = "设置闹钟:\n" + alarmData.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
}, alarmSettingList);
```



### 场景闹钟(新闹钟)

场景闹钟对于普通闹钟的区别在于手表可以设置更多的闹钟（最多20个场景闹钟）且闹钟的内容更加丰富，手表支持对应的场景图标。

Alarm2Setting:场景闹钟

| 成员名           | 类型    | 描述                                                         |
| ---------------- | ------- | ------------------------------------------------------------ |
| MAFlag           | String  | 闹钟的唯一标志位                                             |
| BluetoothAddress | String  | 闹钟所属的蓝牙地址                                           |
| alarmId          | int     | 闹钟序号，序号范围是[1-20]                                   |
| alarmHour        | int     | 保存都是24小时制,时                                          |
| alarmMinute      | int     | 保存都是24小时制，分                                         |
| repeatStatus     |         | 闹钟的重复状态(周一，周二，周三...周末)，<br/>  <p><br/>  要求格式为7位由（0,1组成的字符串），从右到左依次为周一，周二，..周六，周日<br/>  <p><br/>  1100000-表示周日,周六<br/>  <p><br/>  0000011-周二,周一<br/>  <p><br/>  如果是要设置非重复状态的闹钟，则设置为0000000<br/> |
| unRepeatDate     | String  | 闹钟非重复状态下，设定日期，<br/> <p><br/> 要求格式为 xxxx-xx-xx,<br/> <p><br/>如果是要设置重复状态的闹钟，则设置为0000-00-00 |
| scene            | int     | 闹钟的场景[0-20] 一共21种场景，默认为普通闹钟icon<br /><br />* 0:闹钟图标 * 1:睡眠 * 2:起坐 * 3:喝水 * 4:吃药 * 5:约会 * 6:读书 * 7:电影 * 8:音乐 * 9:购物 * 10:理发 * 11:生日 * 12:求婚 * 13:上班 * 14:育儿 * 15:亲子游玩 * 16:存钱 * 17:就医 * 18:遛狗 * 19:钓鱼 * 20:出行 |
| isOpen           | boolean | 是否打开，true为闹钟开启状态，false为闹钟关闭状态            |

EMultiAlarmOprate: 场景闹钟操作状态（枚举类型），当用户使用对闹钟进行增删改查的时候在相关的监听中该状态会被返回

| 类型                             | 描述                          |
| -------------------------------- | ----------------------------- |
| SETTING_SUCCESS                  | 设置成功【修改，添加】        |
| SETTING_FAIL                     | 设置失败【修改，添加】        |
| CLEAR_SUCCESS                    | 删除成功                      |
| CLEAR_FAIL                       | 删除失败                      |
| READ_SUCCESS                     | 读取成功                      |
| READ_FAIL                        | 读取失败                      |
| READ_SUCCESS_NULL                | 读取成功并没有闹钟            |
| READ_SUCCESS_SAVE                | 读取成功并保存到本地          |
| READ_SUCCESS_SAME_CRC            | 读取CRC一致 ,表明闹钟没有改变 |
| ALARM_FULL                       | 闹钟数达到上限                |
| ALARM_REPORT                     | 闹钟上报                      |
| ALARM_REPORT_DATE_ERROR          | 闹钟上报但数据错误            |
| DEVICE_ALARM_MODIFY              | 设备上修改闹钟                |
| DEVICE_ADD_ONE_TEXT_ALARM        | 设备添加一条闹钟              |
| DEVICE_DELETE_ONE_TEXT_ALARM,    | 设备端删除一条闹钟            |
| DEVICE_TEXT_ALARM_SWITCH_CHANGED | 设备文字闹钟开关状态改变      |
| UNKONW                           | 未知操作                      |

AlarmData2：场景闹钟列表封装类

| 成员名            | 类型                | 描述               |
| ----------------- | ------------------- | ------------------ |
| status            | EMultiAlarmOprate   | 场景闹钟的操作状态 |
| alarm2SettingList | List<Alarm2Setting> | 场景闹钟列表       |

#### 读取场景闹钟

使用举例：

```
VPOperateManager.getInstance().readAlarm2(writeResponse, new IAlarm2DataListListener() {
    @Override
    public void onAlarmDataChangeListListener(AlarmData2 alarmData2) {
        String message = "读取闹钟[新版]:\n" + alarmData2.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
});
```

#### 设置场景闹钟

使用举例：

```
private Alarm2Setting getMultiAlarmSetting() {
        int hour = 16;
        int minute = 33;
        int scene = 1;
        boolean isOpen = true;
        String repestStr = "1000010";
        String unRepeatDdate = "0000-00-00";
        return new Alarm2Setting(hour, minute, repestStr, scene, unRepeatDdate, isOpen);
    }
....

Alarm2Setting alarm2Setting = getMultiAlarmSetting();
VPOperateManager.getInstance().addAlarm2(writeResponse, new IAlarm2DataListListener() {
    @Override
    public void onAlarmDataChangeListListener(AlarmData2 alarmData2) {
        String message = "添加闹钟[新版]:\n" + alarmData2.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
}, alarm2Setting);
```

#### 删除场景闹钟

使用举例：

```
private Alarm2Setting getMultiAlarmSetting() {
        int hour = 16;
        int minute = 33;
        int scene = 1;
        boolean isOpen = true;
        String repestStr = "1000010";
        String unRepeatDdate = "0000-00-00";
        return new Alarm2Setting(hour, minute, repestStr, scene, unRepeatDdate, isOpen);
    }

....
int deleteID = 1;
Alarm2Setting alarm2Setting = getMultiAlarmSetting();
alarm2Setting.setAlarmId(deleteID);
VPOperateManager.getInstance().deleteAlarm2(writeResponse, new IAlarm2DataListListener() {
    @Override
    public void onAlarmDataChangeListListener(AlarmData2 alarmData2) {
        String message = "删除闹钟[新版]:\n" + alarmData2.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
    //String bluetoothAddress, int alarmId, int alarmHour, int alarmMinute, String repeatStatus, int scene, String unRepeatDate, boolean isOpen
}, alarm2Setting);
```



#### 修改场景闹钟

使用举例：

```
private Alarm2Setting getMultiAlarmSetting() {
        int hour = 16;
        int minute = 33;
        int scene = 1;
        boolean isOpen = true;
        String repestStr = "1000010";
        String unRepeatDdate = "0000-00-00";
        return new Alarm2Setting(hour, minute, repestStr, scene, unRepeatDdate, isOpen);
    }


....
Alarm2Setting alarm2Setting = getMultiAlarmSetting();
int modifyID = 2;
alarm2Setting.setAlarmId(modifyID);
alarm2Setting.setAlarmHour(10);
alarm2Setting.setOpen(false);
VPOperateManager.getInstance().modifyAlarm2(writeResponse, new IAlarm2DataListListener() {
    @Override
    public void onAlarmDataChangeListListener(AlarmData2 alarmData2) {
        String message = "修改闹钟[新版]:\n" + alarmData2.toString();
        Logger.t(TAG).i(message);
        sendMsg(message, 1);
    }
}, alarm2Setting);
```

### 文字闹钟

文字闹钟最多支持10组，TextAlarm2Setting(文字)继承自Alarm2Setting（场景），多了一个闹钟提示文字描述。

```
public class TextAlarm2Setting extends Alarm2Setting {

    /**
     * 闹钟信息
     */
    private String content;
    ...
```

TextAlarmData：文字闹钟列表封装类

| 成员名                | 类型                    | 描述               |
| --------------------- | ----------------------- | ------------------ |
| oprate                | EMultiAlarmOprate       | 文字闹钟的操作状态 |
| textAlarm2SettingList | List<TextAlarm2Setting> | 文字闹钟列表       |

ITextAlarmDataListener：文字闹钟操作的监听回调，当在手表上或手机上对文字闹钟进行增删改查时该监听会被回调

```
/**
 * Author: YWX
 * Date: 2021/9/24 14:40
 * Description: 文字闹钟操作回调
 */
interface ITextAlarmDataListener : IListener {

    /**
     * 闹钟数据的回调
     *
     * @param textAlarmData 闹钟数据
     */
    fun onAlarmDataChangeListListener(textAlarmData: TextAlarmData?)
}
```

#### 读取文字闹钟

使用举例：

```
VPOperateManager.getInstance().readTextAlarm(writeResponse, new ITextAlarmDataListener() {
    @Override
    public void onAlarmDataChangeListListener(TextAlarmData textAlarmData) {
        EMultiAlarmOprate OPT = textAlarmData.getOprate();
        boolean isOk = OPT == EMultiAlarmOprate.READ_SUCCESS ||
                OPT == EMultiAlarmOprate.READ_SUCCESS_SAME_CRC ||
                OPT == EMultiAlarmOprate.READ_SUCCESS_SAVE;
        if (isOk) {
            mSettings.clear();
            mSettings.addAll(textAlarmData.getTextAlarm2SettingList());
            mAdapter.notifyDataSetChanged();
        }
        showMsg(isOk ? "读取文字闹钟成功" : "读取文字闹钟失败");
    }
});
```

| 参数名                 | 类型                   | 描述             |
| ---------------------- | ---------------------- | ---------------- |
| writeResponse          | IBleWriteResponse      | 写入操作的监听   |
| ITextAlarmDataListener | ITextAlarmDataListener | 文字闹钟改变回调 |

#### 增加文字闹钟

使用举例：

```
  private TextAlarm2Setting getTextAlarm2Setting() {
        String content = mEditText.getText().toString();
        if (TextUtils.isEmpty(content)) {
            content = "大郎，该吃饭了 @^_^@ !";
        }
        String strHour = etHour.getText().toString();
        String strMinute = etMinute.getText().toString();
        TextAlarm2Setting setting = new TextAlarm2Setting();
        setting.setOpen(true);
        setting.setRepeatStatus("1111111");
        setting.setUnRepeatDate("0000-00-00");
        setting.setAlarmHour(TextUtils.isEmpty(strHour) ? new Random().nextInt(24) : Integer.parseInt(strHour));
        setting.setAlarmMinute(TextUtils.isEmpty(strMinute) ? new Random().nextInt(60) : Integer.parseInt(strMinute));
        setting.setContent(content);
        return setting;
    }

....
TextAlarm2Setting setting = getTextAlarm2Setting();
VPOperateManager.getInstance().addTextAlarm(writeResponse, new ITextAlarmDataListener() {
    @Override
    public void onAlarmDataChangeListListener(TextAlarmData textAlarmData) {
        Logger.t(TAG).e("添加闹钟 --》" + textAlarmData.toString());
        EMultiAlarmOprate OPT = textAlarmData.getOprate();
        showMsg("添加闹钟 --》" + (textAlarmData.getOprate() == EMultiAlarmOprate.SETTING_SUCCESS ? "成功" : "失败"));
        if (OPT == EMultiAlarmOprate.ALARM_FULL) {
            showMsg("闹钟已满（最多添加十个）");
        } else if (OPT == EMultiAlarmOprate.SETTING_SUCCESS) {
            showMsg("闹钟添加成功");
            mSettings.clear();
            mSettings.addAll(textAlarmData.getTextAlarm2SettingList());
            mAdapter.notifyDataSetChanged();
        } else if (OPT == EMultiAlarmOprate.SETTING_FAIL) {
            showMsg("闹钟添加失败");
        }
    }
}, setting);
```

| 参数名                 | 类型                   | 描述               |
| ---------------------- | ---------------------- | ------------------ |
| writeResponse          | IBleWriteResponse      | 写入操作的监听     |
| ITextAlarmDataListener | ITextAlarmDataListener | 文字闹钟改变回调   |
| setting                | TextAlarm2Setting      | 需要添加的闹钟实体 |

#### 删除文字闹钟

使用举例：

```
VPOperateManager.getInstance().deleteTextAlarm(writeResponse, new ITextAlarmDataListener() {
    @Override
    public void onAlarmDataChangeListListener(TextAlarmData textAlarmData) {
        EMultiAlarmOprate OPT =  textAlarmData.getOprate();
        if(OPT == EMultiAlarmOprate.CLEAR_SUCCESS) {
            showMsg("闹钟删除成功");
            mSettings.clear();
            mSettings.addAll(textAlarmData.getTextAlarm2SettingList());
            mAdapter.notifyDataSetChanged();
        } else {
            showMsg("删除失败");
        }
    }
}, textAlarm);
```

| 参数名                 | 类型                   | 描述               |
| ---------------------- | ---------------------- | ------------------ |
| writeResponse          | IBleWriteResponse      | 写入操作的监听     |
| ITextAlarmDataListener | ITextAlarmDataListener | 文字闹钟改变回调   |
| textAlarm              | TextAlarm2Setting      | 需要删除的闹钟实体 |

#### 修改文字闹钟

使用举例：

```
VPOperateManager.getInstance().modifyTextAlarm(writeResponse, new ITextAlarmDataListener() {
    @Override
    public void onAlarmDataChangeListListener(TextAlarmData textAlarmData) {
        showMsg("修改闹钟 --》" + (textAlarmData.getOprate() == EMultiAlarmOprate.SETTING_SUCCESS ? "成功" : "失败"));
        mSettings.clear();
        mSettings.addAll(textAlarmData.getTextAlarm2SettingList());
        mAdapter.notifyDataSetChanged();
    }
}, setting);
```

| 参数名                 | 类型                   | 描述               |
| ---------------------- | ---------------------- | ------------------ |
| writeResponse          | IBleWriteResponse      | 写入操作的监听     |
| ITextAlarmDataListener | ITextAlarmDataListener | 文字闹钟改变回调   |
| textAlarm              | TextAlarm2Setting      | 需要修改的闹钟实体 |





## 天气功能

当手表支持天气时, （当设备进行密码校验时传入的监听【deviceFunctionDataListener】会上报天气功能有无 [请参考 密码校验](#验证密码操作)）
天气包含以下功能

1. 天气数据设置
2. 天气开关以及单位设置

### 天气数据设置

天气设置调用方法

```
VPOperateManager.getInstance().settingWeatherData(writeResponse, weatherData, IWeatherStatusDataListener)
```

| 参数名        | 类型                       | 描述                 |
| ------------- | -------------------------- | -------------------- |
| writeResponse | IBleWriteResponse          | 命令写入回调         |
| weatherData   | WeatherData                | 天气数据             |
| listener      | IWeatherStatusDataListener | 天气数据设置结果回调 |

WeatherData：天气数据

| 成员名                | 类型                    | 描述                                                         |
| --------------------- | ----------------------- | ------------------------------------------------------------ |
| crc                   | int                     | crc可以根据更新时间或全体数据拼接成数据的CRC，确保唯一就可以 <br />（当crc相同时则不需要更新天气数据，可以避免过快频率的更新天气数据） |
| cityName              | String                  | 城市名，具体城市的UTF-8编码                                  |
| source                | int                     | 天气数据的来源，比如是雅虎还是和风,(此处可以不填)            |
| timeBean              | TimeData                | 最后更新时间                                                 |
| weatherEvery3HourList | List<WeatherEvery3Hour> | 每3小时天气预报列表                                          |
| weatherEverdayList    | List<WeatherEveryDay>   | 每天天气预报列表                                             |

WeatherEvery3Hour：三小时天气预报

| 成员名           | 类型     | 描述                                                         |
| ---------------- | -------- | ------------------------------------------------------------ |
| timeBean         | TimeData | 当前的时间，年月日时分，精确到时分秒                         |
| temperatureF     | int      | 华氏度                                                       |
| temperatureC     | int      | 摄氏度                                                       |
| yellowLevel      | int      | 紫外线强度指数                                               |
| weatherState     | int      | 天气状态，此值是一个指定范围内的int值，值域判断如下：<br/>  0-4 晴<br/>  5-12    晴转多云<br/>  13-16   阴天<br/>  17-20   阵雨<br/>  21-24   雷阵雨<br/>  25-32   冰雹<br/>  33-40   小雨<br/>  41-48   中雨<br/>  49-56   大雨<br/>  57-72   暴雨<br/>  73-84   小雪<br/>  85-100  大雪<br/>  101-155 多云 |
| windLevel        | String   | 风向等级,如果风力是一个范围值，请用‘-’连接，例如"3-5";如果是单个值，直接"3" |
| canSeeWay        | double   | 能见度单位m,3.16                                             |
| relativeHumidity | int      | 相对湿度， 有效值范围：0-100，只有当设备支持该功能是设置才有效，是否支持请参考vpBleManager.functionCheck.checkWeatherRelativeHumidity() |

WeatherEveryDay：每天天气预报

| 成员名               | 类型     | 描述                                                         |
| -------------------- | -------- | ------------------------------------------------------------ |
| timeBean             | TimeData | 年月日时分                                                   |
| temperatureMaxF      | int      | 最大华氏度                                                   |
| temperatureMinF      | int      | 最小华氏度                                                   |
| temperatureMaxC      | int      | 最大摄氏度                                                   |
| temperatureMinC      | int      | 最小摄氏度                                                   |
| yellowLevel          | int      | 紫外线强度指数                                               |
| weatherStateWhiteDay | int      | 白天天气状态，此值是一个指定范围内的int值，值域判断如下：<br/>  0-4 晴<br/>  5-12    晴转多云<br/>  13-16   阴天<br/>  17-20   阵雨<br/>  21-24   雷阵雨<br/>  25-32   冰雹<br/>  33-40   小雨<br/>  41-48   中雨<br/>  49-56   大雨<br/>  57-72   暴雨<br/>  73-84   小雪<br/>  85-100  大雪<br/>  101-155 多云 |
| weatherStateNightDay | int      | 夜间天气状态，此值是一个指定范围内的int值，值域判断如下：<br/>  0-4 晴<br/>  5-12    晴转多云<br/>  13-16   阴天<br/>  17-20   阵雨<br/>  21-24   雷阵雨<br/>  25-32   冰雹<br/>  33-40   小雨<br/>  41-48   中雨<br/>  49-56   大雨<br/>  57-72   暴雨<br/>  73-84   小雪<br/>  85-100  大雪<br/>  101-155 多云 |
| windLevel            | String   | 风向等级,如果风力是一个范围值，请用‘-’连接，例如"3-5";如果是单个值，直接"3" |
| canSeeWay            | double   | 能见度单位m,3.16                                             |

IWeatherStatusDataListener：天气数据设置结果回调，当天气数据设置成功，或天气开关，天气单位发生改变时该方法会被回调

```java
/**
 * 天气数据的监听，返回操作的状态
 */
public interface IWeatherStatusDataListener extends IListener {
    /**
     * 天气数据的回调
     *
     * @param weatherStatusData
     */
    void onWeatherDataChange(WeatherStatusData weatherStatusData);
}
    /**
     * 设置天气状态成功
     */
    SETTING_STATUS_SUCCESS,
    /**
     * 设置天气状态失败
     */
    SETTING_STATUS_FAIL,
    /**
     * 设置天气数据成功
     */
    SETTING_CONTENT_SUCCESS,
    /**
     * 设置天气数据失败
     */
    SETTING_CONTENT_FAIL,
    /**
     * 读取成功
     */
    READ_SUCCESS,
    /**
     * 读取失败
     */
    READ_FAIL,
    /**
     * 未知
     */
    UNKONW;

```

WeatherStatusData：天气状态数据

| 成员名      | 类型                 | 描述                                                         |
| ----------- | -------------------- | ------------------------------------------------------------ |
| oprate      | EWeatherOprateStatus | 天气操作状态：<br />SETTING_STATUS_SUCCESS：设置天气状态成功<br />SETTING_STATUS_FAIL：设置天气状态失败<br />SETTING_CONTENT_SUCCESS：设置天气数据成功<br />SETTING_CONTENT_FAIL：设置天气数据失败<br />READ_SUCCESS：读取成功<br />READ_FAIL：读取失败<br />UNKONW：未知状态 |
| crc         | int                  | 当前天气的crc                                                |
| isOpen      | boolean              | 是否打开天气功能                                             |
| weatherType | EWeatherType         | 天气的类型（华氏度，摄氏度）：<br />C：摄氏度<br />F：华氏度 |

天气设置代码示例：

```kotlin
 private fun setWeatherData(cityName: String) {
        //CRC
        val crc = 0
        //城市名称
        val cityName = cityName
        //数据来源
        val source = 0 //默认0， 用户可以自定定义，比如通过和风天气获取，通过VC天气获取，或者通过自己服务器获取等等
        //最近更新时间
        val year = TimeData.getSysYear()
        val month = TimeData.getSysMonth()
        val day = TimeData.getSysDay()
        val hour = TimeData.getSysHour()
        val minute = TimeData.getSysMiute()
        val lasTimeUpdate = TimeData(year, month, day, hour, minute, 0)
        val isSupportRelativeHumidity = vpBleManager.functionCheck.checkWeatherRelativeHumidity()
        //天气列表（以小时为单位）
        val weatherEvery3HourList: MutableList<WeatherEvery3Hour> = ArrayList<WeatherEvery3Hour>()
        for (i in 0..23) {
            val hourTime = TimeData(year, month, day, i, 1, 0)
            val weatherEvery3Hour =
                WeatherEvery3Hour(hourTime, c2f(i), i, YR(), WR(), "3-4", 15.0)
            if (isSupportRelativeHumidity) {
                weatherEvery3Hour.relativeHumidity = RHR()
            }
            weatherEvery3HourList.add(weatherEvery3Hour)
        }

        for (i in 0..23) {
            val hourTime = TimeData(year, month, day + 1, i, 1, 0)
            val weatherEvery3Hour =
                WeatherEvery3Hour(hourTime, c2f(i + 5), i + 5, YR(), WR(), "3-4", 15.0)
            if (isSupportRelativeHumidity) {
                weatherEvery3Hour.relativeHumidity = RHR()
            }
            weatherEvery3HourList.add(weatherEvery3Hour)
        }

        for (i in 0..23) {
            val hourTime = TimeData(year, month, day + 2, i, 1, 0)
            val weatherEvery3Hour =
                WeatherEvery3Hour(hourTime, c2f(i + 10), i + 10, YR(), WR(), "3-4", 15.0)
            if (isSupportRelativeHumidity) {
                weatherEvery3Hour.relativeHumidity = RHR()
            }
            weatherEvery3HourList.add(weatherEvery3Hour)
        }

        /**
         * 天气状态
         * 0-4	晴
         * 5-12	晴转多云
         * 13-16	阴天
         * 17-20	阵雨
         * 21-24	雷阵雨
         * 25-32	冰雹
         * 33-40	小雨
         * 41-48	中雨
         * 49-56	大雨
         * 57-72	暴雨
         * 73-84	小雪
         * 85-100	大雪
         * 101-155	多云
         */
        //天气列表（以天为单位）
        val weatherEveryDayList: MutableList<WeatherEveryDay> = ArrayList()
        val everyDay0 = TimeData(
            year, month, day,
            Calendar.getInstance().get(Calendar.HOUR_OF_DAY),
            Calendar.getInstance().get(Calendar.MINUTE), 0
        )
        val weatherEveryDay0 = WeatherEveryDay(
            everyDay0,
            c2f(23),
            c2f(0),
            23,
            0, 10, weatherEvery3HourList.get(0).weatherState, weatherEvery3HourList.get(1)!!.weatherState, "10-12", 5.2
        )
        weatherEveryDayList.add(weatherEveryDay0)

        val everyDay1 = TimeData(year, month, day + 1, 0, 0, 0)
        val everyDay2 = TimeData(year, month, day + 2, 0, 0, 0)
        val weatherEveryDay1 = WeatherEveryDay(
            everyDay1,
            c2f(28),
            c2f(5),
            28,
            5, 10, weatherEvery3HourList.get(24).weatherState, weatherEvery3HourList.get(1 + 24)!!.weatherState, "10-12", 5.2
        )

        val weatherEveryDay2 = WeatherEveryDay(
            everyDay2,
            c2f(33),
            c2f(10),
            33,
            10, 10, weatherEvery3HourList.get(24 + 24).weatherState, weatherEvery3HourList.get(1 + 24 + 24)!!.weatherState, "10-12", 5.2
        )
        weatherEveryDayList.add(weatherEveryDay1)
        weatherEveryDayList.add(weatherEveryDay2)
        val weatherData = WeatherData(crc, cityName, source, lasTimeUpdate, weatherEvery3HourList, weatherEveryDayList)
        setWriteCmdTAG(2)
        ccvWeatherControl.clearTestInfo()
        ccvWeatherControl.appendBlueMiddleText("⏯️开始设置天气数据...")
        vpBleManager.settingWeatherData(defaultResponse, weatherData, this)
    }

    /**
     * 随机紫外线强度指数
     */
    private fun YR(): Int {
        val random = Random()
        return random.nextInt(6)
    }

    /**
     * 相对湿度（0-100）
     */
    private fun RHR(): Int {
        val random = Random()
        return random.nextInt(101)
    }

    /**
     * 随机天气类型
     */
    private fun WR(): Int {
        val random = Random()
        return random.nextInt(155)
    }

    /**
     * 随机气温
     */
    private fun c2f(c: Int): Int {
        return (32f + c * 1.8f).toInt()
    }
```



### 天气开关以及单位设置

```
VPOperateManager.getInstance().settingWeatherStatusInfo(writeResponse, weatherStatusSetting, listener)
```

| 参数名               | 类型                       | 描述                 |
| -------------------- | -------------------------- | -------------------- |
| writeResponse        | IBleWriteResponse          | 命令写入回调         |
| weatherStatusSetting | WeatherStatusSetting       | 天气开关和单位设置   |
| listener             | IWeatherStatusDataListener | 天气数据设置结果回调 |

WeatherStatusSetting：天气单位和开关设置

| 成员名   | 类型         | 描述                                                         |
| -------- | ------------ | ------------------------------------------------------------ |
| crc      | int          | 当前天气的crc, 进行天气设置时，如果天气数据没有改变crc请传入上次保存的天气crc值 |
| isOpen   | boolean      | 是否打开天气功能，true:打开，false:关闭                      |
| eWeather | EWeatherType | 天气的类型（华氏度，摄氏度）：<br />C：摄氏度<br />F：华氏度 |

天气单位和开关代码示例：

```
WeatherStatusSetting weatherStatusSetting = new WeatherStatusSetting(crc, true, EWeatherType.C);
VPOperateManager.getInstance().settingWeatherStatusInfo(writeResponse, weatherStatusSetting, new IWeatherStatusDataListener() {
    @Override
    public void onWeatherDataChange(WeatherStatusData weatherStatusData) {
        String message = "settingWeatherStatusInfo onWeatherDataChange read:\n" + weatherStatusData.toString();
        Logger.t(TAG).i(message);
    }
});
```





## 查找手机功能

#### 设置查找手机监听

###### 接口

```kotlin
settingFindPhoneListener(findPhonelistener)
```

###### 参数解释

| 参数名            | 类型               | 描述           |
| ----------------- | ------------------ | -------------- |
| findPhonelistener | IFindPhonelistener | 查找手机的监听 |

###### 返回数据

**IFindPhonelistener**--查找手机的监听

```kotlin
/**
 * 接收到此回调时，手机应该做相应的反馈提醒用户，如振动，响铃等
 */
fun findPhone()
```

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().settingFindPhoneListener {
    val message = "(监听到手环要查找手机)-where is the phone,make some noise!"

}
```





## 久坐功能

#### 前提

需设备支持久坐功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportLongseat
```

#### 读取久坐设置

需设置支持久坐

###### 接口

```
readLongSeat(bleWriteResponse, longSeatDataListener)
```

###### 参数解释

| 参数名               | 类型                  | 描述           |
| -------------------- | --------------------- | -------------- |
| bleWriteResponse     | IBleWriteResponse     | 写入操作的监听 |
| longSeatDataListener | ILongSeatDataListener | 久坐数据监听   |

###### 返回数据

**ILongSeatDataListener** --久坐数据监听

```kotlin
/**
 * 返回久坐的数据
 *
 * @param longSeat 久坐数据
 */
fun onLongSeatDataChange(longSeat:LongSeatData)
```

**LongSeatData**--久坐数据

| 变量        | 类型            | 描述                           |
| ----------- | --------------- | ------------------------------ |
| status      | ELongSeatStatus | 久坐操作的状态                 |
| startHour   | Int             | 开始时间的小时                 |
| startMinute | Int             | 开始时间的分钟                 |
| endHour     | Int             | 结束时间的小时                 |
| endMinute   | Int             | 结束时间的分钟                 |
| threshold   | Int             | 阈值：多久没动过，手表就会提醒 |
| isOpen      | Boolean         | 开关状态                       |

**ELongSeatStatus**--久坐操作的状态

| 变量          | 描述         |
| ------------- | ------------ |
| OPEN_SUCCESS  | 打开成功     |
| OPEN_FAIL     | 打开失败     |
| CLOSE_SUCCESS | 关闭成功     |
| CLOSE_FAIL    | 关闭失败     |
| READ_SUCCESS  | 读取成功     |
| READ_FAIL     | 读取失败     |
| UNSUPPORT     | 不支持此功能 |
| UNKONW        | 未知状态     |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().readLongSeat(
    writeResponse
) { longSeat ->
    val message = "设置久坐-读取:\n$longSeat"

}
```



#### 设置久坐

需设备支持久坐功能

###### 接口

```
settingLongSeat(IBleWriteResponse bleWriteResponse, LongSeatSetting longSeatSetting, ILongSeatDataListener longSeatDataListener)
```

###### 参数解释

| 参数名               | 类型                  | 描述           |
| -------------------- | --------------------- | -------------- |
| bleWriteResponse     | IBleWriteResponse     | 写入操作的监听 |
| longSeatSetting      | LongSeatSetting       | 久坐设置       |
| longSeatDataListener | ILongSeatDataListener | 久坐数据监听   |

**LongSeatSetting**--久坐设置

| 参数名      | 类型    | 描述                           |
| ----------- | ------- | ------------------------------ |
| startHour   | Int     | 开始时间的小时                 |
| startMinute | Int     | 开始时间的分钟                 |
| endHour     | Int     | 结束时间的小时                 |
| endMinute   | Int     | 结束时间的分钟                 |
| threshold   | Int     | 阈值：多久没动过，手表就会提醒 |
| isOpen      | Boolean | 开关状态                       |

###### 返回数据

同【[读取久坐设置](#读取久坐设置)】返回的数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().settingLongSeat(
    writeResponse, LongSeatSetting(10, 40, 12, 40, 40, false)
) { longSeat ->
    val message = "设置久坐:\n$longSeat"

}
```





## 拍照功能

#### 前提

设备需支持拍照功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportCamera
```

#### 进入拍照模式

设备需支持拍照功能

###### 接口

```
startCamera(bleWriteResponse, cameraDataListener)
```

###### 参数解释

| 参数名             | 类型                | 描述                                                         |
| ------------------ | ------------------- | ------------------------------------------------------------ |
| bleWriteResponse   | IBleWriteResponse   | 写入操作的监听                                               |
| cameraDataListener | ICameraDataListener | 拍照操作的回调,返回进入拍照模式成功/失败,可以/不可以拍照,退出拍照模式成功/失败 |

###### 返回数据

**ICameraDataListener**--拍照操作的回调

```kotlin
/**
 * 返回拍照的状态
 *
 * @param oprateStatus
 */
fun OnCameraDataChange(oprateStatus:ECameraStatus)
```

**ECameraStatus**--拍照状态

| 变量              | 描述             |
| ----------------- | ---------------- |
| OPEN_SUCCESS      | 进入拍照模式成功 |
| OPEN_FALI         | 进入拍照模式失败 |
| TAKEPHOTO_CAN     | 进行拍照         |
| TAKEPHOTO_CAN_NOT | 不可以进行拍照   |
| CLOSE_SUCCESS     | 退出拍照成功     |
| CLOSE_FAIL        | 退出拍照失败     |
| UNKONW            | 未知             |

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().startCamera(
    writeResponse
) { cameraStatus ->

}
```

#### 退出拍照模式

需设备支持拍照且已进入拍照模式

###### 接口

```
stopCamera(IBleWriteResponse bleWriteResponse, ICameraDataListener cameraDataListener)
```

###### 参数解释

同【[进入拍照模式](#进入拍照模式)】参数一致

###### 返回数据

同【[进入拍照模式](#进入拍照模式)】返回数据一致

###### 示例代码

```kotlin
//        kotlin code
VPOperateManager.getInstance().stopCamera(
    writeResponse
) { cameraStatus ->

}
```





## OTA升级功能

#### 获取当前固件版本号

###### 前提

设备已连接

**注意：**OTA过程较长，如果电池电量不足，传输过程可能会因低电关机，建议电池电量在30%以上，才允许升级；

###### 接口

在【[验证密码](#验证密码操作)】操作后，返回的pwdDataListener数据中包含了当前固件版本号

###### 示例代码

```
pwdData.deviceVersion
```



#### 获取新固件版本号以及升级描述

###### 前提

设备已连接且已知晓设备版本号

###### 接口

```
getOadVersion(oadSetting, listener)
```

###### 参数解释

| 参数名     | 类型                    | 描述         |
| ---------- | ----------------------- | ------------ |
| oadSetting | OadSetting              | 校验版本设置 |
| listener   | OnGetOadVersionListener | 校验版本监听 |

**OadSetting**--校验版本设置

| 参数名              | 类型    | 描述                                                         |
| ------------------- | ------- | ------------------------------------------------------------ |
| deviceAddressString | String  | 设备地址(必要)                                               |
| deviceVersion       | String  | 设备版本(必要)                                               |
| deviceTestVersion   | String  | 设备测试版本(必要)                                           |
| deviceNumber        | String  | 设备号(必要)                                                 |
| isOadModel          | Boolean | 固件升级模式(必要)                                           |
| isDebug             | Boolean | 调试模式(可不传),true表示使用的是我司服务器的调试端口，false表示使用的是我司服务器的发布端口， |
| hostUrl             | String  | 主机地址，传输格式为：http://www.baidu.com;可不传,默认为我司服务器;慎用！！！使用前先对接我司开发人员 |
| isAutoDownload      | Boolean | 是否检测版本后自动下载                                       |

###### 返回数据

**OnGetOadVersionListener **-- 校验版本回调

```java
/**
 * 返回此设备在服务器的最新版本信息
 *
 * @param deviceNumber  设备号
 * @param deviceVersion 最新版本
 * @param des           升级描述
 * @param netIsNew      网络版本大于本地版本，需要更新
 */
void onNetOadInfo(int deviceNumber, String deviceVersion, String des, boolean netIsNew);

void onNetOadDetailInfo(OadFileBean oadFileBean,boolean netIsNew);
```

**OadFileBean** -- 设备升级文件信息

| 变量          | 类型   | 描述            |
| ------------- | ------ | --------------- |
| deviceNumber  | String | 新固件设备号    |
| deviceVersion | String | 新固件版本      |
| downUrl       | String | 新固件下载的url |
| size          | String | 新固件的大小    |
| md5           | String | 新固件md5       |
| des           | String | 新版本升级描述  |
| alertType     | int    | 升级弹窗提醒类型 |



#### 下载新固件

根据获取到的新固件下载地址，进行正常的网络下载即可



#### 杰理平台设备OTA升级

注意，杰理OTA升级过程一般比较长，大概在10-20分钟范围内，升级过程中需要保持手表手机电量充足，且升级中APP处于前台。（部分android系统会将处于后台的app的蓝牙操作视为耗电运行，可能会将蓝牙传输挂起，从而导致ota升级失败）

杰理OTA流程分为三阶段，
第一阶段：OTA文件传输，此过程升级时长视升级文件大小而定。onProgress 方法正常情况下progress值从0.00到99.9

第二阶段：内部文件copy, onProgress 会快速从0.00到99.9

第三阶段：此阶段为内部升级，设备回主动断开连接，并回调onNeedReconnect方法，此时设备会自动更改设备名为DFULang，且设备地址在原有的设备地址+1

SDK会自动搜索重连DFULang设备，连接成功后，SDK会触发内部升级， onProgress 会快速从0.00到100, 并回调onOTASuccess方法

###### 前提

需设备为杰理设备且已完成【[打开杰理文件系统](#打开杰理文件系统)】，并且已经下载好新固件

###### 接口

```
VPOperateManager.getInstance().startJLDeviceOTAUpgrade(firmwareFilePath, listener)
```

###### 参数解释

| 参数名           | 类型                              | 描述                      |
| ---------------- | --------------------------------- | ------------------------- |
| firmwareFilePath | String                            | 本地存放的OTA升级文件路径 |
| listener         | JLOTAHolder.OnJLDeviceOTAListener | 杰理设备OTA监听           |

###### 返回数据

OnJLDeviceOTAListener：杰理OTA升级监听

```java
public interface OnJLDeviceOTAListener {

    /**
     * 开始OTA
     */
    void onOTAStart();

    /**
     * 升级进度，保留小数点后两位
     *
     * @param progress 升级进度[0.00 - 100]
     */
    void onProgress(float progress);

    /**
     * 需要重连时回调
     *
     * @param address          设备地址
     * @param dfuLangAddress   dfuLang状态下的设备地址： address+1
     * @param isReconnectBySdk 是否由SDK内部自动重连，完成ota最后一阶段
     */
    void onNeedReconnect(String address, String dfuLangAddress, boolean isReconnectBySdk);

    /**
     * OTA成功
     */
    void onOTASuccess();

    /**
     * OTA升级失败
     *
     * @param error 失败原因
     */
    void onOTAFailed(BaseError error);
}
```

###### 示例代码

```java
private void startOTA() {
        String firmwareFilePath = "/storage/emulated/0/Android/data/com.timaimee.vpdemo/files/hband/jlOta/KH32_9626_00320800_OTA_UI_230421_19.zip";
        tvOTAInfo.setText(firmwareFilePath);
        VPOperateManager.getInstance().startJLDeviceOTAUpgrade(firmwareFilePath, new JLOTAHolder.OnJLDeviceOTAListener() {
            @Override
            public void onOTAStart() {
                Logger.t(TAG).e("【杰理OTA】--->OTA升级【开始】");
                tvOTAInfo.setText("开始升级");
            }

            @Override
            public void onProgress(float progress) {
                Logger.t(TAG).e("【杰理OTA】--->OTA升级中:" + progress + "%");
                tvOTAProgress.setText(String.format(Locale.CHINA, "%.2f", progress) + "%");
                pbOTAProgress.setProgress((int) (progress * 100));
            }

            @Override
            public void onNeedReconnect(String address, String dfuLangAddress, boolean isReconnectBySdk) {
                Logger.t(TAG).e("【杰理OTA】--->OTA升级dfuLang重连中: address = " + address + " , dfuLangAddress = " + dfuLangAddress + " , 是否由SDK重连 = " + isReconnectBySdk);
                tvOTAInfo.setText("数据传输结束，开始搜索DFULang设备->设备内部升级");
            }

            @Override
            public void onOTASuccess() {
                Logger.t(TAG).e("【杰理OTA】--->OTA升级【成功】");
                tvOTAInfo.setText("OTA升级成功");
                tvOTAProgress.setText("100%");
            }

            @Override
            public void onOTAFailed(com.jieli.jl_bt_ota.model.base.BaseError error) {
                Logger.t(TAG).e("【杰理OTA】--->OTA升级【失败】:" + error.toString());
                tvOTAInfo.setText("升级失败，error: code = " + error.getSubCode() + " , msg = " + error.getMessage());
            }
        });
    }
```



#### Nordic平台设备OTA升级

nordic OTA平台升级时因为nordic 升级内部也有可能会建立gatt连接，如果ota遇到异常现象可以尝试在设备连接断开后再调用noridc ota升级。

###### 添加依赖

```groovy
implementation 'no.nordicsemi.android:mcumgr-core:2.7.4'
implementation 'no.nordicsemi.android:mcumgr-ble:2.7.4'
implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.1.0'
implementation 'no.nordicsemi.android.support.v18:scanner:1.4.2'
```

###### 前提

需设备为noridc设备。判断接口如下：

```java
VpSpGetUtil.getVpSpVariInstance(mContext).isNewNordicDevice()
```

###### 接口

```
VPOperateManager.getInstance().startNordicOtaUpgrade(firmwareFilePath, listener)
```

###### 参数解释

| 参数名           | 类型                | 描述                      |
| ---------------- | ------------------- | ------------------------- |
| firmwareFilePath | String              | 本地存放的OTA升级文件路径 |
| listener         | OnMcuMgrOtaListener | Nordic设备OTA监听         |

###### 返回数据

OnMcuMgrOtaListener：Nordic OTA升级监听

```java
/**
 * MCU Manager OTA 升级监听器
 * Listener for MCU Manager OTA upgrade events
 */
public interface OnMcuMgrOtaListener {

    /**
     * 升级开始
     * Upgrade started
     * @param controller 固件升级控制器
     *                   Firmware upgrade controller
     */
    void onUpgradeStarted(FirmwareUpgradeController controller);

    /**
     * 升级状态改变
     * Upgrade state changed
     * @param prevState 上一个状态
     *                  Previous state
     * @param newState  新状态
     *                  New state
     */
    void onStateChanged(FirmwareUpgradeManager.State prevState, FirmwareUpgradeManager.State newState);

    /**
     * 升级完成
     * Upgrade completed successfully
     */
    void onUpgradeCompleted();

    /**
     * 升级失败
     * Upgrade failed
     * @param state 失败时所处的状态
     *              State when failure occurred
     * @param error 升级异常
     *              Upgrade exception
     */
    void onUpgradeFailed(FirmwareUpgradeManager.State state, McuMgrException error);

    /**
     * 升级已取消
     * Upgrade canceled
     * @param state 取消时所处的状态
     *              State when canceled
     */
    void onUpgradeCanceled(FirmwareUpgradeManager.State state);

    /**
     * 上传进度改变
     * Upload progress changed
     * @param bytesSent 已发送的字节数
     *                  Bytes sent
     * @param imageSize 固件总大小
     *                  Total firmware image size
     * @param timestamp 时间戳
     *                  Timestamp
     */
    void onUploadProgressChanged(int bytesSent, int imageSize, long timestamp);

}
```

#### 中科平台设备OTA升级

###### 前提

需设备为中科设备。判断接口如下：

```java
VpSpGetUtil.getVpSpVariInstance(mContext).isZKDevice()
```

###### 接口

```
VPOperateManager.getInstance().startZkOtaUpgrade(firmwareFilePath, listener)
```

###### 参数解释

| 参数名           | 类型                  | 描述                      |
| ---------------- | --------------------- | ------------------------- |
| firmwareFilePath | String                | 本地存放的OTA升级文件路径 |
| listener         | IZkOtaUpgradeListener | 中科设备OTA监听           |

###### 返回数据

IZkOtaUpgradeListener：中科OTA升级监听

```java
package com.veepoo.protocol.zk;

/**
 * 中科OTA升级监听接口
 * ZK OTA Upgrade Listener
 *
 * @author KYM
 * @date 2025/3/27
 */
public interface IZkOtaUpgradeListener {

    /**
     * OTA升级准备完成
     * OTA upgrade is ready
     */
    void onOtaUpgradeReady();

    /**
     * OTA升级开始
     * OTA upgrade started
     */
    void onOtaUpgradeStart();

    /**
     * OTA升级进度回调
     * OTA upgrade progress callback
     *
     * @param progress 升级进度（0-100）| upgrade progress (0-100)
     */
    void onOtaUpgradeUpdating(int progress);

    /**
     * OTA升级已暂停
     * OTA upgrade paused
     */
    void onOtaUpgradePause();

    /**
     * OTA升级继续
     * OTA upgrade continued
     */
    void onOtaUpgradeContinue();

    /**
     * OTA升级成功
     * OTA upgrade success
     */
    void onOtaUpgradeSuccess();

    /**
     * OTA升级等待完成（数据传输完毕，设备即将重启）
     * OTA upgrade waiting for finish (data transfer completed, device will restart automatically)
     */
    void onOtaUpgradeWaitFinish();

    /**
     * OTA升级失败
     * OTA upgrade failed
     *
     * @param code 错误码 | error code
     *             601：未初始化               | Not initialized
     *             602：读取文件失败           | Read file failed
     *             1001：设备拒绝升级          | Device refused upgrade
     *             1003：接收超时              | Receive timeout
     *             1004：TWS已断开，停止升级    | TWS disconnected, upgrade stopped
     *             1：固件相同，无需升级        | Firmware version is the same
     *             2：Key不匹配                | Key mismatch
     *             3：CRC校验错误              | CRC error
     *
     * @param msg 错误描述信息 | error message
     */
    void onOtaUpgradeFail(int code, String msg);
}
```



## 联系人功能

前提

设备需支持联系人功能，判断条件如下：

```
boolean isHaveContactFunction = VpSpGetUtil.getVpSpVariInstance(this).isSupportContactFunction();
```

是否支持紧急联系人，判断条件如下：

```
boolean isSupportSOSContact = VpSpGetUtil.getVpSpVariInstance(this).isSupportSOSContactFunction();
```

联系人封装实体：Contact

```kotlin
/**
 * 联系人
 * @param contactID 联系人ID
 * @param name 联系人昵称
 * @param phoneNumber 联系人号码
 * @param isSettingSOS 是否设置为紧急联系人
 * @param isSupportSOS 是否支持SOS功能
 */
data class Contact(
        var contactID: Int,
        var name: String,
        var phoneNumber: String,
        var isSettingSOS: Boolean = false,
        var isSupportSOS: Boolean = false
)
```

联系人操作枚举类：EContactOpt

```
enum class EContactOpt(var des: String) {
    /**
     * 读取联系人
     */
    READ("read contact list"),

    /**
     * 设置联系人
     */
    SETTING("setting contact"),

    /**
     * 设置紧急联系人
     */
    SETTING_SOS("setting contact"),

    /**
     * 移动联系人
     */
    MOVE("move contact position"),

    /**
     * 删除联系人
     */
    DELETE("delete one contact");
}
```

联系人操作回调监听：

```
interface IContactOptListener : IListener {

    /**
     * 联系人操作成功
     * @param opt 当前操作类型
     * @param crc 当前操作成功后的crc，每次操作更新后需要保存crc以及联系人列表
     */
    fun onContactOptSuccess(opt: EContactOpt, crc: Int)

    /**
     * 联系人操作失败
     */
    fun onContactOptFailed(opt: EContactOpt)

    /**
     * 读取联系成功
     * @param contactList 联系人列表，如果列表为空则表示设备端无联系人
     */
    fun onContactReadSuccess(contactList: List<Contact>)

    /**
     * 表示读取联系人时下发的crc和设备端的crc一致
     * crc一致表示设备端的联系人没有更改（注意联系人每次更新后都需要保存，通过crc判断是否需要更新联系人）
     */
    fun onContactReadASSameCRC()

    /**
     * 读取联系人失败
     */
    fun onContactReadFailed()

}
```

### 读取联系人

代码示例：

第一次读取的时候crc传入-1，表示会返回完整的设备端联系人。 如果用户此前已经读取过联系人可以将联系人的CRC值传入，如果CRC值和设备端保持一致则会回调onContactReadASSameCRC表示不需要重复读取，否则将返回一个完整的联系人列表。

```
VPOperateManager.getInstance().readContact(-1, IContactOptListener, response);
```

Or

```
/**
 * 读取紧急联系人呼叫次数
 *
 * @param contacts         上一次保存的联系人列表，用来计算crc
 * @param listener         紧急联系人呼叫次数监听
 * @param bleWriteResponse 数据写入回调
 */
public void readContact(List<Contact> contacts, @NotNull IContactOptListener listener, IBleWriteResponse bleWriteResponse) {
.
.
.
```



Crc值的获取：

```
int crc = CrcUtil.INSTANCE.getCrcByContactList(contacts);
```

### 添加联系人

传入一个具有联系人 昵称和手机号码的Contact 实体即可，**注：**如果设备支持sos功能，isSupportSOS需设置为true

```
VPOperateManager.getInstance().addContact(contact, IContactOptListener, IBleWriteResponse);
```

传入一个联系列表即可，需包含昵称、手机号码、是否支持sos功能信息

```
VPOperateManager.getInstance().addContactList(List<Contact>, IContactOptListener, IBleWriteResponse)
```



### 删除联系人

删除联系人需要传入一个从设备端获取的完整信息（包含contactID）的联系人

代码示例：

```
VPOperateManager.getInstance().deleteContact(contact, IContactOptListener, IBleWriteResponse);
```



### 移动联系人

移动联系人是将设备端两个联系人的排序互换。

代码示例：

```
VPOperateManager.getInstance().moveContact(fromContact, toContact, IContactOptListener, IBleWriteResponse);
```

```java
VPOperateManager.getInstance().moveContactWithPosition(fromPosition, toPosition, IContactOptListener, IBleWriteResponse);
```



### 紧急联系人

当设备支持紧急联系人时可以进行紧急联系人操作，判断条件如下：

```
boolean isSupportSOSContact = VpSpGetUtil.getVpSpVariInstance(this).isSupportSOSContactFunction();
```

#### 紧急联系人开启关闭设置

代码示例：

当isOpen 为true时为设置紧急联系人

当isOpen 为false时为取消紧急联系人

```
VPOperateManager.getInstance().setContactSOSState(isOpen, contact, IContactOptListener, IBleWriteResponse);
```



#### 紧急联系人呼叫次数

紧急联系人呼叫次数操作回调监听：

```
/**
 * 联系人SOS呼叫次数设置
 */
interface ISOSCallTimesListener : IListener {
    /**
     * 设置SOS呼叫次数成功
     * @param times SOS呼叫次数
     */
    fun onSOSCallTimesSettingSuccess(times: Int)

    /**
     * 设置SOS呼叫次数失败
     */
    fun onSOSCallTimesSettingFailed()

    /**
     * 读取SOS呼叫次数成功
     * @param times SOS呼叫次数
     * @param minTimes 支持最小的SOS呼叫次数
     * @param maxTimes 支出最大的SOS呼叫次数
     */
    fun onSOSCallTimesReadSuccess(times: Int, minTimes: Int, maxTimes: Int)

    /**
     * 读取SOS呼叫次数失败
     */
    fun onSOSCallTimesReadFailed()
}
```

##### 读取呼叫次数

读取紧急联系人呼叫次数代码示例：

```
VPOperateManager.getInstance().readSOSCallTimes(new ISOSCallTimesListener() {
    @Override
    public void onSOSCallTimesSettingSuccess(int times) {
        etSOSCount.setText(times + "");
    }

    @Override
    public void onSOSCallTimesSettingFailed() {

    }

    @Override
    public void onSOSCallTimesReadSuccess(int times, int minTimes, int maxTimes) {
        etSOSCount.setText(times + "");
        tvSOSInfo.setText("呼叫次数设置范围：[" + minTimes + "-" + maxTimes + "]");
    }

    @Override
    public void onSOSCallTimesReadFailed() {

    }
}, new IBleWriteResponse() {
    @Override
    public void onResponse(int code) {

    }
});
```

##### 设置呼叫次数

设置紧急联系人呼叫次数代码示例：

```
VPOperateManager.getInstance().setSOSCallTimes(callTimes, new ISOSCallTimesListener() {
    @Override
    public void onSOSCallTimesSettingSuccess(int times) {
        Toast.makeText(AddContactActivity.this, "设置成功：" + times + "次", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSOSCallTimesSettingFailed() {
        Toast.makeText(AddContactActivity.this, "设置失败", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSOSCallTimesReadSuccess(int times, int minTimes, int maxTimes) {
        Toast.makeText(AddContactActivity.this, "读取成功：" + times + "-范围：[" + minTimes + "-" + maxTimes + "]", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onSOSCallTimesReadFailed() {

    }
}, new IBleWriteResponse() {
    @Override
    public void onResponse(int code) {

    }
});
```





## 身体成分功能

前提：需设备支持身体成分功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportBodyComponent
```

注：以下所有接口都需在满足设备支持身体成分功能下才能调用

#### 读取身体成分ID(设备手动测量数据)

###### 前提

需设备支持身体成分功能

###### 接口

```
readBodyComponentId(bleWriteResponse, readIdListener)
```

###### 参数解释

| 参数名           | 类型                         | 描述                             |
| ---------------- | ---------------------------- | -------------------------------- |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                   |
| readIdListener   | IBodyComponentReadIdListener | 身体成分读取测量保存的数据ID回调 |

###### 返回数据

**IBodyComponentReadIdListener** -- 身体成分读取测量保存的数据ID回调

```kotlin
/**
 * 读取ID结束回调
 * @param ids 读取到的id列表
 */
fun readIdFinish(ids: ArrayList<Int>)
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().readBodyComponentId(bleWriteResponse, object:IBodyComponentReadIdListener{
        override fun readIdFinish(ids: ArrayList<Int>) {
            val msg = "读取身体成分数据ID列表：$ids"
        }
})
```



#### 读取身体成分数据(设备手动测量)

###### 前提

需设备支持身体成分功能

###### 接口

```kotlin
readBodyComponentData(bleWriteResponse, readDataListener)
```

###### 参数解释

| 参数名           | 类型                           | 描述                       |
| ---------------- | ------------------------------ | -------------------------- |
| bleWriteResponse | IBleWriteResponse              | 写入操作的监听             |
| readDataListener | IBodyComponentReadDataListener | 读取身体成分数据的数据回调 |

###### 返回数据

**IBodyComponentReadDataListener** --读取身体成分数据的数据回调

```kotlin
/**
 * 数据读取完毕
 *
 * @param bodyComponentList 身体成分数据
 */
fun readBodyComponentDataFinish(bodyComponentList: List<BodyComponent>?)
```

**BodyComponent** -- 身体成分数据

| 变量名             | 类型     | 描述                                                         |
| ------------------ | -------- | ------------------------------------------------------------ |
| BMI                | Float    | BMI有效范围【4.0，1114.0】，保留一位小数，上报的值是10倍，下同 |
| bodyFatRate        | Float    | 体脂率，有效范围【2.0，48.0】%                               |
| fatRate            | Float    | 脂肪量，有效范围【10.0，248.0】kg                            |
| FFM                | Float    | 去脂体重，有效范围【1.0，132.0】kg                           |
| muscleRate         | Float    | 肌肉率，有效范围【39.0，90.0】%                              |
| muscleMass         | Float    | 肌肉量，有效范围【9.0，248.0】kg                             |
| subcutaneousFat    | Float    | 皮下脂肪，有效范围【1.0，47.0】%                             |
| bodyWater          | Float    | 体内水分，有效范围【28.0，79.0】%                            |
| waterContent       | Float    | 含水量，有效范围【7.0，217.0】kg                             |
| skeletalMuscleRate | Float    | 骨骼肌率，有效范围【13.0，69.0】%                            |
| boneMass           | Float    | 骨量，有效范围【2.3，4.8】kg                                 |
| proteinProportion  | Float    | 蛋白质占比，有效范围【4.0，26.0】%                           |
| proteinMass        | Float    | 蛋白质量，有效范围【1.0，71.0】kg                            |
| basalMetabolicRate | Float    | 基础代谢率，有效范围【25，14995】kcal                        |
| timeBean           | TimeData | 此次测量的时间                                               |
| duration           | Int      | 测量持续时间                                                 |
| idType             | Int      | 测量设备类型：1:设备测试，2: App测试                         |

###### 示例代码

```kotlin
VPOperateManager.getInstance().readBodyComponentData(bleWriteResponse, object : IBodyComponentReadDataListener {
    override fun readBodyComponentDataFinish(bodyComponentList: List<BodyComponent>?) {
        HBLogger.bleConnectLog("【读取身体成分数据成功】bodyComponentList+${bodyComponentList.toString()}")

    }
})
```



#### 设置身体成分(设备手动测量)数据上报监听

###### 接口

```kotlin
setBodyComponentReportListener(reportListener)
```

###### 参数解释

| 参数名         | 类型                            | 描述                              |
| -------------- | ------------------------------- | --------------------------------- |
| reportListener | INewBodyComponentReportListener | 新的身体成分测量数据 主动上报监听 |

###### 返回数据

**INewBodyComponentReportListener** --新的身体成分测量数据 主动上报监听

```kotlin
/**
 * 新的身体成分测量数据 上报数据监听接口
 * 只要设备端有新的测量数据诞生时触发，触发时通过[VPOperateManager.readBodyComponentData]接口读取新的身体成分测量数据
 */
fun onNewBodyComponentReport()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().setBodyComponentReportListener(object : INewBodyComponentReportListener {
            override fun onNewBodyComponentReport() {
                "新的身体成分数据上报-----".logd()
                
            }
        })
```



#### 开始测量身体成分

###### 前提

设置支持身体成分

###### 接口

```kotlin
startDetectBodyComponent(bleWriteResponse, bodyDetectListener)
```

###### 参数解释

| 参数名           | 类型                         | 描述             |
| ---------------- | ---------------------------- | ---------------- |
| bleWriteResponse | BleWriteResponse             | 写入操作的监听   |
| detectListener   | IBodyComponentDetectListener | 身体成分测量回调 |

###### 返回数据

**IBodyComponentDetectListener** -- 身体成分测量回调

```kotlin
/**
 * 测量中回调
 * @param progress 测量进度
 * @param leadState 导联状态：0->导联通过；1->导联脱落，连续4个导联脱落后，app主动发停止测量给设备
 */
fun onDetecting(progress: Int, leadState: Int)

/**
 * 测量成功回调
 * @param bodyComponent 本次的身体成分数据
 */
fun onDetectSuccess(bodyComponent: BodyComponent)

/**
 * 测量失败
 * @param detectState 失败原因
 */
fun onDetectFailed(detectState: DetectState)

/**
 * 停止测量
 */
fun onDetectStop()	
```

**DetectState** -- 测量状态枚举

```kotlin
PROGRESS(0, "测量中"),
SUCCESS(1, "测量成功-结果包"),
FAILED(2, "测量失败-无结果"),
BUSY(3, "设备正忙"),
LOW_POWER(4, "低电")
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().startDetectBodyComponent(bleWriteResponse,object :IBodyComponentDetectListener{
    override fun onDetecting(progress: Int, leadState: Int) {
        "【身体成分测量】onDetecting：$progress,$leadState".logd()
    }

    override fun onDetectSuccess(bodyComponent: BodyComponent) {
        "【身体成分测量】onDetectSuccess：${bodyComponent}".logd()
    }

    override fun onDetectFailed(detectState: DetectState) {
        "【身体成分测量】onDetectFailed：${detectState}".loge()
    }

    override fun onDetectStop() {
        "【身体成分测量】onDetectStop".loge()
    }

})
```



#### 结束身体成分测量

###### 前提

设备支持身体成分功能且已开始身体成分测量

###### 接口

```
stopDetectBodyComponent(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型             | 描述           |
| ---------------- | ---------------- | -------------- |
| bleWriteResponse | BleWriteResponse | 写入操作的监听 |

###### 返回数据

无

###### 示例代码

```kotlin
 VPOperateManager.getInstance().stopDetectBodyComponent(bleWriteResponse)
```





## 血液成分功能

需设备支持血液成分功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportBloodComponent
```

#### 血液成分日常数据读取

【[读取日常数据](##读取日常数据)】中五分钟原始数据包含了血液成分相关数据返回



#### 读取血液成分校准值

###### 前提

需设备支持血液成分功能

###### 接口

```
readBloodComponentCalibration(bleWriteResponse, optListener)
```

###### 参数解释

| 参数名           | 类型                       | 描述             |
| ---------------- | -------------------------- | ---------------- |
| bleWriteResponse | BleWriteResponse           | 写入操作的监听   |
| optListener      | IBloodComponentOptListener | 血液成分操作监听 |

###### 返回数据

**IBloodComponentOptListener** -- 血液成分操作回调

```kotlin
/**
 * 血液成分校准读取成功
 * @param isOpen 是否打开
 * @param bloodComposition 血液成分校准值
 */
fun onBloodCompositionReadSuccess(isOpen: Boolean, bloodComposition: BloodComponent)

/**
 * 血液成分校准读取失败
 */
fun onBloodCompositionReadFailed()

/**
 * 血液成分校准值设置成功
 * @param isOpen 是否打开
 * @param bloodComposition 血液成分校准值
 */
fun onBloodCompositionSettingSuccess(isOpen: Boolean, bloodComposition: BloodComponent)

/**
 * 血液成分校准值设置失败
 */
fun onBloodCompositionSettingFailed()
```

**BloodComponent** -- 血液成分校准值，同【[读取日常数据](##读取日常数据)】返回的类一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().readBloodComponentCalibration(bleWriteResponse, optListener)
```



#### 设置血液成分校准值

###### 前提

设备支持血液成分功能

###### 接口

```
settingBloodComponentCalibration(bleWriteResponse, isOpen, bloodComponent, optListener)
```

###### 参数解释

| 参数名           | 类型                       | 描述                 |
| ---------------- | -------------------------- | -------------------- |
| bleWriteResponse | BleWriteResponse           | 写入操作的监听       |
| isOpen           | Boolean                    | 是否开启血液成分校准 |
| bloodComponent   | BloodComponent             | 血液成分校准值       |
| optListener      | IBloodComponentOptListener | 血液成分操作监听     |

###### 返回数据

**IBloodComponentOptListener** -- 血液成分操作监听，同【[读取血液成分校准值](####读取血液成分校准值)】返回一致

###### 示例代码

```kotlin
 VPOperateManager.getInstance().settingBloodComponentCalibration(bleWriteResponse, isOpen, bloodComponent, optListener)
```



#### 开始血液成分测量

###### 前提

设备需支持血液成分功能

###### 接口

```kotlin
startDetectBloodComponent(bleWriteResponse, isUseCalibrationMode, detectListener)
```

###### 参数解释

| 参数名               | 类型                          | 描述             |
| -------------------- | ----------------------------- | ---------------- |
| bleWriteResponse     | BleWriteResponse              | 写入操作的监听   |
| isUseCalibrationMode | Boolean                       | 是否使用校准模式 |
| detectListener       | IBloodComponentDetectListener | 血液成分测量回调 |

###### 数据返回

**IBloodComponentDetectListener** -- 血液成分测量回调

```kotlin
/**
 * 检测失败
 */
fun onDetectFailed(errorState: EBloodComponentDetectState)

/**
 * 检测中
 * @param progress 检测进度
 * @param bloodComponent 血液成分
 */
fun onDetecting(progress: Int, bloodComponent: BloodComponent)

/**
 *
 */
fun onDetectStop()

/**
 * 检测完成
 * @param bloodComponent 血液成分
 */
fun onDetectComplete(bloodComponent: BloodComponent)
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().startDetectBloodComponent(bleWriteResponse, isUseCalibrationMode, detectListener)
```



#### 停止血液功能成分测量

###### 前

设备需支持血液且已开启血液成分测量

###### 接口

```
stopDetectBloodComponent(bleWriteResponse)
```

###### 返回数据

无

###### 示例代码

```kotlin
VPOperateManager.getInstance().stopDetectBloodComponent {

}
```



## 读取设备手动测量数据

包含多种数据读取，需满足以下条件才可读取

```kotlin
val supportList = VpSpGetUtil.getVpSpVariInstance(applicationContext).getSupportReadDeviceManual()
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportReadDeviceManual
```

supportList是当前设备支持读取的数据类型，可传入到相关的接口当中，isSupportReadDeviceManual为是否支持自动测量数据读取功能(supportList>0)

#### 读取设备手动测量数据

###### 前提

需设备支持

###### 接口

```
readDeviceManualData(bleWriteResponse, timeStampSecond, dataTypeList, dataListener)
```

###### 参数解释

| 参数名           | 类型                            | 描述                                                         |
| ---------------- | ------------------------------- | ------------------------------------------------------------ |
| bleWriteResponse | BleWriteResponse                | 写入操作的监听                                               |
| timeStampSecond  | long                            | 秒级时间戳，表示APP端上一次读取的时间，设备只上报大于它的数据，如果其值为0则表示APP上一次没有读取过 |
| dataTypeList     | List<DeviceManualDataType>      | 要读取的数据类型，如果为全部则传DeviceManualDataType.ALL     |
| optionsList      | List<DeviceManualDataType>      | 传空数组即可                                                 |
| dataListener     | IDeviceManualDetectDataListener | 设备手动测量数据读取监听                                     |

**DeviceManualDataType** -- 读取的数据类型

```kotlin
enum class DeviceManualDataType(val bitPosition: Int) {

    /**
     * 0x00表示血压<br>
     * 0x01表示心率<br>
     * 0x02表示血糖<br>
     * 0x03表示压力<br>
     * 0x04表示血氧<br>
     * 0x05表示体温<br>
     * 0x06表示梅脱<br>
     * 0x07表示HRV<br>
     * 0x08表示血液成分<br>
     * 0x09表示微体检<br>
     * 0x0A表示情绪<br>
     * 0x0B表示疲劳度<br>
     * 0x0C表示皮电
     */
    BLOOD_PRESSURE(0),
    HEART_RATE(1),
    BLOOD_GLUCOSE(2),
    STRESS(3),
    BLOOD_OXYGEN(4),
    BODY_TEMPERATURE(5),
    MET(6),
    HRV(7),
    BLOOD_COMPOSITION(8),
    MINI_CHECKUP(9),
    EMOTION(10),            // 情绪 (位10)
    FATIGUE(11),         // 疲劳度 (位11)
    SKIN_CONDUCTANCE(12), // 皮电 (位12)
    ALL(33);

    // 计算对应的二进制掩码
    val bitMask: Int
        get() = 1 shl bitPosition
   
}
```

###### 返回数据

**IDeviceManualDetectDataListener** -- 设备手动测量数据读取监听

```kotlin
 /**
     * 血压手动测量数据回调
     *
     * @param bloodPressureManualDataList 返回血压手动测量全部数据
     */
    fun onBloodPressureDataChange(bloodPressureManualDataList:List<BloodPressureManualData> );

    /**
     * 心率手动测量数据回调
     *
     * @param heartRateManualDataList 返回血压手动测量全部数据
     */
    fun onHeartRateDataChange(heartRateManualDataList:List<HeartRateManualData> );

    /**
     * 血糖手动测量数据回调
     * @param bloodGlucoseManualDataList
     */
    fun onBloodGlucoseDataChange( bloodGlucoseManualDataList:List<BloodGlucoseManualData>);


    /**
     * 压力手动测量数据回调
     * @param pressureManualDataList
     */
    fun onPressureManualDataChange(pressureManualDataList:List<PressureManualData> );

    /**
     * 血氧手动测量数据回调
     * @param bloodOxygenManualDataList
     */
    fun onBloodOxygenDataChange(bloodOxygenManualDataList:List<BloodOxygenManualData> );
    /**
     * 体温手动测量数据回调
     * @param bodyTemperatureManualDataList
     */
    fun onBodyTemperatureDataChange(bodyTemperatureManualDataList:List<BodyTemperatureManualData> );

    /**
     * 梅托手动测量数据回调
     * @param metoManualDataList
     */
    fun onMetoManualDataChange(metoManualDataList:List<MetoManualData> );

    /**
     * HRV手动测量数据回调
     * @param hrvManualDataList
     */
    fun onHrvManualDataChange(hrvManualDataList:List<HrvManualData> );

    /**
     * 血液成分手动测量数据回调
     * @param bloodComponentManualDataList
     */
    fun onBloodComponentManualDataChange(bloodComponentManualDataList:List<BloodComponentManualData> );

    /**
     * 微体检手动测量数据回调
     * @param miniCheckupManualDataList
     */
    fun onMiniCheckupManualDataChange(miniCheckupManualDataList:List<MiniCheckupManualData> );

    /**
     * 情绪手动测量数据回调
     * @param emotionManualDataList
     */
    fun onEmotionManualDataChange(emotionManualDataList:List<EmotionManualData> );


    /**
     * 疲劳度手动测量数据回调
     * @param fatigueManualDataList
     */
    fun onFatigueManualDataChange(fatigueManualDataList：List<FatigueManualData> );

    /**
     * 皮电手动测量数据回调
     * @param skinConductanceManualDataList
     */
    fun onSkinConductanceManualDataChange(skinConductanceManualDataList：List<SkinConductanceManualData> );

    /**
     * 返回读取的进度
     *
     * @param progress 进度值，范围[0-1]
     */
    fun onReadProgress(float progress);

    /**
     * 读取结束
     */
    fun onReadComplete();

    /**
     * 读取失败
     */
    fun onReadFail();
```

**BloodPressureManualData**--血压手动测量数据

```java
/**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，0x00：气囊血压（详情见气囊血压单条数据结构）<br>0x01：普通血压
     * 注：当version == 1时，只有收缩压(血压高压)-systolic、舒张压(血压低压)-diastolic值有用，其余值无参考意义
     */
    private int version;

    /**
     * 测量模式 0光电，1气囊
     */
    private int measurementMode;

    /**
     * 心率值
     */
    private int heartRate;

    /**
     * 收缩压(血压高压)
     */
    private int systolic;

    /**
     * 舒张压(血压低压)
     */
    private int diastolic;

    /**
     * 测试状态
     */
    private int testStatus;

    /**
     * 结果可信度
     */
    private int resultCredibility;

    /**
     * 身高cm
     */
    private int height;

    /**
     * 体重kg
     */
    private int weight;

    /**
     * 年龄
     */
    private int age;

    /**
     * 性别：是否为男性
     */
    private boolean isMale;

    /**
     * 实际测量时长，最大60秒
     */
    private int testTime;

    /**
     * 测量失败超时计数:超过这个次数还没达到最低压力值就会返回测试失败
     */
    private int testFailTimeoutCount;

    /**
     * 气泵型号
     */
    private int pumpModel;

    /**
     * AFE型号
     */
    private int afeModel;

    /**
     * 加速度型号
     */
    private int accelerationModel;

    /**
     * mcu型号
     */
    private int mcuModel;

    /**
     * 算法版本
     */
    private String algorithmVersion;

    /**
     * 软件版本
     */
    private String softwareVersion;

    /**
     * 姿态
     */
    private int[] attitudeArray;

    /**
     * 运动量
     */
    private int[] sportArray;

    /**
     * 压力ADC
     */
    private int[] pressureAdcArray;

    /**
     * PPG数据ADC
     */
    private int[] ppgAdcArray;

    /**
     * 加速度X轴ADC
     */
    private int[] accelerationXArray;

    /**
     * 加速度Y轴ADC
     */
    private int[] accelerationYArray;

    /**
     * 加速度Z轴ADC
     */
    private int[] accelerationZArray;
```

**HeartRateManualData**--心率手动测量数据

```java
	/**
     * 本条数据的测量时间戳
     */
	private int timeStamp;

	/**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
	private int version;


	/**
     * 脉率
     */
	private int[] rate;
```

**HrvManualData**--HRV手动测量数据

```java
	/**
     * 本条数据的测量时间戳
     */
	private int timeStamp;

	/**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
	private int version;

	/**
     * hrv数值
     */
	private int[] hrv;
```

**BloodComponentManualData**--血液成分手动测量数据

```java
	/**
     * 本条数据的测量时间戳
     */
	private int timeStamp;

	/**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
	private int version;


	/**
     * 尿酸值 保留小数点后1位，单位：umol/L, 1mg/dL = 59.5umol/L
     */
	private float uricAcid = 0f;

	/**
     * 总胆固醇 保留小数点后2位，单位：mmol/L
     */
	private float tCHO = 0f;

	/**
     * 甘油三酯 保留小数点后2位，单位：mmol/L
     */
	private float tAG = 0f;

	/**
     * 高密度脂蛋白 保留小数点后2位，单位：mmol/L
     */
	private float hDL = 0f;

	/**
     *低密度脂蛋白 保留小数点后2位，单位：mmol/L
     */
	private float lDL = 0f;
```

**BloodGlucoseManualData**--血糖手动测量数据

```java
	/**
     * 本条数据的测量时间戳
     */
	private int timeStamp;

	/**
     * 0x00：无血糖风险等级<br>0x01：带有血糖风险等级
     */
	private int version;

	/**
     * 血糖数值
     */
	private float bloodGlucoseValue;

	/**
     * 血糖风险等级
     */
	private EBloodGlucoseRiskLevel risk;
```

**BloodOxygenManualData**--血氧手动测量数据

```java
    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 0x00：无血糖风险等级<br>0x01：带有血糖风险等级
     */
    private int version;

    /**
     * 血氧数组
     */
    private int[] oxygen;
```

**BodyTemperatureManualData**--体温手动测量数据

```java

    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 0x00：对应的协议类型，不同的协议类型，其包含的数据结构不一样（默认为0x00，方便后期拓展）
     */
    private int version;

    /**
     * 皮肤温度
     */
    private float baseTemperature;

    /**
     * 体温
     */
    private float temperature;
```

**EmotionManualData**--情绪手动测量数据

```java
    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
    private int version;

    /**
     * 情绪 数值范围：[-10~10]
     */
    private int emotion;

```

**FatigueManualData**--疲劳度手动测量数据

```java
    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
    private int version;

    /**
     * 疲劳度数值（有效范围[0-99]）
     */
    private int fatigue;
```

**MiniCheckupManualData**--微体检手动测量数据

```java

    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
    private int version;

    /**
     * 心率
     */
    private int heart;

    /**
     * 血压
     */
    private int oxygen;

    /**
     * 压力
     */
    private int pressure;

    /**
     * 情绪 (-10,10)
     */
    private int emotion;

    /**
     * 疲劳度
     */
    private int fatigue;

    /**
     * 血糖
     */
    private float bloodGlucose;

    /**
     * 血糖风险
     */
    private int bloodGlucoseRisk;
    /**
     * 体温
     */
    private float temperature;

    /**
     * 表皮温度
     */
    private float baseTemperature;

    /**
     * 高压值,范围[60-300]
     */
    private int highValue;
    /**
     * 低压值,范围[20-200]
     */
    private int lowValue;
    /**
     * 功能支持位标志（funSp）
     */
    private int funSp;
```

**PressureManualData**--压力手动测量数据

```java
    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
    private int version;

    /**
     * 压力数值（有效范围[0-100]）
     */
    private int pressure;
```

**SkinConductanceManualData**--皮电手动测量数据

```java

    /**
     * 本条数据的测量时间戳
     */
    private int timeStamp;

    /**
     * 对应的协议类型，不同的协议类型，其包含的数据结构不一样
     */
    private int version;

    /**
     * 情绪 [-10,10]
     */
    private int emotionLevel;

    /**
     * 皮肤含水量 [1,99]<
     */
    private int skinMoisture;

    /**
     * 抑郁症风险[0,2],0:低风险，1:中风险，2:高风险
     */
    private int depressionRisk;

    /**
     * 交感神经活跃度[1,99]<
     */
    private int snsActivation;

    /**
     * 皮质醇浓度,有效范围[0，500]ug/L,正常范围[0，230]ug/L，通用单位ug/dL或nmol/L，10ug/L = 1ug/dL，1nmol/L = 0.36247ug/L， 1nmol/L = 0.036247 ug/dL
     */
    private int cortisolValue;
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().readDeviceManualData(bleWriteResponse, timeStampSecond, dataTypeList, dataListener)
```

#### 当前设备支持的手动测量类型

```java
VPOperateManager.getInstance().supportManualDetectTypes
```



## 自动测量功能

前提：需设备支持自动测量功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAutoMeasure
```

注：以下所有接口都需在满足设备支持自动测量功能才能调用，如果设置支持自动测量功能，则不支持个性化设置功能，相关检测是否支持及开关状态均由该接口判断。

#### 读取自动测量设置

###### 前提

需设备支持自动测量功能

###### 接口

```
readAutoMeasureSettingData(bleWriteResponse, settingDataListener)
```

###### 参数解释

| 参数名              | 类型                            | 描述                                          |
| ------------------- | ------------------------------- | --------------------------------------------- |
| bleWriteResponse    | BleWriteResponse                | 写入操作的监听                                |
| settingDataListener | IAutoMeasureSettingDataListener | 自动测量设置操作的监听,返回自动测量设置的数据 |

###### 数据返回

**IAutoMeasureSettingDataListener** -- 自动测量功能回调

```kotlin
	/**
     * 返回自动测量设置的数据
     *
     * @param autoMeasureDataList 自动测量设置的数据列表
     */
    fun onSettingDataChange(autoMeasureDataList:List<AutoMeasureData>)

    fun onSettingDataChangeFail()

    fun onSettingDataChangeSuccess()
```

**AutoMeasureData** -- 自动测量数据

```kotlin
//    协议类型
    var protocolType = 0

    //    功能类型
    var funType = EAutoMeasureType.PULSE_RATE

    //    功能开关
    var isSwitchOpen = false

    //    支持最小的步进，单位:m(分)
    var stepUnit = 0

    //    是否支持时间段修改
    var isSlotModify = false

    //    是否支持时间间隔修改
    var isIntervalModify = false

    //    支持测试的时间段-开始
    var supportStartMinute = 0

    //    支持测试的时间段-结束
    var supportEndMinute = 0

    //    测量间隔，单位:m(分)
    var measureInterval = 0

    //    当前的测试时间段-开始
    var currentStartMinute = 0

    //    当前的测试时间段-结束
    var currentEndMinute = 0

    //    当前灵敏度：仅部分设备的部分测量项支持；UNSUPPORT表示设备未返回(不支持)，其余见 ESensitivity 枚举
    var sensitivity = ESensitivity.UNSUPPORT

    //    低氧提醒开关：仅用于血氧；-1未返回(设备不支持)/0关闭(默认)/1开启；开关掉电保存，血氧监测关闭时暂停提醒，重开后恢复
    var lowOxygenAlertSwitch = -1
```

**EAutoMeasureType** -- 自动测量 类型枚举类

```kotlin
enum class EAutoMeasureType(val value: Int) {
    PULSE_RATE(0),
    BLOOD_PRESSURE(1),
    BLOOD_GLUCOSE(2),
    STRESS(3),
    BLOOD_OXYGEN(4),
    BODY_TEMPERATURE(5),
    LORENZ(6),
    HRV(7),
    BLOOD_COMPOSITION(8),
    FALL_DETECTION(9);

    companion object {
        fun fromValue(value: Int): EAutoMeasureType? {
            return values().find { it.value == value }
        }
    }
}
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().readAutoMeasureSettingData(bleWriteResponse, settingDataListener)
```



#### 设置自动测量设置

###### 前提

需设备支持自动测量功能

###### 接口

```
setAutoMeasureSettingData(bleWriteResponse, measureData, settingDataListener)
```

###### 参数解释

| 参数名              | 类型                            | 描述                                          |
| ------------------- | ------------------------------- | --------------------------------------------- |
| bleWriteResponse    | BleWriteResponse                | 写入操作的监听                                |
| measureData         | AutoMeasureData                 | 自动测量数据                                  |
| settingDataListener | IAutoMeasureSettingDataListener | 自动测量设置操作的监听,返回自动测量设置的数据 |

###### 数据返回

**IAutoMeasureSettingDataListener** -- 自动测量功能回调，同【[读取设备手动测量数据](####读取设备手动测量数据)】返回一致

**AutoMeasureData** -- 自动测量数据，同【[读取设备手动测量数据](####读取设备手动测量数据)】返回的数据结构一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().setAutoMeasureSettingData(bleWriteResponse, measureData, settingDataListener)
```

注：**低氧提醒开关（部分设备支持）** 为血氧自动测量的附属开关。读取自动测量设置时，血氧项数据的 `lowOxygenAlertSwitch` 值 >= 0 表示设备支持该功能（-1 表示不支持）；设置时，在血氧的 `AutoMeasureData` 中将 `lowOxygenAlertSwitch` 置为 0（关闭）或 1（开启）后调用 `setAutoMeasureSettingData` 下发即可，其他测量项无需设置（保持 -1）。

注：**灵敏度（部分设备支持）** 为自动测量的可选属性。读取自动测量设置时，测量项数据的 `sensitivity` 值不为 `UNSUPPORT` 表示设备支持该功能；设置时，将对应测量项的 `sensitivity` 置为 `ESensitivity.LOW`（低灵敏度）/ `ESensitivity.STANDARD`（标准灵敏度）/ `ESensitivity.HIGH`（高灵敏度）后调用 `setAutoMeasureSettingData` 下发即可，未支持的测量项保持 `UNSUPPORT`（不下发）。

注：**科学睡眠（部分设备支持）** 通过脉率（心率）的配置体现：起始和结束时间一致，时间间隔为 0，则表示科学睡眠开启，对应脉率项数据的 `currentStartMinute` 与 `currentEndMinute` 相同且 `measureInterval` 为 0。

**ESensitivity** -- 灵敏度枚举类

```kotlin
enum class ESensitivity(val value: Int) {
    UNSUPPORT(-1),  // 设备未返回/不支持
    NONE(0),        // 预留
    LOW(1),         // 低灵敏度
    STANDARD(2),    // 标准灵敏度
    HIGH(3);        // 高灵敏度
}
```




## 图文推送功能

前提：需设备支持图文推送功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportTextImagePush()
```

注：以下所有接口都需在满足设备支持图文推送功能才能调用

### 推送文字信息

###### 前提

需设备支持图文推送功能

###### 接口

```java
/**
* 推送文字信息
*
* @param msg      文字信息
* @param listener 文字信息推送监听
*/
public void pushTextMsg(String msg, BleWriteResponse bleWriteResponse, ITextMsgPushListener listener) 
```

###### 参数解释

| 参数名           | 类型                 | 描述             |
| ---------------- | -------------------- | ---------------- |
| msg              | String               | 需要发送文本信息 |
| bleWriteResponse | BleWriteResponse     | 写入操作的监听   |
| listener         | ITextMsgPushListener | 文字推送的监听   |

###### 数据返回

**ITextMsgPushListener** -- 文字推送功能回调

```java
/**
 * 文本消息推送监听
 */
public interface ITextMsgPushListener extends IListener {

    /**
     * 文字信息推送成功
     */
    void onTextMsgPushSuccess();

    /**
     * 文字消息推送失败
     */
    void onTextMsgPushFailed();

    /**
     * 当前设备不支持该功能
     */
    void onFunctionNotSupport();
}
```

###### 示例代码

```java
VPOperateManager.getInstance().pushTextMsg(content, new BleWriteResponse() {
    @Override
    public void onResponse(int code) {
        if(code!= Code.REQUEST_SUCCESS) {
            tvPushInfo.setText("蓝牙数据发送失败");
        }
    }
}, new ITextMsgPushListener() {
    @Override
    public void onTextMsgPushSuccess() {
        tvPushInfo.setText("文本推送成功");
    }

    @Override
    public void onTextMsgPushFailed() {
        tvPushInfo.setText("文本推送失败");
    }

    @Override
    public void onFunctionNotSupport() {
        tvPushInfo.setText("不支持该功能");
    }
});
```

### 推送图片信息

###### 前提

需设备支持图文推送功能

###### 接口

```java
/**
* 推送图片信息
*
* @param imageFilePath 图片本地地址
* @param listener      图片消息推送监听
*/
public void pushImageMsg(String imageFilePath, IImageMsgPushListener listener) 
```

###### 参数解释

| 参数名        | 类型                  | 描述                 |
| ------------- | --------------------- | -------------------- |
| imageFilePath | String                | 需要发送图片本地路径 |
| listener      | IImageMsgPushListener | 图片信息推送的监听   |

###### 数据返回

**IImageMsgPushListener** -- 文字推送功能回调

```java
public interface IImageMsgPushListener extends IListener {

    void onImageMsgPushSuccess();

    /**
     * 
     * @param currentBlock
     * @param sumBlock
     * @param progress
     */
    void onImageMsgPushProgress(int currentBlock, int sumBlock, int progress);

    /**
     * 图片推送错误
     * @param errorCode 错误类型
     */
    void onImageMsgPushFailed(ErrorCode errorCode);

    /**
     * 错误码
     */
    enum ErrorCode {
        IMAGE_PATH_ERROR("图片地址错误，不存在"),
        IMAGE_SIZE_ERROR("图片尺寸异常"),
        IMAGE_TOO_LARGE("图片内存太大了"),
        TERMINATION("传输终止"),
        LISTENER_IS_NULL("监听为空"),
        NEED_READ_BASE_INFO("没有先执行读取UI信息"),
        FILE_NOT_EXIST("文件不存在"),
        LOW_BATTERY("电量过低"),
        INTO_UPDATE_MODE_FAIL("进入UI模式失败"),
        FILE_LENGTH_NOT_4_POWER("文件没有4字节对齐"),
        CHECK_CRC_FAIL("crc校验失败"),
        FUNCTION_NOT_SUPPORT("功能不支持"),
        UNKNOWN("未知错误");

        ErrorCode(String info){
            this.info = info;
        }

        public String info;
    }
}
```

###### 示例代码

```java
VPOperateManager.getInstance().pushImageMsg(pushImagePath, new IImageMsgPushListener() {
    @Override
    public void onImageMsgPushSuccess() {
        tvPushInfo.setText("图片推送成功");
    }

    @Override
    public void onImageMsgPushProgress(int currentBlock, int sumBlock, int progress) {
        tvPushInfo.setText("图片推送进度：" + progress + "%");
    }

    @Override
    public void onImageMsgPushFailed(ErrorCode errorCode) {
        tvPushInfo.setText("图片推送错误：" + errorCode.info);
    }
});
```



## 微体检功能

前提：需设备支持微体检功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportMiniCheckup()
```

注：以下所有接口都需在满足设备支持微体检功能才能调用

### 开始微体检测量

###### 前提

需设备支持微体检功能

###### 接口

```java
/**
     * <ul>
     *     <li style="color:#1055d2">start mini-checkup test</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始微体检测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if response code equals Code.REQUEST_SUCCESS means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param listener
     * <ul>
     *    <li>The listener of mini-checkup</li>
     *    <li>微体检测量监听</li>
     * </ul>
     */
public void startMiniCheckup(BleWriteResponse bleWriteResponse, IMiniCheckupOptListener listener)
```

###### 参数解释

| 参数名           | 类型                    | 描述             |
| ---------------- | ----------------------- | ---------------- |
| bleWriteResponse | BleWriteResponse        | 写入操作的监听   |
| listener         | IMiniCheckupOptListener | 微体检测量的监听 |

###### 数据返回

**IMiniCheckupOptListener** -- 微体检测量回调

```kotlin
/**
 * 微体检相关操作监听 (Listener for Mini Checkup Operations)
 * 用于监听微体检测量过程中的进度、成功、失败及停止等事件。
 */
interface IMiniCheckupOptListener {

        /**
     * 微体检测量的进度 (Mini Checkup measurement progress)
     * 在测量过程中周期性回调，报告当前进度。
     * @param progress 测量进度 (Measurement progress)，范围为 1-100。
     */
    fun onMiniCheckupTestProgress(progress: Int)

    /**
     * app请求停止微体检测量成功 (App request to stop Mini Checkup measurement successful)
     * 当应用发起停止操作并被成功执行后回调。
     */
    fun onMiniCheckupStopSuccess()

    /**
     * 微体检测量失败 (Mini Checkup measurement failed)
     * 当测量因故中断或未能获取有效结果时回调。
     * @param errorCode 错误码 (EMiniCheckupTestErrorCode)，详见 {@link #com.veepoo.protocol.model.enums.EMiniCheckupTestErrorCode}。
     */
    fun onMiniCheckupTestFailed(errorCode: EMiniCheckupTestErrorCode)

    /**
     * 微体检测量成功 (Mini Checkup measurement successful)V1
     * 当测量流程成功完成并获取到有效结果时回调。
     * @param testResultData 测量结果 (Measurement result)，包含所有生理指标数据。
     */
    fun onMiniCheckupSuccess(testResultData: MiniCheckupResultData)

    /**
     * 微体检详情测量成功 (Mini Checkup measurement successful)V2
     * 当测量流程成功完成并获取到有效结果时回调。
     * @param miniCheckupDetailData 测量结果 (MiniCheckupDetailData)，包含所有生理指标数据。
     */
    fun onMiniCheckupDetailTestSuccess(miniCheckupDetailData: MiniCheckupDetailData)
}
```

**EMiniCheckupTestErrorCode** -- 微体检测量的错误码

```kotlin
/**
 * 微体检测量错误码(Mini Checkup Measurement Error Codes)
 */
enum class EMiniCheckupTestErrorCode {

    /**
     * 暂不支持该功能
     * Function not support
     */
    FUNCTION_NOT_SUPPORT,

    /**
     * 测量结束但没有结果
     * Measurement completed, but no result data obtained
     */
    TEST_COMPLETE_NO_RESULT,

    /**
     * 设备正在测量其他数据
     * The device is currently measuring other data
     */
    DEVICE_BUSY,

    /**
     * 设备端低电
     * Low power on the device side
     */
    LOW_POWER
}
```

**MiniCheckupResultData** -- 微体检测量结果

```java
public class MiniCheckupResultData {

    /**
     * 心率 (Heart Rate)
     * 单位：次/分钟 (bpm)
     */
    private int heartRate;

    /**
     * 血氧饱和度 (Blood Oxygen Saturation)
     * 单位：%
     */
    private int bloodOxygen;

    /**
     * 压力指数 (Stress Index)
     */
    private int stress;

    /**
     * 情绪指数 (Emotional Index / Mood)
     * 值域：-10 到 10，-10 表示极度低落/负面，10 表示极度高昂/正面。
     * 改功能暂未启用未赋值，请忽视（This feature is not yet enabled and has not been assigned a value; please ignore it.）
     */
    @Deprecated
    private int emotion;

    /**
     * 疲劳度指数 (Fatigue Index)
     * 改功能暂未启用未赋值，请忽视（This feature is not yet enabled and has not been assigned a value; please ignore it.）
     */
    @Deprecated
    private int fatigue;

    /**
     * 血糖 (Blood Glucose)
     * 单位：mmol/L 
     */
    private float bloodGlucose;

    /**
     * 体温 (Body Temperature)
     * 单位：摄氏度 (°C)
     */
    private float bodyTemperature;

    /**
     * 血压 - 收缩压 (Blood Pressure - Systolic)
     * 即高压，单位：毫米汞柱 (mmHg)
     */
    private int systolicBloodPressure;

    /**
     * 血压 - 舒张压 (Blood Pressure - Diastolic)
     * 即低压，单位：毫米汞柱 (mmHg)
     */
    private int diastolicBloodPressure;

    /**
     * 心率变异性 (Heart Rate Variability, HRV)
     * 用于评估自主神经系统活动的指标，单位/表示方式根据具体测量算法而定。
     */
    private int hrv;
}
```

**MiniCheckupDetailData**--微体检测量结果-v2

```java
/**
 * 微体检详情数据对象 (Mini Checkup Detail Data Object)
 * 包含用户在微体检中获取的各项生理和心理健康指标
 */
public class MiniCheckupDetailData {

    /**
     * 基本的个人信息
     */
    private MiniCheckupBasePersonalInfo basePersonalInfo;

    /**
     * 心率 (Heart Rate)
     * 单位：次/分钟 (bpm)
     */
    private int heartRate;

    /**
     * 血氧饱和度 (Blood Oxygen Saturation)
     * 单位：%
     */
    private int bloodOxygen;

    /**
     * 压力指数 (Stress Index)
     */
    private int stress;

    /**
     * 情绪指数 (Emotional Index / Mood)
     * 值域：-10 到 10，-10 表示极度低落/负面，10 表示极度高昂/正面。
     */
    private int emotion;

    /**
     * 疲劳度指数 (Fatigue Index)
     */
    private int fatigue;

    /**
     * 血糖类型：1表示显示值，2表示显示等级
     * Blood glucose type: 1:show blood glucose value,2:show blood glucose risk level
     */
    private int bloodGlucoseType;

    /**
     * 血糖 (Blood Glucose)
     * 单位：mmol/L 或 mg/dL (具体单位根据实际使用场景确定)
     */
    private float bloodGlucose;

    /**
     * 血糖风险等级 (Blood Glucose Risk Level)
     */
    private int bloodGlucoseRisk;

    /**
     * 体温 (Body Temperature)
     * 单位：摄氏度 (°C)
     */
    private float bodyTemperature = -273.15f;

    /**
     * 原始温度 (Original Temperature)
     * 单位：摄氏度 (°C)
     */
    private float originalTemperature = -273.15f;

    /**
     * 气泵血压
     * Air Pump Blood Pressure
     */
    private MiniCheckupBPAirPump bpAirPump;

    /**
     * 光电血压
     * Photoelectric Blood Pressure
     */
    private MiniCheckupBPPhotoelectric bpPhotoelectric;

    /**
     * 心率变异性 (Heart Rate Variability, HRV) 1-210
     * 用于评估自主神经系统活动的指标，单位/表示方式根据具体测量算法而定。
     */
    private int hrv;

    /**
     * 血液成分
     * Blood Component
     */
    private MiniCheckupBloodComponent bloodComponent;

    /**
     * 身体成分
     * Body Component
     */
    private MiniCheckupBodyComponent bodyComponent;

    /**
     * 皮电
     * Skin Electricity
     */
    private MiniCheckupSkinElectricity skinElectricity;

}

public class MiniCheckupBasePersonalInfo {
    /**
     * 性别
     * 性别 0代表 female， 1代表male
     */
    private int gender;

    /**
     * 年龄
     */
    private int age;

    /**
     * 身高， 单位cm
     */
    private int height;

    /**
     * 体重， 单位kg
     */
    private int weight;
 }
 
 /**
 * 微体检-气泵血压
 */
public class MiniCheckupBPAirPump {
    /**
     * 血压 - 收缩压 (Blood Pressure - Systolic)
     * 即高压，单位：毫米汞柱 (mmHg)
     */
    private int systolicBloodPressure;

    /**
     * 血压 - 舒张压 (Blood Pressure - Diastolic)
     * 即低压，单位：毫米汞柱 (mmHg)
     */
    private int diastolicBloodPressure;
}

MiniCheckupBPPhotoelectric属性与MiniCheckupBPAirPump一致

/**
 * 微体检-血液成分
 */
public class MiniCheckupBloodComponent {
    /**
     * 尿酸
     */
    private float uricAcid;
    /**
     * 总胆固醇
     */
    private float tCHO;
    /**
     * 甘油三酸酯
     */
    private float tAG;
    /**
     * 高密度脂蛋白
     */
    private float hDL;
    /**
     * 低密度脂蛋白
     */
    private float lDL;
    
}
public class MiniCheckupBodyComponent {
    /**
     * 性别
     * 性别 0代表 female， 1代表male
     */
    private int gender;

    /**
     * 年龄
     */
    private int age;

    /**
     * 身高， 单位cm
     */
    private int height;

    /**
     * 体重， 单位kg
     */
    private int weight;

    /**
     * 有效范围【4.0，1114.0】，小端，保留一位小数，上报的值是10倍，下同
     */
    private float BMI;

    /**
     * 体脂率     | 2    | 有效范围【2.0，48.0】
     */
    private float bodyFatRate;

    /**
     * 脂肪量     | 2    | 有效范围【10.0，248.0】
     */
    private float fatRate;

    /**
     * 去脂体重   | 2    | 有效范围【1.0，132.0】
     */
    private float FFM;

    /**
     * 肌肉率     | 2    | 有效范围【39.0，90.0】
     */
    private float muscleRate;

    /**
     * 肌肉量     | 2    | 有效范围【9.0，248.0】
     */
    private float muscleMass;

    /**
     * 皮下脂肪   | 2    | 有效范围【1.0，47.0】
     */
    private float subcutaneousFat;

    /**
     * 体内水分   | 2    | 有效范围【28.0，79.0】
     */
    private float bodyWater;

    /**
     * 含水量     | 2    | 有效范围【7.0，217.0】
     */
    private float waterContent;

    /**
     * 骨骼肌率   | 2    | 有效范围【13.0，69.0】
     */
    private float skeletalMuscleRate;

    /**
     * 骨量       | 2    | 有效范围【2.3，4.8】
     */
    private float boneMass;

    /**
     * 蛋白质占比 | 2    | 有效范围【4.0，26.0】
     */
    private float proteinProportion;

    /**
     * 蛋白质量   | 2    | 有效范围【1.0，71.0】
     */
    private float proteinMass;

    /**
     * 基础代谢率 | 2    | 有效范围【25，14995】
     */
    private float basalMetabolicRate;
}

/**
 * 微体检-皮电
 */
public class MiniCheckupSkinElectricity {
    /**
     * 情绪 [-10,10]
     */
    private int emotion;
    /**
     * 皮肤含水量 [1,99]
     */
    private int skinMoistureContent;
    /**
     * 抑郁症风险 [0,2],0:低风险，1:中风险，2:高风险
     */
    private int depressionRisk;
    /**
     * 交感神经活跃度 [1,99]
     */
    private int sympatheticActivity;
    /**
     * 皮质醇浓度,有效范围[0，500]ug/L,正常范围[0，230]ug/L
     * 通用单位ug/dL或nmol/L，10ug/L = 1ug/dL，
     * 1nmol/L = 0.36247ug/L， 1nmol/L = 0.036247 ug/dL
     */
    private int cortisolConcentration;
}


```



###### 示例代码

```java
VPOperateManager.getInstance().startMiniCheckup(code -> {
    if (code == Code.REQUEST_SUCCESS) {
        appendMsg("【开始】微体检指令写入成功！");
    } else {
        appendMsg("【开始】微体检指令写入失败！");
    }
}, miniCheckupOptListener);
```

### 停止微体检测量

###### 前提

需设备支持微体检功能

###### 接口

```java
/**
     * <ul>
     *     <li style="color:#1055d2">stop mini-checkup test</li>
     *     <li><br/></li>
     *     <li style="color:#555555">停止微体检测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if response code equals Code.REQUEST_SUCCESS means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param listener
     * <ul>
     *    <li>The listener of mini-checkup</li>
     *    <li>微体检测量监听</li>
     * </ul>
     */
public void stoptMiniCheckup(BleWriteResponse bleWriteResponse, IMiniCheckupOptListener listener)
```

###### 参数解释

| 参数名           | 类型                    | 描述             |
| ---------------- | ----------------------- | ---------------- |
| bleWriteResponse | BleWriteResponse        | 写入操作的监听   |
| listener         | IMiniCheckupOptListener | 微体检测量的监听 |

###### 示例代码

```java
VPOperateManager.getInstance().stopMiniCheckup(code -> {
    if (code == Code.REQUEST_SUCCESS) {
        appendMsg("【停止】微体检指令写入成功！");
    } else {
        appendMsg("【停止】微体检指令写入失败！");
    }
}, miniCheckupOptListener);
```



## 皮电功能

前提：需设备支持皮电功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportGSR()
```

注：以下所有接口都需在满足设备支持皮电功能才能调用

### 开始皮电测量

###### 前提

需设备支持皮电功能

###### 接口

```java
***
     * <ul>
     *     <li style="color:#1055d2">Start GSR measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始皮电测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param detectListener
     * <ul>
     *     <li style="color:#1055d2">gsr measurement callback</li>
     *     <li><br/></li>
     *     <li style="color:#555555">皮电测量</li>
     * </ul>
     */
 public void startDetectGsr(BleWriteResponse bleWriteResponse, IGsrDetectListener detectListener)
```

###### 参数解释

| 参数名           | 类型               | 描述           |
| ---------------- | ------------------ | -------------- |
| bleWriteResponse | BleWriteResponse   | 写入操作的监听 |
| listener         | IGsrDetectListener | 皮电测量的监听 |

###### 数据返回

**IGsrDetectListener** -- 皮电测量回调

```kotlin
interface IGsrDetectListener : IListener {

    /**
     * 皮电测量进度
     * @param progress 进度
     */
    fun onGsrDetectProgress(progress:Int)

    /**
     * 皮电测量进度
     * @param progress 进度
     */
    fun onGsrDetectSuccess(detectResult: GsrDetectResult)

    /**
     * 皮电测量失败
     * @param detectAck 皮电测量（GSR/EDA）的响应码或状态
     */
    fun onGsrDetectFailed(detectAck: GsrDetectAck)

    /**
     * 皮电停止测量
     */
    fun onGsrDetectStop()
}
```

**GsrDetectAck** -- 皮电测量的错误码

```kotlin
/**
 * 皮电测量（GSR/EDA）的响应码或状态。
 *
 * @property value 对应的原始字节值（0x00 到 0x05）。
 * @property description 状态描述。
 */
enum class GsrDetectAck(val value: Int, val description: String) {
    /** 0x00: 可用，App端仅在当前状态下走正常测量流程 */
    AVAILABLE(0x00, "可用，走正常测量流程"),

    /** 0x01: 设备正在测量压力，互斥，App端显示设备正忙 */
    BUSY_MEASURING_PRESSURE(0x01, "设备正忙：测量压力"),

    /** 0x02: 设备处于低电状态 */
    LOW_BATTERY(0x02, "设备处于低电状态"),

    /** 0x03: 设备正在测量其它数据，App端显示设备正忙 */
    BUSY_MEASURING_OTHER(0x03, "设备正忙：测量其它数据"),

    /** 0x04: 设备佩戴检测未通过，App端显示异常提示 */
    WEARING_CHECK_FAILED(0x04, "佩戴检测未通过"),

    /** 0x05: 测量失败 */
    MEASURE_FAILED(0x05, "测量失败");
}
```

**GsrDetectResult** -- 皮电测量结果

```kotlin
/**
 * 皮电检测（GSR）结果数据类。
 */
data class GsrDetectResult(
    /** 情绪水平 [-10, 10] */
    var emotionLevel: Int = 0,

    /** 皮肤含水量 [1, 99] */
    var skinMoisture: Int = 0,

    /** 抑郁症风险 [0, 2] */
    var depressionRisk: DepressionRisk = DepressionRisk.LOW,

    /** 交感神经活跃度 [1, 99] */
    var snsActivation: Int = 0,

    /**
     * 皮质醇浓度 (Cortisol Value)。
     * 有效范围 [0, 500] ug/L。
     * 注意：单位为 ug/L，方便与有效范围进行比较。
     */
    var cortisolValue: Int = 0
)
```

###### 示例代码

```java
VPOperateManager.getInstance().startDetectGsr(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            }, new IGsrDetectListener() {
                @Override
                public void onGsrDetectProgress(int progress) {
                    Logger.t(TAG).e("onGsrDetectProgress --》 " + progress);
                }

                @Override
                public void onGsrDetectSuccess(@NonNull GsrDetectResult detectResult) {
                    Logger.t(TAG).e("onGsrDetectSuccess --》 " + detectResult.toString());
                }

                @Override
                public void onGsrDetectFailed(@NonNull GsrDetectAck detectAck) {
                    Logger.t(TAG).e("onGsrDetectFailed --》 " + detectAck.getDescription());
                }

                @Override
                public void onGsrDetectStop() {
                    Logger.t(TAG).e("onGsrDetectStop --》 -- ");
                }
            });
```

### 停止皮电测量

###### 前提

需设备支持皮电功能

###### 接口

```java
    /***
     * <ul>
     *     <li style="color:#1055d2">Start GSR measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">结束皮电测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void stopDetectGsr(BleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型             | 描述           |
| ---------------- | ---------------- | -------------- |
| bleWriteResponse | BleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
 VPOperateManager.getInstance().stopDetectGsr(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```

## 压力功能

前提：需设备支持压力功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportStress()
```

注：以下所有接口都需在满足设备支持压力功能才能调用

### 开始压力测量

###### 前提

需设备支持压力功能

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Start stress measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始压力测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param detectListener
     * <ul>
     *     <li style="color:#1055d2">Stress measurement callback</li>
     *     <li><br/></li>
     *     <li style="color:#555555">压力测量回调</li>
     * </ul>
     */
    public void startDetectPressure(BleWriteResponse bleWriteResponse, IPressureDetectListener detectListener)
```

###### 参数解释

| 参数名           | 类型                    | 描述           |
| ---------------- | ----------------------- | -------------- |
| bleWriteResponse | BleWriteResponse        | 写入操作的监听 |
| detectListener   | IPressureDetectListener | 压力测量的监听 |

###### 数据返回

**IPressureDetectListener** -- 压力测量回调

```kotlin
interface IPressureDetectListener {

    /**
     * 测量中回调
     * @param progress 测量进度
     */
    fun onDetecting(progress: Int)

    /**
     * 测量成功回调
     * @param pressure 本次的压力值，有效范围[0,100]
     */
    fun onDetectSuccess(pressure: Int)

    /**
     * 测量失败
     * @param detectState 失败原因
     */
    fun onDetectFailed(detectState: PressureDetectState)

    /**
     * 停止测量
     */
    fun onDetectStop()
}
```

**PressureDetectState** -- 压力测量状态（失败原因）

```kotlin
/**
 * 压力测量状态
 *
 * 设备原始ack对应：
 * `0x00` 可用，App端仅在当前状态下走正常测量流程
 * `0x01` 设备正在测量压力，互斥，App端显示设备正忙
 * `0x02` 设备处于低电状态
 * `0x03` 设备正在测量其它数据，App端显示设备正忙
 * `0x04` 设备佩戴检测未通过，App端显示异常提示
 */
enum class PressureDetectState(val code: Int, val des: String) {
    /** 0x00 可用，App端仅在当前状态下走正常测量流程 */
    PROGRESS(0, "可用，App端仅在当前状态下走正常测量流程"),

    /** 0x01 设备正在测量压力，互斥，App端显示设备正忙 */
    BUSY(1, "设备正在测量压力，互斥，App端显示设备正忙"),

    /** 0x02 低电 */
    LOW_POWER(2, "低电"),

    /** 0x03 佩戴检测未通过 */
    WEAR_OFF(3, "佩戴检测未通过")
}
```

注：设备原始ack与状态对应关系：`0x00`=测量中（返回进度/结果），`0x01`或`0x03`=设备正忙（BUSY），`0x02`=低电（LOW_POWER），`0x04`=佩戴检测未通过（WEAR_OFF）

###### 示例代码

```java
VPOperateManager.getInstance().startDetectPressure(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            }, new IPressureDetectListener() {
                @Override
                public void onDetecting(int progress) {
                    Logger.t(TAG).e("onDetecting --》 " + progress);
                }

                @Override
                public void onDetectSuccess(int pressure) {
                    Logger.t(TAG).e("onDetectSuccess --》 " + pressure);
                }

                @Override
                public void onDetectFailed(@NonNull PressureDetectState detectState) {
                    Logger.t(TAG).e("onDetectFailed --》 " + detectState.getDes());
                }

                @Override
                public void onDetectStop() {
                    Logger.t(TAG).e("onDetectStop --》 -- ");
                }
            });
```

### 停止压力测量

###### 前提

需设备支持压力功能

###### 接口

```java
    /***
     * <ul>
     *     <li style="color:#1055d2">Stop stress measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">结束压力测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void stopDetectPressure(BleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型             | 描述           |
| ---------------- | ---------------- | -------------- |
| bleWriteResponse | BleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
 VPOperateManager.getInstance().stopDetectPressure(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```



## 健康辅助功能

前提：需设备支持健康辅助功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportHealthAssessment
```

注：以下所有接口都需在满足设备支持健康辅助功能才能调用

#### 读取健康辅助功能设置

###### 前提

需设备支持健康辅助功能

###### 接口

```
readFunSwitchState(bleWriteResponse, funSwitchListener)
```

###### 参数解释

| 参数名            | 类型               | 描述           |
| ----------------- | ------------------ | -------------- |
| bleWriteResponse  | BleWriteResponse   | 写入操作的监听 |
| funSwitchListener | IFunSwitchListener | 功能开关监听   |

###### 数据返回

**IFunSwitchListener** -- 功能开关监听

```java
    /**
     * 开关状态改变
     *
     * @param con    命令类型  1设置  2读取  3设备主动上报
     * @param states 功能状态,其中Int代表功能类型，详见FunSwitchFlags，EFunctionStatus代表该功能状态，有相关的FunSwitchFlags返回则代表支持，没有代表不支持
     */
    void onFunSwitchStatusChanged(int con, Map<Integer, EFunctionStatus> states);
```

**FunSwitchFlags**--功能类型

```java
	// 血糖
    public static final int BLOOD_GLUCOSE = 1;
    // 血压
    public static final int BLOOD_PRESSURE = 2;
    //血氧
    public static final int BLOOD_OXYGEN = 3;
    //体温
    public static final int BODY_TEMPERATURE = 4;
    //HRV
    public static final int HRV = 5;
    //压力
    public static final int STRESS = 6;
    //梅托
    public static final int MET = 7;
    //血液成分
    public static final int BLOOD_COMPONENT = 8;
    //身体成分
    public static final int BODY_COMPONENT = 9;
    //微体检
    public static final int MICRO_PHYSICAL_EXAMINATION = 10;
    //情绪
    public static final int EMOTION = 11;
    //疲劳度
    public static final int FATIGUE = 12;
    //核辐射
    public static final int NUCLEAR_RADIATION = 13;
    //跌倒提醒
    public static final int FALLING_REMINDER = 14;
    //AI问答
    public static final int FALLING_AI_CHAT = 15;
    //AI表盘
    public static final int FALLING_AI_DIAL = 16;
    //皮电测试
    public static final int SKIN_ELECTRIC_TEST = 17;
```

**EFunctionStatus**--功能状态

###### 示例代码

```kotlin
VPOperateManager.getInstance().readFunSwitchState(bleWriteResponse, funSwitchListener)
```



#### 设置健康辅助功能开关

###### 前提

需设备支持健康辅助功能且读取时有相关的FunSwitchFlags返回

###### 接口

```
setFunSwitchState(bleWriteResponse, funSwitchListener, funSwitch, status)
```

###### 参数解释

| 参数名            | 类型               | 描述                         |
| ----------------- | ------------------ | ---------------------------- |
| bleWriteResponse  | BleWriteResponse   | 写入操作的监听               |
| funSwitchListener | IFunSwitchListener | 功能监听                     |
| funSwitch         | Int                | 功能类型，详见FunSwitchFlags |
| status            | EFunctionStatus    | 功能状态，可设置开关         |

###### 数据返回

**IFunSwitchListener** -- 健康辅助功能回调，同读取返回一致

**funSwitch** -- 功能类型，详见FunSwitchFlags

**status** -- 功能状态，可设置开关

###### 示例代码

```kotlin
VPOperateManager.getInstance().setFunSwitchState(bleWriteResponse, funSwitchListener, FunSwitchFlags.BLOOD_OXYGEN, EFunctionStatus.SUPPORT_OPEN)
```



## 4G功能

前提：需设备支持4G功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupport4G
```

注：以下所有接口都需在满足设备支持4G功能才能调用

#### 读取4G设备配置信息

###### 前提

需设备支持4G功能

###### 接口

```
read4gServerInfo(bleWriteResponse, configListener)
```

###### 参数解释

| 参数名           | 类型                       | 描述           |
| ---------------- | -------------------------- | -------------- |
| bleWriteResponse | BleWriteResponse           | 写入操作的监听 |
| configListener   | INetServer4gConfigListener | 4g功能监听     |

###### 数据返回

**INetServer4gConfigListener** -- 4G功能监听

```kotlin
	/*读取成功*/
    fun onReadSuccess(info:NetworkSever4gConfigInfo)
	/*设备绑定/设置成功*/
    fun onSettingSuccess()
	/*设备拒绝/设置失败*/
    fun onSettingFailed()
```

**NetworkSever4gConfigInfo**--4G配置

```kotlin
class NetworkSever4gConfigInfo {

//    ip地址
    var ipAddress:String? = null

//    端口
    var port:Int? = null

//    用户名，登录账号
    var userName:String? = null

//    密码，App 随机生成的密码，非登录账号密码
    var password:String? = null

//    APP或设备最后一次同步服务器的时间戳，秒级，
    var syncTime:Long? = null

//    4G开关
    var switch4g:Boolean? = null

//    数据上传开关:4G开关为关时，应无效
    var switchUpload:Boolean? = null

//    4G上报服务器的时间间隔，分钟级别
    var reportInterval:Int? = null

//     恢复时间戳,，秒级
    var recoveryTime:Long? = null

}
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().read4gServerInfo(bleWriteResponse, configListener)
```



#### 设置4g设备功能配置

###### 前提

需设备支持4G功能

注：不支持单个参数设置，如果仅设置某一项，需将读取回来的配置修改该项后再设置下去。

###### 接口

```
set4gServerInfo(config, bleWriteResponse, configListener)
```

###### 参数解释

| 参数名           | 类型                       | 描述           |
| ---------------- | -------------------------- | -------------- |
| configListener   | NetworkSever4gConfigInfo   | 4G配置         |
| bleWriteResponse | BleWriteResponse           | 写入操作的监听 |
| configListener   | INetServer4gConfigListener | 4G功能监听     |

###### 数据返回

**NetworkSever4gConfigInfo** -- 4G配置，同读取返回一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().set4gServerInfo(config, bleWriteResponse, configListener)
```



#### 清除4G设备账号信息

用于清除设备上的账号信息

###### 前提

需设备支持4G功能

###### 接口

```
clear4gAccountInfo(bleWriteResponse, configListener)
```

###### 参数解释

| 参数名           | 类型                       | 描述           |
| ---------------- | -------------------------- | -------------- |
| bleWriteResponse | BleWriteResponse           | 写入操作的监听 |
| configListener   | INetServer4gConfigListener | 4G功能监听     |

###### 数据返回

**NetworkSever4gConfigInfo** -- 4G配置，同读取返回一致

###### 示例代码

```kotlin
VPOperateManager.getInstance().clear4gAccountInfo(bleWriteResponse, configListener)
```

#### 读取设备IMEI码

###### 接口

```kotlin
void readIMEIInfo(IBleWriteResponse bleWriteResponse, IReadIMEIInfoListener readIMEIInfoListener)
```

###### 参数解释

| 参数名               | 类型                  | 备注               |
| -------------------- | --------------------- | ------------------ |
| readIMEIInfoListener | IReadIMEIInfoListener | IMEI码读取回调监听 |
| bleWriteResponse     | IBleWriteResponse     | 写入操作监听       |

**IReadIMEIInfoListener** --- IMEI码读取回调监听

```java
public interface IReadIMEIInfoListener extends IListener {
    /**
     * IMEI码读取返回结果
     * The result of read device IMEI info
     *
     * @param IMEI IMEI
     */
    void onIMEIInfoRead(String IMEI);
}
```



## 蓝牙设备重命名

#### BLE设备重命名

通过App修改蓝牙4.0设备的名称

###### 前提

设备已连接

###### 接口

```kotlin
bleDeviceRename(deviceName, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                  | 备注           |
| ---------------- | --------------------- | -------------- |
| deviceName       | String                | 设备名称       |
| listener         | IDeviceRenameListener | 重命名回调监听 |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听 |

###### 返回数据

**IDeviceRenameListener**

```kotlin
/**
 * 设备重命名成功
 *
 * @param deviceName 设备名
 */
fun onDeviceRenameSuccess(deviceName: String)

/**
 * 设备重命名失败
 *
 * @param error       错误类型
 * @param deviceName  设备名
 */
fun onDeviceRenameFail(error: ERenameError, deviceName: String)
```

**ERenameError** -- 重命名错误类型枚举

| 枚举值              | 备注                               |
| ------------------- | ---------------------------------- |
| LENGTH_0_ERROR      | 设备名不能为空                     |
| LENGTH_1_8_ERROR    | 设备名长度异常，字节数不能超过8位  |
| LENGTH_1_18_ERROR   | 设备名长度异常，字节数不能超过18位 |
| DEVICE_MODIFY_ERROR | 设备端回复修改失败                 |

###### 示例代码

```kotlin
VPOperateManager.getInstance().bleDeviceRename("MyDevice", object : IDeviceRenameListener {
    override fun onDeviceRenameSuccess(deviceName: String) {
    }

    override fun onDeviceRenameFail(error: ERenameError, deviceName: String) {
    }
}, bleWriteResponse)
```

## 提醒事件功能

在使用提醒事件功能之前，需判断设备是否支持提醒事件功能

判断条件：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportRemindEvent()
```

#### 读取提醒事件

###### 接口

```kotlin
readHistoricalDataReminderEvents(IBleWriteResponse bleWriteResponse, ERemindEvent event, long timestampSeconds)
```

###### 参数解释

| 参数名           | 类型              | 备注                 |
| ---------------- | ----------------- | -------------------- |
| event            | ERemindEvent      | 提醒事件类型         |
| timestampSeconds | long              | 需要读取事件的时间戳 |
| bleWriteResponse | IBleWriteResponse | 写入操作监听         |

**ERemindEvent** --- 提醒事件类型

| 参数名    | 备注          |
| --------- | ------------- |
| ALL       | 所有提醒      |
| FALL      | 跌倒提醒事件  |
| SEDENTARY | 久坐提醒 事件 |

#### 监听提醒事件

###### 接口

```kotlin
setReminderEventReportListener(IRemindEventListener listener)
```

###### 参数解释

| 参数名   | 类型                 | 备注                         |
| -------- | -------------------- | ---------------------------- |
| listener | IRemindEventListener | 提醒事件读取以及主动上报监听 |

**IRemindEventListener** -- 健康提醒数据监听

```kotlin
interface IRemindEventListener {

    /**
     * 提醒事件读取结果回调
     * Callback for remind event read result
     */
    fun onRemindEventRead(data: ArrayList<RemindEvent>)

    /**
     * 提醒事件触发主动回调
     * Active callback triggered when remind event occurs
     */
    fun onRemindEventReport(data: ArrayList<RemindEvent>)
}
```


## 健康灯功能

在使用提醒事件功能之前，需判断设备是否支持健康灯功能

判断条件：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportHealthLight()
```

#### 设置健康灯监听

###### 接口

```kotlin
addHealthLightListener(IHealthLightListener listener)
```

###### 参数解释

| 参数名   | 类型                 | 备注           |
| -------- | -------------------- | -------------- |
| listener | IHealthLightListener | 健康灯相关监听 |

**IHealthLightListener** -- 健康灯相关监听

```kotlin
interface IHealthLightListener {
    /**
     * 健康灯设置回调
     *
     * @param isSuccess 设置成功或失败
     * @param status 设置的健康灯状态，如果失败则为null
     */
    fun onHealthLightStatusSetting(isSuccess: Boolean, status: EHealthLightStatus?)

    /**
     * 健康灯状态读取回调
     *
     * @param isSuccess 读取成功或失败
     * @param status 读取的健康灯状态，如果失败则为null
     */
    fun onHealthLightStatusRead(isSuccess: Boolean, status: EHealthLightStatus?)

    /**
     * 健康灯状态主动上报
     * 
     * @param status 主动上报的健康灯状态，null为异常现象
     */
    fun onHealthLightStatusReport(status: EHealthLightStatus?)
}
```

#### 设置健康灯状态

###### 接口

```kotlin
setHealthLightStatus(EHealthLightStatus status, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型               | 备注           |
| ---------------- | ------------------ | -------------- |
| status           | EHealthLightStatus | 健康灯状态类型 |
| bleWriteResponse | IBleWriteResponse  | 写入操作监听   |

**EHealthLightStatus** --- 健康灯状态类型

| 参数名         | 备注   |
| -------------- | ------ |
| OFF            | 关闭   |
| SLOW_FLASH     | 慢闪   |
| RAPID_FLASHING | 连续闪 |
| ALWAYS_ON      | 常亮   |

#### 读取健康灯状态

###### 接口

```kotlin
readHealthLightStatus(IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注         |
| ---------------- | ----------------- | ------------ |
| bleWriteResponse | IBleWriteResponse | 写入操作监听 |



## 左右手佩戴功能

在使用左右手佩戴功能之前，需判断设备是否支持该功能

判断条件：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportWearHand()
```

注：佩戴手位用于告知设备当前佩戴在左手还是右手，设备会根据佩戴手位优化测量算法；

#### 设置左右手佩戴配置

###### 前提

设备已连接且支持左右手佩戴功能

###### 接口

```kotlin
setWearHandConfig(EWearHandMode wearMode, IWearHandConfigListener listener, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                    | 备注         |
| ---------------- | ----------------------- | ------------ |
| wearMode         | EWearHandMode           | 佩戴手位     |
| listener         | IWearHandConfigListener | 操作结果监听 |
| bleWriteResponse | IBleWriteResponse       | 写入操作监听 |

**EWearHandMode** --- 佩戴手位类型

| 参数名     | 备注           |
| ---------- | -------------- |
| NONE       | 不支持（预留） |
| LEFT_HAND  | 左手（默认）   |
| RIGHT_HAND | 右手           |

#### 读取左右手佩戴配置

###### 接口

```kotlin
readWearHandConfig(IWearHandConfigListener listener, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                    | 备注         |
| ---------------- | ----------------------- | ------------ |
| listener         | IWearHandConfigListener | 操作结果监听 |
| bleWriteResponse | IBleWriteResponse       | 写入操作监听 |

###### 数据返回

**IWearHandConfigListener** -- 左右手佩戴配置操作监听

```kotlin
interface IWearHandConfigListener {
    /**
     * 设置/读取/设备主动上报的配置结果回调
     *
     * @param data 配置结果数据
     */
    fun onWearHandConfigResult(data: WearHandConfigData)
}
```

**WearHandConfigData** -- 配置结果数据

| 参数名   | 类型          | 备注                                                    |
| -------- | ------------- | ------------------------------------------------------- |
| cmd      | int           | 数据类型：0设置应答 / 1读取应答 / 2设备主动上报（预留）  |
| success  | boolean       | 操作是否成功                                            |
| wearMode | EWearHandMode | 当前生效的佩戴手位                                      |

###### 示例代码

```kotlin
//设置佩戴手位为右手
VPOperateManager.getInstance().setWearHandConfig(EWearHandMode.RIGHT_HAND, object : IWearHandConfigListener {
    override fun onWearHandConfigResult(data: WearHandConfigData) {
        //data.success 为操作结果，data.wearMode 为当前生效的佩戴手位
    }
}, bleWriteResponse)

//读取当前佩戴手位
VPOperateManager.getInstance().readWearHandConfig(object : IWearHandConfigListener {
    override fun onWearHandConfigResult(data: WearHandConfigData) {
    }
}, bleWriteResponse)
```



## 振动强度功能

在使用振动强度功能之前，需判断设备是否支持该功能

判断条件：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportMotor()
```

#### 设置振动强度

###### 前提

设备已连接且支持振动强度功能

###### 接口

```kotlin
setMotorLevel(EMotorLevel level, IBleWriteResponse bleWriteResponse, IMotorOperateListener listener)
```

###### 参数解释

| 参数名           | 类型                  | 备注         |
| ---------------- | --------------------- | ------------ |
| level            | EMotorLevel           | 振动强度档位 |
| bleWriteResponse | IBleWriteResponse     | 写入操作监听 |
| listener         | IMotorOperateListener | 操作结果监听 |

**EMotorLevel** --- 振动强度档位

| 参数名 | 备注 |
| ------ | ---- |
| WEAK   | 弱   |
| MEDIUM | 中   |
| STRONG | 强   |

#### 读取振动强度

###### 接口

```kotlin
readMotorLevel(IBleWriteResponse bleWriteResponse, IMotorOperateListener listener)
```

###### 参数解释

| 参数名           | 类型                  | 备注         |
| ---------------- | --------------------- | ------------ |
| bleWriteResponse | IBleWriteResponse     | 写入操作监听 |
| listener         | IMotorOperateListener | 操作结果监听 |

###### 数据返回

**IMotorOperateListener** -- 振动强度操作监听

```kotlin
interface IMotorOperateListener {

    /**
     * 读取振动强度回调
     */
    fun onMotorLevelRead(data: MotorLevelData)

    /**
     * 设置振动强度回调
     */
    fun onMotorLevelSetting(data: MotorLevelData)

    /**
     * 设备端修改后主动上报当前档位
     */
    fun onMotorLevelReport(data: MotorLevelData)
}
```

**MotorLevelData** -- 振动强度数据

| 参数名         | 类型        | 备注                                    |
| -------------- | ----------- | --------------------------------------- |
| level          | EMotorLevel | 振动强度档位（弱/中/强）                |
| isSuccess      | boolean     | 操作结果：读取/设置时有效（true=成功）  |
| isDeviceReport | boolean     | 是否设备端主动上报                      |

###### 示例代码

```kotlin
//读取当前振动强度档位
VPOperateManager.getInstance().readMotorLevel(bleWriteResponse, object : IMotorOperateListener {
    override fun onMotorLevelRead(data: MotorLevelData) {
    }

    override fun onMotorLevelSetting(data: MotorLevelData) {
    }

    override fun onMotorLevelReport(data: MotorLevelData) {
    }
})

//设置振动强度档位为强
VPOperateManager.getInstance().setMotorLevel(EMotorLevel.STRONG, bleWriteResponse, object : IMotorOperateListener {
    override fun onMotorLevelRead(data: MotorLevelData) {
    }

    override fun onMotorLevelSetting(data: MotorLevelData) {
    }

    override fun onMotorLevelReport(data: MotorLevelData) {
    }
})
```



## 梅脱功能

前提：需设备支持梅脱功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportMet()
```

注：以下所有接口都需在满足设备支持梅脱功能才能调用

### 开始梅脱测量

前提：需设备支持梅脱APP测量功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportMetAppDetect()
```

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Start Met measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始Met测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write operate,if response code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param detectListener
     * <ul>
     *     <li style="color:#1055d2">Met measurement callback</li>
     *     <li><br/></li>
     *     <li style="color:#555555">Met测量回调</li>
     * </ul>
     */
    public void startDetectMet(BleWriteResponse bleWriteResponse, IMetDetectListener detectListener)
```

###### 参数解释

| 参数名           | 类型               | 描述           |
| ---------------- | ------------------ | -------------- |
| bleWriteResponse | BleWriteResponse   | 写入操作的监听 |
| listener         | IMetDetectListener | 梅脱测量的监听 |

###### 数据返回

**IMetDetectListener** --   梅脱测量回调

```kotlin
interface IMetDetectListener {

    /**
     * Met 测量值回调
     * * Callback for Met  measurement values.
     * * @param progress 本次的 测量进度 / The current measurement progress.
     * * @param Met 本次的 Met 测量数值  值域范围[-10, 10]/ The current Met measurement value in milliseconds.
     */
    fun onMetDetect(progress: Int, met: Float)

    /**
     * 测量失败回调
     * * Callback for measurement failure.
     * * @param detectState 失败的具体原因状态 / The specific state indicating the reason for failure.
     */
    fun onDetectFailed(detectState: MetDetectState)

    /**
     * 停止测量回调
     * * Callback when the measurement is stopped.
     * * This is triggered when the measurement process is manually or automatically terminated.
     */
    fun onDetectStop()
}
```

**MetDetectState** -- 梅脱测量的错误码

```kotlin
enum class MetDetectState(val code: Int, val des: String) {
    PROGRESS(0, "可用，App端仅在当前状态下走正常测量流程"),
    BUSY(1, "设备正在测量其它数据，App端显示设备正忙"),
    LOW_POWER(2, "低电"),
    WEAR_OFF(4, "佩戴检测未通过")
}
```

###### 示例代码

```java
VPOperateManager.getInstance().startDetectMet(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            }, new IMetDetectListener() {
                @Override
                public void onMetDetect(int progress, float met) {
                    Logger.t(TAG).e("onMetDetect --》 " + progress+",value="+met);
                }

                @Override
                public void onDetectFailed(@NotNull MetDetectState detectState) {
                    Logger.t(TAG).e("onDetectFailed --》 " + detectState);
                }

                @Override
                public void onDetectStop() {
                    Logger.t(TAG).e("onDetectStop --》 " );
                }
            });
```

### 停止梅脱测量

###### 前提

需设备支持梅脱功能且支持梅脱APP测量功能

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">Stop Met measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">结束Met测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write operate,if response code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void stopDetectMet(BleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型             | 描述           |
| ---------------- | ---------------- | -------------- |
| bleWriteResponse | BleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
VPOperateManager.getInstance().stopDetectMet(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```

## 情绪功能

前提：需设备支持情绪功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportEmotion()
```

注：以下所有接口都需在满足设备支持情绪功能才能调用

### 开始情绪测量

前提：需设备支持情绪APP测量功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportEmotionAppDetect()
```

###### 

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">Start emotion measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始情绪测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write operate,if response code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param detectListener
     * <ul>
     *     <li style="color:#1055d2">emotion measurement callback</li>
     *     <li><br/></li>
     *     <li style="color:#555555">情绪测量回调</li>
     * </ul>
     */
    public void startDetectEmotion(BleWriteResponse bleWriteResponse, IEmotionDetectListener detectListener) 
```

###### 参数解释

| 参数名           | 类型                   | 描述           |
| ---------------- | ---------------------- | -------------- |
| bleWriteResponse | BleWriteResponse       | 写入操作的监听 |
| listener         | IEmotionDetectListener | 情绪测量的监听 |

###### 数据返回

**IEmotionDetectListener** -- 情绪测量回调

```kotlin
interface IEmotionDetectListener {

    /**
     * Emotion 测量值回调
     * * Callback for Emotion  measurement values.
     * * @param progress 本次的 测量进度 / The current measurement progress.
     * * @param Emotion 本次的 Emotion 测量数值  值域范围[-10, 10]/ The current Emotion measurement value in milliseconds.
     */
    fun onEmotionDetect(progress: Int, emotion: Int)

    /**
     * 测量失败回调
     * * Callback for measurement failure.
     * * @param detectState 失败的具体原因状态 / The specific state indicating the reason for failure.
     */
    fun onDetectFailed(detectState: EmotionDetectState)

    /**
     * 停止测量回调
     * * Callback when the measurement is stopped.
     * * This is triggered when the measurement process is manually or automatically terminated.
     */
    fun onDetectStop()
}
```

**EmotionDetectState** -- 情绪测量的错误码

```kotlin
enum class EmotionDetectState(val code: Int, val des: String) {
    /**
     *`0x00` 可用，App端仅在当前状态下走正常测量流程
     * `0x01` 设备正在测量压力，互斥，App端显示设备正忙
     * `0x02` 设备处于低电状态
     * `0x03` 设备正在测量其它数据，App端显示设备正忙
     * `0x04` 设备佩戴检测未通过，App端显示异常提示
     */
    PROGRESS(0, "可用，App端仅在当前状态下走正常测量流程"),
    BUSY(1, "设备正在测量其它数据，App端显示设备正忙"),
    LOW_POWER(2, "低电"),
    WEAR_OFF(4, "佩戴检测未通过");
}
```

**示例代码**

```java
VPOperateManager.getInstance().startDetectGsr(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            }, new IGsrDetectListener() {
                @Override
                public void onGsrDetectProgress(int progress) {
                    Logger.t(TAG).e("onGsrDetectProgress --》 " + progress);
                }

                @Override
                public void onGsrDetectSuccess(@NonNull GsrDetectResult detectResult) {
                    Logger.t(TAG).e("onGsrDetectSuccess --》 " + detectResult.toString());
                }

                @Override
                public void onGsrDetectFailed(@NonNull GsrDetectAck detectAck) {
                    Logger.t(TAG).e("onGsrDetectFailed --》 " + detectAck.getDescription());
                }

                @Override
                public void onGsrDetectStop() {
                    Logger.t(TAG).e("onGsrDetectStop --》 -- ");
                }
            });
```

### 停止情绪测量

###### 前提

需设备支持情绪测量功能且支持app测量

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Stop emotion measurement</li>
     *     <li><br/></li>
     *     <li style="color:#555555">结束情绪测量</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write operate,if response code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void stopDetectEmotion(BleWriteResponse bleWriteResponse) 
```

###### 参数解释

| 参数名           | 类型             | 描述           |
| ---------------- | ---------------- | -------------- |
| bleWriteResponse | BleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
       VPOperateManager.getInstance().stopDetectEmotion(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```

## 疲劳度功能

前提：需设备支持疲劳度功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportFtg()
```

注：以下所有接口都需在满足设备支持疲劳度功能才能调用

### 开始疲劳度测量

前提：需设备支持疲劳度APP测量功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportFtgAppDetect
```

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">Start detect the fatigue in real-time</li>
     *     <li><br/></li>
     *     <li style="color:#555555">开始测量疲劳度</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param fatigueDataListener
     * <ul>
     *    <li>the listener of detect the fatigue </li>
     *    <li>疲劳度的回调</li>
     * </ul>
     */
    public void startDetectFatigue(IBleWriteResponse bleWriteResponse, IFatigueDataListener fatigueDataListener) 
```

###### 参数解释

| 参数名              | 类型                 | 描述             |
| ------------------- | -------------------- | ---------------- |
| bleWriteResponse    | BleWriteResponse     | 写入操作的监听   |
| fatigueDataListener | IFatigueDataListener | 疲劳度测量的监听 |

###### 数据返回

**IFatigueDataListener** -- 疲劳度测量回调

```java
public interface IFatigueDataListener extends IListener{
    /**
     * 返回疲劳度操作的数据
     * @param fatigueData  疲劳度操作的数据
     */
    void onFatigueDataListener(FatigueData fatigueData);
}
```

**FatigueData** -- 疲劳度数据

```java
public class FatigueData {
    //疲劳度状态
    private EFatigueStatus fatigueState;
    //设备状态
    private EDeviceStatus deviceState;
    //测量进度
    private int progress;
    //测量值 值域[0, 10]
    private int value;
}
```

**示例代码**

```java
VPOperateManager.getInstance().startDetectFatigue(writeResponse, new IFatigueDataListener() {
                @Override
                public void onFatigueDataListener(FatigueData fatigueData) {
                    String message = "疲劳度-开始:\n" + fatigueData.toString();
                    Logger.t(TAG).i(message);
                }
            });
```

### 停止疲劳度测量

###### 前提

需设备支持疲劳度测量功能且支持app测量

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Stop detect fatigue in real-time</li>
     *     <li><br/></li>
     *     <li style="color:#555555">结束测量疲劳度</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param fatigueDataListener
     * <ul>
     *    <li>the listener of detect fatigue</li>
     *    <li>疲劳度操作的回调,返回疲劳度的数据:是否支持,开/关状态,进度,疲劳度值</li>
     * </ul>
     */
    public void stopDetectFatigue(IBleWriteResponse bleWriteResponse, IFatigueDataListener fatigueDataListener) 
```

###### 参数解释

| 参数名              | 类型                 | 描述           |
| ------------------- | -------------------- | -------------- |
| bleWriteResponse    | BleWriteResponse     | 写入操作的监听 |
| fatigueDataListener | IFatigueDataListener | 疲劳度数据监听 |

###### 示例代码

```java
      VPOperateManager.getInstance().stopDetectFatigue(writeResponse, new IFatigueDataListener() {
                @Override
                public void onFatigueDataListener(FatigueData fatigueData) {
                    String message = "疲劳度-结束:\n" + fatigueData.toString();
                    Logger.t(TAG).i(message);
                    sendMsg(message, 1);
                }
            });
```



## AI功能

AI 功能包含 **AI问答**（设备端语音提问，App 端语音识别并调用 AI 回答）与 **AI表盘**（设备端语音描述，App 端 AI 生成表盘），交互流程如下：

- 设备端上报请求事件 → 通过监听器回调通知 App；
- App 执行录音、语音识别、云端 AI 处理等动作后，调用下发接口将结果回复给设备；
- 每个回调（开始录音/结束录音/结果/重新生成/终止等）App 均需按顺序应答，否则流程会卡住。

使用前需先注册监听器（`setAiListener`），并可通过 `readAiConfig` 读取设备 AI 配置。

#### 前提

设备需支持 AI 功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAi()
```

#### 注册AI功能监听

注册 AI 功能相关的三个监听器（配置、问答、表盘），注册后设备上报的 AI 指令才会回调到 App。

###### 接口

```
setAiListener(configOptListener, aiqaOptListener, dialOptListener)
```

###### 参数解释

| 参数名            | 类型                  | 备注       |
| ----------------- | --------------------- | ---------- |
| configOptListener | OnAIConfigOptListener | AI配置监听 |
| aiqaOptListener   | OnAIQAOptListener     | AI问答监听 |
| dialOptListener   | OnAIDialOptListener   | AI表盘监听 |

###### 示例代码

```kotlin
VPOperateManager.getInstance().setAiListener(object : OnAIConfigOptListener {
    override fun onAIDeviceConfigReport(config: AIDeviceConfigBean) {}
    override fun onAIDeviceConfigSettingResult(isSuccess: Boolean) {}
    override fun onAIDeviceConfigRead(config: AIDeviceConfigBean) {}
}, object : OnAIQAOptListener {
    override fun onAIQAStartRecording() {}
    override fun onAIQAStopRecording() {}
    override fun onAIQAResult(errorCode: AIFunctionOpt.AIDeviceErrorCode) {}
    override fun onAIQARegenerate() {}
    override fun onAIQATerminateREQ() {}
}, object : OnAIDialOptListener {
    override fun onAIDialStartRecording() {}
    override fun onAIDialStopRecording() {}
    override fun onAIDialStartGenerate() {}
    override fun onAIDialProgressSetting() {}
    override fun onAIDialResultSettingACK() {}
    //以下预览图相关回调由 SDK 的 sendAiDialPreview 自动应答，App 收到后可忽略
    override fun onAIDialPreviewLengthGetACK(needGetPreviewLength: Int) {}
    override fun onAIDialContinueGetPreviewDataREQ(needGetPreviewLength: Int) {}
    override fun onAIDialPreviewDataReceiveComplete(errorCode: AIFunctionOpt.AIDeviceErrorCode) {}
    override fun onAIDialSetDial() {}
    override fun onAIDialRegenerate() {}
    override fun onAIDialTerminateREQ() {}
})
```

#### 读取AI配置

读取设备的 AI 配置信息（AI问答内容最大长度、预览图/表盘最大大小、文生图风格、预览图分辨率等），结果在 **OnAIConfigOptListener.onAIDeviceConfigRead** 中回调；设备连接后也可能主动上报配置，回调在 **onAIDeviceConfigReport**。

###### 接口

```
readAiConfig(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 返回数据

**AIDeviceConfigBean** -- 设备AI配置详情

| 变量                 | 类型 | 备注                                                         |
| -------------------- | ---- | ------------------------------------------------------------ |
| aiQAContentMaxLength | Int  | AI问答内容最大长度                                           |
| previewMaxSize       | Int  | 表盘预览图最大值                                             |
| dialMaxSize          | Int  | 表盘最大值                                                   |
| aiDrawingStyle       | Int  | AI绘图风格：0x00默认/0x01 3D渲染/0x02赛博朋克/0x03人像摄影/0x04动漫/0x05电影写真/0x06风景/0x07油画/0x08水墨画/0x09水彩画/0x0A像素风格... |
| previewResolutionW   | Int  | 预览图分辨率-宽                                              |
| previewResolutionH   | Int  | 预览图分辨率-高                                              |
| previewAngleRadius   | Int  | 预览图风格-圆角半径（0为直角）                               |
| customDialFlag       | Int  | 自定义照片表盘标志位                                         |

###### 示例代码

```kotlin
VPOperateManager.getInstance().readAiConfig({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
})
```

#### AI问答

设备需支持 AI 问答功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAiQa()
```

设备端发起语音提问，App 端完成录音、语音识别与 AI 回答。整体时序如下：

```
设备端                                        App端
  | ①上报开始录音 ──onAIQAStartRecording()───>| 开始录音
  |<──sendAIQAStartRecordingResult(结果) ②───| 录音完成，回复结果
  | ③上报结束录音 ──onAIQAStopRecording()───>| 停止录音
  |<──sendAIQARecordingContent2Device(内容) ④| 语音识别，发送文本
  | ⑤上报问答结果 ──onAIQAResult()──────────>| 收到设备结果请求
  |<──sendAIQAResultCmd(答案) ⑥─────────────| 调用AI，发送答案
  | ⑦上报重新生成 ──onAIQARegenerate()──────>| 重新生成
  |<──sendAIQARegenerateResultCmd(答案) ⑧───| 发送新答案
  | ⑨上报终止请求 ──onAIQATerminateREQ()────>| 终止交互
```

##### 回复开始录音结果

设备上报开始录音后，App 开始录音；录音完成后调用本接口把录音结果回复给设备。

###### 接口

```
sendAIQAStartRecordingResult(bleWriteResponse, errorCode)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                             |
| ---------------- | ---------------------------- | ------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                   |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 录音结果错误码，成功传 SUCCESS，失败传对应错误码 |

###### 返回数据

**OnAIQAOptListener.onAIQAStartRecording** -- 设备请求开始录音

```kotlin
fun onAIQAStartRecording()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIQAStartRecordingResult({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS)
```

##### 发送录音识别内容到设备

设备上报结束录音后，App 停止录音并将语音识别出的文本内容发送给设备（内容过长时 SDK 自动分包发送）。

###### 接口

```
sendAIQARecordingContent2Device(bleWriteResponse, errorCode, content)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                                         |
| ---------------- | ---------------------------- | ------------------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                               |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 识别结果错误码，成功传 SUCCESS；失败时无需传内容，SDK 将发送失败指令 |
| content          | String                       | 语音识别出的文本内容（用户提问内容）                         |

###### 返回数据

**OnAIQAOptListener.onAIQAStopRecording** -- 设备请求结束录音

```kotlin
fun onAIQAStopRecording()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIQARecordingContent2Device({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS, "今天天气怎么样")
```

##### 发送AI问答结果

设备上报问答结果请求后，App 调用云端 AI 得到答案，通过本接口将答案发送给设备（内容过长时 SDK 自动分包发送）。

###### 接口

```
sendAIQAResultCmd(bleWriteResponse, errorCode, content)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                                         |
| ---------------- | ---------------------------- | ------------------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                               |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 问答结果错误码，成功传 SUCCESS；失败时无需传内容，SDK 将发送失败指令 |
| content          | String                       | AI 回答的文本内容                                            |

###### 返回数据

**OnAIQAOptListener.onAIQAResult** -- 设备上报AI问答结果

```kotlin
fun onAIQAResult(errorCode: AIFunctionOpt.AIDeviceErrorCode)
```

| 枚举值                                   | 备注           |
| ---------------------------------------- | -------------- |
| SUCCESS                                  | 成功           |
| PACKET_LOSS_OR_PREVIEW_CHECK_FAILED_0x80 | 丢包或校验失败 |
| DATA_RECEIVER_TIMEOUT_0x81               | 数据接收超时   |
| UNKNOWN                                  | 未知错误       |

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIQAResultCmd({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS, "今天天气晴朗，气温26度")
```

##### 发送AI问答重新生成结果

设备上报重新生成请求后，App 重新生成答案并通过本接口发送给设备（内容过长时 SDK 自动分包发送）。

###### 接口

```
sendAIQARegenerateResultCmd(bleWriteResponse, errorCode, content)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                                 |
| ---------------- | ---------------------------- | ---------------------------------------------------- |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                       |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 重新生成结果错误码，成功传 SUCCESS；失败时无需传内容 |
| content          | String                       | 重新生成的 AI 回答文本内容                           |

###### 返回数据

**OnAIQAOptListener.onAIQARegenerate** -- 设备请求重新生成

```kotlin
fun onAIQARegenerate()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIQARegenerateResultCmd({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS, "今天天气晴朗，气温26度，适合外出")
```

##### 终止AI问答

设备上报终止请求时回调 **onAIQATerminateREQ**，App 收到后应停止当前问答流程。

###### 返回数据

**OnAIQAOptListener.onAIQATerminateREQ** -- 设备请求终止AI问答

```kotlin
fun onAIQATerminateREQ()
```

#### AI表盘

设备需支持 AI 表盘功能，判断条件如下：

```kotlin
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportAiDial()
```

设备端发起语音描述，App 端完成录音、语音识别并调用 AI 生成表盘，随后传输预览图数据。整体时序如下：

```
设备端                                        App端
  | ①上报开始录音 ──onAIDialStartRecording()──>| 开始录音
  |<──sendAIDialStartRecordingResult(结果) ②──| 录音完成，回复结果
  | ③上报结束录音 ──onAIDialStopRecording()──>| 停止录音
  |<──sendAIDialRecordingResult(描述) ④───────| 语音识别，发送表盘描述
  | ⑤上报开始生成 ──onAIDialStartGenerate()──>| 调用AI绘图
  |<──sendAIDialStartGenerateACK(结果) ⑥─────| 回复开始生成结果
  | ⑦上报生成进度 ──onAIDialProgressSetting()>| （一般不用处理）
  |<──sendAIDialGenerateResult(长度,CRC) ⑧────| AI生成完成，发送表盘数据长度与CRC
  | ⑨上报生成结果应答 ─onAIDialResultSettingACK()>| （一般不用处理）
  | ⑩上报获取预览图长度 ─onAIDialPreviewLengthGetACK(长度)>| 预览图传输（由 sendAiDialPreview
  | ⑪上报继续获取数据 ─onAIDialContinueGetPreviewDataREQ(长度)>| 触发，裁剪/转换/CRC/分包/
  | ⑫上报数据接收结束 ─onAIDialPreviewDataReceiveComplete(结果)>| 设备请求应答均由 SDK 自动处理）
  | ⑬上报设为表盘 ──onAIDialSetDial()────────>| 确认设为表盘
  | ⑭上报重新生成 ──onAIDialRegenerate()─────>| 重新生成
  | ⑮上报终止请求 ──onAIDialTerminateREQ()───>| 终止交互
  |<──sendAIDialTerminateACK() ⑯─────────────| 回复终止确认
```

> AI 绘图完成后，App 只需调用 [发送AI表盘预览图](#发送ai表盘预览图)（`sendAiDialPreview(表盘原图路径, 屏幕类型, 监听)`），SDK 内部自动完成：裁剪（大图/缩略图/预览图）→ 数据转换 + CRC → 发送生成结果 → 响应设备预览图数据请求并分包传输。设备侧的预览图请求/应答（时序 ⑩⑪⑫）由 SDK 自动处理，App 无需参与；预览图接收结束后通过 `OnAiDialPreviewSendListener.onPreviewSendComplete` 回调携带裁剪结果（大图/缩略图/预览图）。

##### AI表盘功能不可用（区域不支持时）

当设备所在区域不支持 AI 表盘功能时，App 下发本指令告知设备功能不可用。

###### 接口

```
sendAIDialDisableCMD(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialDisableCMD({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
})
```

##### 回复开始录音结果

设备上报开始录音后，App 开始录音；录音完成后调用本接口把录音结果回复给设备。

###### 接口

```
sendAIDialStartRecordingResult(bleWriteResponse, errorCode)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                             |
| ---------------- | ---------------------------- | ------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                   |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 录音结果错误码，成功传 SUCCESS，失败传对应错误码 |

###### 返回数据

**OnAIDialOptListener.onAIDialStartRecording** -- 设备请求开始录音

```kotlin
fun onAIDialStartRecording()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialStartRecordingResult({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS)
```

##### 发送表盘描述内容

设备上报结束录音后，App 停止录音并将语音识别出的表盘描述文本发送给设备（内容过长时 SDK 自动分包发送）。

###### 接口

```
sendAIDialRecordingResult(bleWriteResponse, errorCode, content)
```

###### 参数解释

| 参数名           | 类型                         | 备注                                             |
| ---------------- | ---------------------------- | ------------------------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                                   |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 识别结果错误码，成功传 SUCCESS；失败时无需传内容 |
| content          | String                       | 语音识别出的表盘描述文本                         |

###### 返回数据

**OnAIDialOptListener.onAIDialStopRecording** -- 设备请求结束录音

```kotlin
fun onAIDialStopRecording()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialRecordingResult({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS, "蓝色星空风格的圆形表盘")
```

##### 回复开始生成表盘

设备上报开始生成表盘后，App 调用 AI 绘图，并将生成是否开始的结果回复给设备。

###### 接口

```
sendAIDialStartGenerateACK(bleWriteResponse, errorCode)
```

###### 参数解释

| 参数名           | 类型                         | 备注                           |
| ---------------- | ---------------------------- | ------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                 |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 生成结果错误码，成功传 SUCCESS |

###### 返回数据

**OnAIDialOptListener.onAIDialStartGenerate** -- 设备请求开始生成表盘

```kotlin
fun onAIDialStartGenerate()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialStartGenerateACK({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS)
```

##### 发送AI表盘生成结果

AI 绘图完成后，App 将生成结果及表盘数据长度、CRC 发送给设备，设备据此校验并回调进度/结果应答。

###### 接口

```
sendAIDialGenerateResult(bleWriteResponse, errorCode, dialLength, crc)
```

###### 参数解释

| 参数名           | 类型                         | 备注                           |
| ---------------- | ---------------------------- | ------------------------------ |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听                 |
| errorCode        | AIFunctionOpt.AIAppErrorCode | 生成结果错误码，成功传 SUCCESS |
| dialLength       | Int                          | 表盘数据长度                   |
| crc              | Int                          | 表盘数据 CRC 校验值            |

###### 返回数据

**OnAIDialOptListener.onAIDialProgressSetting** -- 生成进度设置应答（一般不用处理）

```kotlin
fun onAIDialProgressSetting()
```

**OnAIDialOptListener.onAIDialResultSettingACK** -- 生成结果设置应答（一般不用处理）

```kotlin
fun onAIDialResultSettingACK()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialGenerateResult({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
}, AIFunctionOpt.AIAppErrorCode.SUCCESS, dialLength, crc)
```

##### 发送AI表盘预览图

AI 绘图完成后，App 只需传入生成的表盘原图路径与屏幕类型，SDK 内部自动完成裁剪（大图/缩略图/预览图）、数据转换、CRC 校验、分包传输，并自动应答设备侧的预览图数据请求（长度/继续/接收结束），无需 App 参与。

###### 接口

```
sendAiDialPreview(aiDialImagePath, watchUIType, listener)
```

###### 参数解释

| 参数名          | 类型                        | 备注                                                         |
| --------------- | --------------------------- | ------------------------------------------------------------ |
| aiDialImagePath | String                      | AI 生成的表盘原图路径                                        |
| watchUIType     | EWatchUIType                | 屏幕类型。建议通过 `readWatchUiInfo(bleWriteResponse, EUIFromType.CUSTOM, IUIBaseInfoListener)` 从设备读取（回调中 `UIDataCustom.getCustomUIType()`）；传 null 时使用 SDK 默认 RECT_JL_240_284 |
| listener        | OnAiDialPreviewSendListener | 预览图发送结果监听（携带裁剪结果）                           |

###### 返回数据

**OnAiDialPreviewSendListener** -- AI 表盘预览图发送监听

```kotlin
interface OnAiDialPreviewSendListener {
    //数据发送进度
    fun onDataSendProgress(
        data: ByteArray?,
        currentPackage: Int,
        haveSendDataLength: Int,
        totalDataLength: Int,
        progress: Int,
    )

    //数据发送失败
    fun onDataSendFailed(data: ByteArray?, failedTimes: Int)

    //预览图发送失败
    fun onPreviewSendFailed()

    //预览图发送完成（携带裁剪结果：大图/缩略图/预览图，App 可用大图与缩略图进行表盘设置）
    fun onPreviewSendComplete(
        bigWatchFace: AiCropWatchFaceBitmap?,
        scaleWatchFace: AiCropWatchFaceBitmap?,
        previewWatchFace: AiCropWatchFaceBitmap?,
    )
}
```

**AiCropWatchFaceBitmap** -- AI 裁剪结果位图

| 变量     | 类型   | 备注     |
| -------- | ------ | -------- |
| bitmap   | Bitmap | 位图     |
| filePath | String | 文件路径 |

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAiDialPreview(aiDialImagePath, uiType, object : OnAiDialPreviewSendListener {
    override fun onDataSendProgress(
        data: ByteArray?,
        currentPackage: Int,
        haveSendDataLength: Int,
        totalDataLength: Int,
        progress: Int,
    ) {
        //发送进度
    }

    override fun onDataSendFailed(data: ByteArray?, failedTimes: Int) {}

    override fun onPreviewSendFailed() {
        //发送失败，可提示用户重试
    }

    override fun onPreviewSendComplete(
        bigWatchFace: AiCropWatchFaceBitmap?,
        scaleWatchFace: AiCropWatchFaceBitmap?,
        previewWatchFace: AiCropWatchFaceBitmap?,
    ) {
        //预览图传输完成，可用 bigWatchFace/scaleWatchFace 进行表盘设置
    }
})
```

> 说明：
>
> 1. **JL（杰理）设备**：预览图传输由 SDK 内置实现，客户无需关注（非 JL 设备自动走普通通道）；**使用前需完成三项前置**——① 打开杰理通知 `VPOperateManager.openJLDataNotify(...)`（状态判断 `isJLNotifyOpened()`）；② 设备认证 `VPOperateManager.startJLDeviceAuth(...)`（状态判断 `RcspAuthManager.isAuthPass()`）；③ **文件系统初始化** `JLWatchFaceManager.getInstance().checkJLSDKAndInit(listener)`（状态判断 `isJLFatFileSystemInitSuccess()`，未初始化会导致传输报 `Watch system has not been initialized`），建议进入 AI 功能页时一并完成（参照 demo `JLDeviceOPTActivity`）；
> 2. **屏幕类型**：通过 `sendAiDialPreview` 的 `watchUIType` 参数传入（建议从设备读取，见参数表）；不传（null）时 SDK 默认 `RECT_JL_240_284`；
> 3. 设备侧的预览图请求回调（`onAIDialPreviewLengthGetACK` / `onAIDialContinueGetPreviewDataREQ` / `onAIDialPreviewDataReceiveComplete`）由 SDK 自动应答，App 收到后可忽略；`onPreviewSendComplete`（携带裁剪后的大图/缩略图/预览图）在**设备 B7 确认**或 **JL 通道传输完成**时回调（两者去重，JL 设备可能不发 B7 而直接发 0xB8 设为表盘），App 在 `onAIDialSetDial` 时即可使用大图设置表盘。

##### 设为表盘与重新生成

设备上报设为表盘时回调 **onAIDialSetDial**，App 将表盘设为当前使用；设备上报重新生成时回调 **onAIDialRegenerate**，App 重新调用 AI 生成。

###### 返回数据

**OnAIDialOptListener.onAIDialSetDial** -- 设备上报设为表盘

```kotlin
fun onAIDialSetDial()
```

**OnAIDialOptListener.onAIDialRegenerate** -- 设备请求再次生成表盘

```kotlin
fun onAIDialRegenerate()
```

###### 设置表盘（onAIDialSetDial 中的处理）

收到 `onAIDialSetDial` 后，App 使用预览图传输完成回调（`onPreviewSendComplete`）携带的**大图**（`bigWatchFace.filePath`）进行表盘设置。接口详细说明见【表盘功能】章节，此处仅给指引：

| 设备类型   | 使用接口                                                     | 详细说明           |
| ---------- | ------------------------------------------------------------ | ------------------ |
| JL（杰理） | `VPOperateManager.setJLWatchPhotoDial(大图路径, listener)`   | 见【照片表盘】章节 |
| 非 JL      | `WatchUIType.getSendInputStream(...)` + `UiUpdateUtil.startSetUiStream(CUSTOM, ...)` | 见【本地表盘】章节 |

> ⚠️ **JL（杰理）设备注意**：`setJLWatchPhotoDial` 只传输表盘**背景图**（bgp_w001/bgp_w000），**不包含功能元素**（时间/日期/步数/颜色等）。背景图传输完成后，还需调用 `VPOperateManager.setCustomWacthUi(...)`（`UICustomSetData`，见【照片表盘】章节）重新设置功能元素，否则设备只显示默认照片表盘。建议参照 GBand2：设置成功后延迟约 150ms 调用：
>
> ```kotlin
> //元素取自 getCustomWatchUiInfo 读取的 UIDataCustom
> val uiCustomSetData = UICustomSetData(false,
>  uiDataCustom.timePosition, uiDataCustom.upTimeType,
>  uiDataCustom.downTimeType, uiDataCustom.color888)
> VPOperateManager.getInstance().setCustomWacthUi({}, uiCustomSetData) { }
> ```

##### 终止AI表盘

设备上报终止请求时回调 **onAIDialTerminateREQ**，App 应调用本接口回复终止确认。

###### 接口

```
sendAIDialTerminateACK(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 备注           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 返回数据

**OnAIDialOptListener.onAIDialTerminateREQ** -- 设备请求终止AI表盘

```kotlin
fun onAIDialTerminateREQ()
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().sendAIDialTerminateACK({
    if (it != Code.REQUEST_SUCCESS) {
        //写入失败
    }
})
```

#### AI Opus 转 PCM

AI 问答/表盘流程中设备端返回的 opus 音频文件，可通过本接口解码为 pcm 文件，供后续语音识别使用。

###### 接口

```
aiOpus2Pcm(opusFilePath, pcmFilePath, listener)
```

###### 参数解释

| 参数名       | 类型                     | 备注                    |
| ------------ | ------------------------ | ----------------------- |
| opusFilePath | String                   | opus 音频文件路径       |
| pcmFilePath  | String                   | 解码后 pcm 文件输出路径 |
| listener     | OnOpusDecode2PcmListener | 解码结果监听            |

###### 返回数据

**OnOpusDecode2PcmListener** -- AI Opus 转 PCM 解码结果监听

```kotlin
interface OnOpusDecode2PcmListener {
    //解码完成，filePath 为解码后的 pcm 文件路径
    fun onDecodeComplete(filePath: String)

    //解码失败，filePath 为目标 pcm 文件路径
    fun onDecodeFailed(filePath: String)
}
```

###### 示例代码

```kotlin
VPOperateManager.getInstance().aiOpus2Pcm(opusFilePath, pcmFilePath, object : OnOpusDecode2PcmListener {
    override fun onDecodeComplete(filePath: String) {
        //解码完成，可进行语音识别
    }

    override fun onDecodeFailed(filePath: String) {
        //解码失败
    }
})
```

#### AI错误码

**AIFunctionOpt.AIAppErrorCode** -- App 端错误码（App 回复设备时使用）

| 枚举值                                   | 备注                              |
| ---------------------------------------- | --------------------------------- |
| SUCCESS                                  | 成功                              |
| NO_MICROPHONE_PERMISSION_0x01            | 无麦克风权限                      |
| NO_VOICE_RECOGNITION_PERMISSION_0x02     | 无语音识别权限                    |
| NETWORK_ERROR_0x03                       | 网络异常                          |
| RECORDING_FAILED_0x04                    | 录音失败                          |
| SPEECH_RECOGNITION_FAILED_0x05           | 语音识别失败                      |
| AI_QA_FAILED_0x06                        | AI问答失败                        |
| AI_DRAWING_FAILED_0x07                   | AI作画失败                        |
| SENSITIVE_WORDS_0x08                     | 敏感词                            |
| SPEECH_RECOGNITION_OVER_UPPER_LIMIT_0x09 | 语音识别次数达上限                |
| AI_QA_OVER_UPPER_LIMIT_0x0A              | 问答次数达上限                    |
| AI_DRAWING_OVER_UPPER_LIMIT_0x0B         | AI作画次数达上限                  |
| NO_MICROPHONE_0x0C                       | 未找到蓝牙麦克风设备              |
| SYNCHRONIZING_DATA_0x0D                  | 设备上报AI数据时App回复同步数据中 |
| APP_USE_AI_FUNCTION_0x0E                 | App使用中                         |
| REGION_NOT_SUPPORTED_0x0F                | 区域不支持                        |
| UNKNOWN                                  | 未知错误                          |

**AIFunctionOpt.AIDeviceErrorCode** -- 设备端错误码（设备回复 App 时使用）

| 枚举值                                   | 备注                 |
| ---------------------------------------- | -------------------- |
| SUCCESS                                  | 成功                 |
| PACKET_LOSS_OR_PREVIEW_CHECK_FAILED_0x80 | 丢包或预览图校验失败 |
| DATA_RECEIVER_TIMEOUT_0x81               | 数据接收超时         |
| UNKNOWN                                  | 未知错误             |

**AIFunctionOpt.AIDialErrorCode** -- AI表盘语音问题错误码

| 枚举值         | 备注     |
| -------------- | -------- |
| SUCCESS        | 成功     |
| TIMEOUT        | 超时     |
| UNRECOGNIZABLE | 无法识别 |
| LOW_VOLUME     | 音量低   |
| UNKNOWN        | 未知错误 |



## GPS星历（AGPS）

#### 前提

设备需支持星历功能（agpsFunction）

**注意⚠️ **：星历文件传输需要增加一个异常保护场景：手表电量很低时，如果发起星历传输，在传输过程中手表可能会因低电关机，重新充电后，星历可能失效。我们建议每次传输前，先读取一遍手表当前电量，如果电量状态为低电，则禁止传输。

#### 流程

>第1步.判断是否支持星历功能（支持时初始化协议通道）
>第2步.读取设备AGPS基本信息
>第3步.下载星历文件
>第4步.传输星历文件至设备

#### 类名

注：**该功能操作使用的类名与前面类名不一样**

```kotlin
val mUiUpdateUtil = UiUpdateUtil.getInstance();
val uiServerHttpUtil = UiServerHttpUtil();
```

#### 第1步.判断是否支持星历功能

```kotlin
//支持星历功能
if (mUiUpdateUtil.isSupportChangeCustomAGPS()) {
    //初始化协议通道（MTU协商 + 注册UI数据Notify监听）
    mUiUpdateUtil.init(context)
} else {
    //不支持星历功能
}
```

#### 第2步.读取设备AGPS基本信息

注：**星历传输前必须先读取设备AGPS基本信息，后续写入必须使用返回的接收地址与CRC；且读取前需先调用** `init(context)` **完成通道预热。**

###### 类名

UiUpdateUtil

###### 接口

```
getAGPSWacthUiInfo(iuiBaseInfoFormAGPSListener)
```

###### 参数解释

| 参数名                      | 类型                        | 备注                 |
| --------------------------- | --------------------------- | -------------------- |
| iuiBaseInfoFormAGPSListener | IUIBaseInfoFormAGPSListener | 读取AGPS基本信息回调 |

###### 返回数据

**IUIBaseInfoFormAGPSListener**

```kotlin
/**
 * 返回agps基本信息
 *
 * @param uiDataAGPS agps基本信息
 */
fun onBaseUiInfoFormAgps(uiDataAGPS:UIDataAGPS)
```

**UIDataAGPS**

| 变量               | 类型 | 备注                          |
| ------------------ | ---- | ----------------------------- |
| dataReceiveAddress | Int  | UI数据的接收起始地址          |
| dataCanSendLength  | Int  | 可接收的数据长度              |
| fileLength         | Long | 要发送的文件长度              |
| crc                | Int  | 星历文件的CRC校验值           |
| validDay           | Int  | 星历文件有效总时长(单位:天)   |
| validMinute        | Int  | 星历文件有效总时长(单位:分钟) |
| packageIndex       | Int  | 第几包，从1开始计数           |
| timeStamp          | Long | 星历文件的时间戳              |

###### 示例代码

```kotlin
UiUpdateUtil.getInstance().getAGPSWacthUiInfo(object : IUIBaseInfoFormAGPSListener {
    override fun onBaseUiInfoFormAgps(uiDataAGPS: UIDataAGPS) {
        //读取成功，可在此拿到 dataReceiveAddress、crc、validMinute 等信息
    }
})
```

#### 第3步.下载星历文件

注：**此接口为网络请求，不能运行在主线程中**

###### 类名

UiServerHttpUtil

###### 接口

```
downLoadAGpsFile(isChina, sdkOadFilePath, onDownLoadListener)
```

###### 参数解释

| 参数名             | 类型               | 备注                                                  |
| ------------------ | ------------------ | ----------------------------------------------------- |
| isChina            | Boolean            | 是否在国内；国内走 rx-networks.cn，国外走 location.io |
| sdkOadFilePath     | String             | 星历文件(vp_agps.pgl)本地保存路径                     |
| onDownLoadListener | OnDownLoadListener | 下载回调                                              |

###### 返回数据

OnDownLoadListener

```kotlin
/**
 * 返回下载进度值,范围[0-1]
 * @param progress
 */
fun onProgress(progress:Float);

/**
 * 下载结束
 */
fun onFinish();
```

###### 示例代码

```kotlin
Thread {
    uiServerHttpUtil.downLoadAGpsFile(isInChina, filePath, object : OnDownLoadListener {
        override fun onProgress(progress: Float) {
            //下载进度 progress [0-1]
        }

        override fun onFinish() {
            //下载完成，可进行第4步传输
        }
    })
}.start()
```

#### 第4步.传输星历文件至设备

注：**设置星历文件时间戳为 0 表示使用最新星历；传输前建议先读取设备电量，低电时禁止传输。**

###### 类名

UiUpdateUtil

###### 接口

```
startSetUiStream(euiFromType, inputStream, uiUpdateListener)
```

###### 参数解释

| 参数名           | 类型              | 备注                                 |
| ---------------- | ----------------- | ------------------------------------ |
| euiFromType      | EUIFromType       | UI类型 此处固定为：EUIFromType.A_GPS |
| inputStream      | InputStream       | 星历文件输入流                       |
| uiUpdateListener | IUiUpdateListener | UI升级回调                           |

###### 返回数据

**IUiUpdateListener**

同【[服务器表盘-设置Ui](#第5步.设置UI)】返回一致

###### 示例代码

```kotlin
//设置星历时间戳（0 表示最新）
UiUpdateUtil.getInstance().setAGPSTimeStamp(0)

val file = File(filePath)
val inputStream: InputStream = context.contentResolver.openInputStream(Uri.fromFile(file))
UiUpdateUtil.getInstance().startSetUiStream(
    EUIFromType.A_GPS,
    inputStream,
    object : IUiUpdateListener {
        override fun onUiUpdateStart() {
        }

        override fun onStartClearCache(sumCount: Int) {
        }

        override fun onClearCacheProgress(currentCount: Int, sumCount: Int, progress: Int) {
        }

        override fun onFinishClearCache() {
        }

        override fun onUiUpdateProgress(currentBlock: Int, sumBlock: Int, progress: Int) {
        }

        override fun onUiUpdateSuccess() {
        }

        override fun onUiUpdateFail(eUiUpdateError: EUiUpdateError?) {
        }
    }
)
```





## 定制项目功能

### JH58 PPG测量功能

前提：目前为定制项目 JH58项目的功能，其他项目可以忽略

#### PPG测量开关状态

##### 添加PPG测量开关状态监听

###### 接口

```java
    /**
     * <ul>
     *     <li style="color:#1055d2">Add ppg test swtich status change listener</li>
     *     <li><br/></li>
     *     <li style="color:#555555">添加PPG测量开关状态监听</li>
     * </ul>
     *
     * @param listener
     * <ul>
     *    <li>PPG switch status operation monitoring</li>
     *    <li>PPG开关状态操作监听</li>
     * </ul>
     */
    public void addPPGTestSwitchStatusListener(IPPGSwitchOperaterListener listener)
```

###### 参数解释

| 参数名   | 类型                       | 描述                |
| -------- | -------------------------- | ------------------- |
| listener | IPPGSwitchOperaterListener | PPG开关状态操作监听 |

**IPPGSwitchOperaterListener**--PPG开关状态操作监听

```kotlin
/**
 * PPG开关操作监听类 (PPG Switch Operation Listener Class)
 */
interface IPPGSwitchOperaterListener : IListener {
    /**
     * ppg开关状态读取结果 (Result of reading the PPG switch status)
     */
    fun onPPGSwitchStatusRead(switchStatus: PPGSwitchStatus)

    /**
     * ppg开关状态设置结果 (Result of setting the PPG switch status)
     */
    fun onPPGSwitchStatusSetting(switchStatus: PPGSwitchStatus)

    /**
     * ppg开关状态上报结果 (Result of reporting the PPG switch status)
     * // Note: 'Reporting' usually means the device actively sends the status to the application.
     */
    fun onPPGSwitchStatusReport(switchStatus: PPGSwitchStatus)
}
```

##### 读取PPG测量状态开关

读取结果将在addPPGTestSwitchStatusListener(IPPGSwitchOperaterListener listener) 监听中回调

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">read ppg test swtich status</li>
     *     <li><br/></li>
     *     <li style="color:#555555">读取PPG测量开关状态</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if response code equals Code.REQUEST_SUCCESS means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void readPPGSwitchStatus(BleWriteResponse bleWriteResponse)
```

###### 示例代码

```java
VPOperateManager.getInstance().readPPGSwitchStatus(code -> tvPPGOptInfo.setText("读取PPG测量开关状态指令发送" + (code == Code.REQUEST_SUCCESS ? "成功" : "失败")));
```

##### 设置PPG测量状态开关

设置结果将在addPPGTestSwitchStatusListener(IPPGSwitchOperaterListener listener) 监听中回调

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">set ppg test switch status</li>
     *     <li><br/></li>
     *     <li style="color:#555555">设置PPG测量开关状态</li>
     * </ul>
     * @param ppgSwitchStatus
     * <ul>
     *    <li>Set the PPG measurement switch status</li>
     *    <li>设置的PPG测量开关状态</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if response code equals Code.REQUEST_SUCCESS means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
public void setPPGSwitchStatus(PPGSwitchStatus ppgSwitchStatus, BleWriteResponse bleWriteResponse)
```

###### 示例代码

```java
VPOperateManager.getInstance().setPPGSwitchStatus(ppgSwitchStatus, code -> tvPPGOptInfo.setText("设置PPG测量开关状态指令发送" + (code == Code.REQUEST_SUCCESS ? "成功" : "失败")));
```



#### 读取PPG原始数据

###### 接口

```java
    /***
     * <ul>
     *     <li style="color:#1055d2">read ppg test raw data</li>
     *     <li><br/></li>
     *     <li style="color:#555555">读取PPG测量原始数据</li>
     * </ul>
     * @param startTime
     * <ul>
     *    <li>Start time for reading PPG raw data</li>
     *    <li>读取PPG原始数据的开始时间</li>
     * </ul>
     * @param testMode
     * <ul>
     *    <li>Read PPG raw data in this mode</li>
     *    <li>读取该模式下的PPG原始数据</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if response code equals Code.REQUEST_SUCCESS means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param listener
     * <ul>
     *    <li>Monitor PPG raw data reading and reporting</li>
     *    <li>PPG原始数据读取上报的监听</li>
     * </ul>
     */
    public void readPPGRawData(TimeData startTime, PPGTestMode testMode, BleWriteResponse bleWriteResponse, IPPGRawDataReadListener listener) 
```

###### 参数解释

| 参数名           | 类型                    | 描述                                                         |
| ---------------- | ----------------------- | ------------------------------------------------------------ |
| startTime        | TimeData                | 读取PPG原始数据的时间，设备将按照该时间，上报该时间往后的数据 |
| testMode         | PPGTestMode             | 需要读取该模式下的PPG原始数据                                |
| bleWriteResponse | BleWriteResponse        | 写入操作的监听                                               |
| listener         | IPPGRawDataReadListener | PPG原始数据读取上报的监听                                    |

PPGTestMode

```kotlin
enum class PPGTestMode(val value: Byte, val des: String) {
    MODE1(0x01, "每15分钟采集10秒时长，绿光+加速度原始数据"),
    MODE2(0x02, "每5分钟采集1分钟时长，绿光+加速度原始数据"),
    MODE3(0x03, "数据采集实时上报，保存最后一次测量最近5分钟原始数据");

    companion object {
        fun toTestMode(@IntRange(from = 1, to = 2) value: Int): PPGTestMode {
            return PPGTestMode.values().findLast {
                it.value.toInt() == value
            }!!
        }
    }
}
```

TimeData

```java
public class TimeData {

    public int year;
    public int day;
    public int month;
    public int hour;
    public int minute;
    public int second;
    /* 星期几 **/
    public int weekDay;
......
}
```



###### 数据返回

**IPPGRawDataReadListener** -- PPG原始数据读取上报的监听

```kotlin
/**
 * PPG原始数据的读取监听 (PPG Raw Data Read Listener)
 */
interface IPPGRawDataReadListener : IListener {
    /**
     * 开始读取PPG数据 (Start reading PPG data)
     * @param count ppg数据的总组数 (Total number of PPG data groups/sets)
     */
    fun onPPGReadStart(count: Int)

    /**
     * 一组PPG原始数据读取监听 (Listener for reading one set/group of PPG raw data)
     * @param index 第几组 (Which group/set number)
     * @param count 总组数 (Total number of groups/sets)
     * @param ppgRawData 该组的PPG原始数据 (The PPG raw data for this group/set)
     */
    fun onPPGRawDataRead(index: Int, count: Int, ppgRawData: PPGRawData)

    /**
     * 所有PPG原始数据均已读取完成 (All PPG raw data has been read completely)
     * @param ppgReadData ppg原始数据 (The collected PPG raw data)
     */
    fun onPPGRawDataReadComplete(ppgReadData: PPGReadData)

    /**
     * PPG原始数据读取终止 (PPG raw data reading terminated/stopped)
     */
    fun onPPGRawDataReadStop()
}
```

###### 示例代码

```java
private void readPPGRawData() {
    sb.setLength(0);
    appendMsg("【读取】PPG原始数据");
    VPOperateManager.getInstance().readPPGRawData(timeData, ppgTestMode, new BleWriteResponse() {
        @Override
        public void onResponse(int code) {
            appendMsg("【读取PPG测量开关状态指令发送" + (code == Code.REQUEST_SUCCESS ? "成功】" : "失败】"));
        }
    }, new IPPGRawDataReadListener() {
        @Override
        public void onPPGReadStart(int count) {
            appendMsg("开始读取PPG原始数据。\n一共" + count + "组数据");
        }

        @Override
        public void onPPGRawDataRead(int index, int count, @NonNull PPGRawData ppgRawData) {
            appendMsg("PPG原始数据读取中。\n[" + index + "/" + count + "] --> " + ppgRawData.toString());
        }

        @Override
        public void onPPGRawDataReadComplete(@NonNull PPGReadData ppgReadData) {
            appendMsg("PPG原始数据读取完成。\n" + ppgReadData);
        }

        @Override
        public void onPPGRawDataReadStop() {
            String content = tvPPGOptInfo.getText().toString();
            appendMsg(content + "\nPPG原始数据读取停止。");
        }
    });
}
```



#### PPG原始信号实时传输

##### 添加PPG原始信号监听

###### 接口

```java
 /**
     * 设置PPG高频实时传输监听
     *
     * @param listener
     */
    public void addDevicePPGRealTimeTransferListener(IPPGRealTimeTransmissionListener listener)
```

###### 实时传输监听

```kotlin
interface IPPGRealTimeTransmissionListener {


    /**
     * （手环请求）高频实时传输请求 (High-frequency real-time transfer request (from device/band))
     * @param isRequestOpen 是否请求开启高频传输 (Whether the request is to enable high-frequency transmission)
     */
    fun onDeviceRequestPPGRealTimeTransfer(isRequestOpen: Boolean)

    /**
     * （App请求）高频实时传输请求 (High-frequency real-time transfer request (from App))
     * @param isSuccess 是否成功 (Whether the request was successful)
     */
    fun onAppRequestPPGRealTimeTransfer(isSuccess: Boolean)


    /**
     * 绿光原始数据上报 (Green light raw data reporting)
     * // Note: 'Reporting' typically means data actively sent from the device to the application.
     */
    fun onGreenLightDataReport(greenLightDataList: MutableList<Int>)

    /**
     * 加速度数据上报 (Acceleration data reporting)
     * // Note: 'Reporting' typically means data actively sent from the device to the application.
     */
    fun onAccelerationDataReport(accDataList: MutableList<AccelerationData>)

}
```

###### 加速度数据：AccelerationData

```kotlin
/**
 * 加速度数据 (Acceleration Data)
 * @param x X轴加速度 (X-axis acceleration)
 * @param y Y轴加速 (Y-axis acceleration)
 * @param z Z轴加速 (Z-axis acceleration)
 */
data class AccelerationData(val x: Int, val y: Int, val z: Int)
```

#### App主动开启PPG实时传输

###### 接口

```java
/**
 * app请求开始PPG实时传输 (App requests to start PPG real-time transmission)
 *
 * @param bleWriteResponse   指令写入结果回调 (Callback for the command write result)
 * @param transmissionListener  PPG实时传输监听 (PPG real-time transmission listener)
 */
public void startPPGRealTimeTransmission(BleWriteResponse bleWriteResponse, IPPGRealTimeTransmissionListener transmissionListener)
```

#### App主动停止PPG实时传输

###### 接口

```java
/**
 * app请求停止PPG实时传输 (App requests to stop PPG real-time transmission)
 *
 * @param bleWriteResponse 指令写入结果回调 (Callback for the command write result)
 */
public void stopPPGRealTimeTransmission(BleWriteResponse bleWriteResponse)
```



#### 主动测量

用于 JH58 定制项目的主动测量功能。App 可控制设备开启/关闭主动测量（支持实时传输和断点传输两种模式），并通过监听接收每秒的 PPG 原始数据（绿光 + 加速度）。

##### 控制主动测量状态

控制结果将在 `IActiveMeasurementDataListener.onMeasurementStateResult()` 中回调。

###### 接口

```java
/**
 * <ul>
 *     <li style="color:#1055d2">JH58 active measurement state control</li>
 *     <li><br/></li>
 *     <li style="color:#555555">JH58主动测量状态控制</li>
 * </ul>
 *
 * @param state             <ul>
 *                              <li>Measurement state</li>
 *                              <li>主动测量状态</li>
 *                          </ul>
 * @param bleWriteResponse  <ul>
 *                              <li>the response of write operation</li>
 *                              <li>写入操作的监听</li>
 *                          </ul>
 * @param dataListener      <ul>
 *                              <li>Mode 3 real-time data listener (can be null if only need state ack)</li>
 *                              <li>模式3实时数据监听（若仅需状态应答可为null）</li>
 *                          </ul>
 */
public void activeJH58MeasurementState(EJH58MeasurementState state, BleWriteResponse bleWriteResponse, IActiveMeasurementDataListener dataListener)
```

###### 参数解释

| 参数名           | 类型                           | 描述                          |
| ---------------- | ------------------------------ | ----------------------------- |
| state            | EJH58MeasurementState          | 主动测量状态                  |
| bleWriteResponse | BleWriteResponse               | 写入操作的监听                |
| dataListener     | IActiveMeasurementDataListener | 模式3实时数据监听（可为null） |

**EJH58MeasurementState** —— 主动测量状态枚举

```kotlin
enum class EJH58MeasurementState(val value: Byte, val des: String) {
    /** 开启测量，且进行实时传输 */
    ACTIVE_MEASUREMENT_REAL_TIME(0x01, "主动测量-实时传输"),

    /** 开启测量，且进行断点传输（蓝牙断连重连后推送断联前5分钟数据再衔接实时上报） */
    ACTIVE_MEASUREMENT_BREAKPOINT(0x02, "主动测量-断点传输"),

    /** 关闭测量 */
    CLOSE_ACTIVE_MEASUREMENT(0x03, "关闭主动测量");
}
```

| 枚举值                          | 描述                                                         |
| ------------------------------- | ------------------------------------------------------------ |
| `ACTIVE_MEASUREMENT_REAL_TIME`  | 开启测量，且进行实时传输                                     |
| `ACTIVE_MEASUREMENT_BREAKPOINT` | 开启测量，且进行断点传输（适用于蓝牙断连重连后，设备推送本次测量断联前5分钟数据后再衔接实时上报） |
| `CLOSE_ACTIVE_MEASUREMENT`      | 关闭测量                                                     |

##### 主动测量数据监听

###### IActiveMeasurementDataListener —— 模式3 PPG实时原始数据接收监听

```kotlin
/**
 * 模式3 PPG实时原始数据接收监听
 * 用于 JH58 主动测量的主动测量数据回调
 */
interface IActiveMeasurementDataListener : IListener {

    /**
     * 主动测量状态设置应答
     * @param state 设置的状态
     * @param ack   应答：0x01=成功, 0x02=设备正在手动测量（设备正忙）, 0x03=设备处于低电状态
     */
    fun onMeasurementStateResult(state: EJH58MeasurementState, ack: Int)

    /**
     * 开始上报主动测量数据
     * @param totalSeconds 总秒数（设备预估）
     */
    fun onActiveMeasurementDataStart(totalSeconds: Int)

    /**
     * 每秒主动测量数据上报
     * @param ppgRawData 1秒钟的主动测量PPG原始数据
     */
    fun onActiveMeasurementDataReceived(ppgRawData: PPGRawData)
}
```

| 回调方法                                      | 描述                                                         |
| --------------------------------------------- | ------------------------------------------------------------ |
| `onMeasurementStateResult(state, ack)`        | 主动测量状态设置应答。`ack`：`0x01`=成功，`0x02`=设备正在手动测量（设备正忙），`0x03`=设备处于低电状态 |
| `onActiveMeasurementDataStart(totalSeconds)`  | 开始上报主动测量数据，`totalSeconds`为设备预估的总秒数       |
| `onActiveMeasurementDataReceived(ppgRawData)` | 每秒主动测量数据上报，`ppgRawData`包含该秒的绿光原始信号和加速度原始信号 |

###### PPGRawData —— 一组PPG原始数据

```kotlin
/**
 * 一组PPG原始数据
 * @param index 当前第几组数据
 * @param ppgTestMode ppg测量模式
 */
class PPGRawData(val index: Int, val ppgTestMode: PPGTestMode) {
    /** 当前数据的秒级时间戳 */
    var timestamp: Long = 0

    /** 该组数据包计算出来的CRC，用于校验内容的完整性 */
    var crc: Int = 0

    /** 该组数据包的长度 */
    var count: Int = 0

    /** 一秒PPG数据的集合 */
    val ppgSecondDataList: MutableList<PPGSecondData>
}
```

**注意**：对于模式3，`ppgTestMode` 固定为 `PPGTestMode.MODE3`，`ppgSecondDataList` 中通常每个 `PPGRawData` 只包含 **1 秒**数据（列表大小为1）。

###### PPGSecondData —— 每秒PPG数据

```kotlin
/**
 * 每秒PPG数据
 * @param contentLength 内容总长度
 * @param greenRawData  绿光原始信号（3Bytes/采样点，有符号，小端，1秒共300Bytes = 100个采样点）
 * @param accRawData    加速度原始信号（2Bytes/轴，有符号，小端，X/Y/Z各50Hz，1秒共300Bytes = 50个采样点）
 */
class PPGSecondData(
    val contentLength: Int,
    val greenRawData: ByteArray,
    val accRawData: ByteArray
) {
    /** 解析后的绿光信号值列表（100个采样点） */
    val greenLightSignalList: MutableList<Int>

    /** 解析后的加速度数据列表（50个采样点，每点含X/Y/Z三轴） */
    val accelerationList: MutableList<AccelerationData>
}
```

| 属性                   | 类型                            | 描述                                                |
| ---------------------- | ------------------------------- | --------------------------------------------------- |
| `contentLength`        | Int                             | 该秒数据的原始内容总长度                            |
| `greenRawData`         | ByteArray                       | 绿光原始信号（300 Bytes，3Bytes/采样点 × 100Hz）    |
| `accRawData`           | ByteArray                       | 加速度原始信号（300 Bytes，2Bytes/轴 × 3轴 × 50Hz） |
| `greenLightSignalList` | MutableList\<Int\>              | SDK自动解析后的绿光信号值列表                       |
| `accelerationList`     | MutableList\<AccelerationData\> | SDK自动解析后的加速度数据列表                       |

###### 示例代码

```java
// 1. 开启主动测量（实时传输模式），并设置数据监听
VPOperateManager.getInstance().activeJH58MeasurementState(
    EJH58MeasurementState.ACTIVE_MEASUREMENT_REAL_TIME,
    code -> {
        appendMsg("主动测量状态控制指令发送" + (code == Code.REQUEST_SUCCESS ? "成功" : "失败"));
    },
    new IActiveMeasurementDataListener() {
        @Override
        public void onMeasurementStateResult(@NonNull EJH58MeasurementState state, int ack) {
            String ackDesc;
            switch (ack) {
                case 0x01: ackDesc = "成功"; break;
                case 0x02: ackDesc = "设备正忙"; break;
                case 0x03: ackDesc = "低电状态"; break;
                default: ackDesc = "未知(" + ack + ")"; break;
            }
            appendMsg("主动测量状态应答：" + state.getDes() + " -> " + ackDesc);
        }

        @Override
        public void onActiveMeasurementDataStart(int totalSeconds) {
            appendMsg("开始接收主动测量数据，预估" + totalSeconds + "秒");
        }

        @Override
        public void onActiveMeasurementDataReceived(@NonNull PPGRawData ppgRawData) {
            appendMsg("收到第" + ppgRawData.getIndex() + "秒数据: " + ppgRawData.toString());

            // 解析每秒中的绿光和加速度数据
            if (!ppgRawData.getPpgSecondDataList().isEmpty()) {
                PPGSecondData secondData = ppgRawData.getPpgSecondDataList().get(0);
                // 绿光信号值
                List<Integer> greenData = secondData.getGreenLightSignalList();
                // 加速度数据（含X/Y/Z三轴）
                List<AccelerationData> accData = secondData.getAccelerationList();
            }
        }
    }
);

// 2. 关闭主动测量（无需数据监听时可传null）
VPOperateManager.getInstance().activeJH58MeasurementState(
    EJH58MeasurementState.CLOSE_ACTIVE_MEASUREMENT,
    code -> {
        appendMsg("关闭主动测量指令发送" + (code == Code.REQUEST_SUCCESS ? "成功" : "失败"));
    },
    null
);
```



### ZT163项目设备常灭屏功能

前提：需要该设备为ZT163项目设备：

注：以下所有接口都需该设备为ZT163项目设备才能调用起效

#### 设置ZT163设备常灭屏状态

###### 接口

```java
/**
     * [Set ZT163 Project Device Always Off Screen]
     * <p>
     * 设置 ZT163 项目常灭屏功能。
     *
     * @param isOpen           Function switch. | 是否开启：true-开启，false-关闭。
     * @param bleWriteResponse Write operation response. | 蓝牙指令写入回调。
     * @param listener         Operation listener. | 常灭屏功能操作监听。
     */
public void setZT163DeviceAlwaysOffScreen(boolean isOpen, BleWriteResponse bleWriteResponse, IZT163DeviceAlwaysOffScreenOptListener listener)
```

###### 参数解释

| 参数名           | 类型               | 描述                              |
| ---------------- | ------------------ | --------------------------------- |
| isOpen           | boolean            | true:开启常灭屏，false:关闭常灭屏 |
| bleWriteResponse | BleWriteResponse   | 写入操作的监听                    |
| listener         | IGsrDetectListener | ZT163设备常灭屏状态监听           |

#### 读取ZT163设备常灭屏状态

###### 接口

```java
/**
     * [Read Always-Off-Screen Status] 读取 ZT163 设备常灭屏状态
     *
     * @param bleWriteResponse 写入操作回调 (Success if Code.REQUEST_SUCCESS)
     * @param listener         状态监听器 (Handles data feedback)
     */
public void readZT163DeviceAlwaysOffScreen(BleWriteResponse bleWriteResponse, IZT163DeviceAlwaysOffScreenOptListener listener)
```

###### 参数解释

| 参数名           | 类型               | 描述                    |
| ---------------- | ------------------ | ----------------------- |
| bleWriteResponse | BleWriteResponse   | 写入操作的监听          |
| listener         | IGsrDetectListener | ZT163设备常灭屏状态监听 |

###### 数据返回

**IZT163DeviceAlwaysOffScreenOptListener** -- ZT163设备常灭屏操作回调

```kotlin
/**
 * Listener for ZT163 Device Always-Off-Screen operations.
 * ZT163 项目设备常灭屏功能操作监听。
 */
interface IZT163DeviceAlwaysOffScreenOptListener : IListener {
    /**
     * Triggered when Always-Off-Screen setting is successful.
     * 常灭屏设置成功。
     * @param isOpen true: Enabled, false: Disabled.
     */
    fun onZT163DeviceAlwaysOffScreenSettingSuccess(isOpen: Boolean)

    /**
     * Triggered when Always-Off-Screen setting fails.
     * 常灭屏设置失败。
     */
    fun onZT163DeviceAlwaysOffScreenSettingFailed()

    /**
     * Callback for Always-Off-Screen status reporting from device.
     * 设备常灭屏状态主动上报。
     * @param isOpen true: Enabled, false: Disabled.
     */
    fun onZT163DeviceAlwaysOffScreenReport(isOpen: Boolean)

    /**
     * Triggered when the current device does not support this feature.
     * 当前设备不支持此功能。
     */
    fun onFunctionNotSupport()
}
```

###### 示例代码

```java
/**
 * Activity for controlling ZT163 Device Always-Off-Screen feature.
 * ZT163 设备常灭屏功能界面。
 */
public class ZT163DeviceAlwaysOffScreenActivity extends AppCompatActivity implements IZT163DeviceAlwaysOffScreenOptListener {

    private TextView tvInfo;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zt163_device_always_off_screen);
        
        tvInfo = findViewById(R.id.tvInfo);

        // Enable Always-Off-Screen | 开启常灭屏
        findViewById(R.id.btnOpen).setOnClickListener(v -> {
            VPOperateManager.getInstance().setZT163DeviceAlwaysOffScreen(true, code -> {
                // Command sent callback | 指令发送回调
            }, this);
        });

        // Disable Always-Off-Screen | 关闭常灭屏
        findViewById(R.id.btnClose).setOnClickListener(v -> {
            VPOperateManager.getInstance().setZT163DeviceAlwaysOffScreen(false, code -> {
                // Command sent callback | 指令发送回调
            }, this);
        });

        // Read Current Status | 读取当前状态
        findViewById(R.id.btnRead).setOnClickListener(v -> {
            VPOperateManager.getInstance().readZT163DeviceAlwaysOffScreen(code -> {
                // Command sent callback | 指令发送回调
            }, this);
        });
    }

    @Override
    public void onZT163DeviceAlwaysOffScreenSettingSuccess(boolean isOpen) {
        String state = isOpen ? "ON/开启" : "OFF/关闭";
        tvInfo.setText("Setting Success | 设置成功: " + state);
    }

    @Override
    public void onZT163DeviceAlwaysOffScreenSettingFailed() {
        tvInfo.setText("Setting Failed | 设置失败");
    }

    @Override
    public void onZT163DeviceAlwaysOffScreenReport(boolean isOpen) {
        String state = isOpen ? "ON/开启" : "OFF/关闭";
        tvInfo.setText("Status Reported | 状态上报: " + state);
    }

    @Override
    public void onFunctionNotSupport() {
        tvInfo.setText("Function Not Supported | 当前设备不支持该功能");
    }
}
```

### JE136P中医数据设置

###### 接口

```java
public void setJE136PTCMCustomData(IBleWriteResponse bleWriteResponse, Map<TCMType, Integer> tcmData, ITCMDataListener tcmDataListener)
```

###### 参数解释

| 参数名           | 类型                  | 备注             |
| ---------------- | --------------------- | ---------------- |
| tcmData          | Map<TCMType, Integer> | 中医数据键值对   |
| tcmDataListener  | ITCMDataListener      | 中医数据设置监听 |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听   |

###### 返回数据

**TCMType** - 中医的数据类型枚举

```kotlin
/**
 * 中医数据
 */
enum class TCMType(val tag: Byte, val description: String) {
    BLOOD_STASIS(0x01.toByte(), "血瘀"),
    DAMP_HEAT(0x02.toByte(), "湿热"),
    SPECIAL_ALLERGY(0x03.toByte(), "特禀"),
    YANG_DEFICIENCY(0x04.toByte(), "阳虚"),
    YIN_DEFICIENCY(0x05.toByte(), "阴虚"),
    PHLEGM_DAMPNESS(0x06.toByte(), "痰湿"),
    BALANCED(0x07.toByte(), "平和"),
    QI_STAGNATION(0x08.toByte(), "气郁"),
    QI_DEFICIENCY(0x09.toByte(), "气虚"),
    LARGE_INTESTINE(0x0A.toByte(), "大肠"),
    GALLBLADDER(0x0B.toByte(), "胆"),
    LIVER(0x0C.toByte(), "肝"),
    SPLEEN(0x0D.toByte(), "脾"),
    LUNG(0x0E.toByte(), "肺"),
    SMALL_INTESTINE(0x0F.toByte(), "小肠"),
    SANJIAO_BLADDER(0x10.toByte(), "三焦膀胱"),
    KIDNEY(0x11.toByte(), "肾"),
    STOMACH(0x12.toByte(), "胃"),
    HEART(0x13.toByte(), "心脏");

    companion object {
        fun fromTag(tag: Byte): TCMType? = values().find { it.tag == tag }
    }
}
```

**ITCMDataListener** - 中医的数据的设置监听

```kotlin
interface ITCMDataListener {
    /**
     * 读取到设备返回的完整中医数据（包含时间戳和各项指标）
     */
    @Deprecated("该方法设备暂不支持")
    fun onTCMDataResponse(report: TCMDataReport)

    /**
     * 设置成功回复
     */
    fun onTCMWriteSuccess()
}
```



### QX17数据采集功能

QX17项目数据采集流控功能，支持IMU(100Hz)、GPS(1Hz)、心率(1Hz)实时数据采集，SDK内部实现丢包检测与自动重传机制。

#### 调用流程

```mermaid
flowchart TD
    Start((连接成功并已确认密码)) --> SetListener[setVpQX17DataAcquisitionStateListener<br/>设置全局状态监听]
    
    SetListener --> Condition{设备当前状态}

    %% 路径 1
    Condition -- 开启状态 --> Path1[vpQX17ContinueDataAcquisition<br/>继续采集 1]

    %% 路径 2
    Condition -- 未开启状态 --> Path2[需要采集时调用<br/>vpQX17StartDataAcquisition 2]

    %% 汇总
    Path1 --> Callback[接收数据回调]
    Path2 --> Callback
    
    Callback --> Stop[vpQX17StopDataAcquisition<br/>关闭采集]

```



##### 前提

设备已连接并完成密码校验

##### 设置数据采集状态监听

设置全局状态监听器，用于接收设备主动上报的采集状态变更（如断联回连后设备上报当前采集状态）。建议在连接成功后立即调用。

###### 接口

```
setVpQX17DataAcquisitionStateListener(listener)
```

###### 参数解释

| 参数名   | 类型                              | 描述                 |
| -------- | --------------------------------- | -------------------- |
| listener | IQX17DataAcquisitionStateListener | 数据采集状态监听回调 |

###### 返回数据

**IQX17DataAcquisitionStateListener** -- 数据采集状态监听

```java
/**
 * 设备上报当前采集状态（断联回连后设备主动上报）
 *
 * @param isOpen true=采集已开启，false=采集已关闭
 */
void onQX17DataAcquisitionStatus(boolean isOpen);
```

###### 示例代码

```java
VPOperateManager.getInstance().setVpQX17DataAcquisitionStateListener(new IQX17DataAcquisitionStateListener() {
    @Override
    public void onQX17DataAcquisitionStatus(boolean isOpen) {
        // isOpen=true: 设备当前处于采集开启状态
        // isOpen=false: 设备当前处于采集关闭状态
    }
});
```

#### 开启数据采集

开启IMU、GPS、心率实时数据采集流。SDK内部自动开启数据通道并进行丢包检测与重传。

###### 接口

```
vpQX17StartDataAcquisition(bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型                         | 描述             |
| ---------------- | ---------------------------- | ---------------- |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听   |
| listener         | IQX17DataAcquisitionListener | 数据采集回调监听 |

###### 返回数据

**IQX17DataAcquisitionListener** -- 数据采集回调监听

```java
/**
 * 设备上报当前采集状态
 *
 * @param isOpen true=采集已开启，false=采集已关闭
 */
void onQX17DataAcquisitionStatus(boolean isOpen);

/**
 * IMU数据回调（每秒100条采样）
 *
 * @param imuDataList 本批次IMU数据列表
 */
void onQX17IMUData(List<QX17IMUData> imuDataList);

/**
 * GPS定位数据回调（每秒1条）
 *
 * @param gpsData GPS定位数据
 */
void onQX17GPSData(QX17GPSData gpsData);

/**
 * 心率数据回调（每秒1条）
 *
 * @param heartRateData 心率数据
 */
void onQX17HeartRateData(QX17HeartRateData heartRateData);
```

**QX17IMUData** -- IMU数据

| 变量      | 类型  | 描述                                 |
| --------- | ----- | ------------------------------------ |
| ax        | short | 加速度计X轴                          |
| ay        | short | 加速度计Y轴                          |
| az        | short | 加速度计Z轴                          |
| gx        | short | 陀螺仪X轴                            |
| gy        | short | 陀螺仪Y轴                            |
| gz        | short | 陀螺仪Z轴                            |
| mx        | short | 磁力计X轴                            |
| my        | short | 磁力计Y轴                            |
| mz        | short | 磁力计Z轴                            |
| timestamp | int   | 时间戳（相对采集启动时间的毫秒偏移） |

**QX17GPSData** -- GPS定位数据

| 变量      | 类型  | 描述                                 |
| --------- | ----- | ------------------------------------ |
| latitude  | float | 纬度                                 |
| longitude | float | 经度                                 |
| accuracy  | float | 定位精度（单位：米）                 |
| timestamp | int   | 时间戳（相对采集启动时间的毫秒偏移） |

**QX17HeartRateData** -- 心率数据

| 变量      | 类型 | 描述                                 |
| --------- | ---- | ------------------------------------ |
| heartRate | int  | 心率值                               |
| timestamp | int  | 时间戳（相对采集启动时间的毫秒偏移） |

###### 示例代码

```java
VPOperateManager.getInstance().vpQX17StartDataAcquisition(bleWriteResponse, new IQX17DataAcquisitionListener() {
    @Override
    public void onQX17DataAcquisitionStatus(boolean isOpen) {
        // 采集状态变更回调
    }

    @Override
    public void onQX17IMUData(List<QX17IMUData> imuDataList) {
        // 接收IMU数据（加速度计、陀螺仪、磁力计）
    }

    @Override
    public void onQX17GPSData(QX17GPSData gpsData) {
        // 接收GPS定位数据
    }

    @Override
    public void onQX17HeartRateData(QX17HeartRateData heartRateData) {
        // 接收心率数据
    }
});
```

#### 关闭数据采集

关闭实时数据采集流。

###### 接口

```
vpQX17StopDataAcquisition(bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 描述           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
VPOperateManager.getInstance().vpQX17StopDataAcquisition(bleWriteResponse);
```

#### 继续数据采集（重传）

用于蓝牙断连后重连场景。当设备通过状态监听上报当前处于采集开启状态时，调用此接口恢复数据接收。SDK内部自动使用上次记录的时间戳请求重传丢失的数据。

###### 接口

```
vpQX17ContinueDataAcquisition(bleWriteResponse, listener)
```

###### 参数解释

| 参数名           | 类型                         | 描述             |
| ---------------- | ---------------------------- | ---------------- |
| bleWriteResponse | IBleWriteResponse            | 写入操作的监听   |
| listener         | IQX17DataAcquisitionListener | 数据采集回调监听 |

###### 返回数据

同【[开启数据采集](#开启数据采集)】返回的数据一致

###### 示例代码

```java
VPOperateManager.getInstance().vpQX17ContinueDataAcquisition(bleWriteResponse, new IQX17DataAcquisitionListener() {
    @Override
    public void onQX17DataAcquisitionStatus(boolean isOpen) {
    }

    @Override
    public void onQX17IMUData(List<QX17IMUData> imuDataList) {
    }

    @Override
    public void onQX17GPSData(QX17GPSData gpsData) {
    }

    @Override
    public void onQX17HeartRateData(QX17HeartRateData heartRateData) {
    }
});
```



#### 设置振动马达模式

控制设备振动马达执行指定的振动模式。

###### 接口

```
vpQX17SetVibrationMode(bleWriteResponse, mode, duration)
```

###### 参数解释

| 参数名           | 类型               | 描述                                   |
| ---------------- | ------------------ | -------------------------------------- |
| bleWriteResponse | IBleWriteResponse  | 写入操作的监听                         |
| mode             | EQX17VibrationMode | 振动模式枚举，详见振动模式枚举表       |
| duration         | int                | 振动时长（单位：10ms），0=使用默认样式 |

**EQX17VibrationMode** -- 振动模式枚举

| 枚举值    | 模式名称 | 默认振动模式（时长单位：ms） |
| --------- | -------- | ---------------------------- |
| START     | 开始     | 振100→停100→振100            |
| END       | 结束     | (振300→停150) 重复3次        |
| NOTIFY    | 通知     | 振50                         |
| ALERT     | 提醒     | (振80→停60) 重复5次          |
| CONFIRM   | 确认     | 振150                        |
| BEAT      | 节拍     | 振80                         |
| CONNECTED | 已连接   | 振100→停100→振100            |
| ERROR     | 错误     | 振1000                       |

###### 示例代码

```java
// 发送"开始"振动，使用默认样式
VPOperateManager.getInstance().vpQX17SetVibrationMode(bleWriteResponse, EQX17VibrationMode.START, 0);

// 发送"开始"振动，自定义持续2550ms
VPOperateManager.getInstance().vpQX17SetVibrationMode(bleWriteResponse, EQX17VibrationMode.START, 255);

```

### QH15健康数据功能

QH15健康数据包含全部的健康数据设置，当前健康数据的推送时间戳获取，目标达成设置以及计步读取，

#### 设置全部健康数据

###### 接口

```
void setQH15HealthData(QH15HealthData data, IBleWriteResponse bleWriteResponse, IQH15HealthDataOptListener listener)
```

###### 参数解释

| 参数名           | 类型                       | 描述                     |
| ---------------- | -------------------------- | ------------------------ |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听           |
| data             | QH15HealthData             | 健康数据                 |
| listener         | IQH15HealthDataOptListener | QH15健康数据操作相关监听 |

**QH15HealthData** -- 健康数据

| **变量**                      | **类型**     | **描述**               |
| ----------------------------- | ------------ | ---------------------- |
| **biosAge**                   | Int          | BIOS年龄               |
| **heartAge**                  | Int          | 心脏年龄               |
| **fitnessAge**                | Int          | 健身年龄               |
| **biosAgeStatus**             | HealthStatus | BIOS年龄状态           |
| **heartAgeStatus**            | HealthStatus | 心脏年龄状态           |
| **fitnessAgeStatus**          | HealthStatus | 健身年龄状态           |
| **biosAgeChange**             | Int          | BIOS年龄变化值         |
| **heartAgeChange**            | Int          | 心脏年龄变化值         |
| **fitnessAgeChange**          | Int          | 健身年龄变化值         |
| **biosAge90Days**             | IntArray     | BIOS年龄90天数据       |
| **heartAge90Days**            | IntArray     | 心脏年龄90天数据       |
| **fitnessAge90Days**          | IntArray     | 健身年龄90天数据       |
| **biosAgeLastMonth**          | Int          | BIOS年龄上月数据       |
| **heartAgeLastMonth**         | Int          | 心脏年龄上月数据       |
| **fitnessAgeLastMonth**       | Int          | 健身年龄上月数据       |
| **biosAgeLastYear**           | Int          | BIOS年龄去年数据       |
| **heartAgeLastYear**          | Int          | 心脏年龄去年数据       |
| **fitnessAgeLastYear**        | Int          | 健身年龄去年数据       |
| **biosAgeLastMonthStatus**    | HealthStatus | BIOS年龄上月状态       |
| **heartAgeLastMonthStatus**   | HealthStatus | 心脏年龄上月状态       |
| **fitnessAgeLastMonthStatus** | HealthStatus | 健身年龄上月状态       |
| **biosAgeLastYearStatus**     | HealthStatus | BIOS年龄去年状态       |
| **heartAgeLastYearStatus**    | HealthStatus | 心脏年龄去年状态       |
| **fitnessAgeLastYearStatus**  | HealthStatus | 健身年龄去年状态       |
| **biosAgeLastMonthChange**    | Int          | BIOS年龄上月变化值     |
| **heartAgeLastMonthChange**   | Int          | 心脏年龄上月变化值     |
| **fitnessAgeLastMonthChange** | Int          | 健身年龄上月变化值     |
| **biosAgeLastYearChange**     | Int          | BIOS年龄去年变化值     |
| **heartAgeLastYearChange**    | Int          | 心脏年龄去年变化值     |
| **fitnessAgeLastYearChange**  | Int          | 健身年龄去年变化值     |
| **cardiovascularRisk**        | Int          | 心血管风险             |
| **dementiaRisk**              | Int          | 痴呆风险               |
| **diabetesRisk**              | Int          | 糖尿病风险             |
| **cardiovascularRiskStatus**  | HealthStatus | 心血管风险状态         |
| **dementiaRiskStatus**        | HealthStatus | 痴呆风险状态           |
| **diabetesRiskStatus**        | HealthStatus | 糖尿病风险状态         |
| **cardiovascularRiskChange**  | Int          | 心血管风险变化值       |
| **dementiaRiskChange**        | Int          | 痴呆风险变化值         |
| **diabetesRiskChange**        | Int          | 糖尿病风险变化值       |
| **heartAttackRisk**           | Int          | 心脏病发作风险         |
| **strokeRisk**                | Int          | 中风风险               |
| **heartFailureRisk**          | Int          | 心力衰竭风险           |
| **heartAttackRiskStatus**     | HealthStatus | 心脏病发作风险状态     |
| **strokeRiskStatus**          | HealthStatus | 中风风险状态           |
| **heartFailureRiskStatus**    | HealthStatus | 心力衰竭风险状态       |
| **heartAttackRiskChange**     | Int          | 心脏病发作风险变化值   |
| **strokeRiskChange**          | Int          | 中风风险变化值         |
| **heartFailureRiskChange**    | Int          | 心力衰竭风险变化值     |
| **memoryLossRisk**            | Int          | 记忆力衰退风险         |
| **fallInjuryRisk**            | Int          | 跌倒受伤风险           |
| **loseIndependentRisk**       | Int          | 丧失自理能力风险       |
| **memoryLossRiskStatus**      | HealthStatus | 记忆力衰退风险状态     |
| **fallInjuryRiskStatus**      | HealthStatus | 跌倒受伤风险状态       |
| **loseIndependentRiskStatus** | HealthStatus | 丧失自理能力风险状态   |
| **memoryLossRiskChange**      | Int          | 记忆力衰退风险变化值   |
| **fallInjuryRiskChange**      | Int          | 跌倒受伤风险变化值     |
| **loseIndependentRiskChange** | Int          | 丧失自理能力风险变化值 |
| **kidneyDiseaseRisk**         | Int          | 肾脏疾病风险           |
| **nerveDamageRisk**           | Int          | 神经损伤风险           |
| **visionLossRisk**            | Int          | 视力丧失风险           |
| **kidneyDiseaseRiskStatus**   | HealthStatus | 肾脏疾病风险状态       |
| **nerveDamageRiskStatus**     | HealthStatus | 神经损伤风险状态       |
| **visionLossRiskStatus**      | HealthStatus | 视力丧失风险状态       |
| **kidneyDiseaseRiskChange**   | Int          | 肾脏疾病风险变化值     |
| **nerveDamageRiskChange**     | Int          | 神经损伤风险变化值     |
| **visionLossRiskChange**      | Int          | 视力丧失风险变化值     |
| **nutritionStatus**           | Int          | 营养状况               |
| **goalStatus**                | Int          | 健康目标状态           |
| **timestamp**                 | Int          | 下发数据时间戳         |

**IQH15HealthDataOptListener** -- QH15定制功能的数据操作监听

```java
interface IQH15HealthDataOptListener: IListener {

    /**
     * 计步上报（主动读取以及达标会回调该接口）
     * @param timestamp 当前的时间戳
     * @param step 当前的步数
     * @param id 当前的id
     */
    fun onStepReport(timestamp:Long, step:Int, id: Int)

    /**
     * 上次健康数据的时间戳读取
     * @param timestamp 上次健康数据的时间戳，如果没有则返回 0
     */
    fun onLastHealthDataTimestampRead(timestamp: Long)

    /**
     * 数据设置成功回调
     */
    fun onDataSettingSuccess()

    /**
     * 数据设置失败回调
     */
    fun onDataSettingFailed()
}
```

#### 获取上次设置的健康数据时间戳

用户可以通过该时间戳进行判断是否需要设置刷新数据， 结果将在**IQH15HealthDataOptListener.onLastHealthDataTimestampRead**中回调

###### 接口

```java
void getQH15HealthDataTimestamp(IBleWriteResponse bleWriteResponse, IQH15HealthDataOptListener listener)
```

###### 参数解释

| 参数名           | 类型                       | 描述                     |
| ---------------- | -------------------------- | ------------------------ |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听           |
| listener         | IQH15HealthDataOptListener | QH15健康数据操作相关监听 |

#### 读取计步数据

用户可以通过该接口获取到当前的计步数据， 结果将在**IQH15HealthDataOptListener.onStepReport**中回调

###### 接口

```java
void readQH15StepData(IBleWriteResponse bleWriteResponse, IQH15HealthDataOptListener listener)
```

###### 参数解释

| 参数名           | 类型                       | 描述                     |
| ---------------- | -------------------------- | ------------------------ |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听           |
| listener         | IQH15HealthDataOptListener | QH15健康数据操作相关监听 |

#### 设置健康达标事件

用户可以通过该接口设置当前健康目标达标事件到设备， 设置成功获失败将在**IQH15HealthDataOptListener.onDataSettingSuccess#onDataSettingFailed**中回调

###### 接口

```java
void setQH15ComplianceEvent(EQH15ComplianceType type, IBleWriteResponse bleWriteResponse, IQH15HealthDataOptListener listener)
```

###### 参数解释

| 参数名           | 类型                       | 描述                     |
| ---------------- | -------------------------- | ------------------------ |
| type             | EQH15ComplianceType        | 健康达标的枚举类型       |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听           |
| listener         | IQH15HealthDataOptListener | QH15健康数据操作相关监听 |

**EQH15ComplianceType** -- 健康达标的枚举类型

| 枚举值             | 描述           |
| ------------------ | -------------- |
| BIOS_AGE           | BIOS年龄       |
| HEART_AGE          | 心脏年龄       |
| FITNESS_AGE        | 体能年龄       |
| STEPS_GOAL         | 步数目标       |
| NUTRITION_GOAL     | 营养目标       |
| ALL_GOALS_ACHIEVED | 所有目标已达成 |
| NEW_FITNESS_GOAL   | 新的健身目标   |

### JH76 SN码设置

JH76定制功能，**需要设备支持（JH76定制）**，无需调用接口判断设备是否支持此功能。

#### 读取SN码-readJH76SNCode

读取设备当前设置的SN码。设备回复的值域长度为0时表示未设置过SN码。

###### 前提

设备已连接

###### 接口

```kotlin
readJH76SNCode(listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                    | 备注              |
| ---------------- | ----------------------- | ----------------- |
| listener         | IJH76SNCodeReadListener | SN码读取回调监听  |
| bleWriteResponse | IBleWriteResponse       | 写入操作的监听    |

###### 返回数据

**IJH76SNCodeReadListener**

```kotlin
/**
 * 读取SN码结果
 *
 * @param data SN码读取结果（是否已设置 + SN码内容）
 */
fun onJH76SNCodeRead(data: JH76SNCodeData)
```

**JH76SNCodeData** -- SN码读取结果

| 参数名  | 类型    | 备注                             |
| ------- | ------- | -------------------------------- |
| isSet   | boolean | 是否已设置SN码                   |
| snCode  | String  | 已设置的SN码内容（未设置时为空） |

#### 设置SN码-setJH76SNCode

设置设备SN码。SN码只能为数字，固定10位，不能全为0，不符合条件时直接返回对应错误码，不发送指令。

###### 前提

设备已连接

###### 接口

```kotlin
setJH76SNCode(snCode, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                   | 备注                                            |
| ---------------- | ---------------------- | ----------------------------------------------- |
| snCode           | String                 | SN码（只能为数字，固定 10 位）                  |
| listener         | IJH76SNCodeOptListener | 结果回调监听，返回 EJH76SNCodeError（0成功）    |
| bleWriteResponse | IBleWriteResponse      | 写入操作的监听                                  |

#### 修改SN码-modifyJH76SNCode

修改设备SN码，与设置共用同一指令，直接覆盖下发。SN码要求同设置。

###### 接口

```kotlin
modifyJH76SNCode(snCode, listener, bleWriteResponse)
```

###### 参数解释

同设置SN码-setJH76SNCode

#### 删除SN码-deleteJH76SNCode

删除设备SN码，SN码值域下发10个0。

###### 接口

```kotlin
deleteJH76SNCode(listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                   | 备注                                         |
| ---------------- | ---------------------- | -------------------------------------------- |
| listener         | IJH76SNCodeOptListener | 结果回调监听，返回 EJH76SNCodeError（0成功） |
| bleWriteResponse | IBleWriteResponse      | 写入操作的监听                               |

###### 返回数据

**IJH76SNCodeOptListener**

```kotlin
/**
 * 设置/修改/删除SN码结果
 *
 * @param error 结果错误码（0 成功，非 0 失败）
 */
fun onJH76SNCodeOptResult(error: EJH76SNCodeError)
```

**EJH76SNCodeError** -- 设置/修改/删除的结果错误码

| 枚举值         | 错误码 | 备注                            |
| -------------- | ------ | ------------------------------- |
| SUCCESS        | 0      | 成功                            |
| DEVICE_FAILED  | 1000   | 设备返回失败                    |
| INVALID_FORMAT | 1001   | 格式错误：SN码只能为数字        |
| INVALID_LENGTH | 1002   | 长度错误：SN码固定 10 位        |
| ALL_ZERO       | 1003   | SN码不能全为 0                  |

###### 示例代码

```kotlin
/// 读取
VPOperateManager.getInstance().readJH76SNCode({ data ->
    if (data.isSet) {
        resultLabel.text = "查询结果：${data.snCode}"
    } else {
        resultLabel.text = "未设置SN码"
    }
}, bleWriteResponse)
```

```kotlin
/// 设置
VPOperateManager.getInstance().setJH76SNCode("1234567890", { error ->
    resultLabel.text = if (error == EJH76SNCodeError.SUCCESS) "设置成功" else "设置失败：" + error.des
}, bleWriteResponse)
```

```kotlin
/// 修改
VPOperateManager.getInstance().modifyJH76SNCode("1234567890", { error ->
    resultLabel.text = if (error == EJH76SNCodeError.SUCCESS) "修改成功" else "修改失败：" + error.des
}, bleWriteResponse)
```

```kotlin
/// 删除
VPOperateManager.getInstance().deleteJH76SNCode({ error ->
    resultLabel.text = if (error == EJH76SNCodeError.SUCCESS) "删除成功" else "删除失败：" + error.des
}, bleWriteResponse)
```

### YM23PRO佩戴状态上报与测试状态

YM23PRO(魅客)定制功能，**需要设备支持（YM23PRO定制）**，无需调用接口判断设备是否支持此功能，不使用A7标志位。包含两组接口：佩戴状态上报（开启/关闭/设置监听）与测试状态下发。注意：**只有在佩戴状态上报开启成功后才允许下发测试状态**。

> 说明：
> 1. 开启佩戴状态上报后，设备先回复开启应答（仅ACK，不携带数据）；之后第一次佩戴检测出结果通过主动上报推送给App，后续佩戴状态有变更时再上报；当测试状态处于检测中/修复中且佩戴通过时，设备每秒上报一次佩戴状态与心率。
> 2. 蓝牙断开后，两个功能的状态自动清除，需重新下发开启指令。
> 3. 推荐先开启佩戴状态上报，再下发测试状态。

#### 开启佩戴状态上报-openYM23ProWearReport

开启设备的佩戴状态上报功能。

###### 前提

设备已连接

###### 接口

```kotlin
openYM23ProWearReport(listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                       | 备注                                                         |
| ---------------- | -------------------------- | ------------------------------------------------------------ |
| listener         | IYM23ProWearReportListener | 佩戴状态上报回调监听                                          |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听                                               |

#### 关闭佩戴状态上报-closeYM23ProWearReport

关闭设备的佩戴状态上报功能，关闭后设备停止主动上报。

###### 前提

设备已连接

###### 接口

```kotlin
closeYM23ProWearReport(listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                       | 备注               |
| ---------------- | -------------------------- | ------------------ |
| listener         | IYM23ProWearReportListener | 佩戴状态上报回调监听 |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听     |

###### 返回数据

**IYM23ProWearReportListener**

```kotlin
/**
 * 开启佩戴状态上报的应答
 *
 * @param status 设备应答状态
 */
fun onYM23ProWearReportOpenResult(status: EYM23ProOptStatus)

/**
 * 关闭佩戴状态上报的应答
 *
 * @param status 设备应答状态
 */
fun onYM23ProWearReportCloseResult(status: EYM23ProOptStatus)

/**
 * 设备主动上报：佩戴状态变更或每秒定时上报
 *
 * @param data 上报数据（上报类型 + 佩戴状态 + 心率）
 */
fun onYM23ProWearReport(data: YM23ProWearReportData)
```

**YM23ProWearReportData** -- 佩戴状态上报数据

| 参数名     | 类型                | 备注                                       |
| ---------- | ------------------- | ------------------------------------------ |
| reportType | EYM23ProReportType  | 上报类型                                   |
| wearState  | EYM23ProWearState   | 佩戴状态                                   |
| heartRate  | int                 | 最近一次检测到的心率值，单位bpm，无有效值为0 |

**EYM23ProOptStatus** -- 设备应答状态

| 枚举值    | 备注           |
| --------- | -------------- |
| UNSUPPORT | 不支持该协议   |
| SUCCESS   | 成功           |
| FAILED    | 失败           |

**EYM23ProReportType** -- 主动上报类型

| 枚举值       | 备注                                                    |
| ------------ | ------------------------------------------------------- |
| WEAR_CHANGE  | 佩戴状态变更上报（首次检测结果及后续变更）              |
| TIMED_REPORT | 每秒定时上报（仅当测试状态处于检测中/修复中时）         |

**EYM23ProWearState** -- 佩戴状态

| 枚举值   | 备注     |
| -------- | -------- |
| WEARED   | 佩戴通过 |
| NOT_WEAR | 未佩戴   |

#### 设置佩戴状态上报监听-setYM23ProWearReportListener

独立注册佩戴状态上报监听，用于接收设备的主动上报。调用开启/关闭接口时也会自动注册传入的监听，无需重复调用本接口。

###### 接口

```kotlin
setYM23ProWearReportListener(listener)
```

###### 参数解释

| 参数名   | 类型                       | 备注                 |
| -------- | -------------------------- | -------------------- |
| listener | IYM23ProWearReportListener | 佩戴状态上报回调监听 |

#### 下发测试状态-setYM23ProTestStatus

下发测试状态，共7种状态，设备端同步显示状态图标与文字。其中检测中/修复中为进行中状态，会触发佩戴状态模块的每秒上报；下发空闲即退出测试界面。

###### 前提

设备已连接，且**佩戴状态上报已开启成功**（协议约定，由调用方自行保证，SDK内部不做拦截）

###### 接口

```kotlin
setYM23ProTestStatus(testStatus, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                       | 备注                                     |
| ---------------- | -------------------------- | ---------------------------------------- |
| testStatus       | EYM23ProTestStatus         | 测试状态                                 |
| listener         | IYM23ProTestStatusListener | 测试状态下发回调监听                     |
| bleWriteResponse | IBleWriteResponse          | 写入操作的监听                           |

###### 返回数据

**IYM23ProTestStatusListener**

```kotlin
/**
 * 下发测试状态的应答
 *
 * @param status     设备应答状态
 * @param testStatus 设备当前实际所处的测试状态，可通过该值确认状态是否生效
 */
fun onYM23ProTestStatusResult(status: EYM23ProOptStatus, testStatus: EYM23ProTestStatus)
```

**EYM23ProTestStatus** -- 测试状态

| 枚举值       | 状态值 | 设备端显示文字       |
| ------------ | ------ | -------------------- |
| IDLE         | 0x00   | 空闲/退出测试界面    |
| TESTING      | 0x01   | 检测中，请保持静止   |
| REPAIRING    | 0x02   | 修复中，请保持静止   |
| TEST_DONE    | 0x03   | 检测完成，请查看APP  |
| REPAIR_DONE  | 0x04   | 修复完成，请查看APP  |
| TEST_PAUSE   | 0x05   | 检测暂停             |
| REPAIR_PAUSE | 0x06   | 修复暂停             |

###### 示例代码

```kotlin
/// 开启佩戴状态上报
VPOperateManager.getInstance().openYM23ProWearReport(object : IYM23ProWearReportListener {
    override fun onYM23ProWearReportOpenResult(status: EYM23ProOptStatus) {
        resultLabel.text = if (status == EYM23ProOptStatus.SUCCESS) "开启成功" else "开启失败：$status"
    }

    override fun onYM23ProWearReportCloseResult(status: EYM23ProOptStatus) {
        resultLabel.text = if (status == EYM23ProOptStatus.SUCCESS) "关闭成功" else "关闭失败：$status"
    }

    override fun onYM23ProWearReport(data: YM23ProWearReportData) {
        resultLabel.text = "佩戴上报：$data"
    }
}, bleWriteResponse)
```

```kotlin
/// 关闭佩戴状态上报
VPOperateManager.getInstance().closeYM23ProWearReport({ status ->
    resultLabel.text = if (status == EYM23ProOptStatus.SUCCESS) "关闭成功" else "关闭失败"
}, bleWriteResponse)
```

```kotlin
/// 独立注册佩戴状态上报监听（可选）
VPOperateManager.getInstance().setYM23ProWearReportListener(object : IYM23ProWearReportListener {
    override fun onYM23ProWearReportOpenResult(status: EYM23ProOptStatus) {}

    override fun onYM23ProWearReportCloseResult(status: EYM23ProOptStatus) {}

    override fun onYM23ProWearReport(data: YM23ProWearReportData) {
        resultLabel.text = "佩戴上报：$data"
    }
})
```

```kotlin
/// 下发测试状态（需在开启佩戴状态上报成功后调用）
VPOperateManager.getInstance().setYM23ProTestStatus(EYM23ProTestStatus.TESTING, { status, testStatus ->
    resultLabel.text = if (status == EYM23ProOptStatus.SUCCESS) "下发成功，设备状态：$testStatus" else "下发失败：$status"
}, bleWriteResponse)
```

### JH151 ECG单导测量时长

JH151定制功能，**需要设备支持**，无需调用接口判断设备是否支持此功能。

单导测量时长为ECG单导测量的倒计时初值，单位秒（如 30/60/180）。


#### 设置ECG单导测量时长

设置设备ECG单导测量时长。。

###### 前提

设备已连接

###### 接口

```kotlin
setJH151ECGSingleLeadTestDuration(duration, listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                              | 备注                                    |
| ---------------- | --------------------------------- | --------------------------------------- |
| duration         | int                               | 单导测量时长（单位秒，范围 0~65535）    |
| listener         | IECGSingleLeadTestDurationListener | 结果回调监听                            |
| bleWriteResponse | IBleWriteResponse                 | 写入操作的监听                          |

#### 读取ECG单导测量时长

读取设备当前的ECG单导测量时长。

###### 前提

设备已连接

###### 接口

```kotlin
readJH151ECGSingleLeadTestDuration(listener, bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                              | 备注           |
| ---------------- | --------------------------------- | -------------- |
| listener         | IECGSingleLeadTestDurationListener | 结果回调监听   |
| bleWriteResponse | IBleWriteResponse                 | 写入操作的监听 |

###### 返回数据

**IECGSingleLeadTestDurationListener**

```kotlin
/**
 * 设置/读取ECG单导测量时长结果
 *
 * @param success  是否成功
 * @param duration 设备回显/当前的单导测量时长（单位秒）
 */
fun onECGSingleLeadTestDurationResult(success: Boolean, duration: Int)
```

###### 示例代码

```kotlin
/// 设置单导测量时长为30s
VPOperateManager.getInstance().setJH151ECGSingleLeadTestDuration(30, { success, duration ->
    if (success) {
        resultLabel.text = "设置成功，当前时长=$duration s"
    } else {
        resultLabel.text = "设置失败"
    }
}, bleWriteResponse)
```

```kotlin
/// 读取单导测量时长
VPOperateManager.getInstance().readJH151ECGSingleLeadTestDuration({ success, duration ->
    if (success) {
        resultLabel.text = "当前时长=$duration s"
    } else {
        resultLabel.text = "读取失败"
    }
}, bleWriteResponse)
```

### QH15亲情守护

前提：需设备支持亲情守护功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportSafetyProtection
```

注：以下所有接口都需在满足设备支持亲情守护功能才能调用

#### 设置安全守护状态

###### 前提

设备已连接，且已注册QH15亲情守护监听（见 注册安全守护状态监听）；APP侧建议先确认已授予精确定位权限并打开系统定位开关。

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">QH15 family guardian: set the safety protection state (unified open/close interface)</li>
     *     <li><br/></li>
     *     <li style="color:#555555">QH15亲情守护：设置安全守护状态（开启/关闭合一接口），设置结果通过 IQH15SafetyProtectionListener.onQH15SafetyProtectionSetResult 回调获取</li>
     * </ul>
     * @param isOpen
     * <ul>
     *    <li>true to enable, false to disable</li>
     *    <li>true:开启 false:关闭</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void setQH15SafetyProtection(boolean isOpen, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 描述                 |
| ---------------- | ----------------- | -------------------- |
| isOpen           | boolean           | true:开启 false:关闭 |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听       |

###### 数据返回

**EQH15SetProtectionFuncAckState** -- 设置守护状态应答结果（通过 IQH15SafetyProtectionListener.onQH15SafetyProtectionSetResult 回调）

```java
public enum EQH15SetProtectionFuncAckState {
    //成功
    SUCCESS,
    //手表电量过低无法开启
    LOW_BATTERY,
    //定位模块异常
    LOCATION_MALFUNCTION
}
```

**示例代码**

```java
// 开启守护
VPOperateManager.getInstance().setQH15SafetyProtection(true, writeResponse);
// 结束守护
VPOperateManager.getInstance().setQH15SafetyProtection(false, writeResponse);
```

#### 注册安全守护状态监听

###### 前提

无（覆盖式注册，全局仅一份实例，建议在设备连接初始化时注册一次）

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">QH15 family guardian: register the safety protection listener</li>
     *     <li><br/></li>
     *     <li style="color:#555555">QH15亲情守护：设置安全守护状态监听（含APP设置结果的应答回调与手表端操作的状态变化通知）</li>
     * </ul>
     * @param listener
     * <ul>
     *    <li>the listener of safety protection state</li>
     *    <li>安全守护状态监听类</li>
     * </ul>
     */
    public void addQH15SafetyProtectionListener(IQH15SafetyProtectionListener listener)
```

###### 参数解释

| 参数名   | 类型                          | 描述                     |
| -------- | ----------------------------- | ------------------------ |
| listener | IQH15SafetyProtectionListener | QH15亲情守护状态回调监听 |

###### 数据返回

**IQH15SafetyProtectionListener** -- QH15亲情守护状态监听

```java
public interface IQH15SafetyProtectionListener extends IListener {
    /**
     * 设置安全守护状态的应答结果（APP下发开启/关闭指令后设备的应答）
     * @param ackState 应答结果(成功/手表电量过低无法开启/定位模块异常)
     */
    void onQH15SafetyProtectionSetResult(EQH15SetProtectionFuncAckState ackState);

    /**
     * 设备端安全守护状态变化通知（手表端操作触发）
     * 注意：手表端已开启时APP不要再重复下发开启，只同步本地状态与UI
     * @param isOpen    true:开启 false:关闭
     * @param timestamp 秒级时间戳
     */
    void onQH15SafetyProtectionStateChanged(boolean isOpen, long timestamp);
}
```

**示例代码**

```java
VPOperateManager.getInstance().addQH15SafetyProtectionListener(new IQH15SafetyProtectionListener() {
            @Override
            public void onQH15SafetyProtectionSetResult(EQH15SetProtectionFuncAckState ackState) {
                // 设置结果：SUCCESS成功 / LOW_BATTERY手表电量过低 / LOCATION_MALFUNCTION定位模块异常
            }

            @Override
            public void onQH15SafetyProtectionStateChanged(boolean isOpen, long timestamp) {
                // 手表端手动开关，同步本地状态即可，不要重复下发开启
            }
        });
```

#### 注册GNSS实时位置数据监听

###### 前提

无（覆盖式注册，全局仅一份实例，建议在设备连接初始化时注册一次）

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">QH15 family guardian: register the GNSS real-time location listener (including device request REQ and device push PUSH, distinguished by type)</li>
     *     <li><br/></li>
     *     <li style="color:#555555">QH15亲情守护：监听GNSS实时位置数据（含设备请求实时位置 REQ 与设备推送实时位置 PUSH，通过 type 区分）</li>
     * </ul>
     * @param listener
     * <ul>
     *    <li>the listener of GNSS real-time location data</li>
     *    <li>GNSS实时位置数据监听类</li>
     * </ul>
     */
    public void addQH15GnssLocationListener(IQH15GnssLocationListener listener)
```

###### 参数解释

| 参数名   | 类型                      | 描述                     |
| -------- | ------------------------- | ------------------------ |
| listener | IQH15GnssLocationListener | GNSS实时位置数据回调监听 |

###### 数据返回

**IQH15GnssLocationListener** -- GNSS实时位置数据监听

```java
public interface IQH15GnssLocationListener extends IListener {
    /**
     * GNSS实时位置数据通知
     * @param type  EQH15SPType.REQ: 设备请求APP提供位置（APP取到系统定位后调用 pushQH15GnssLocationData 回推）；
     *              EQH15SPType.PUSH: 设备推送实时位置数据（直接展示即可）
     * @param model 位置数据（帧数据不完整时为null）
     */
    void onQH15GnssLocation(EQH15SPType type, QH15SecurityProtectionModel model);
}
```

**EQH15SPType** -- GNSS实时位置数据通知类型

```java
public enum EQH15SPType {
    //请求获取实时位置（设备请求APP提供位置，APP取到定位后需调用 pushQH15GnssLocationData 回推）
    REQ,
    //推送实时位置数据（设备主动推送实时位置，直接展示即可）
    PUSH
}
```

**QH15SecurityProtectionModel** -- 安全守护位置数据

```java
public class QH15SecurityProtectionModel {
    //蓝牙信号，范围 -128~0，值越大代表距离越近、信号越强，设备据此判断是否采纳APP的经纬度信息，默认-128
    private int rssi;
    //纬度（实际值，协议值 = 实际值 x 100000，保留小数点后5位）
    private double latitude;
    //经度（实际值，协议值 = 实际值 x 100000，保留小数点后5位）
    private double longitude;
    //GNSS状态（下发时必填有效值）
    private EQH15SecurityProtectionState gnssState;
    //海拔，单位厘米(cm)，硬件不支持填0
    private int altitude;
}
```

**EQH15SecurityProtectionState** -- GNSS状态

```java
public enum EQH15SecurityProtectionState {
    //无指令
    NONE,
    //有效定位
    EFFECTIVE_LOCATION,
    //无效定位
    INVALID_LOCATION,
    //信号差
    POOR_SIGNAL,
    //无权限
    NO_PERMISSION
}
```

**示例代码**

```java
VPOperateManager.getInstance().addQH15GnssLocationListener(new IQH15GnssLocationListener() {
            @Override
            public void onQH15GnssLocation(EQH15SPType type, QH15SecurityProtectionModel model) {
                if (type == EQH15SPType.REQ) {
                    // 设备索取位置：获取当前定位后调用 pushQH15GnssLocationData 回推
                } else if (type == EQH15SPType.PUSH) {
                    // 设备推送实时位置，model.gnssState==EFFECTIVE_LOCATION且坐标非0时刷新UI
                }
            }
        });
```

#### 辅助信息配置（可提升设备定位速度与精准度）

###### 前提

设备已连接

###### 接口

```java
 /***
     * <ul>
     *     <li style="color:#1055d2">QH15 family guardian: push the location data to the device (assistance information configuration, which can improve the device positioning speed and accuracy)</li>
     *     <li><br/></li>
     *     <li style="color:#555555">QH15亲情守护：辅助信息配置，（可提升设备定位速度与精准度）。典型流程：收到 EQH15SPType.REQ -> APP获取当前定位 -> 组 QH15SecurityProtectionModel 调用本接口回推</li>
     * </ul>
     * @param model
     * <ul>
     *    <li>the location data model, gnssState must be a valid value</li>
     *    <li>位置数据模型（gnssState 必填有效值）</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void pushQH15GnssLocationData(QH15SecurityProtectionModel model, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                        | 描述                                 |
| ---------------- | --------------------------- | ------------------------------------ |
| model            | QH15SecurityProtectionModel | 位置数据模型（gnssState 必填有效值） |
| bleWriteResponse | IBleWriteResponse           | 写入操作的监听                       |

**示例代码**

```java
// 设备请求位置 -> APP定位后回推
QH15SecurityProtectionModel model = new QH15SecurityProtectionModel(-128, 22.54900, 113.94521, EQH15SecurityProtectionState.EFFECTIVE_LOCATION, 0);
VPOperateManager.getInstance().pushQH15GnssLocationData(model, writeResponse);
```



### ZT79游戏控制功能

前提：需设备支持游戏控制功能，判断条件如下：

```
VpSpGetUtil.getVpSpVariInstance(applicationContext).isSupportGameClock
```

注：以下所有接口都需在满足设备支持游戏控制功能才能调用

#### 读取游戏控制列表

###### 接口

```java
/**
 * 读取游戏控制信息（推荐用法：显式传入宿主侧总开关状态）。
 * <p>
 * Read game control info with an explicit host-side main switch (recommended).
 * <p>
 * 对应 iOS：{@code veepooSDK_ZT79ReadGameClock:clockArr:result:}。
 * Same as iOS {@code veepooSDK_ZT79ReadGameClock}.
 *
 * @param mainSwitch       宿主侧已知的总开关状态，null 表示从未同步过
 *                         host-known main switch, null when never synced
 * @param gameClockList    宿主侧当前持有的时段列表，首次同步传空集合
 *                         host-side clock list, empty on first sync
 * @param listener         操作监听 / operation listener
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void readZT79GameClocks(Boolean mainSwitch, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                  | 备注                                        |
| ---------------- | --------------------- | ------------------------------------------- |
| mainSwitch       | Boolean               | 设备端已知的总开关状态，null 表示从未同步过 |
| gameClockList    | List<GameClockBean>   | 设备端当前持有的时段列表，首次同步传空集合  |
| listener         | IGameClockOptListener | 操作监听                                    |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                              |

###### 数据返回

IGameClockOptListener

```java
/**
 * 游戏控制（ZT79 定制）操作监听。
 *
 * Game control (ZT79 customization) operation listener.
 *
 * 三种读取结果对应 iOS 的 `VPGameClockReadState`：
 * ```
 * FullData(0) → onGameTimePlanningRead(...)
 * Synced(1)   → onGameClockNotNeed2Update()
 * Empty(2)    → onGameClockEmpty()
 * ```
 *
 * 注意：这三个方法互斥，一次读取只会回调其中一个。
 * Note: these three are mutually exclusive — exactly one of them fires per read request.
 */
interface IGameClockOptListener {

    /**
     * 删除结果。
     * Delete result.
     *
     * @param isSuccess true 删除成功 / true when the device accepted the deletion
     */
    fun onDeleteResult(isSuccess: Boolean)

    /**
     * 设置结果（总开关 / 时段增改均回调此方法）。
     * Set result, shared by the main switch and clock add/edit requests.
     *
     * @param isSuccess true 设置成功 / true when the device accepted the setting
     */
    fun onSettingResult(isSuccess: Boolean)

    /**
     * 读取到设备侧全量数据（iOS: FullData）。
     * Device returned the full clock list (iOS: FullData).
     *
     * @param crc      设备侧 CRC（16 位）/ device-side 16bit CRC
     * @param isOpen   设备侧总开关状态 / device-side main switch
     * @param dataList 设备侧全量时段列表，已按 id 顺序解析 / full clock list parsed from device
     */
    fun onGameTimePlanningRead(
        crc: Int,
        isOpen: Boolean,
        dataList: MutableList<GameClockBean>
    )

    /**
     * 设备侧数据与宿主传入的一致，无需更新（iOS: Synced）。
     * Device data matches the host one, nothing to update (iOS: Synced).
     *
     * 此时请沿用例入参中宿主自己维护的列表。
     * Keep using the host-owned list passed into the read request.
     */
    fun onGameClockNotNeed2Update()

    /**
     * 设备侧无任何时段数据，仅回传总开关（iOS: Empty）。
     * The device holds no clock data, only the main switch was returned (iOS: Empty).
     */
    fun onGameClockEmpty()

}
```

GameClockBean ：游戏控制实体类

```java
/**
 * 时段 id：1~10（从 1 开始）
 * <p>Clock id, 1..10.
 */
private int clockId = MIN_CLOCK_ID;

/**
 * 时段类型，决定其余字段的有效性
 * <p>Clock type, decides which other fields are meaningful.
 */
private EGameClockType clockType = EGameClockType.WEEKLY_REPEAT;

/**
 * 年（真实年份，例如 2026），仅单次/临时有效
 * <p>Year (real year, e.g. 2026), only for SINGLE / TEMPORARY.
 */
private int year;

/**
 * 月 1~12，仅单次/临时有效
 * <p>Month 1..12, only for SINGLE / TEMPORARY.
 */
private int month;

/**
 * 日 1~31，仅单次/临时有效
 * <p>Day 1..31, only for SINGLE / TEMPORARY.
 */
private int day;

/**
 * 重复星期位掩码：bit0~bit6 对应周一~周日，0x7F 表示每天，0 表示不重复
 * <p>Repeat weekday mask, bit0..bit6 = Mon..Sun, 0x7F = every day, 0 = no repeat.
 */
private int repeatWeekMask = EGameClockWeekday.EVERY_DAY.getBit();

/**
 * 开始-时 0~23 / start hour
 */
private int startHour;

/**
 * 开始-分 0~59 / start minute
 */
private int startMinute;

/**
 * 开始-秒 0~59 / start second
 */
private int startSecond;

/**
 * 持续时长，单位分钟，不小于 {@link #MIN_DURATION_MINUTES}
 * <p>Duration in minutes, must be &gt;= {@link #MIN_DURATION_MINUTES}.
 * <p>
 * 直接存时长而不是“结束时间”，避免跨零点时 endHour 变成 24 这类脏值。
 * Storing duration instead of end time avoids dirty values like endHour = 24 across midnight.
 */
private int duration = MIN_DURATION_MINUTES;

/**
 * 开关状态，true 开 / false 关
 * <p>Switch state, true = on.
 */
private boolean open = true;
```



#### 设置游戏控制总开关

###### 接口

```java
/**
 * 设置游戏控制总开关。
 * <p>
 * Set the game control main switch.
 * <p>
 * 对应 iOS：{@code veepooSDK_ZT79SetGameClockMainSwitch:temporary:crcClockArr:callBack:}。
 * <p>
 * 推荐时序：先更新宿主侧状态 → 下发 → 失败回滚（SDK 不回滚，由宿主负责）。
 * Recommended flow: update the host state first, then send; roll back on failure.
 *
 * @param mainSwitch       目标总开关状态，true 开 / false 关
 *                         target switch state, true = on
 * @param gameClockList    操作生效后的全量时段列表（用于 CRC 校验，不会被修改）
 *                         full clock list after the operation, used for CRC only
 * @param listener         操作监听，结果回调 {@link IGameClockOptListener#onSettingResult(boolean)}
 *                         listener, result via onSettingResult
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void setZT79GameClockMainSwitch(boolean mainSwitch, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型                  | 备注                                                  |
| ---------------- | --------------------- | ----------------------------------------------------- |
| mainSwitch       | Boolean               | 设备端已知的总开关状态，true 开 / false 关            |
| gameClockList    | List<GameClockBean>   | 操作生效后的全量时段列表（用于 CRC 校验，不会被修改） |
| listener         | IGameClockOptListener | 操作监听                                              |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                                        |

#### 设置（新增/修改）游戏控制

##### 单个设置

###### 接口

```java
/**
 * 添加 / 修改单个游戏时段。
 * <p>
 * Add or edit a single game clock.
 * <p>
 * 对应 iOS：{@code veepooSDK_ZT79SetGameClocks:mainSwitch:crcClockArr:callBack:}（单条）。
 * <p>
 * 推荐时序：先更新宿主侧列表 → 下发 → 失败回滚。
 * Recommended flow: update the host list first, then send; roll back on failure.
 *
 * @param mainSwitch       操作生效后的总开关状态 / main switch after the operation
 * @param editBean         本次设置的时段 / clock to set
 * @param gameClockList    操作生效后的全量时段列表（需包含 editBean，用于 CRC 校验）
 *                         full clock list after the operation, must contain editBean
 * @param listener         操作监听，结果回调 {@link IGameClockOptListener#onSettingResult(boolean)}
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void setZT79GameClocks(boolean mainSwitch, GameClockBean editBean, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse) 
```

###### 参数解释

| 参数名           | 类型                  | 备注                                                  |
| ---------------- | --------------------- | ----------------------------------------------------- |
| mainSwitch       | Boolean               | 设备端已知的总开关状态，true 开 / false 关            |
| editBean         | GameClockBean         | 本次设置的时段                                        |
| gameClockList    | List<GameClockBean>   | 操作生效后的全量时段列表（用于 CRC 校验，不会被修改） |
| listener         | IGameClockOptListener | 操作监听                                              |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                                        |

##### 批量设置

###### 接口

```java
/**
 * 添加 / 修改多个游戏时段（批量，对齐 iOS 的 setArr）。
 * <p>
 * Add or edit several game clocks in one request (batch, same as iOS {@code setArr}).
 * <p>
 * 多包自动分包下发（每包 16 字节内容），条数上限由设备的 10 条时段限制决定。
 * Content is split into 16-byte packages automatically; the 10-clock device limit applies.
 *
 * @param mainSwitch       操作生效后的总开关状态 / main switch after the operation
 * @param setList          本次提交的时段列表（至少 1 条）/ clocks to set, at least one
 * @param gameClockList    操作生效后的全量时段列表（需包含 setList，用于 CRC 校验）
 *                         full clock list after the operation, must contain setList
 * @param listener         操作监听，结果回调 {@link IGameClockOptListener#onSettingResult(boolean)}
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void setZT79GameClocks(boolean mainSwitch, List<GameClockBean> setList, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse) 
```

###### 参数解释

| 参数名           | 类型                  | 备注                                                  |
| ---------------- | --------------------- | ----------------------------------------------------- |
| mainSwitch       | Boolean               | 设备端已知的总开关状态，true 开 / false 关            |
| setList          | GameClockBean         | 本次提交的时段列表（至少 1 条）                       |
| gameClockList    | List<GameClockBean>   | 操作生效后的全量时段列表（用于 CRC 校验，不会被修改） |
| listener         | IGameClockOptListener | 操作监听                                              |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                                        |

#### 删除游戏控制

##### 单个删除

###### 接口

```java
/**
 * 删除单个游戏时段（按 bean 里的 clockId 删除）。
 * <p>
 * Delete a single game clock by its clockId.
 * <p>
 * 对应 iOS：{@code veepooSDK_ZT79DeleteGameClocksWithIDs:mainSwitch:crcClockArr:callBack:}（单 id）。
 *
 * @param mainSwitch       操作生效后的总开关状态 / main switch after the operation
 * @param deleteBean       待删除的时段 / clock to delete
 * @param gameClockList    删除后剩余的全量时段列表（用于 CRC 校验）
 *                         remaining clock list after deletion, used for CRC only
 * @param listener         操作监听，结果回调 {@link IGameClockOptListener#onDeleteResult(boolean)}
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void deleteZT79GameClock(boolean mainSwitch, GameClockBean deleteBean, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse) 
```

###### 参数解释

| 参数名           | 类型                  | 备注                                       |
| ---------------- | --------------------- | ------------------------------------------ |
| mainSwitch       | Boolean               | 操作生效后的总开关状态，true 开 / false 关 |
| deleteBean       | GameClockBean         | 待删除的时段                               |
| gameClockList    | List<GameClockBean>   | 删除后剩余的全量时段列表（用于 CRC 校验）  |
| listener         | IGameClockOptListener | 操作监听                                   |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                             |

##### 批量删除

###### 接口

```java
/**
 * 按 id 批量删除游戏时段。
 * <p>
 * Delete game clocks by ids (batch).
 * <p>
 * 对应 iOS：{@code veepooSDK_ZT79DeleteGameClocksWithIDs:mainSwitch:crcClockArr:callBack:}。
 *
 * @param mainSwitch       操作生效后的总开关状态 / main switch after the operation
 * @param deleteIDs        待删除的 clockId 列表（1~10）/ ids to delete
 * @param gameClockList    删除后剩余的全量时段列表（用于 CRC 校验；即使仍包含待删除 id 也会被自动过滤）
 *                         remaining clock list after deletion; ids still present are filtered out
 * @param listener         操作监听，结果回调 {@link IGameClockOptListener#onDeleteResult(boolean)}
 * @param bleWriteResponse 指令写入回调 / write callback
 */
public void deleteZT79GameClockWithIDs(boolean mainSwitch, List<Integer> deleteIDs, List<GameClockBean> gameClockList, IGameClockOptListener listener, IBleWriteResponse bleWriteResponse) 
```

###### 参数解释

| 参数名           | 类型                  | 备注                                       |
| ---------------- | --------------------- | ------------------------------------------ |
| mainSwitch       | Boolean               | 操作生效后的总开关状态，true 开 / false 关 |
| deleteIDs        | List<Integer>         | 待删除的 clockId 列表（1~10）              |
| gameClockList    | List<GameClockBean>   | 删除后剩余的全量时段列表（用于 CRC 校验）  |
| listener         | IGameClockOptListener | 操作监听                                   |
| bleWriteResponse | IBleWriteResponse     | 写入操作的监听                             |



### 自定义协议数据

**前提**

客户定制功能专用：用于宿主 App 与嵌入式约定的私有协议数据透传，常规应用无需使用。
数据格式（每个包）：0x04(固定包头) + 协议编号(2字节) + 自定义内容，协议编号与内容格式由客户与嵌入式约定。
设备上报的自定义协议数据按来源通道回调：标准数据通道走 ICustomDataOptListener#onPassthroughData，ADC 通道走  ICustomDataOptListener#onAdcData，数据均原样返回（含包头 0x04 + 协议编号）。

注意：SDK 只校验包头与长度，不做内容解析；发送接口入参为分包列表，逐包校验（每包长度 ≥ 2、以 0x04 开头、单包 ≤ 设备MTU，保底20字节，含包头），任一包校验失败则整批拦截不发送；多包由 SDK 内部按 0.03s 间隔逐包下发，分包（协议的总包数/包号字段）仍需 App 按约定协议自行组包；设备未连接或处于 DFU/资源传输模式时数据不会发送；SDK 无超时重试机制，建议 App 自行添加超时兜底（如 10 秒未收到应答按失败处理）。

#### 获取当前设备支持的发送单包数据长度

###### 接口

```java
/**
 * 获取客户自定义透传协议单条指令支持的最大长度
 * Get the max length of a single command of the customer custom pass-through protocol
 * <p>
 * 中科平台默认 20 个字节，其他平台为当前 MTU 支持值
 * ZK platform: 20 bytes by default; other platforms: the value supported by the current MTU
 *
 * @return 单条指令最大长度（字节）/ the max length of a single command in bytes
 */
public int getCustomPassthroughMaxLength() 
```

#### 设置自定义数据操作监听

###### 接口

```java
/**
 * 设置客户自定义透传协议(0x04)监听
 * Set the listener of the customer custom pass-through protocol(0x04)
 *
 * @param listener 监听器，可为空 / the listener, may be null
 */
public void setCustomDataOptListener(ICustomDataOptListener listener) {....}

/**
  * 移除客户自定义透传协议(0x04)监听
  * Remove the listener of the customer custom pass-through protocol(0x04)
  */
public void removeCustomDataOptListener()
```

**ICustomDataOptListener**：客户自定义数据操作监听

```java
**
 * 客户自定义透传协议(0x04)监听
 * <p>
 * 说明：SDK 只做 0x04 协议头的校验与数据透传，不做业务解析；
 * 具体的指令/数据字段解析由客户（App 侧）自行实现。
 * <p>
 * Notice: the SDK only checks the 0x04 head and passes the data through,
 * the business parsing (command / data fields) should be implemented by the customer in the App.
 */
public interface ICustomDataOptListener extends IListener {

    /**
     * 没有错误
     * No error
     */
    int ERROR_NONE = 0;

    /**
     * 设备未连接
     * The device is not connected
     */
    int ERROR_NOT_CONNECTED = 1;

    /**
     * 指令列表为空
     * The command list is empty
     */
    int ERROR_CMD_LIST_EMPTY = 2;

    /**
     * 单条指令为空
     * The command is empty
     */
    int ERROR_CMD_EMPTY = 3;

    /**
     * 指令协议头不是 0x04
     * The head of the command is not 0x04
     */
    int ERROR_CMD_HEAD_INVALID = 4;

    /**
     * 单条指令长度超过上限
     * The length of the command exceeds the limit
     */
    int ERROR_CMD_TOO_LONG = 5;

    /**
     * 指令写入设备失败
     * Writing the command to the device failed
     */
    int ERROR_WRITE_FAILED = 6;

    /**
     * 收到设备上报的 0x04 数据（原样回调，不含任何解析）
     * Receive the 0x04 data reported by the device, the raw data is passed through without parsing
     *
     * @param data 设备上报的原始数据，data[0] 固定为 0x04 / raw data reported by the device, data[0] is 0x04
     */
    void onPassthroughData(byte[] data);

    /**
     * 收到 ADC（光电原始）数据上报（原样回调）
     * Receive the ADC (raw photo-electric) data reported by the device, passed through without parsing
     *
     * @param data ADC 通道上报的原始数据 / raw data reported by the ADC channel
     */
    void onAdcData(byte[] data);

    /**
     * 发送/校验失败回调
     * Callback of sending / checking failure
     *
     * @param errorCode 错误码，见本接口的 ERROR 常量 / error code, see the ERROR constants of this interface
     * @param errorMsg  错误描述 / the error description
     */
    void onError(int errorCode, String errorMsg);

    /**
     * 全部指令发送成功回调
     * Callback when all the commands have been sent successfully
     * <p>
     * 说明：本次下发的所有指令都写入成功时才会回调；只要有一条写入失败则不会回调。
     * Notice: this callback is invoked only when every command of this sending is written successfully,
     * it will not be invoked if any command fails to be written.
     */
    void onSendComplete();
}
```

#### 设置ADC通知监听自定义数据

###### 接口

```java
/**
 * 使能/关闭客户自定义透传ADC数据Notify通知
 * Enable or disable custom passthrough ADC data notifications for clients
 * <p>
 * 开启流程：先取消BP_READ_UUID特征的Notify订阅，再重新订阅；
 * 订阅成功后，当收到该特征上报数据，且数据首字节等于自定义透传协议头(0x04)时，
 * 会将原始数据回调至 {@link ICustomDataOptListener#onAdcData(byte[])}。
 * <p>
 * 关闭流程：直接取消BP_READ_UUID特征的Notify订阅，停止接收透传上报数据。
 * <p>
 * Enable flow: Unsubscribe Notify of BP_READ_UUID characteristic first, then re-subscribe.
 * After subscription succeeds, if the reported data from this characteristic starts with custom pass-through header(0x04),
 * the raw byte array will be forwarded to {@link ICustomDataOptListener#onAdcData(byte[])}.
 * <p>
 * Disable flow: Directly unsubscribe Notify of BP_READ_UUID characteristic to stop receiving pass-through report data.
 *
 * @param isOpen      true=开启ADC透传Notify通知，false=关闭ADC透传Notify通知 / true: enable ADC pass-through notify, false: disable ADC pass-through notify
 * @param bleResponse 订阅/取消订阅操作结果回调 / response callback for subscribe or unsubscribe notify operation
 */
public void setCustomADCDataNotify(boolean isOpen, BleResponse bleResponse)
```

###### 参数解释

| 参数名      | 类型        | 备注                                                    |
| ----------- | ----------- | ------------------------------------------------------- |
| isOpen      | boolean     | true=开启ADC透传Notify通知，false=关闭ADC透传Notify通知 |
| bleResponse | BleResponse | 订阅/取消订阅操作结果回调                               |

#### 发送自定义数据

###### 接口

```java
/**
 * 发送客户自定义透传协议(0x04)指令
 * Send the commands of the customer custom pass-through protocol(0x04)
 * <p>
 * SDK 不负责协议组装，只校验每条指令的协议头是否为 0x04、长度是否超过单条上限；
 * 校验通过的指令进入发送队列，按 30ms 间隔逐条写入设备，写入结果通过 bleWriteResponse 回调，
 * 校验/写入失败通过 {@link ICustomDataOptListener#onError(int, String)} 回调错误码。
 * <p>
 * The SDK does not assemble the protocol. It only checks whether the head of each command is 0x04
 * and whether the length exceeds the single command limit. The valid commands are written one by one
 * with an interval of 30ms, the write result is delivered by bleWriteResponse, and the checking / writing
 * failure is delivered by {@link ICustomDataOptListener#onError(int, String)} with an error code.
 *
 * @param bleWriteResponse 写入结果回调 / write result callback
 * @param cmdList          客户组装好的指令列表 / the commands assembled by the customer
 */
public void sendCustomData(IBleWriteResponse bleWriteResponse, List<byte[]> cmdList) 
```

###### 参数解释

| 参数名           | 类型              | 备注                 |
| ---------------- | ----------------- | -------------------- |
| cmdList          | List<byte[]>      | 客户组装好的指令列表 |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听       |



## 设备控制功能

设备控制相关操作，包括复位、恢复出厂设置（清除数据）、关机。以下接口需在设备已连接的状态下调用。

### 复位

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Reset the device data</li>
     *     <li><br/></li>
     *     <li style="color:#555555">复位数据</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void resetDeviceData(IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 描述           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
VPOperateManager.getInstance().resetDeviceData(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```

### 恢复出厂设置（清除数据）

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Clear the device data</li>
     *     <li><br/></li>
     *     <li style="color:#555555">清除数据</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     */
    public void clearDeviceData(IBleWriteResponse bleWriteResponse)
```

###### 参数解释

| 参数名           | 类型              | 描述           |
| ---------------- | ----------------- | -------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听 |

###### 示例代码

```java
VPOperateManager.getInstance().clearDeviceData(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            });
```

### 关机

###### 接口

```java
/***
     * <ul>
     *     <li style="color:#1055d2">Power off the device</li>
     *     <li><br/></li>
     *     <li style="color:#555555">关机</li>
     * </ul>
     * @param bleWriteResponse
     * <ul>
     *    <li>the response of write oprate,if reponse code equals Code.REQUEST_SUCCESS  means write cmd success,otherwise means write cmd fail</li>
     *    <li>写入操作的监听</li>
     * </ul>
     * @param listener
     * <ul>
     *     <li style="color:#1055d2">Power off result callback, 0 means fail, 1 means success</li>
     *     <li><br/></li>
     *     <li style="color:#555555">关机结果回调监听，0表示失败，1表示成功</li>
     * </ul>
     */
    public void powerOffDevice(IBleWriteResponse bleWriteResponse, IResponseListener listener)
```

###### 参数解释

| 参数名           | 类型              | 描述             |
| ---------------- | ----------------- | ---------------- |
| bleWriteResponse | IBleWriteResponse | 写入操作的监听   |
| listener         | IResponseListener | 关机结果回调监听 |

###### 数据返回

**IResponseListener** -- 关机结果回调

```java
public interface IResponseListener extends IListener {
    void response(int state);
}
```

state：0表示失败，1表示成功

注：设备关机后会主动断开蓝牙连接，关机指令的回调可能不会返回，App端可结合断连状态判断关机是否成功

###### 示例代码

```java
VPOperateManager.getInstance().powerOffDevice(new IBleWriteResponse() {
                @Override
                public void onResponse(int code) {

                }
            }, new IResponseListener() {
                @Override
                public void response(int state) {
                    Logger.t(TAG).e("powerOffDevice response --》 " + (state == 1 ? "成功" : "失败"));
                }
            });
```
