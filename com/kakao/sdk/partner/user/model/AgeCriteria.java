package com.kakao.sdk.partner.user.model;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/sdk/partner/user/model/AgeCriteria;", "", "(Ljava/lang/String;I)V", "INTERNATIONAL", "YEAR", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeCriteria extends Enum {
    private static final AgeCriteria[] $VALUES;
    public static final enum AgeCriteria INTERNATIONAL;
    public static final enum AgeCriteria YEAR;

    private static final AgeCriteria[] $values() [...] // Inlined contents

    static {
        AgeCriteria.INTERNATIONAL = new AgeCriteria("INTERNATIONAL", 0);
        AgeCriteria.YEAR = new AgeCriteria("YEAR", 1);
        AgeCriteria.$VALUES = new AgeCriteria[]{AgeCriteria.INTERNATIONAL, AgeCriteria.YEAR};
    }

    private AgeCriteria(String s, int v) {
        super(s, v);
    }

    public static AgeCriteria valueOf(String s) {
        return (AgeCriteria)Enum.valueOf(AgeCriteria.class, s);
    }

    public static AgeCriteria[] values() {
        return (AgeCriteria[])AgeCriteria.$VALUES.clone();
    }
}

