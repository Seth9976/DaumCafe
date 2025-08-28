package coil.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcoil/transform/PixelOpacity;", "", "(Ljava/lang/String;I)V", "UNCHANGED", "TRANSLUCENT", "OPAQUE", "coil-gif_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PixelOpacity extends Enum {
    private static final a $ENTRIES;
    private static final PixelOpacity[] $VALUES;
    public static final enum PixelOpacity OPAQUE;
    public static final enum PixelOpacity TRANSLUCENT;
    public static final enum PixelOpacity UNCHANGED;

    private static final PixelOpacity[] $values() [...] // Inlined contents

    static {
        PixelOpacity.UNCHANGED = new PixelOpacity("UNCHANGED", 0);
        PixelOpacity.TRANSLUCENT = new PixelOpacity("TRANSLUCENT", 1);
        PixelOpacity.OPAQUE = new PixelOpacity("OPAQUE", 2);
        PixelOpacity[] arr_pixelOpacity = {PixelOpacity.UNCHANGED, PixelOpacity.TRANSLUCENT, PixelOpacity.OPAQUE};
        PixelOpacity.$VALUES = arr_pixelOpacity;
        A.checkNotNullParameter(arr_pixelOpacity, "entries");
        PixelOpacity.$ENTRIES = new EnumEntriesList(arr_pixelOpacity);
    }

    private PixelOpacity(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PixelOpacity.$ENTRIES;
    }

    public static PixelOpacity valueOf(String s) {
        return (PixelOpacity)Enum.valueOf(PixelOpacity.class, s);
    }

    public static PixelOpacity[] values() {
        return (PixelOpacity[])PixelOpacity.$VALUES.clone();
    }
}

