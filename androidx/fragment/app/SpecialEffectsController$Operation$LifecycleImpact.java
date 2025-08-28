package androidx.fragment.app;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact", "", "Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "<init>", "(Ljava/lang/String;I)V", "NONE", "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SpecialEffectsController.Operation.LifecycleImpact extends Enum {
    private static final SpecialEffectsController.Operation.LifecycleImpact[] $VALUES;
    public static final enum SpecialEffectsController.Operation.LifecycleImpact ADDING;
    public static final enum SpecialEffectsController.Operation.LifecycleImpact NONE;
    public static final enum SpecialEffectsController.Operation.LifecycleImpact REMOVING;

    private static final SpecialEffectsController.Operation.LifecycleImpact[] $values() [...] // Inlined contents

    static {
        SpecialEffectsController.Operation.LifecycleImpact.NONE = new SpecialEffectsController.Operation.LifecycleImpact("NONE", 0);
        SpecialEffectsController.Operation.LifecycleImpact.ADDING = new SpecialEffectsController.Operation.LifecycleImpact("ADDING", 1);
        SpecialEffectsController.Operation.LifecycleImpact.REMOVING = new SpecialEffectsController.Operation.LifecycleImpact("REMOVING", 2);
        SpecialEffectsController.Operation.LifecycleImpact.$VALUES = new SpecialEffectsController.Operation.LifecycleImpact[]{SpecialEffectsController.Operation.LifecycleImpact.NONE, SpecialEffectsController.Operation.LifecycleImpact.ADDING, SpecialEffectsController.Operation.LifecycleImpact.REMOVING};
    }

    private SpecialEffectsController.Operation.LifecycleImpact(String s, int v) {
        super(s, v);
    }

    public static SpecialEffectsController.Operation.LifecycleImpact valueOf(String s) {
        return (SpecialEffectsController.Operation.LifecycleImpact)Enum.valueOf(SpecialEffectsController.Operation.LifecycleImpact.class, s);
    }

    public static SpecialEffectsController.Operation.LifecycleImpact[] values() {
        return (SpecialEffectsController.Operation.LifecycleImpact[])SpecialEffectsController.Operation.LifecycleImpact.$VALUES.clone();
    }
}

