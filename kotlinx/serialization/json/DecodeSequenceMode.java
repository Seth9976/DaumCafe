package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/json/DecodeSequenceMode;", "", "(Ljava/lang/String;I)V", "WHITESPACE_SEPARATED", "ARRAY_WRAPPED", "AUTO_DETECT", "kotlinx-serialization-json"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DecodeSequenceMode extends Enum {
    private static final a $ENTRIES;
    private static final DecodeSequenceMode[] $VALUES;
    public static final enum DecodeSequenceMode ARRAY_WRAPPED;
    public static final enum DecodeSequenceMode AUTO_DETECT;
    public static final enum DecodeSequenceMode WHITESPACE_SEPARATED;

    private static final DecodeSequenceMode[] $values() [...] // Inlined contents

    static {
        DecodeSequenceMode.WHITESPACE_SEPARATED = new DecodeSequenceMode("WHITESPACE_SEPARATED", 0);
        DecodeSequenceMode.ARRAY_WRAPPED = new DecodeSequenceMode("ARRAY_WRAPPED", 1);
        DecodeSequenceMode.AUTO_DETECT = new DecodeSequenceMode("AUTO_DETECT", 2);
        DecodeSequenceMode[] arr_decodeSequenceMode = {DecodeSequenceMode.WHITESPACE_SEPARATED, DecodeSequenceMode.ARRAY_WRAPPED, DecodeSequenceMode.AUTO_DETECT};
        DecodeSequenceMode.$VALUES = arr_decodeSequenceMode;
        A.checkNotNullParameter(arr_decodeSequenceMode, "entries");
        DecodeSequenceMode.$ENTRIES = new EnumEntriesList(arr_decodeSequenceMode);
    }

    private DecodeSequenceMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DecodeSequenceMode.$ENTRIES;
    }

    public static DecodeSequenceMode valueOf(String s) {
        return (DecodeSequenceMode)Enum.valueOf(DecodeSequenceMode.class, s);
    }

    public static DecodeSequenceMode[] values() {
        return (DecodeSequenceMode[])DecodeSequenceMode.$VALUES.clone();
    }
}

