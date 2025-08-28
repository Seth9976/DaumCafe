package coil.decode;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcoil/decode/ExifOrientationPolicy;", "", "(Ljava/lang/String;I)V", "IGNORE", "RESPECT_PERFORMANCE", "RESPECT_ALL", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ExifOrientationPolicy extends Enum {
    private static final a $ENTRIES;
    private static final ExifOrientationPolicy[] $VALUES;
    public static final enum ExifOrientationPolicy IGNORE;
    public static final enum ExifOrientationPolicy RESPECT_ALL;
    public static final enum ExifOrientationPolicy RESPECT_PERFORMANCE;

    private static final ExifOrientationPolicy[] $values() [...] // Inlined contents

    static {
        ExifOrientationPolicy.IGNORE = new ExifOrientationPolicy("IGNORE", 0);
        ExifOrientationPolicy.RESPECT_PERFORMANCE = new ExifOrientationPolicy("RESPECT_PERFORMANCE", 1);
        ExifOrientationPolicy.RESPECT_ALL = new ExifOrientationPolicy("RESPECT_ALL", 2);
        ExifOrientationPolicy[] arr_exifOrientationPolicy = {ExifOrientationPolicy.IGNORE, ExifOrientationPolicy.RESPECT_PERFORMANCE, ExifOrientationPolicy.RESPECT_ALL};
        ExifOrientationPolicy.$VALUES = arr_exifOrientationPolicy;
        A.checkNotNullParameter(arr_exifOrientationPolicy, "entries");
        ExifOrientationPolicy.$ENTRIES = new EnumEntriesList(arr_exifOrientationPolicy);
    }

    private ExifOrientationPolicy(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ExifOrientationPolicy.$ENTRIES;
    }

    public static ExifOrientationPolicy valueOf(String s) {
        return (ExifOrientationPolicy)Enum.valueOf(ExifOrientationPolicy.class, s);
    }

    public static ExifOrientationPolicy[] values() {
        return (ExifOrientationPolicy[])ExifOrientationPolicy.$VALUES.clone();
    }
}

