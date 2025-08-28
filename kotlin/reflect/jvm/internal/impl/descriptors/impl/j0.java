package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public abstract class j0 extends s implements B0 {
    public L f;

    public j0(m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, o0 o00) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(o00 != null) {
                        super(m0, i0, i1, o00);
                        this.f = l0;
                        return;
                    }
                    j0.a(3);
                    throw null;
                }
                j0.a(2);
                throw null;
            }
            j0.a(1);
            throw null;
        }
        j0.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s
    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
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
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getType";
                break;
            }
            case 5: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 6: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 7: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 8: {
                arr_object[1] = "getTypeParameters";
                break;
            }
            case 9: {
                arr_object[1] = "getContextReceiverParameters";
                break;
            }
            case 10: {
                arr_object[1] = "getReturnType";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract g getCompileTimeInitializer();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public List getContextReceiverParameters() {
        List list0 = Collections.emptyList();
        if(list0 != null) {
            return list0;
        }
        j0.a(9);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public k0 getDispatchReceiverParameter() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public k0 getExtensionReceiverParameter() {
        return null;
    }

    public B0 getOriginal() {
        B0 b00 = (B0)super.getOriginal();
        if(b00 != null) {
            return b00;
        }
        j0.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.B0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public Collection getOverriddenDescriptors() {
        Collection collection0 = Collections.emptySet();
        if(collection0 != null) {
            return collection0;
        }
        j0.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public L getReturnType() {
        L l0 = this.getType();
        if(l0 != null) {
            return l0;
        }
        j0.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public L getType() {
        L l0 = this.f;
        if(l0 != null) {
            return l0;
        }
        j0.a(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public List getTypeParameters() {
        List list0 = Collections.emptyList();
        if(list0 != null) {
            return list0;
        }
        j0.a(8);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public Object getUserData(a a0) {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public List getValueParameters() {
        List list0 = Collections.emptyList();
        if(list0 != null) {
            return list0;
        }
        j0.a(6);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public boolean hasSynthesizedParameterNames() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public boolean isConst() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract boolean isLateInit();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract boolean isVar();

    public void setOutType(L l0) {
        this.f = l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public abstract B0 substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    public n substitute(O0 o00) {
        return this.substitute(o00);
    }
}

