package kotlin.reflect.jvm.internal.impl.load.java;

import d8.a;
import d8.b;
import d8.c;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.resolve.f;
import t8.h;

public abstract class u {
    public static final G PACKAGE_VISIBILITY;
    public static final G PROTECTED_AND_PACKAGE;
    public static final G PROTECTED_STATIC_VISIBILITY;
    public static final HashMap a;

    static {
        r r0 = new r(a.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        u.PACKAGE_VISIBILITY = r0;
        s s0 = new s(c.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        u.PROTECTED_STATIC_VISIBILITY = s0;
        t t0 = new t(b.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        u.PROTECTED_AND_PACKAGE = t0;
        HashMap hashMap0 = new HashMap();
        u.a = hashMap0;
        hashMap0.put(r0.getDelegate(), r0);
        hashMap0.put(s0.getDelegate(), s0);
        hashMap0.put(t0.getDelegate(), t0);
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 5 || v == 6 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "from";
                break;
            }
            case 2: {
                arr_object[0] = "first";
                break;
            }
            case 3: {
                arr_object[0] = "second";
                break;
            }
            case 4: {
                arr_object[0] = "visibility";
                break;
            }
            case 5: 
            case 6: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            }
            default: {
                arr_object[0] = "what";
            }
        }
        arr_object[1] = v == 5 || v == 6 ? "toDescriptorVisibility" : "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        if(v == 2 || v == 3) {
            arr_object[2] = "areInSamePackage";
        }
        else {
            switch(v) {
                case 4: {
                    arr_object[2] = "toDescriptorVisibility";
                    break;
                }
                case 5: 
                case 6: {
                    break;
                }
                default: {
                    arr_object[2] = "isVisibleForProtectedAndPackage";
                }
            }
        }
        String s = String.format((v == 5 || v == 6 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 5 || v == 6 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static boolean b(h h0, q q0, m m0) {
        if(q0 != null) {
            if(m0 != null) {
                return u.c(f.unwrapFakeOverrideToAnyDeclaration(q0), m0) ? true : F.PROTECTED.isVisible(h0, q0, m0, false);
            }
            u.a(1);
            throw null;
        }
        u.a(0);
        throw null;
    }

    public static boolean c(q q0, m m0) {
        if(q0 != null) {
            if(m0 != null) {
                Z z0 = (Z)f.getParentOfType(q0, Z.class, false);
                Z z1 = (Z)f.getParentOfType(m0, Z.class, false);
                return z1 != null && z0 != null && ((Q)z0).getFqName().equals(((Q)z1).getFqName());
            }
            u.a(3);
            throw null;
        }
        u.a(2);
        throw null;
    }

    public static G toDescriptorVisibility(N0 n00) {
        if(n00 != null) {
            G g0 = (G)u.a.get(n00);
            if(g0 == null) {
                G g1 = F.toDescriptorVisibility(n00);
                if(g1 != null) {
                    return g1;
                }
                u.a(5);
                throw null;
            }
            return g0;
        }
        u.a(4);
        throw null;
    }
}

