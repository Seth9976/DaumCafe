package net.daum.android.cafe.external.imageload;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/external/imageload/ImageLoadOption$ScaleType;", "", "<init>", "(Ljava/lang/String;I)V", "FitCenter", "CenterCrop", "None", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageLoadOption.ScaleType extends Enum {
    private static final a $ENTRIES;
    private static final ImageLoadOption.ScaleType[] $VALUES;
    public static final enum ImageLoadOption.ScaleType CenterCrop;
    public static final enum ImageLoadOption.ScaleType FitCenter;
    public static final enum ImageLoadOption.ScaleType None;

    private static final ImageLoadOption.ScaleType[] $values() [...] // Inlined contents

    static {
        ImageLoadOption.ScaleType.FitCenter = new ImageLoadOption.ScaleType("FitCenter", 0);
        ImageLoadOption.ScaleType.CenterCrop = new ImageLoadOption.ScaleType("CenterCrop", 1);
        ImageLoadOption.ScaleType.None = new ImageLoadOption.ScaleType("None", 2);
        ImageLoadOption.ScaleType[] arr_imageLoadOption$ScaleType = {ImageLoadOption.ScaleType.FitCenter, ImageLoadOption.ScaleType.CenterCrop, ImageLoadOption.ScaleType.None};
        ImageLoadOption.ScaleType.$VALUES = arr_imageLoadOption$ScaleType;
        A.checkNotNullParameter(arr_imageLoadOption$ScaleType, "entries");
        ImageLoadOption.ScaleType.$ENTRIES = new EnumEntriesList(arr_imageLoadOption$ScaleType);
    }

    private ImageLoadOption.ScaleType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ImageLoadOption.ScaleType.$ENTRIES;
    }

    public static ImageLoadOption.ScaleType valueOf(String s) {
        return (ImageLoadOption.ScaleType)Enum.valueOf(ImageLoadOption.ScaleType.class, s);
    }

    public static ImageLoadOption.ScaleType[] values() {
        return (ImageLoadOption.ScaleType[])ImageLoadOption.ScaleType.$VALUES.clone();
    }
}

