package com.kakao.sdk.user.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/sdk/user/model/BirthdayType;", "", "(Ljava/lang/String;I)V", "SOLAR", "LUNAR", "UNKNOWN", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class BirthdayType extends Enum {
    private static final BirthdayType[] $VALUES;
    @c("LUNAR")
    public static final enum BirthdayType LUNAR;
    @c("SOLAR")
    public static final enum BirthdayType SOLAR;
    @UnknownValue
    public static final enum BirthdayType UNKNOWN;

    private static final BirthdayType[] $values() [...] // Inlined contents

    static {
        BirthdayType.SOLAR = new BirthdayType("SOLAR", 0);
        BirthdayType.LUNAR = new BirthdayType("LUNAR", 1);
        BirthdayType.UNKNOWN = new BirthdayType("UNKNOWN", 2);
        BirthdayType.$VALUES = new BirthdayType[]{BirthdayType.SOLAR, BirthdayType.LUNAR, BirthdayType.UNKNOWN};
    }

    private BirthdayType(String s, int v) {
        super(s, v);
    }

    public static BirthdayType valueOf(String s) {
        return (BirthdayType)Enum.valueOf(BirthdayType.class, s);
    }

    public static BirthdayType[] values() {
        return (BirthdayType[])BirthdayType.$VALUES.clone();
    }
}

