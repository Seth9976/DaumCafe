package net.daum.android.cafe.external.imageload;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/external/imageload/ImageLoadOption$CacheType;", "", "<init>", "(Ljava/lang/String;I)V", "Automatic", "All", "Data", "Resource", "None", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageLoadOption.CacheType extends Enum {
    private static final a $ENTRIES;
    private static final ImageLoadOption.CacheType[] $VALUES;
    public static final enum ImageLoadOption.CacheType All;
    public static final enum ImageLoadOption.CacheType Automatic;
    public static final enum ImageLoadOption.CacheType Data;
    public static final enum ImageLoadOption.CacheType None;
    public static final enum ImageLoadOption.CacheType Resource;

    private static final ImageLoadOption.CacheType[] $values() [...] // Inlined contents

    static {
        ImageLoadOption.CacheType.Automatic = new ImageLoadOption.CacheType("Automatic", 0);
        ImageLoadOption.CacheType.All = new ImageLoadOption.CacheType("All", 1);
        ImageLoadOption.CacheType.Data = new ImageLoadOption.CacheType("Data", 2);
        ImageLoadOption.CacheType.Resource = new ImageLoadOption.CacheType("Resource", 3);
        ImageLoadOption.CacheType.None = new ImageLoadOption.CacheType("None", 4);
        ImageLoadOption.CacheType[] arr_imageLoadOption$CacheType = {ImageLoadOption.CacheType.Automatic, ImageLoadOption.CacheType.All, ImageLoadOption.CacheType.Data, ImageLoadOption.CacheType.Resource, ImageLoadOption.CacheType.None};
        ImageLoadOption.CacheType.$VALUES = arr_imageLoadOption$CacheType;
        A.checkNotNullParameter(arr_imageLoadOption$CacheType, "entries");
        ImageLoadOption.CacheType.$ENTRIES = new EnumEntriesList(arr_imageLoadOption$CacheType);
    }

    private ImageLoadOption.CacheType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ImageLoadOption.CacheType.$ENTRIES;
    }

    public static ImageLoadOption.CacheType valueOf(String s) {
        return (ImageLoadOption.CacheType)Enum.valueOf(ImageLoadOption.CacheType.class, s);
    }

    public static ImageLoadOption.CacheType[] values() {
        return (ImageLoadOption.CacheType[])ImageLoadOption.CacheType.$VALUES.clone();
    }
}

