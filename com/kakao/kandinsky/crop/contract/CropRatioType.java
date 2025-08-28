package com.kakao.kandinsky.crop.contract;

import com.kakao.kandinsky.crop.R.drawable;
import com.kakao.kandinsky.crop.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0002\u0010\bJ\u0006\u0010\u000F\u001A\u00020\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "", "nameRes", "", "icon", "ratioX", "", "ratioY", "(Ljava/lang/String;IIIFF)V", "getIcon", "()I", "getNameRes", "getRatioX", "()F", "getRatioY", "isFixedRatio", "", "Original", "Free", "Ratio1x1", "Ratio4x3", "Ratio3x2", "Ratio16x9", "Ratio2x3", "Ratio3x4", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CropRatioType extends Enum {
    private static final a $ENTRIES;
    private static final CropRatioType[] $VALUES;
    public static final enum CropRatioType Free;
    public static final enum CropRatioType Original;
    public static final enum CropRatioType Ratio16x9;
    public static final enum CropRatioType Ratio1x1;
    public static final enum CropRatioType Ratio2x3;
    public static final enum CropRatioType Ratio3x2;
    public static final enum CropRatioType Ratio3x4;
    public static final enum CropRatioType Ratio4x3;
    private final int icon;
    private final int nameRes;
    private final float ratioX;
    private final float ratioY;

    private static final CropRatioType[] $values() [...] // Inlined contents

    static {
        CropRatioType.Original = new CropRatioType("Original", 0, string.crop_ratio_original, drawable.icon_ratio_original, 0.0f, 0.0f);
        CropRatioType.Free = new CropRatioType("Free", 1, string.crop_ratio_free, drawable.icon_ratio_free, 0.0f, 0.0f);
        CropRatioType.Ratio1x1 = new CropRatioType("Ratio1x1", 2, string.crop_ratio_1_1, drawable.icon_ratio_1_1, 1.0f, 1.0f);
        CropRatioType.Ratio4x3 = new CropRatioType("Ratio4x3", 3, string.crop_ratio_4_3, drawable.icon_ratio_4_3, 4.0f, 3.0f);
        CropRatioType.Ratio3x2 = new CropRatioType("Ratio3x2", 4, string.crop_ratio_3_2, drawable.icon_ratio_3_2, 3.0f, 2.0f);
        CropRatioType.Ratio16x9 = new CropRatioType("Ratio16x9", 5, string.crop_ratio_16_9, drawable.icon_ratio_16_9, 16.0f, 9.0f);
        CropRatioType.Ratio2x3 = new CropRatioType("Ratio2x3", 6, string.crop_ratio_2_3, drawable.icon_ratio_2_3, 2.0f, 3.0f);
        CropRatioType.Ratio3x4 = new CropRatioType("Ratio3x4", 7, string.crop_ratio_3_4, drawable.icon_ratio_3_4, 3.0f, 4.0f);
        CropRatioType[] arr_cropRatioType = {CropRatioType.Original, CropRatioType.Free, CropRatioType.Ratio1x1, CropRatioType.Ratio4x3, CropRatioType.Ratio3x2, CropRatioType.Ratio16x9, CropRatioType.Ratio2x3, CropRatioType.Ratio3x4};
        CropRatioType.$VALUES = arr_cropRatioType;
        A.checkNotNullParameter(arr_cropRatioType, "entries");
        CropRatioType.$ENTRIES = new EnumEntriesList(arr_cropRatioType);
    }

    private CropRatioType(String s, int v, int v1, int v2, float f, float f1) {
        super(s, v);
        this.nameRes = v1;
        this.icon = v2;
        this.ratioX = f;
        this.ratioY = f1;
    }

    public static a getEntries() {
        return CropRatioType.$ENTRIES;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getNameRes() {
        return this.nameRes;
    }

    public final float getRatioX() {
        return this.ratioX;
    }

    public final float getRatioY() {
        return this.ratioY;
    }

    public final boolean isFixedRatio() {
        return this != CropRatioType.Original && this != CropRatioType.Free;
    }

    public static CropRatioType valueOf(String s) {
        return (CropRatioType)Enum.valueOf(CropRatioType.class, s);
    }

    public static CropRatioType[] values() {
        return (CropRatioType[])CropRatioType.$VALUES.clone();
    }
}

