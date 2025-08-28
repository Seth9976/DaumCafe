package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/TouchLinePoint;", "", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "(Ljava/lang/String;I)V", "Top", "Left", "Right", "Bottom", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TouchLinePoint extends Enum implements TouchDragPoint {
    private static final a $ENTRIES;
    private static final TouchLinePoint[] $VALUES;
    public static final enum TouchLinePoint Bottom;
    public static final enum TouchLinePoint Left;
    public static final enum TouchLinePoint Right;
    public static final enum TouchLinePoint Top;

    private static final TouchLinePoint[] $values() [...] // Inlined contents

    static {
        TouchLinePoint.Top = new TouchLinePoint("Top", 0);
        TouchLinePoint.Left = new TouchLinePoint("Left", 1);
        TouchLinePoint.Right = new TouchLinePoint("Right", 2);
        TouchLinePoint.Bottom = new TouchLinePoint("Bottom", 3);
        TouchLinePoint[] arr_touchLinePoint = {TouchLinePoint.Top, TouchLinePoint.Left, TouchLinePoint.Right, TouchLinePoint.Bottom};
        TouchLinePoint.$VALUES = arr_touchLinePoint;
        A.checkNotNullParameter(arr_touchLinePoint, "entries");
        TouchLinePoint.$ENTRIES = new EnumEntriesList(arr_touchLinePoint);
    }

    private TouchLinePoint(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TouchLinePoint.$ENTRIES;
    }

    public static TouchLinePoint valueOf(String s) {
        return (TouchLinePoint)Enum.valueOf(TouchLinePoint.class, s);
    }

    public static TouchLinePoint[] values() {
        return (TouchLinePoint[])TouchLinePoint.$VALUES.clone();
    }
}

