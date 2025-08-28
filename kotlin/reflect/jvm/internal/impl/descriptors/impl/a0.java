package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.k;
import t8.h;

public final class a0 extends g {
    public final m d;
    public final h e;

    public a0(m m0, h h0, i i0) {
        if(m0 != null) {
            if(h0 != null) {
                if(i0 != null) {
                    this(m0, h0, i0, k.THIS);
                    return;
                }
                a0.a(2);
                throw null;
            }
            a0.a(1);
            throw null;
        }
        a0.a(0);
        throw null;
    }

    public a0(m m0, h h0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1) {
        if(m0 != null) {
            if(h0 != null) {
                if(i0 != null) {
                    if(i1 != null) {
                        super(i0, i1);
                        this.d = m0;
                        this.e = h0;
                        return;
                    }
                    a0.a(6);
                    throw null;
                }
                a0.a(5);
                throw null;
            }
            a0.a(4);
            throw null;
        }
        a0.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 7 || v == 8 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 4: {
                arr_object[0] = "value";
                break;
            }
            case 2: 
            case 5: {
                arr_object[0] = "annotations";
                break;
            }
            case 6: {
                arr_object[0] = "name";
                break;
            }
            case 7: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 9: {
                arr_object[0] = "newOwner";
                break;
            }
            case 10: {
                arr_object[0] = "outType";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 7: {
                arr_object[1] = "getValue";
                break;
            }
            case 8: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
            }
        }
        switch(v) {
            case 7: 
            case 8: {
                break;
            }
            case 9: {
                arr_object[2] = "copy";
                break;
            }
            case 10: {
                arr_object[2] = "setOutType";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 7 || v == 8 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 7 || v == 8 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public m getContainingDeclaration() {
        m m0 = this.d;
        if(m0 != null) {
            return m0;
        }
        a0.a(8);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.g
    public h getValue() {
        h h0 = this.e;
        if(h0 != null) {
            return h0;
        }
        a0.a(7);
        throw null;
    }
}

