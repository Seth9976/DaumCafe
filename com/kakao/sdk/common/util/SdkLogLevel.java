package com.kakao.sdk.common.util;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/sdk/common/util/SdkLogLevel;", "", "level", "", "symbol", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getLevel", "()I", "getSymbol", "()Ljava/lang/String;", "V", "D", "I", "W", "E", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class SdkLogLevel extends Enum {
    private static final SdkLogLevel[] $VALUES;
    public static final enum SdkLogLevel D;
    public static final enum SdkLogLevel E;
    public static final enum SdkLogLevel I;
    public static final enum SdkLogLevel V;
    public static final enum SdkLogLevel W;
    private final int level;
    private final String symbol;

    private static final SdkLogLevel[] $values() [...] // Inlined contents

    static {
        SdkLogLevel.V = new SdkLogLevel("V", 0, 0, "[\uD83D\uDCAC]");
        SdkLogLevel.D = new SdkLogLevel("D", 1, 1, "[ℹ️]");
        SdkLogLevel.I = new SdkLogLevel("I", 2, 2, "[\uD83D\uDD2C]");
        SdkLogLevel.W = new SdkLogLevel("W", 3, 3, "[⚠️]");
        SdkLogLevel.E = new SdkLogLevel("E", 4, 4, "[‼️]");
        SdkLogLevel.$VALUES = new SdkLogLevel[]{SdkLogLevel.V, SdkLogLevel.D, SdkLogLevel.I, SdkLogLevel.W, SdkLogLevel.E};
    }

    private SdkLogLevel(String s, int v, int v1, String s1) {
        super(s, v);
        this.level = v1;
        this.symbol = s1;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public static SdkLogLevel valueOf(String s) {
        return (SdkLogLevel)Enum.valueOf(SdkLogLevel.class, s);
    }

    public static SdkLogLevel[] values() {
        return (SdkLogLevel[])SdkLogLevel.$VALUES.clone();
    }
}

