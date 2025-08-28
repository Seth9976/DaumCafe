package t8;

import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class d extends a implements g {
    public final b b;

    public d(b b0, L l0, h h0) {
        if(b0 != null) {
            if(l0 != null) {
                super(l0, h0);
                this.b = b0;
                return;
            }
            d.a(1);
            throw null;
        }
        d.a(0);
        throw null;
    }

    @Override  // t8.a
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "receiverType";
                break;
            }
            case 2: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
                break;
            }
            case 3: {
                arr_object[0] = "newType";
                break;
            }
            default: {
                arr_object[0] = "callableDescriptor";
            }
        }
        arr_object[1] = v == 2 ? "getDeclarationDescriptor" : "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        if(v != 2) {
            arr_object[2] = v == 3 ? "replaceType" : "<init>";
        }
        String s = String.format((v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override
    public String toString() {
        return this.getType() + ": Ext {" + this.b + "}";
    }
}

