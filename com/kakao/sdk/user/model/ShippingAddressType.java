package com.kakao.sdk.user.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/sdk/user/model/ShippingAddressType;", "", "(Ljava/lang/String;I)V", "OLD", "NEW", "UNKNOWN", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ShippingAddressType extends Enum {
    private static final ShippingAddressType[] $VALUES;
    public static final enum ShippingAddressType NEW;
    public static final enum ShippingAddressType OLD;
    @UnknownValue
    public static final enum ShippingAddressType UNKNOWN;

    private static final ShippingAddressType[] $values() [...] // Inlined contents

    static {
        ShippingAddressType.OLD = new ShippingAddressType("OLD", 0);
        ShippingAddressType.NEW = new ShippingAddressType("NEW", 1);
        ShippingAddressType.UNKNOWN = new ShippingAddressType("UNKNOWN", 2);
        ShippingAddressType.$VALUES = new ShippingAddressType[]{ShippingAddressType.OLD, ShippingAddressType.NEW, ShippingAddressType.UNKNOWN};
    }

    private ShippingAddressType(String s, int v) {
        super(s, v);
    }

    public static ShippingAddressType valueOf(String s) {
        return (ShippingAddressType)Enum.valueOf(ShippingAddressType.class, s);
    }

    public static ShippingAddressType[] values() {
        return (ShippingAddressType[])ShippingAddressType.$VALUES.clone();
    }
}

