package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

public class b implements a {
    public final i b;

    public b(i i0) {
        if(i0 != null) {
            super();
            this.b = i0;
            return;
        }
        b.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 ? 2 : 3)];
        arr_object[0] = v == 1 ? "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl" : "annotations";
        arr_object[1] = v == 1 ? "getAnnotations" : "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        if(v != 1) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 1 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 1 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.a
    public i getAnnotations() {
        i i0 = this.b;
        if(i0 != null) {
            return i0;
        }
        b.a(1);
        throw null;
    }
}

