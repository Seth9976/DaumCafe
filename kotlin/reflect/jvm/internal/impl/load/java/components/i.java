package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.r;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class i implements k {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "owner";
                break;
            }
            case 2: {
                arr_object[0] = "returnType";
                break;
            }
            case 3: {
                arr_object[0] = "valueParameters";
                break;
            }
            case 4: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 5: {
                arr_object[0] = "descriptor";
                break;
            }
            case 6: {
                arr_object[0] = "signatureErrors";
                break;
            }
            default: {
                arr_object[0] = "method";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        arr_object[2] = v == 5 || v == 6 ? "reportSignatureErrors" : "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.k
    public void reportSignatureErrors(c c0, List list0) {
        if(c0 != null) {
            if(list0 != null) {
                throw new UnsupportedOperationException("Should not be called");
            }
            i.a(6);
            throw null;
        }
        i.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.k
    public j resolvePropagatedSignature(r r0, f f0, L l0, L l1, List list0, List list1) {
        if(r0 != null) {
            if(f0 != null) {
                if(l0 != null) {
                    if(list0 != null) {
                        if(list1 != null) {
                            return new j(l0, l1, list0, list1, Collections.emptyList(), false);
                        }
                        i.a(4);
                        throw null;
                    }
                    i.a(3);
                    throw null;
                }
                i.a(2);
                throw null;
            }
            i.a(1);
            throw null;
        }
        i.a(0);
        throw null;
    }
}

