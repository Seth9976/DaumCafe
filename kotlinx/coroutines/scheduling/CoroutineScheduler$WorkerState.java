package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState", "", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CoroutineScheduler.WorkerState extends Enum {
    private static final a $ENTRIES;
    private static final CoroutineScheduler.WorkerState[] $VALUES;
    public static final enum CoroutineScheduler.WorkerState BLOCKING;
    public static final enum CoroutineScheduler.WorkerState CPU_ACQUIRED;
    public static final enum CoroutineScheduler.WorkerState DORMANT;
    public static final enum CoroutineScheduler.WorkerState PARKING;
    public static final enum CoroutineScheduler.WorkerState TERMINATED;

    private static final CoroutineScheduler.WorkerState[] $values() [...] // Inlined contents

    static {
        CoroutineScheduler.WorkerState.CPU_ACQUIRED = new CoroutineScheduler.WorkerState("CPU_ACQUIRED", 0);
        CoroutineScheduler.WorkerState.BLOCKING = new CoroutineScheduler.WorkerState("BLOCKING", 1);
        CoroutineScheduler.WorkerState.PARKING = new CoroutineScheduler.WorkerState("PARKING", 2);
        CoroutineScheduler.WorkerState.DORMANT = new CoroutineScheduler.WorkerState("DORMANT", 3);
        CoroutineScheduler.WorkerState.TERMINATED = new CoroutineScheduler.WorkerState("TERMINATED", 4);
        CoroutineScheduler.WorkerState[] arr_coroutineScheduler$WorkerState = {CoroutineScheduler.WorkerState.CPU_ACQUIRED, CoroutineScheduler.WorkerState.BLOCKING, CoroutineScheduler.WorkerState.PARKING, CoroutineScheduler.WorkerState.DORMANT, CoroutineScheduler.WorkerState.TERMINATED};
        CoroutineScheduler.WorkerState.$VALUES = arr_coroutineScheduler$WorkerState;
        A.checkNotNullParameter(arr_coroutineScheduler$WorkerState, "entries");
        CoroutineScheduler.WorkerState.$ENTRIES = new EnumEntriesList(arr_coroutineScheduler$WorkerState);
    }

    private CoroutineScheduler.WorkerState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CoroutineScheduler.WorkerState.$ENTRIES;
    }

    public static CoroutineScheduler.WorkerState valueOf(String s) {
        return (CoroutineScheduler.WorkerState)Enum.valueOf(CoroutineScheduler.WorkerState.class, s);
    }

    public static CoroutineScheduler.WorkerState[] values() {
        return (CoroutineScheduler.WorkerState[])CoroutineScheduler.WorkerState.$VALUES.clone();
    }
}

