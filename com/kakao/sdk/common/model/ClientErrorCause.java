package com.kakao.sdk.common.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/sdk/common/model/ClientErrorCause;", "", "(Ljava/lang/String;I)V", "Unknown", "Cancelled", "TokenNotFound", "NotSupported", "BadParameter", "IllegalState", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ClientErrorCause extends Enum {
    private static final ClientErrorCause[] $VALUES;
    @Description("bad parameters.")
    public static final enum ClientErrorCause BadParameter;
    @Description("user cancelled.")
    public static final enum ClientErrorCause Cancelled;
    @Description("illegal state.")
    public static final enum ClientErrorCause IllegalState;
    @Description("user is unauthenticated.")
    public static final enum ClientErrorCause NotSupported;
    @Description("authentication tokens don\'t exist.")
    public static final enum ClientErrorCause TokenNotFound;
    @Description("unknown error.")
    public static final enum ClientErrorCause Unknown;

    private static final ClientErrorCause[] $values() [...] // Inlined contents

    static {
        ClientErrorCause.Unknown = new ClientErrorCause("Unknown", 0);
        ClientErrorCause.Cancelled = new ClientErrorCause("Cancelled", 1);
        ClientErrorCause.TokenNotFound = new ClientErrorCause("TokenNotFound", 2);
        ClientErrorCause.NotSupported = new ClientErrorCause("NotSupported", 3);
        ClientErrorCause.BadParameter = new ClientErrorCause("BadParameter", 4);
        ClientErrorCause.IllegalState = new ClientErrorCause("IllegalState", 5);
        ClientErrorCause.$VALUES = new ClientErrorCause[]{ClientErrorCause.Unknown, ClientErrorCause.Cancelled, ClientErrorCause.TokenNotFound, ClientErrorCause.NotSupported, ClientErrorCause.BadParameter, ClientErrorCause.IllegalState};
    }

    private ClientErrorCause(String s, int v) {
        super(s, v);
    }

    public static ClientErrorCause valueOf(String s) {
        return (ClientErrorCause)Enum.valueOf(ClientErrorCause.class, s);
    }

    public static ClientErrorCause[] values() {
        return (ClientErrorCause[])ClientErrorCause.$VALUES.clone();
    }
}

