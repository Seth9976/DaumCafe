package kotlinx.coroutines;

import G8.b;
import U7.p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.h;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\r\u001A\u00020\f\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\"\u0010\t\u001A\u001E\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\n\u001A\u00028\u00002\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\u0002¢\u0006\u0004\b\r\u0010\u000ER\u001A\u0010\u0010\u001A\u00020\u000F8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0010\u0010\u0011j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/CoroutineStart;", "", "<init>", "(Ljava/lang/String;I)V", "R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "block", "receiver", "completion", "Lkotlin/L;", "invoke", "(LU7/p;Ljava/lang/Object;Lkotlin/coroutines/d;)V", "", "isLazy", "()Z", "isLazy$annotations", "()V", "DEFAULT", "LAZY", "ATOMIC", "UNDISPATCHED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CoroutineStart extends Enum {
    private static final a $ENTRIES;
    private static final CoroutineStart[] $VALUES;
    public static final enum CoroutineStart ATOMIC;
    public static final enum CoroutineStart DEFAULT;
    public static final enum CoroutineStart LAZY;
    public static final enum CoroutineStart UNDISPATCHED;

    private static final CoroutineStart[] $values() [...] // Inlined contents

    static {
        CoroutineStart.DEFAULT = new CoroutineStart("DEFAULT", 0);
        CoroutineStart.LAZY = new CoroutineStart("LAZY", 1);
        CoroutineStart.ATOMIC = new CoroutineStart("ATOMIC", 2);
        CoroutineStart.UNDISPATCHED = new CoroutineStart("UNDISPATCHED", 3);
        CoroutineStart[] arr_coroutineStart = {CoroutineStart.DEFAULT, CoroutineStart.LAZY, CoroutineStart.ATOMIC, CoroutineStart.UNDISPATCHED};
        CoroutineStart.$VALUES = arr_coroutineStart;
        A.checkNotNullParameter(arr_coroutineStart, "entries");
        CoroutineStart.$ENTRIES = new EnumEntriesList(arr_coroutineStart);
    }

    private CoroutineStart(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CoroutineStart.$ENTRIES;
    }

    public final void invoke(p p0, Object object0, d d0) {
        switch(X.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                G8.a.startCoroutineCancellable$default(p0, object0, d0, null, 4, null);
                break;
            }
            case 2: {
                h.startCoroutine(p0, object0, d0);
                return;
            }
            case 3: {
                b.startCoroutineUndispatched(p0, object0, d0);
                return;
            }
            case 4: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final boolean isLazy() {
        return this == CoroutineStart.LAZY;
    }

    public static void isLazy$annotations() {
    }

    public static CoroutineStart valueOf(String s) {
        return (CoroutineStart)Enum.valueOf(CoroutineStart.class, s);
    }

    public static CoroutineStart[] values() {
        return (CoroutineStart[])CoroutineStart.$VALUES.clone();
    }
}

