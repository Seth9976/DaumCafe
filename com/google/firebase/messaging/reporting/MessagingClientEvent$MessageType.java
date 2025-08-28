package com.google.firebase.messaging.reporting;

import Y5.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MessagingClientEvent.MessageType extends Enum implements d {
    private static final MessagingClientEvent.MessageType[] $VALUES;
    public static final enum MessagingClientEvent.MessageType DATA_MESSAGE;
    public static final enum MessagingClientEvent.MessageType DISPLAY_NOTIFICATION;
    public static final enum MessagingClientEvent.MessageType TOPIC;
    public static final enum MessagingClientEvent.MessageType UNKNOWN;
    private final int number_;

    static {
        MessagingClientEvent.MessageType.UNKNOWN = new MessagingClientEvent.MessageType("UNKNOWN", 0, 0);
        MessagingClientEvent.MessageType.DATA_MESSAGE = new MessagingClientEvent.MessageType("DATA_MESSAGE", 1, 1);
        MessagingClientEvent.MessageType.TOPIC = new MessagingClientEvent.MessageType("TOPIC", 2, 2);
        MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION = new MessagingClientEvent.MessageType("DISPLAY_NOTIFICATION", 3, 3);
        MessagingClientEvent.MessageType.$VALUES = new MessagingClientEvent.MessageType[]{MessagingClientEvent.MessageType.UNKNOWN, MessagingClientEvent.MessageType.DATA_MESSAGE, MessagingClientEvent.MessageType.TOPIC, MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION};
    }

    private MessagingClientEvent.MessageType(String s, int v, int v1) {
        super(s, v);
        this.number_ = v1;
    }

    @Override  // Y5.d
    public int getNumber() {
        return this.number_;
    }

    public static MessagingClientEvent.MessageType valueOf(String s) {
        return (MessagingClientEvent.MessageType)Enum.valueOf(MessagingClientEvent.MessageType.class, s);
    }

    public static MessagingClientEvent.MessageType[] values() {
        return (MessagingClientEvent.MessageType[])MessagingClientEvent.MessageType.$VALUES.clone();
    }
}

