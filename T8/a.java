package t8;

import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class a implements h {
    public final L a;

    public a(L l0, h h0) {
        if(l0 != null) {
            super();
            this.a = l0;
            return;
        }
        a.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 ? 2 : 3)];
        arr_object[0] = v == 1 || v == 2 ? "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue" : "receiverType";
        switch(v) {
            case 1: {
                arr_object[1] = "getType";
                break;
            }
            case 2: {
                arr_object[1] = "getOriginal";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
            }
        }
        if(v != 1 && v != 2) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 1 || v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 1 || v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // t8.h
    public L getType() {
        L l0 = this.a;
        if(l0 != null) {
            return l0;
        }
        a.a(1);
        throw null;
    }
}

