package com.google.firebase.messaging.reporting;

import Y5.d;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MessagingClientEvent.SDKPlatform extends Enum implements d {
    private static final MessagingClientEvent.SDKPlatform[] $VALUES;
    public static final enum MessagingClientEvent.SDKPlatform ANDROID;
    public static final enum MessagingClientEvent.SDKPlatform IOS;
    public static final enum MessagingClientEvent.SDKPlatform UNKNOWN_OS;
    public static final enum MessagingClientEvent.SDKPlatform WEB;
    private final int number_;

    static {
        MessagingClientEvent.SDKPlatform.UNKNOWN_OS = new MessagingClientEvent.SDKPlatform("UNKNOWN_OS", 0, 0);
        MessagingClientEvent.SDKPlatform.ANDROID = new MessagingClientEvent.SDKPlatform("ANDROID", 1, 1);
        MessagingClientEvent.SDKPlatform.IOS = new MessagingClientEvent.SDKPlatform("IOS", 2, 2);
        MessagingClientEvent.SDKPlatform.WEB = new MessagingClientEvent.SDKPlatform("WEB", 3, 3);
        MessagingClientEvent.SDKPlatform.$VALUES = new MessagingClientEvent.SDKPlatform[]{MessagingClientEvent.SDKPlatform.UNKNOWN_OS, MessagingClientEvent.SDKPlatform.ANDROID, MessagingClientEvent.SDKPlatform.IOS, MessagingClientEvent.SDKPlatform.WEB};
    }

    private MessagingClientEvent.SDKPlatform(String s, int v, int v1) {
        super(s, v);
        this.number_ = v1;
    }

    @Override  // Y5.d
    public int getNumber() {
        return this.number_;
    }

    public static MessagingClientEvent.SDKPlatform valueOf(String s) {
        return (MessagingClientEvent.SDKPlatform)Enum.valueOf(MessagingClientEvent.SDKPlatform.class, s);
    }

    public static MessagingClientEvent.SDKPlatform[] values() {
        return (MessagingClientEvent.SDKPlatform[])MessagingClientEvent.SDKPlatform.$VALUES.clone();
    }
}

