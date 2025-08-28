package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class r extends b implements m {
    public final i c;

    public r(kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, i i1) {
        if(i0 != null) {
            if(i1 != null) {
                super(i0);
                this.c = i1;
                return;
            }
            r.a(1);
            throw null;
        }
        r.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.b
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 || v == 3 || v == 5 || v == 6 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "name";
                break;
            }
            case 4: {
                arr_object[0] = "descriptor";
                break;
            }
            case 2: 
            case 3: 
            case 5: 
            case 6: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "annotations";
            }
        }
        switch(v) {
            case 2: {
                arr_object[1] = "getName";
                break;
            }
            case 3: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 5: 
            case 6: {
                arr_object[1] = "toString";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
            }
        }
        if(v != 2 && v != 3) {
            switch(v) {
                case 4: {
                    arr_object[2] = "toString";
                    break;
                }
                case 5: 
                case 6: {
                    break;
                }
                default: {
                    arr_object[2] = "<init>";
                }
            }
        }
        String s = String.format((v == 2 || v == 3 || v == 5 || v == 6 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 || v == 3 || v == 5 || v == 6 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    public abstract Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    public abstract m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    public i getName() {
        i i0 = this.c;
        if(i0 != null) {
            return i0;
        }
        r.a(2);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    public m getOriginal() {
        return this;
    }

    public static String toString(m m0) {
        String s;
        if(m0 != null) {
            try {
                s = kotlin.reflect.jvm.internal.impl.renderer.i.DEBUG_TEXT.render(m0) + "[" + m0.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(m0)) + "]";
            }
            catch(Throwable unused_ex) {
                String s1 = m0.getClass().getSimpleName() + " " + m0.getName();
                if(s1 != null) {
                    return s1;
                }
                r.a(6);
                throw null;
            }
            if(s != null) {
                return s;
            }
            r.a(5);
            throw null;
        }
        r.a(4);
        throw null;
    }

    @Override
    public String toString() {
        return r.toString(this);
    }
}

