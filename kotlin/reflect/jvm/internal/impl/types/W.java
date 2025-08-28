package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public abstract class w {
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 4 ? 2 : 3)];
        switch(v) {
            case 4: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            }
            case 1: 
            case 6: {
                arr_object[0] = "originalSubstitution";
                break;
            }
            case 2: 
            case 7: {
                arr_object[0] = "newContainingDeclaration";
                break;
            }
            case 3: 
            case 8: {
                arr_object[0] = "result";
                break;
            }
            default: {
                arr_object[0] = "typeParameters";
            }
        }
        arr_object[1] = v == 4 ? "substituteTypeParameters" : "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        if(v != 4) {
            arr_object[2] = "substituteTypeParameters";
        }
        String s = String.format((v == 4 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 4 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    public static O0 substituteTypeParameters(List list0, K0 k00, m m0, List list1) {
        if(list0 != null) {
            if(k00 != null) {
                if(m0 != null) {
                    if(list1 != null) {
                        O0 o00 = w.substituteTypeParameters(list0, k00, m0, list1, null);
                        if(o00 == null) {
                            throw new AssertionError("Substitution failed");
                        }
                        return o00;
                    }
                    w.a(3);
                    throw null;
                }
                w.a(2);
                throw null;
            }
            w.a(1);
            throw null;
        }
        w.a(0);
        throw null;
    }

    public static O0 substituteTypeParameters(List list0, K0 k00, m m0, List list1, boolean[] arr_z) {
        if(list0 != null) {
            if(k00 != null) {
                if(m0 != null) {
                    if(list1 != null) {
                        HashMap hashMap0 = new HashMap();
                        HashMap hashMap1 = new HashMap();
                        int v = 0;
                        for(Object object0: list0) {
                            i i0 = ((v0)object0).getAnnotations();
                            boolean z = ((v0)object0).isReified();
                            Variance variance0 = ((v0)object0).getVariance();
                            kotlin.reflect.jvm.internal.impl.name.i i1 = ((v0)object0).getName();
                            E e0 = ((v0)object0).getStorageManager();
                            g0 g00 = g0.createForFurtherModification(m0, i0, z, variance0, i1, v, o0.NO_SOURCE, e0);
                            hashMap0.put(((v0)object0).getTypeConstructor(), new G0(g00.getDefaultType()));
                            hashMap1.put(((v0)object0), g00);
                            list1.add(g00);
                            ++v;
                        }
                        A0 a00 = A0.createByConstructorsMap(hashMap0);
                        O0 o00 = O0.createChainedSubstitutor(k00, a00);
                        O0 o01 = O0.createChainedSubstitutor(k00.replaceWithNonApproximating(), a00);
                        for(Object object1: list0) {
                            g0 g01 = (g0)hashMap1.get(((v0)object1));
                            for(Object object2: ((v0)object1).getUpperBounds()) {
                                h h0 = ((L)object2).getConstructor().getDeclarationDescriptor();
                                L l0 = (!(h0 instanceof v0) || !TypeUtilsKt.hasTypeParameterRecursiveBounds(((v0)h0)) ? o01 : o00).substitute(((L)object2), Variance.OUT_VARIANCE);
                                if(l0 == null) {
                                    return null;
                                }
                                if(l0 != ((L)object2) && arr_z != null) {
                                    arr_z[0] = true;
                                }
                                g01.addUpperBound(l0);
                            }
                            g01.setInitialized();
                        }
                        return o00;
                    }
                    w.a(8);
                    throw null;
                }
                w.a(7);
                throw null;
            }
            w.a(6);
            throw null;
        }
        w.a(5);
        throw null;
    }
}

