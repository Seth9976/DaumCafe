package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.l;
import i8.n;
import i8.q;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class g implements h {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "member";
                break;
            }
            case 3: {
                arr_object[0] = "element";
                break;
            }
            case 5: {
                arr_object[0] = "field";
                break;
            }
            case 7: {
                arr_object[0] = "javaClass";
                break;
            }
            case 2: 
            case 4: 
            case 6: 
            case 8: {
                arr_object[0] = "descriptor";
                break;
            }
            default: {
                arr_object[0] = "fqName";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "recordMethod";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "recordConstructor";
                break;
            }
            case 5: 
            case 6: {
                arr_object[2] = "recordField";
                break;
            }
            case 7: 
            case 8: {
                arr_object[2] = "recordClass";
                break;
            }
            default: {
                arr_object[2] = "getClassResolvedFromSource";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.h
    public f getClassResolvedFromSource(d d0) {
        if(d0 != null) {
            return null;
        }
        g.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.h
    public void recordClass(i8.g g0, f f0) {
        if(g0 != null) {
            if(f0 != null) {
                return;
            }
            g.a(8);
            throw null;
        }
        g.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.h
    public void recordConstructor(l l0, kotlin.reflect.jvm.internal.impl.descriptors.l l1) {
        if(l0 != null) {
            if(l1 != null) {
                return;
            }
            g.a(4);
            throw null;
        }
        g.a(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.h
    public void recordField(n n0, h0 h00) {
        if(n0 != null) {
            if(h00 != null) {
                return;
            }
            g.a(6);
            throw null;
        }
        g.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.h
    public void recordMethod(q q0, m0 m00) {
        if(q0 != null) {
            if(m00 != null) {
                return;
            }
            g.a(2);
            throw null;
        }
        g.a(1);
        throw null;
    }
}

