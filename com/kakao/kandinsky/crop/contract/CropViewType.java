package com.kakao.kandinsky.crop.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropViewType;", "", "(Ljava/lang/String;I)V", "Crop", "Rotate", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CropViewType extends Enum {
    private static final a $ENTRIES;
    private static final CropViewType[] $VALUES;
    public static final enum CropViewType Crop;
    public static final enum CropViewType Rotate;

    private static final CropViewType[] $values() [...] // Inlined contents

    static {
        CropViewType.Crop = new CropViewType("Crop", 0);
        CropViewType.Rotate = new CropViewType("Rotate", 1);
        CropViewType[] arr_cropViewType = {CropViewType.Crop, CropViewType.Rotate};
        CropViewType.$VALUES = arr_cropViewType;
        A.checkNotNullParameter(arr_cropViewType, "entries");
        CropViewType.$ENTRIES = new EnumEntriesList(arr_cropViewType);
    }

    private CropViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CropViewType.$ENTRIES;
    }

    public static CropViewType valueOf(String s) {
        return (CropViewType)Enum.valueOf(CropViewType.class, s);
    }

    public static CropViewType[] values() {
        return (CropViewType[])CropViewType.$VALUES.clone();
    }
}

