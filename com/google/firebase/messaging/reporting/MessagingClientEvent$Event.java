package com.google.firebase.messaging.reporting;

import Y5.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MessagingClientEvent.Event extends Enum implements d {
    private static final MessagingClientEvent.Event[] $VALUES;
    public static final enum MessagingClientEvent.Event MESSAGE_DELIVERED;
    public static final enum MessagingClientEvent.Event MESSAGE_OPEN;
    public static final enum MessagingClientEvent.Event UNKNOWN_EVENT;
    private final int number_;

    static {
        MessagingClientEvent.Event.UNKNOWN_EVENT = new MessagingClientEvent.Event("UNKNOWN_EVENT", 0, 0);
        MessagingClientEvent.Event.MESSAGE_DELIVERED = new MessagingClientEvent.Event("MESSAGE_DELIVERED", 1, 1);
        MessagingClientEvent.Event.MESSAGE_OPEN = new MessagingClientEvent.Event("MESSAGE_OPEN", 2, 2);
        MessagingClientEvent.Event.$VALUES = new MessagingClientEvent.Event[]{MessagingClientEvent.Event.UNKNOWN_EVENT, MessagingClientEvent.Event.MESSAGE_DELIVERED, MessagingClientEvent.Event.MESSAGE_OPEN};
    }

    private MessagingClientEvent.Event(String s, int v, int v1) {
        super(s, v);
        this.number_ = v1;
    }

    @Override  // Y5.d
    public int getNumber() {
        return this.number_;
    }

    public static MessagingClientEvent.Event valueOf(String s) {
        return (MessagingClientEvent.Event)Enum.valueOf(MessagingClientEvent.Event.class, s);
    }

    public static MessagingClientEvent.Event[] values() {
        return (MessagingClientEvent.Event[])MessagingClientEvent.Event.$VALUES.clone();
    }
}

