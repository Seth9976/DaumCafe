package com.google.android.datatransport.runtime.backends;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class BackendResponse.Status extends Enum {
    private static final BackendResponse.Status[] $VALUES;
    public static final enum BackendResponse.Status FATAL_ERROR;
    public static final enum BackendResponse.Status INVALID_PAYLOAD;
    public static final enum BackendResponse.Status OK;
    public static final enum BackendResponse.Status TRANSIENT_ERROR;

    static {
        BackendResponse.Status.OK = new BackendResponse.Status("OK", 0);
        BackendResponse.Status.TRANSIENT_ERROR = new BackendResponse.Status("TRANSIENT_ERROR", 1);
        BackendResponse.Status.FATAL_ERROR = new BackendResponse.Status("FATAL_ERROR", 2);
        BackendResponse.Status.INVALID_PAYLOAD = new BackendResponse.Status("INVALID_PAYLOAD", 3);
        BackendResponse.Status.$VALUES = new BackendResponse.Status[]{BackendResponse.Status.OK, BackendResponse.Status.TRANSIENT_ERROR, BackendResponse.Status.FATAL_ERROR, BackendResponse.Status.INVALID_PAYLOAD};
    }

    private BackendResponse.Status(String s, int v) {
        super(s, v);
    }

    public static BackendResponse.Status valueOf(String s) {
        return (BackendResponse.Status)Enum.valueOf(BackendResponse.Status.class, s);
    }

    public static BackendResponse.Status[] values() {
        return (BackendResponse.Status[])BackendResponse.Status.$VALUES.clone();
    }
}

