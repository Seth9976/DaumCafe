package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class f extends m {
    public f(E e0, kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, Variance variance0, boolean z, int v, o0 o00, t0 t00) {
        if(e0 != null) {
            if(m0 != null) {
                if(i0 != null) {
                    if(i1 != null) {
                        if(variance0 != null) {
                            if(o00 != null) {
                                if(t00 != null) {
                                    super(e0, m0, i0, i1, variance0, z, v, o00, t00);
                                    return;
                                }
                                f.a(6);
                                throw null;
                            }
                            f.a(5);
                            throw null;
                        }
                        f.a(4);
                        throw null;
                    }
                    f.a(3);
                    throw null;
                }
                f.a(2);
                throw null;
            }
            f.a(1);
            throw null;
        }
        f.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "containingDeclaration";
                break;
            }
            case 2: {
                arr_object[0] = "annotations";
                break;
            }
            case 3: {
                arr_object[0] = "name";
                break;
            }
            case 4: {
                arr_object[0] = "variance";
                break;
            }
            case 5: {
                arr_object[0] = "source";
                break;
            }
            case 6: {
                arr_object[0] = "supertypeLoopChecker";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        arr_object[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r
    public String toString() {
        String s = "";
        String s1 = this.isReified() ? "reified " : "";
        if(this.getVariance() != Variance.INVARIANT) {
            s = this.getVariance() + " ";
        }
        return s1 + s + this.getName();
    }
}

