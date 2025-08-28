package com.bumptech.glide.load.engine;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class DecodeJob.RunReason extends Enum {
    private static final DecodeJob.RunReason[] $VALUES;
    public static final enum DecodeJob.RunReason DECODE_DATA;
    public static final enum DecodeJob.RunReason INITIALIZE;
    public static final enum DecodeJob.RunReason SWITCH_TO_SOURCE_SERVICE;

    static {
        DecodeJob.RunReason.INITIALIZE = new DecodeJob.RunReason("INITIALIZE", 0);
        DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE = new DecodeJob.RunReason("SWITCH_TO_SOURCE_SERVICE", 1);
        DecodeJob.RunReason.DECODE_DATA = new DecodeJob.RunReason("DECODE_DATA", 2);
        DecodeJob.RunReason.$VALUES = new DecodeJob.RunReason[]{DecodeJob.RunReason.INITIALIZE, DecodeJob.RunReason.SWITCH_TO_SOURCE_SERVICE, DecodeJob.RunReason.DECODE_DATA};
    }

    private DecodeJob.RunReason(String s, int v) {
        super(s, v);
    }

    public static DecodeJob.RunReason valueOf(String s) {
        return (DecodeJob.RunReason)Enum.valueOf(DecodeJob.RunReason.class, s);
    }

    public static DecodeJob.RunReason[] values() {
        return (DecodeJob.RunReason[])DecodeJob.RunReason.$VALUES.clone();
    }
}

