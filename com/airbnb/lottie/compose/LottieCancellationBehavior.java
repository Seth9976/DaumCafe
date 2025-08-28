package com.airbnb.lottie.compose;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/airbnb/lottie/compose/LottieCancellationBehavior;", "", "(Ljava/lang/String;I)V", "Immediately", "OnIterationFinish", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LottieCancellationBehavior extends Enum {
    private static final a $ENTRIES;
    private static final LottieCancellationBehavior[] $VALUES;
    public static final enum LottieCancellationBehavior Immediately;
    public static final enum LottieCancellationBehavior OnIterationFinish;

    private static final LottieCancellationBehavior[] $values() [...] // Inlined contents

    static {
        LottieCancellationBehavior.Immediately = new LottieCancellationBehavior("Immediately", 0);
        LottieCancellationBehavior.OnIterationFinish = new LottieCancellationBehavior("OnIterationFinish", 1);
        LottieCancellationBehavior[] arr_lottieCancellationBehavior = {LottieCancellationBehavior.Immediately, LottieCancellationBehavior.OnIterationFinish};
        LottieCancellationBehavior.$VALUES = arr_lottieCancellationBehavior;
        A.checkNotNullParameter(arr_lottieCancellationBehavior, "entries");
        LottieCancellationBehavior.$ENTRIES = new EnumEntriesList(arr_lottieCancellationBehavior);
    }

    private LottieCancellationBehavior(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LottieCancellationBehavior.$ENTRIES;
    }

    public static LottieCancellationBehavior valueOf(String s) {
        return (LottieCancellationBehavior)Enum.valueOf(LottieCancellationBehavior.class, s);
    }

    public static LottieCancellationBehavior[] values() {
        return (LottieCancellationBehavior[])LottieCancellationBehavior.$VALUES.clone();
    }
}

