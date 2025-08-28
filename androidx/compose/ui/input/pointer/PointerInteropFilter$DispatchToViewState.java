package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState", "", "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Dispatching", "NotDispatching", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class PointerInteropFilter.DispatchToViewState extends Enum {
    private static final PointerInteropFilter.DispatchToViewState[] $VALUES;
    public static final enum PointerInteropFilter.DispatchToViewState Dispatching;
    public static final enum PointerInteropFilter.DispatchToViewState NotDispatching;
    public static final enum PointerInteropFilter.DispatchToViewState Unknown;

    private static final PointerInteropFilter.DispatchToViewState[] $values() [...] // Inlined contents

    static {
        PointerInteropFilter.DispatchToViewState.Unknown = new PointerInteropFilter.DispatchToViewState("Unknown", 0);
        PointerInteropFilter.DispatchToViewState.Dispatching = new PointerInteropFilter.DispatchToViewState("Dispatching", 1);
        PointerInteropFilter.DispatchToViewState.NotDispatching = new PointerInteropFilter.DispatchToViewState("NotDispatching", 2);
        PointerInteropFilter.DispatchToViewState.$VALUES = new PointerInteropFilter.DispatchToViewState[]{PointerInteropFilter.DispatchToViewState.Unknown, PointerInteropFilter.DispatchToViewState.Dispatching, PointerInteropFilter.DispatchToViewState.NotDispatching};
    }

    private PointerInteropFilter.DispatchToViewState(String s, int v) {
        super(s, v);
    }

    public static PointerInteropFilter.DispatchToViewState valueOf(String s) {
        return (PointerInteropFilter.DispatchToViewState)Enum.valueOf(PointerInteropFilter.DispatchToViewState.class, s);
    }

    public static PointerInteropFilter.DispatchToViewState[] values() {
        return (PointerInteropFilter.DispatchToViewState[])PointerInteropFilter.DispatchToViewState.$VALUES.clone();
    }
}

