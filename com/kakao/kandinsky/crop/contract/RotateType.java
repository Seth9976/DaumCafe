package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/RotateType;", "", "(Ljava/lang/String;I)V", "Right", "Left", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RotateType extends Enum {
    private static final a $ENTRIES;
    private static final RotateType[] $VALUES;
    public static final enum RotateType Left;
    public static final enum RotateType Right;

    private static final RotateType[] $values() [...] // Inlined contents

    static {
        RotateType.Right = new RotateType("Right", 0);
        RotateType.Left = new RotateType("Left", 1);
        RotateType[] arr_rotateType = {RotateType.Right, RotateType.Left};
        RotateType.$VALUES = arr_rotateType;
        A.checkNotNullParameter(arr_rotateType, "entries");
        RotateType.$ENTRIES = new EnumEntriesList(arr_rotateType);
    }

    private RotateType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RotateType.$ENTRIES;
    }

    public static RotateType valueOf(String s) {
        return (RotateType)Enum.valueOf(RotateType.class, s);
    }

    public static RotateType[] values() {
        return (RotateType[])RotateType.$VALUES.clone();
    }
}

