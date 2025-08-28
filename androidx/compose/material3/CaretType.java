package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0083\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/CaretType;", "", "(Ljava/lang/String;I)V", "Plain", "Rich", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class CaretType extends Enum {
    private static final CaretType[] $VALUES;
    public static final enum CaretType Plain;
    public static final enum CaretType Rich;

    private static final CaretType[] $values() [...] // Inlined contents

    static {
        CaretType.Plain = new CaretType("Plain", 0);
        CaretType.Rich = new CaretType("Rich", 1);
        CaretType.$VALUES = new CaretType[]{CaretType.Plain, CaretType.Rich};
    }

    private CaretType(String s, int v) {
        super(s, v);
    }

    public static CaretType valueOf(String s) {
        return (CaretType)Enum.valueOf(CaretType.class, s);
    }

    public static CaretType[] values() {
        return (CaretType[])CaretType.$VALUES.clone();
    }
}

