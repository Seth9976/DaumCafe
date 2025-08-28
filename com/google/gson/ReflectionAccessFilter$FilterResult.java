package com.google.gson;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ReflectionAccessFilter.FilterResult extends Enum {
    private static final ReflectionAccessFilter.FilterResult[] $VALUES;
    public static final enum ReflectionAccessFilter.FilterResult ALLOW;
    public static final enum ReflectionAccessFilter.FilterResult BLOCK_ALL;
    public static final enum ReflectionAccessFilter.FilterResult BLOCK_INACCESSIBLE;
    public static final enum ReflectionAccessFilter.FilterResult INDECISIVE;

    static {
        ReflectionAccessFilter.FilterResult.ALLOW = new ReflectionAccessFilter.FilterResult("ALLOW", 0);
        ReflectionAccessFilter.FilterResult.INDECISIVE = new ReflectionAccessFilter.FilterResult("INDECISIVE", 1);
        ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE = new ReflectionAccessFilter.FilterResult("BLOCK_INACCESSIBLE", 2);
        ReflectionAccessFilter.FilterResult.BLOCK_ALL = new ReflectionAccessFilter.FilterResult("BLOCK_ALL", 3);
        ReflectionAccessFilter.FilterResult.$VALUES = new ReflectionAccessFilter.FilterResult[]{ReflectionAccessFilter.FilterResult.ALLOW, ReflectionAccessFilter.FilterResult.INDECISIVE, ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE, ReflectionAccessFilter.FilterResult.BLOCK_ALL};
    }

    private ReflectionAccessFilter.FilterResult(String s, int v) {
        super(s, v);
    }

    public static ReflectionAccessFilter.FilterResult valueOf(String s) {
        return (ReflectionAccessFilter.FilterResult)Enum.valueOf(ReflectionAccessFilter.FilterResult.class, s);
    }

    public static ReflectionAccessFilter.FilterResult[] values() {
        return (ReflectionAccessFilter.FilterResult[])ReflectionAccessFilter.FilterResult.$VALUES.clone();
    }
}

