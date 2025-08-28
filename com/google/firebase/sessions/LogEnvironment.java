package com.google.firebase.sessions;

import X5.g;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000B\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lcom/google/firebase/sessions/LogEnvironment;", "", "LX5/g;", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "LOG_ENVIRONMENT_UNKNOWN", "LOG_ENVIRONMENT_AUTOPUSH", "LOG_ENVIRONMENT_STAGING", "LOG_ENVIRONMENT_PROD", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class LogEnvironment extends Enum implements g {
    private static final LogEnvironment[] $VALUES;
    public static final enum LogEnvironment LOG_ENVIRONMENT_AUTOPUSH;
    public static final enum LogEnvironment LOG_ENVIRONMENT_PROD;
    public static final enum LogEnvironment LOG_ENVIRONMENT_STAGING;
    public static final enum LogEnvironment LOG_ENVIRONMENT_UNKNOWN;
    private final int number;

    private static final LogEnvironment[] $values() [...] // Inlined contents

    static {
        LogEnvironment.LOG_ENVIRONMENT_UNKNOWN = new LogEnvironment("LOG_ENVIRONMENT_UNKNOWN", 0, 0);
        LogEnvironment.LOG_ENVIRONMENT_AUTOPUSH = new LogEnvironment("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);
        LogEnvironment.LOG_ENVIRONMENT_STAGING = new LogEnvironment("LOG_ENVIRONMENT_STAGING", 2, 2);
        LogEnvironment.LOG_ENVIRONMENT_PROD = new LogEnvironment("LOG_ENVIRONMENT_PROD", 3, 3);
        LogEnvironment.$VALUES = new LogEnvironment[]{LogEnvironment.LOG_ENVIRONMENT_UNKNOWN, LogEnvironment.LOG_ENVIRONMENT_AUTOPUSH, LogEnvironment.LOG_ENVIRONMENT_STAGING, LogEnvironment.LOG_ENVIRONMENT_PROD};
    }

    private LogEnvironment(String s, int v, int v1) {
        super(s, v);
        this.number = v1;
    }

    @Override  // X5.g
    public int getNumber() {
        return this.number;
    }

    public static LogEnvironment valueOf(String s) {
        return (LogEnvironment)Enum.valueOf(LogEnvironment.class, s);
    }

    public static LogEnvironment[] values() {
        return (LogEnvironment[])LogEnvironment.$VALUES.clone();
    }
}

