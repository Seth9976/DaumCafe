package io.reactivex.internal.util;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ErrorMode extends Enum {
    private static final ErrorMode[] $VALUES;
    public static final enum ErrorMode BOUNDARY;
    public static final enum ErrorMode END;
    public static final enum ErrorMode IMMEDIATE;

    static {
        ErrorMode.IMMEDIATE = new ErrorMode("IMMEDIATE", 0);
        ErrorMode.BOUNDARY = new ErrorMode("BOUNDARY", 1);
        ErrorMode.END = new ErrorMode("END", 2);
        ErrorMode.$VALUES = new ErrorMode[]{ErrorMode.IMMEDIATE, ErrorMode.BOUNDARY, ErrorMode.END};
    }

    private ErrorMode(String s, int v) {
        super(s, v);
    }

    public static ErrorMode valueOf(String s) {
        return (ErrorMode)Enum.valueOf(ErrorMode.class, s);
    }

    public static ErrorMode[] values() {
        return (ErrorMode[])ErrorMode.$VALUES.clone();
    }
}

