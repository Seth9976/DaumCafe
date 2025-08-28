package com.bumptech.glide.load.engine;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class DecodeJob.Stage extends Enum {
    private static final DecodeJob.Stage[] $VALUES;
    public static final enum DecodeJob.Stage DATA_CACHE;
    public static final enum DecodeJob.Stage ENCODE;
    public static final enum DecodeJob.Stage FINISHED;
    public static final enum DecodeJob.Stage INITIALIZE;
    public static final enum DecodeJob.Stage RESOURCE_CACHE;
    public static final enum DecodeJob.Stage SOURCE;

    static {
        DecodeJob.Stage.INITIALIZE = new DecodeJob.Stage("INITIALIZE", 0);
        DecodeJob.Stage.RESOURCE_CACHE = new DecodeJob.Stage("RESOURCE_CACHE", 1);
        DecodeJob.Stage.DATA_CACHE = new DecodeJob.Stage("DATA_CACHE", 2);
        DecodeJob.Stage.SOURCE = new DecodeJob.Stage("SOURCE", 3);
        DecodeJob.Stage.ENCODE = new DecodeJob.Stage("ENCODE", 4);
        DecodeJob.Stage.FINISHED = new DecodeJob.Stage("FINISHED", 5);
        DecodeJob.Stage.$VALUES = new DecodeJob.Stage[]{DecodeJob.Stage.INITIALIZE, DecodeJob.Stage.RESOURCE_CACHE, DecodeJob.Stage.DATA_CACHE, DecodeJob.Stage.SOURCE, DecodeJob.Stage.ENCODE, DecodeJob.Stage.FINISHED};
    }

    private DecodeJob.Stage(String s, int v) {
        super(s, v);
    }

    public static DecodeJob.Stage valueOf(String s) {
        return (DecodeJob.Stage)Enum.valueOf(DecodeJob.Stage.class, s);
    }

    public static DecodeJob.Stage[] values() {
        return (DecodeJob.Stage[])DecodeJob.Stage.$VALUES.clone();
    }
}

