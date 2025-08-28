package com.kakao.sdk.auth.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/sdk/auth/model/CertType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "K2100", "K2220", "K3220", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class CertType extends Enum {
    private static final CertType[] $VALUES;
    public static final enum CertType K2100;
    public static final enum CertType K2220;
    public static final enum CertType K3220;
    private final String value;

    private static final CertType[] $values() [...] // Inlined contents

    static {
        CertType.K2100 = new CertType("K2100", 0, "k2100");
        CertType.K2220 = new CertType("K2220", 1, "k2220");
        CertType.K3220 = new CertType("K3220", 2, "k3220");
        CertType.$VALUES = new CertType[]{CertType.K2100, CertType.K2220, CertType.K3220};
    }

    private CertType(String s, int v, String s1) {
        super(s, v);
        this.value = s1;
    }

    public final String getValue() {
        return this.value;
    }

    public static CertType valueOf(String s) {
        return (CertType)Enum.valueOf(CertType.class, s);
    }

    public static CertType[] values() {
        return (CertType[])CertType.$VALUES.clone();
    }
}

