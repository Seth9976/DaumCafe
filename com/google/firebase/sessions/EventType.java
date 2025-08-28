package com.google.firebase.sessions;

import X5.g;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/EventType;", "", "LX5/g;", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "EVENT_TYPE_UNKNOWN", "SESSION_START", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class EventType extends Enum implements g {
    private static final EventType[] $VALUES;
    public static final enum EventType EVENT_TYPE_UNKNOWN;
    public static final enum EventType SESSION_START;
    private final int number;

    private static final EventType[] $values() [...] // Inlined contents

    static {
        EventType.EVENT_TYPE_UNKNOWN = new EventType("EVENT_TYPE_UNKNOWN", 0, 0);
        EventType.SESSION_START = new EventType("SESSION_START", 1, 1);
        EventType.$VALUES = new EventType[]{EventType.EVENT_TYPE_UNKNOWN, EventType.SESSION_START};
    }

    private EventType(String s, int v, int v1) {
        super(s, v);
        this.number = v1;
    }

    @Override  // X5.g
    public int getNumber() {
        return this.number;
    }

    public static EventType valueOf(String s) {
        return (EventType)Enum.valueOf(EventType.class, s);
    }

    public static EventType[] values() {
        return (EventType[])EventType.$VALUES.clone();
    }
}

