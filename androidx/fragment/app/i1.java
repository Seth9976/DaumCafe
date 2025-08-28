package androidx.fragment.app;

public abstract class i1 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SpecialEffectsController.Operation.LifecycleImpact.values().length];
        try {
            arr_v[SpecialEffectsController.Operation.LifecycleImpact.ADDING.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SpecialEffectsController.Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SpecialEffectsController.Operation.LifecycleImpact.NONE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i1.$EnumSwitchMapping$0 = arr_v;
    }
}

