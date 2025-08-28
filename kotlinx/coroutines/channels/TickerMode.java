package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/channels/TickerMode;", "", "(Ljava/lang/String;I)V", "FIXED_PERIOD", "FIXED_DELAY", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TickerMode extends Enum {
    private static final a $ENTRIES;
    private static final TickerMode[] $VALUES;
    public static final enum TickerMode FIXED_DELAY;
    public static final enum TickerMode FIXED_PERIOD;

    private static final TickerMode[] $values() [...] // Inlined contents

    static {
        TickerMode.FIXED_PERIOD = new TickerMode("FIXED_PERIOD", 0);
        TickerMode.FIXED_DELAY = new TickerMode("FIXED_DELAY", 1);
        TickerMode[] arr_tickerMode = {TickerMode.FIXED_PERIOD, TickerMode.FIXED_DELAY};
        TickerMode.$VALUES = arr_tickerMode;
        A.checkNotNullParameter(arr_tickerMode, "entries");
        TickerMode.$ENTRIES = new EnumEntriesList(arr_tickerMode);
    }

    private TickerMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TickerMode.$ENTRIES;
    }

    public static TickerMode valueOf(String s) {
        return (TickerMode)Enum.valueOf(TickerMode.class, s);
    }

    public static TickerMode[] values() {
        return (TickerMode[])TickerMode.$VALUES.clone();
    }
}

