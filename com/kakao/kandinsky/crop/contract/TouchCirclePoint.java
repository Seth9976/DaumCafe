package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;", "", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "(Ljava/lang/String;I)V", "TopLeft", "TopRight", "BottomRight", "BottomLeft", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TouchCirclePoint extends Enum implements TouchDragPoint {
    private static final a $ENTRIES;
    private static final TouchCirclePoint[] $VALUES;
    public static final enum TouchCirclePoint BottomLeft;
    public static final enum TouchCirclePoint BottomRight;
    public static final enum TouchCirclePoint TopLeft;
    public static final enum TouchCirclePoint TopRight;

    private static final TouchCirclePoint[] $values() [...] // Inlined contents

    static {
        TouchCirclePoint.TopLeft = new TouchCirclePoint("TopLeft", 0);
        TouchCirclePoint.TopRight = new TouchCirclePoint("TopRight", 1);
        TouchCirclePoint.BottomRight = new TouchCirclePoint("BottomRight", 2);
        TouchCirclePoint.BottomLeft = new TouchCirclePoint("BottomLeft", 3);
        TouchCirclePoint[] arr_touchCirclePoint = {TouchCirclePoint.TopLeft, TouchCirclePoint.TopRight, TouchCirclePoint.BottomRight, TouchCirclePoint.BottomLeft};
        TouchCirclePoint.$VALUES = arr_touchCirclePoint;
        A.checkNotNullParameter(arr_touchCirclePoint, "entries");
        TouchCirclePoint.$ENTRIES = new EnumEntriesList(arr_touchCirclePoint);
    }

    private TouchCirclePoint(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TouchCirclePoint.$ENTRIES;
    }

    public static TouchCirclePoint valueOf(String s) {
        return (TouchCirclePoint)Enum.valueOf(TouchCirclePoint.class, s);
    }

    public static TouchCirclePoint[] values() {
        return (TouchCirclePoint[])TouchCirclePoint.$VALUES.clone();
    }
}

