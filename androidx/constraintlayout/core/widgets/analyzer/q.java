package androidx.constraintlayout.core.widgets.analyzer;

public abstract class q {
    public static final int[] a;

    static {
        int[] arr_v = new int[WidgetRun.RunType.values().length];
        q.a = arr_v;
        try {
            arr_v[WidgetRun.RunType.START.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            q.a[WidgetRun.RunType.END.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            q.a[WidgetRun.RunType.CENTER.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

