package coil.size;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcoil/size/Scale;", "", "(Ljava/lang/String;I)V", "FILL", "FIT", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Scale extends Enum {
    private static final a $ENTRIES;
    private static final Scale[] $VALUES;
    public static final enum Scale FILL;
    public static final enum Scale FIT;

    private static final Scale[] $values() [...] // Inlined contents

    static {
        Scale.FILL = new Scale("FILL", 0);
        Scale.FIT = new Scale("FIT", 1);
        Scale[] arr_scale = {Scale.FILL, Scale.FIT};
        Scale.$VALUES = arr_scale;
        A.checkNotNullParameter(arr_scale, "entries");
        Scale.$ENTRIES = new EnumEntriesList(arr_scale);
    }

    private Scale(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Scale.$ENTRIES;
    }

    public static Scale valueOf(String s) {
        return (Scale)Enum.valueOf(Scale.class, s);
    }

    public static Scale[] values() {
        return (Scale[])Scale.$VALUES.clone();
    }
}

