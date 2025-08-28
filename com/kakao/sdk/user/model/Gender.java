package com.kakao.sdk.user.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/sdk/user/model/Gender;", "", "(Ljava/lang/String;I)V", "FEMALE", "MALE", "UNKNOWN", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Gender extends Enum {
    private static final Gender[] $VALUES;
    @c("female")
    public static final enum Gender FEMALE;
    @c("male")
    public static final enum Gender MALE;
    @UnknownValue
    public static final enum Gender UNKNOWN;

    private static final Gender[] $values() [...] // Inlined contents

    static {
        Gender.FEMALE = new Gender("FEMALE", 0);
        Gender.MALE = new Gender("MALE", 1);
        Gender.UNKNOWN = new Gender("UNKNOWN", 2);
        Gender.$VALUES = new Gender[]{Gender.FEMALE, Gender.MALE, Gender.UNKNOWN};
    }

    private Gender(String s, int v) {
        super(s, v);
    }

    public static Gender valueOf(String s) {
        return (Gender)Enum.valueOf(Gender.class, s);
    }

    public static Gender[] values() {
        return (Gender[])Gender.$VALUES.clone();
    }
}

