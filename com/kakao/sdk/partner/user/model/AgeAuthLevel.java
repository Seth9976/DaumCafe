package com.kakao.sdk.partner.user.model;

import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "", "(Ljava/lang/String;I)V", "AUTH_LEVEL1", "AUTH_LEVEL2", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthLevel extends Enum {
    private static final AgeAuthLevel[] $VALUES;
    @c("10")
    public static final enum AgeAuthLevel AUTH_LEVEL1;
    @c("20")
    public static final enum AgeAuthLevel AUTH_LEVEL2;

    private static final AgeAuthLevel[] $values() [...] // Inlined contents

    static {
        AgeAuthLevel.AUTH_LEVEL1 = new AgeAuthLevel("AUTH_LEVEL1", 0);
        AgeAuthLevel.AUTH_LEVEL2 = new AgeAuthLevel("AUTH_LEVEL2", 1);
        AgeAuthLevel.$VALUES = new AgeAuthLevel[]{AgeAuthLevel.AUTH_LEVEL1, AgeAuthLevel.AUTH_LEVEL2};
    }

    private AgeAuthLevel(String s, int v) {
        super(s, v);
    }

    public static AgeAuthLevel valueOf(String s) {
        return (AgeAuthLevel)Enum.valueOf(AgeAuthLevel.class, s);
    }

    public static AgeAuthLevel[] values() {
        return (AgeAuthLevel[])AgeAuthLevel.$VALUES.clone();
    }
}

