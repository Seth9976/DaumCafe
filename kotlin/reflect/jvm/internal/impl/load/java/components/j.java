package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class j {
    public final L a;
    public final L b;
    public final List c;
    public final List d;
    public final List e;
    public final boolean f;

    public j(L l0, L l1, List list0, List list1, List list2, boolean z) {
        if(l0 != null) {
            if(list0 != null) {
                if(list1 != null) {
                    if(list2 != null) {
                        super();
                        this.a = l0;
                        this.b = l1;
                        this.c = list0;
                        this.d = list1;
                        this.e = list2;
                        this.f = z;
                        return;
                    }
                    j.a(3);
                    throw null;
                }
                j.a(2);
                throw null;
            }
            j.a(1);
            throw null;
        }
        j.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 4 || v == 5 || v == 6 || v == 7 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "valueParameters";
                break;
            }
            case 2: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 3: {
                arr_object[0] = "signatureErrors";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                break;
            }
            default: {
                arr_object[0] = "returnType";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getReturnType";
                break;
            }
            case 5: {
                arr_object[1] = "getValueParameters";
                break;
            }
            case 6: {
                arr_object[1] = "getTypeParameters";
                break;
            }
            case 7: {
                arr_object[1] = "getErrors";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            }
        }
        if(v != 4 && v != 5 && v != 6 && v != 7) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 4 || v == 5 || v == 6 || v == 7 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 4 || v == 5 || v == 6 || v == 7 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public List getErrors() {
        List list0 = this.e;
        if(list0 != null) {
            return list0;
        }
        j.a(7);
        throw null;
    }

    public L getReceiverType() {
        return this.b;
    }

    public L getReturnType() {
        L l0 = this.a;
        if(l0 != null) {
            return l0;
        }
        j.a(4);
        throw null;
    }

    public List getTypeParameters() {
        List list0 = this.d;
        if(list0 != null) {
            return list0;
        }
        j.a(6);
        throw null;
    }

    public List getValueParameters() {
        List list0 = this.c;
        if(list0 != null) {
            return list0;
        }
        j.a(5);
        throw null;
    }

    public boolean hasStableParameterNames() {
        return this.f;
    }
}

