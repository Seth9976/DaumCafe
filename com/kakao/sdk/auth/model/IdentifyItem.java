package com.kakao.sdk.auth.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/sdk/auth/model/IdentifyItem;", "", "(Ljava/lang/String;I)V", "PHONE_NUMBER", "NAME", "CI", "BIRTHDAY", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class IdentifyItem extends Enum {
    private static final IdentifyItem[] $VALUES;
    public static final enum IdentifyItem BIRTHDAY;
    public static final enum IdentifyItem CI;
    public static final enum IdentifyItem NAME;
    public static final enum IdentifyItem PHONE_NUMBER;

    private static final IdentifyItem[] $values() [...] // Inlined contents

    static {
        IdentifyItem.PHONE_NUMBER = new IdentifyItem("PHONE_NUMBER", 0);
        IdentifyItem.NAME = new IdentifyItem("NAME", 1);
        IdentifyItem.CI = new IdentifyItem("CI", 2);
        IdentifyItem.BIRTHDAY = new IdentifyItem("BIRTHDAY", 3);
        IdentifyItem.$VALUES = new IdentifyItem[]{IdentifyItem.PHONE_NUMBER, IdentifyItem.NAME, IdentifyItem.CI, IdentifyItem.BIRTHDAY};
    }

    private IdentifyItem(String s, int v) {
        super(s, v);
    }

    public static IdentifyItem valueOf(String s) {
        return (IdentifyItem)Enum.valueOf(IdentifyItem.class, s);
    }

    public static IdentifyItem[] values() {
        return (IdentifyItem[])IdentifyItem.$VALUES.clone();
    }
}

