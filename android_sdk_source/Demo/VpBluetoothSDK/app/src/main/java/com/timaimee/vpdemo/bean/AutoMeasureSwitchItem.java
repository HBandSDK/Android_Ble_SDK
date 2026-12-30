package com.timaimee.vpdemo.bean;

import com.veepoo.protocol.model.enums.EAutoMeasureType;

/**
 * B8协议(个性化设置)下的自动测量开关项
 */
public class AutoMeasureSwitchItem {

    public final EAutoMeasureType type;
    public final String name;
    public final String desc;
    public boolean open;

    public AutoMeasureSwitchItem(EAutoMeasureType type, String name, String desc, boolean open) {
        this.type = type;
        this.name = name;
        this.desc = desc;
        this.open = open;
    }
}
