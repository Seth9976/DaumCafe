package com.google.android.datatransport.runtime.scheduling.jobscheduling;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class SchedulerConfig.Flag extends Enum {
    private static final SchedulerConfig.Flag[] $VALUES;
    public static final enum SchedulerConfig.Flag DEVICE_CHARGING;
    public static final enum SchedulerConfig.Flag DEVICE_IDLE;
    public static final enum SchedulerConfig.Flag NETWORK_UNMETERED;

    static {
        SchedulerConfig.Flag.NETWORK_UNMETERED = new SchedulerConfig.Flag("NETWORK_UNMETERED", 0);
        SchedulerConfig.Flag.DEVICE_IDLE = new SchedulerConfig.Flag("DEVICE_IDLE", 1);
        SchedulerConfig.Flag.DEVICE_CHARGING = new SchedulerConfig.Flag("DEVICE_CHARGING", 2);
        SchedulerConfig.Flag.$VALUES = new SchedulerConfig.Flag[]{SchedulerConfig.Flag.NETWORK_UNMETERED, SchedulerConfig.Flag.DEVICE_IDLE, SchedulerConfig.Flag.DEVICE_CHARGING};
    }

    private SchedulerConfig.Flag(String s, int v) {
        super(s, v);
    }

    public static SchedulerConfig.Flag valueOf(String s) {
        return (SchedulerConfig.Flag)Enum.valueOf(SchedulerConfig.Flag.class, s);
    }

    public static SchedulerConfig.Flag[] values() {
        return (SchedulerConfig.Flag[])SchedulerConfig.Flag.$VALUES.clone();
    }
}

