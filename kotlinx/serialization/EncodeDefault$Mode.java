package kotlinx.serialization;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"kotlinx/serialization/EncodeDefault$Mode", "", "Lkotlinx/serialization/EncodeDefault$Mode;", "<init>", "(Ljava/lang/String;I)V", "ALWAYS", "NEVER", "kotlinx-serialization-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EncodeDefault.Mode extends Enum {
    private static final a $ENTRIES;
    private static final EncodeDefault.Mode[] $VALUES;
    public static final enum EncodeDefault.Mode ALWAYS;
    public static final enum EncodeDefault.Mode NEVER;

    private static final EncodeDefault.Mode[] $values() [...] // Inlined contents

    static {
        EncodeDefault.Mode.ALWAYS = new EncodeDefault.Mode("ALWAYS", 0);
        EncodeDefault.Mode.NEVER = new EncodeDefault.Mode("NEVER", 1);
        EncodeDefault.Mode[] arr_encodeDefault$Mode = {EncodeDefault.Mode.ALWAYS, EncodeDefault.Mode.NEVER};
        EncodeDefault.Mode.$VALUES = arr_encodeDefault$Mode;
        A.checkNotNullParameter(arr_encodeDefault$Mode, "entries");
        EncodeDefault.Mode.$ENTRIES = new EnumEntriesList(arr_encodeDefault$Mode);
    }

    private EncodeDefault.Mode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return EncodeDefault.Mode.$ENTRIES;
    }

    public static EncodeDefault.Mode valueOf(String s) {
        return (EncodeDefault.Mode)Enum.valueOf(EncodeDefault.Mode.class, s);
    }

    public static EncodeDefault.Mode[] values() {
        return (EncodeDefault.Mode[])EncodeDefault.Mode.$VALUES.clone();
    }
}

