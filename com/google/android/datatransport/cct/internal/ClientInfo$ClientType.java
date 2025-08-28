package com.google.android.datatransport.cct.internal;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ClientInfo.ClientType extends Enum {
    private static final ClientInfo.ClientType[] $VALUES;
    public static final enum ClientInfo.ClientType ANDROID_FIREBASE;
    public static final enum ClientInfo.ClientType UNKNOWN;
    private final int value;

    static {
        ClientInfo.ClientType.UNKNOWN = new ClientInfo.ClientType("UNKNOWN", 0, 0);
        ClientInfo.ClientType.ANDROID_FIREBASE = new ClientInfo.ClientType("ANDROID_FIREBASE", 1, 23);
        ClientInfo.ClientType.$VALUES = new ClientInfo.ClientType[]{ClientInfo.ClientType.UNKNOWN, ClientInfo.ClientType.ANDROID_FIREBASE};
    }

    private ClientInfo.ClientType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static ClientInfo.ClientType valueOf(String s) {
        return (ClientInfo.ClientType)Enum.valueOf(ClientInfo.ClientType.class, s);
    }

    public static ClientInfo.ClientType[] values() {
        return (ClientInfo.ClientType[])ClientInfo.ClientType.$VALUES.clone();
    }
}

