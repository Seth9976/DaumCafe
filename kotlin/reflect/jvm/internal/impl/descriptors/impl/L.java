package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import v8.i;

public final class l extends AbstractTypeConstructor {
    public final t0 c;
    public final m d;

    public l(m m0, E e0, t0 t00) {
        if(e0 != null) {
            this.d = m0;
            super(e0);
            this.c = t00;
            return;
        }
        l.h(0);
        throw null;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public final boolean a(h h0) {
        return h0 instanceof v0 && DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent(this.d, ((v0)h0), true);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final Collection b() {
        Collection collection0 = this.d.c();
        if(collection0 != null) {
            return collection0;
        }
        l.h(1);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final L c() {
        return i.createErrorType(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final t0 e() {
        t0 t00 = this.c;
        if(t00 != null) {
            return t00;
        }
        l.h(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final List f(List list0) {
        if(list0 != null) {
            List list1 = this.d.b(list0);
            if(list1 != null) {
                return list1;
            }
            l.h(8);
            throw null;
        }
        l.h(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final void g(L l0) {
        if(l0 != null) {
            this.d.reportSupertypeLoopError(l0);
            return;
        }
        l.h(6);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public n getBuiltIns() {
        n n0 = DescriptorUtilsKt.getBuiltIns(this.d);
        if(n0 != null) {
            return n0;
        }
        l.h(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public h getDeclarationDescriptor() {
        h h0 = this.d;
        if(h0 != null) {
            return h0;
        }
        l.h(3);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public List getParameters() {
        List list0 = Collections.emptyList();
        if(list0 != null) {
            return list0;
        }
        l.h(2);
        throw null;
    }

    public static void h(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 6: {
                arr_object[0] = "type";
                break;
            }
            case 7: {
                arr_object[0] = "supertypes";
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            }
            case 9: {
                arr_object[0] = "classifier";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 1: {
                arr_object[1] = "computeSupertypes";
                break;
            }
            case 2: {
                arr_object[1] = "getParameters";
                break;
            }
            case 3: {
                arr_object[1] = "getDeclarationDescriptor";
                break;
            }
            case 4: {
                arr_object[1] = "getBuiltIns";
                break;
            }
            case 5: {
                arr_object[1] = "getSupertypeLoopChecker";
                break;
            }
            case 8: {
                arr_object[1] = "processSupertypesWithoutCycles";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            }
        }
        switch(v) {
            case 6: {
                arr_object[2] = "reportSupertypeLoopError";
                break;
            }
            case 7: {
                arr_object[2] = "processSupertypesWithoutCycles";
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                break;
            }
            case 9: {
                arr_object[2] = "isSameClassifier";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 8: {
                illegalStateException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalStateException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public boolean isDenotable() {
        return true;
    }

    @Override
    public String toString() {
        return this.d.getName().toString();
    }
}

