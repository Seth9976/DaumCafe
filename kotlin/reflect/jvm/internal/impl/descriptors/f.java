package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.f0;
import kotlin.reflect.jvm.internal.impl.resolve.f;
import kotlin.reflect.jvm.internal.impl.util.v;
import kotlin.reflect.jvm.internal.impl.utils.a;
import t8.h;

public abstract class F {
    public static final h ALWAYS_SUITABLE_RECEIVER;
    public static final G DEFAULT_VISIBILITY;
    @Deprecated
    public static final h FALSE_IF_PROTECTED;
    public static final G INHERITED;
    public static final G INTERNAL;
    public static final G INVISIBLE_FAKE;
    public static final Set INVISIBLE_FROM_OTHER_MODULES;
    public static final G LOCAL;
    public static final G PRIVATE;
    public static final G PRIVATE_TO_THIS;
    public static final G PROTECTED;
    public static final G PUBLIC;
    public static final G UNKNOWN;
    public static final t a;
    public static final v b;
    public static final HashMap c;

    static {
        v v0;
        w w0 = new w(H0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.PRIVATE = w0;
        x x0 = new x(I0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.PRIVATE_TO_THIS = x0;
        y y0 = new y(J0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.PROTECTED = y0;
        z z0 = new z(E0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.INTERNAL = z0;
        A a0 = new A(K0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.PUBLIC = a0;
        B b0 = new B(G0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.LOCAL = b0;
        C c0 = new C(D0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.INHERITED = c0;
        D d0 = new D(F0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.INVISIBLE_FAKE = d0;
        E e0 = new E(L0.INSTANCE);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/descriptors/r;-><init>(Lkotlin/reflect/jvm/internal/impl/descriptors/N0;)V
        F.UNKNOWN = e0;
        F.INVISIBLE_FROM_OTHER_MODULES = Collections.unmodifiableSet(T0.setOf(new G[]{w0, x0, z0, b0}));
        HashMap hashMap0 = a.newHashMapWithExpectedSize(4);
        hashMap0.put(x0, 0);
        hashMap0.put(w0, 0);
        hashMap0.put(z0, 1);
        hashMap0.put(y0, 1);
        hashMap0.put(a0, 2);
        Collections.unmodifiableMap(hashMap0);
        F.DEFAULT_VISIBILITY = a0;
        F.a = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
        F.ALWAYS_SUITABLE_RECEIVER = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        F.FALSE_IF_PROTECTED = new kotlin.reflect.jvm.internal.impl.descriptors.v();  // 初始化器: Ljava/lang/Object;-><init>()V
        Iterator iterator0 = ServiceLoader.load(v.class, v.class.getClassLoader()).iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            v0 = (v)object0;
        }
        else {
            v0 = kotlin.reflect.jvm.internal.impl.util.u.INSTANCE;
        }
        F.b = v0;
        F.c = new HashMap();
        F.b(w0);
        F.b(x0);
        F.b(y0);
        F.b(z0);
        F.b(a0);
        F.b(b0);
        F.b(c0);
        F.b(d0);
        F.b(e0);
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 16 ? 2 : 3)];
        if(v == 1 || v == 3 || (v == 5 || v == 7)) {
            arr_object[0] = "from";
        }
        else {
            switch(v) {
                case 9: {
                    arr_object[0] = "from";
                    break;
                }
                case 10: 
                case 12: {
                    arr_object[0] = "first";
                    break;
                }
                case 11: 
                case 13: {
                    arr_object[0] = "second";
                    break;
                }
                case 14: 
                case 15: {
                    arr_object[0] = "visibility";
                    break;
                }
                case 16: {
                    arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                }
                default: {
                    arr_object[0] = "what";
                }
            }
        }
        arr_object[1] = v == 16 ? "toDescriptorVisibility" : "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        switch(v) {
            case 2: 
            case 3: {
                arr_object[2] = "isVisibleIgnoringReceiver";
                break;
            }
            case 4: 
            case 5: {
                arr_object[2] = "isVisibleWithAnyReceiver";
                break;
            }
            case 6: 
            case 7: {
                arr_object[2] = "inSameFile";
                break;
            }
            case 8: 
            case 9: {
                arr_object[2] = "findInvisibleMember";
                break;
            }
            case 10: 
            case 11: {
                arr_object[2] = "compareLocal";
                break;
            }
            case 12: 
            case 13: {
                arr_object[2] = "compare";
                break;
            }
            case 14: {
                arr_object[2] = "isPrivate";
                break;
            }
            case 15: {
                arr_object[2] = "toDescriptorVisibility";
                break;
            }
            case 16: {
                break;
            }
            default: {
                arr_object[2] = "isVisible";
            }
        }
        String s = String.format((v == 16 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 16 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    public static void b(r r0) {
        F.c.put(r0.getDelegate(), r0);
    }

    public static Integer compare(G g0, G g1) {
        if(g0 != null) {
            if(g1 != null) {
                Integer integer0 = g0.compareTo(g1);
                if(integer0 != null) {
                    return integer0;
                }
                Integer integer1 = g1.compareTo(g0);
                return integer1 == null ? null : ((int)(-((int)integer1)));
            }
            F.a(13);
            throw null;
        }
        F.a(12);
        throw null;
    }

    public static q findInvisibleMember(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                for(q q1 = (q)q0.getOriginal(); q1 != null && q1.getVisibility() != F.LOCAL; q1 = (q)f.getParentOfType(q1, q.class)) {
                    if(!q1.getVisibility().isVisible(h0, q1, m0, z)) {
                        return q1;
                    }
                }
                if(q0 instanceof d0) {
                    q q2 = F.findInvisibleMember(h0, ((f0)(((d0)q0))).getUnderlyingConstructorDescriptor(), m0, z);
                    return q2 == null ? null : q2;
                }
                return null;
            }
            F.a(9);
            throw null;
        }
        F.a(8);
        throw null;
    }

    public static boolean inSameFile(m m0, m m1) {
        if(m0 != null) {
            if(m1 != null) {
                q0 q00 = f.getContainingSourceFile(m1);
                return q00 == q0.NO_SOURCE_FILE ? false : q00.equals(f.getContainingSourceFile(m0));
            }
            F.a(7);
            throw null;
        }
        F.a(6);
        throw null;
    }

    public static boolean isPrivate(G g0) {
        if(g0 != null) {
            return g0 == F.PRIVATE || g0 == F.PRIVATE_TO_THIS;
        }
        F.a(14);
        throw null;
    }

    public static boolean isVisibleIgnoringReceiver(q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                return F.findInvisibleMember(F.ALWAYS_SUITABLE_RECEIVER, q0, m0, z) == null;
            }
            F.a(3);
            throw null;
        }
        F.a(2);
        throw null;
    }

    public static G toDescriptorVisibility(N0 n00) {
        if(n00 != null) {
            G g0 = (G)F.c.get(n00);
            if(g0 == null) {
                throw new IllegalArgumentException("Inapplicable visibility: " + n00);
            }
            return g0;
        }
        F.a(15);
        throw null;
    }
}

