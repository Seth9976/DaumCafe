package kotlin.reflect.jvm.internal.impl.renderer;

public abstract class l {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[RenderingFormat.values().length];
        try {
            arr_v[RenderingFormat.PLAIN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[RenderingFormat.HTML.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ParameterNameRenderingPolicy.values().length];
        try {
            arr_v1[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$1 = arr_v1;
    }
}

