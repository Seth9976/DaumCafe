package com.google.android.datatransport.runtime.firebase.transport;

import Y5.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LogEventDropped.Reason extends Enum implements d {
    private static final LogEventDropped.Reason[] $VALUES;
    public static final enum LogEventDropped.Reason CACHE_FULL;
    public static final enum LogEventDropped.Reason INVALID_PAYLOD;
    public static final enum LogEventDropped.Reason MAX_RETRIES_REACHED;
    public static final enum LogEventDropped.Reason MESSAGE_TOO_OLD;
    public static final enum LogEventDropped.Reason PAYLOAD_TOO_BIG;
    public static final enum LogEventDropped.Reason REASON_UNKNOWN;
    public static final enum LogEventDropped.Reason SERVER_ERROR;
    private final int number_;

    static {
        LogEventDropped.Reason.REASON_UNKNOWN = new LogEventDropped.Reason("REASON_UNKNOWN", 0, 0);
        LogEventDropped.Reason.MESSAGE_TOO_OLD = new LogEventDropped.Reason("MESSAGE_TOO_OLD", 1, 1);
        LogEventDropped.Reason.CACHE_FULL = new LogEventDropped.Reason("CACHE_FULL", 2, 2);
        LogEventDropped.Reason.PAYLOAD_TOO_BIG = new LogEventDropped.Reason("PAYLOAD_TOO_BIG", 3, 3);
        LogEventDropped.Reason.MAX_RETRIES_REACHED = new LogEventDropped.Reason("MAX_RETRIES_REACHED", 4, 4);
        LogEventDropped.Reason.INVALID_PAYLOD = new LogEventDropped.Reason("INVALID_PAYLOD", 5, 5);
        LogEventDropped.Reason.SERVER_ERROR = new LogEventDropped.Reason("SERVER_ERROR", 6, 6);
        LogEventDropped.Reason.$VALUES = new LogEventDropped.Reason[]{LogEventDropped.Reason.REASON_UNKNOWN, LogEventDropped.Reason.MESSAGE_TOO_OLD, LogEventDropped.Reason.CACHE_FULL, LogEventDropped.Reason.PAYLOAD_TOO_BIG, LogEventDropped.Reason.MAX_RETRIES_REACHED, LogEventDropped.Reason.INVALID_PAYLOD, LogEventDropped.Reason.SERVER_ERROR};
    }

    private LogEventDropped.Reason(String s, int v, int v1) {
        super(s, v);
        this.number_ = v1;
    }

    @Override  // Y5.d
    public int getNumber() {
        return this.number_;
    }

    public static LogEventDropped.Reason valueOf(String s) {
        return (LogEventDropped.Reason)Enum.valueOf(LogEventDropped.Reason.class, s);
    }

    public static LogEventDropped.Reason[] values() {
        return (LogEventDropped.Reason[])LogEventDropped.Reason.$VALUES.clone();
    }
}

