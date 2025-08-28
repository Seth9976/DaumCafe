package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import t8.e;
import t8.h;

public final class G extends g {
    public final f d;
    public final e e;

    public G(f f0) {
        if(f0 != null) {
            super(i.Companion.getEMPTY());
            this.d = f0;
            this.e = new e(f0, null);
            return;
        }
        G.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 2: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
                break;
            }
            case 3: {
                arr_object[0] = "newOwner";
                break;
            }
            default: {
                arr_object[0] = "descriptor";
            }
        }
        switch(v) {
            case 1: {
                arr_object[1] = "getValue";
                break;
            }
            case 2: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                arr_object[2] = "copy";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 1 || v == 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 1 || v == 2 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public m getContainingDeclaration() {
        m m0 = this.d;
        if(m0 != null) {
            return m0;
        }
        G.a(2);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public h getValue() {
        h h0 = this.e;
        if(h0 != null) {
            return h0;
        }
        G.a(1);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r
    public String toString() {
        return "class " + this.d.getName() + "::this";
    }
}

