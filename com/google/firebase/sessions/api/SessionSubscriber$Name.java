package com.google.firebase.sessions.api;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/google/firebase/sessions/api/SessionSubscriber$Name", "", "Lcom/google/firebase/sessions/api/SessionSubscriber$Name;", "<init>", "(Ljava/lang/String;I)V", "CRASHLYTICS", "PERFORMANCE", "MATT_SAYS_HI", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class SessionSubscriber.Name extends Enum {
    private static final SessionSubscriber.Name[] $VALUES;
    public static final enum SessionSubscriber.Name CRASHLYTICS;
    public static final enum SessionSubscriber.Name MATT_SAYS_HI;
    public static final enum SessionSubscriber.Name PERFORMANCE;

    private static final SessionSubscriber.Name[] $values() [...] // Inlined contents

    static {
        SessionSubscriber.Name.CRASHLYTICS = new SessionSubscriber.Name("CRASHLYTICS", 0);
        SessionSubscriber.Name.PERFORMANCE = new SessionSubscriber.Name("PERFORMANCE", 1);
        SessionSubscriber.Name.MATT_SAYS_HI = new SessionSubscriber.Name("MATT_SAYS_HI", 2);
        SessionSubscriber.Name.$VALUES = new SessionSubscriber.Name[]{SessionSubscriber.Name.CRASHLYTICS, SessionSubscriber.Name.PERFORMANCE, SessionSubscriber.Name.MATT_SAYS_HI};
    }

    private SessionSubscriber.Name(String s, int v) {
        super(s, v);
    }

    public static SessionSubscriber.Name valueOf(String s) {
        return (SessionSubscriber.Name)Enum.valueOf(SessionSubscriber.Name.class, s);
    }

    public static SessionSubscriber.Name[] values() {
        return (SessionSubscriber.Name[])SessionSubscriber.Name.$VALUES.clone();
    }
}

