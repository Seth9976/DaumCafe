package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.storage.z;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public abstract class k0 extends j0 {
    public final boolean g;
    public z h;
    public a i;

    public k0(m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, boolean z, o0 o00) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(o00 != null) {
                        super(m0, i0, i1, l0, o00);
                        this.g = z;
                        return;
                    }
                    k0.a(3);
                    throw null;
                }
                k0.a(2);
                throw null;
            }
            k0.a(1);
            throw null;
        }
        k0.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: {
                arr_object[0] = "name";
                break;
            }
            case 3: {
                arr_object[0] = "source";
                break;
            }
            case 4: 
            case 5: {
                arr_object[0] = "compileTimeInitializerFactory";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        switch(v) {
            case 4: {
                arr_object[2] = "setCompileTimeInitializerFactory";
                break;
            }
            case 5: {
                arr_object[2] = "setCompileTimeInitializer";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public abstract Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public g getCompileTimeInitializer() {
        return this.h == null ? null : ((g)this.h.invoke());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public abstract G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public abstract boolean isLateInit();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public boolean isVar() {
        return this.g;
    }

    public void setCompileTimeInitializer(z z0, a a0) {
        if(a0 != null) {
            this.i = a0;
            if(z0 == null) {
                z0 = (z)a0.invoke();
            }
            this.h = z0;
            return;
        }
        k0.a(5);
        throw null;
    }

    public void setCompileTimeInitializerFactory(a a0) {
        if(a0 != null) {
            this.setCompileTimeInitializer(null, a0);
            return;
        }
        k0.a(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public abstract B0 substitute(O0 arg1);
}

