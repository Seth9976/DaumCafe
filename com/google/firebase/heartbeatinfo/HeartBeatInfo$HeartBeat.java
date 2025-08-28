package com.google.firebase.heartbeatinfo;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class HeartBeatInfo.HeartBeat extends Enum {
    private static final HeartBeatInfo.HeartBeat[] $VALUES;
    public static final enum HeartBeatInfo.HeartBeat COMBINED;
    public static final enum HeartBeatInfo.HeartBeat GLOBAL;
    public static final enum HeartBeatInfo.HeartBeat NONE;
    public static final enum HeartBeatInfo.HeartBeat SDK;
    private final int code;

    static {
        HeartBeatInfo.HeartBeat.NONE = new HeartBeatInfo.HeartBeat("NONE", 0, 0);
        HeartBeatInfo.HeartBeat.SDK = new HeartBeatInfo.HeartBeat("SDK", 1, 1);
        HeartBeatInfo.HeartBeat.GLOBAL = new HeartBeatInfo.HeartBeat("GLOBAL", 2, 2);
        HeartBeatInfo.HeartBeat.COMBINED = new HeartBeatInfo.HeartBeat("COMBINED", 3, 3);
        HeartBeatInfo.HeartBeat.$VALUES = new HeartBeatInfo.HeartBeat[]{HeartBeatInfo.HeartBeat.NONE, HeartBeatInfo.HeartBeat.SDK, HeartBeatInfo.HeartBeat.GLOBAL, HeartBeatInfo.HeartBeat.COMBINED};
    }

    private HeartBeatInfo.HeartBeat(String s, int v, int v1) {
        super(s, v);
        this.code = v1;
    }

    public int getCode() {
        return this.code;
    }

    public static HeartBeatInfo.HeartBeat valueOf(String s) {
        return (HeartBeatInfo.HeartBeat)Enum.valueOf(HeartBeatInfo.HeartBeat.class, s);
    }

    public static HeartBeatInfo.HeartBeat[] values() {
        return (HeartBeatInfo.HeartBeat[])HeartBeatInfo.HeartBeat.$VALUES.clone();
    }
}

