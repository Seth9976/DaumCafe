package androidx.glance.appwidget.action;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ActionTrampolineType.values().length];
        try {
            arr_v[ActionTrampolineType.ACTIVITY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ActionTrampolineType.BROADCAST.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ActionTrampolineType.CALLBACK.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ActionTrampolineType.SERVICE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ActionTrampolineType.FOREGROUND_SERVICE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

