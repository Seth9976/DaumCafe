package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/TouchCenterPoint;", "", "Lcom/kakao/kandinsky/crop/contract/TouchPoint;", "(Ljava/lang/String;I)V", "Center", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TouchCenterPoint extends Enum implements TouchPoint {
    private static final a $ENTRIES;
    private static final TouchCenterPoint[] $VALUES;
    public static final enum TouchCenterPoint Center;

    private static final TouchCenterPoint[] $values() [...] // Inlined contents

    static {
        TouchCenterPoint.Center = new TouchCenterPoint("Center", 0);
        TouchCenterPoint[] arr_touchCenterPoint = {TouchCenterPoint.Center};
        TouchCenterPoint.$VALUES = arr_touchCenterPoint;
        A.checkNotNullParameter(arr_touchCenterPoint, "entries");
        TouchCenterPoint.$ENTRIES = new EnumEntriesList(arr_touchCenterPoint);
    }

    private TouchCenterPoint(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TouchCenterPoint.$ENTRIES;
    }

    public static TouchCenterPoint valueOf(String s) {
        return (TouchCenterPoint)Enum.valueOf(TouchCenterPoint.class, s);
    }

    public static TouchCenterPoint[] values() {
        return (TouchCenterPoint[])TouchCenterPoint.$VALUES.clone();
    }
}

