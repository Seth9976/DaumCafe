package kotlin.reflect.jvm.internal.impl.types;

import com.google.common.base.z;
import java.util.ArrayDeque;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import x8.b;
import x8.g;
import x8.i;
import x8.l;
import x8.o;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static boolean a(w0 w00, i i0, l l0) {
        o o0 = w00.getTypeSystemContext();
        if(o0.isNothing(i0)) {
            return true;
        }
        if(o0.isMarkedNullable(i0)) {
            return false;
        }
        return !w00.isStubTypeEqualsToAnything() || !o0.isStubType(i0) ? o0.areEqualTypeConstructors(o0.typeConstructor(i0), l0) : true;
    }

    public final boolean hasNotNullSupertype(w0 w00, i i0, v0 v00) {
        A.checkNotNullParameter(w00, "<this>");
        A.checkNotNullParameter(i0, "type");
        A.checkNotNullParameter(v00, "supertypesPolicy");
        o o0 = w00.getTypeSystemContext();
        if((!o0.isClassType(i0) || o0.isMarkedNullable(i0)) && !o0.isDefinitelyNotNullType(i0)) {
            w00.initialize();
            ArrayDeque arrayDeque0 = w00.getSupertypesDeque();
            A.checkNotNull(arrayDeque0);
            Set set0 = w00.getSupertypesSet();
            A.checkNotNull(set0);
            arrayDeque0.push(i0);
            while(!arrayDeque0.isEmpty()) {
                if(set0.size() <= 1000) {
                    i i1 = (i)arrayDeque0.pop();
                    A.checkNotNullExpressionValue(i1, "current");
                    if(!set0.add(i1)) {
                        continue;
                    }
                    v0 v01 = o0.isMarkedNullable(i1) ? t0.INSTANCE : v00;
                    if(A.areEqual(v01, t0.INSTANCE)) {
                        v01 = null;
                    }
                    if(v01 == null) {
                        continue;
                    }
                    o o1 = w00.getTypeSystemContext();
                    for(Object object0: o1.supertypes(o1.typeConstructor(i1))) {
                        i i2 = v01.transformType(w00, ((g)object0));
                        if(o0.isClassType(i2) && !o0.isMarkedNullable(i2) || o0.isDefinitelyNotNullType(i2)) {
                            w00.clear();
                            return true;
                        }
                        arrayDeque0.add(i2);
                    }
                    continue;
                }
                StringBuilder stringBuilder0 = z.o("Too many supertypes for type: ", i0, ". Supertypes = ");
                stringBuilder0.append(s0.joinToString$default(set0, null, null, null, 0, null, null, 0x3F, null));
                throw new IllegalStateException(stringBuilder0.toString().toString());
            }
            w00.clear();
            return false;
        }
        return true;
    }

    public final boolean hasPathByNotMarkedNullableNodes(w0 w00, i i0, l l0) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(i0, "start");
        A.checkNotNullParameter(l0, "end");
        o o0 = w00.getTypeSystemContext();
        c.INSTANCE.getClass();
        if(!c.a(w00, i0, l0)) {
            w00.initialize();
            ArrayDeque arrayDeque0 = w00.getSupertypesDeque();
            A.checkNotNull(arrayDeque0);
            Set set0 = w00.getSupertypesSet();
            A.checkNotNull(set0);
            arrayDeque0.push(i0);
            while(!arrayDeque0.isEmpty()) {
                if(set0.size() <= 1000) {
                    i i1 = (i)arrayDeque0.pop();
                    A.checkNotNullExpressionValue(i1, "current");
                    if(!set0.add(i1)) {
                        continue;
                    }
                    t0 t00 = o0.isMarkedNullable(i1) ? t0.INSTANCE : kotlin.reflect.jvm.internal.impl.types.s0.INSTANCE;
                    if(A.areEqual(t00, t0.INSTANCE)) {
                        t00 = null;
                    }
                    if(t00 == null) {
                        continue;
                    }
                    o o1 = w00.getTypeSystemContext();
                    for(Object object0: o1.supertypes(o1.typeConstructor(i1))) {
                        i i2 = t00.transformType(w00, ((g)object0));
                        c.INSTANCE.getClass();
                        if(c.a(w00, i2, l0)) {
                            w00.clear();
                            return true;
                        }
                        arrayDeque0.add(i2);
                    }
                    continue;
                }
                StringBuilder stringBuilder0 = z.o("Too many supertypes for type: ", i0, ". Supertypes = ");
                stringBuilder0.append(s0.joinToString$default(set0, null, null, null, 0, null, null, 0x3F, null));
                throw new IllegalStateException(stringBuilder0.toString().toString());
            }
            w00.clear();
            return false;
        }
        return true;
    }

    public final boolean isPossibleSubtype(w0 w00, i i0, i i1) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(i0, "subType");
        A.checkNotNullParameter(i1, "superType");
        o o0 = w00.getTypeSystemContext();
        if(h.RUN_SLOW_ASSERTIONS) {
            if(!o0.isSingleClassifierType(i0) && !o0.isIntersection(o0.typeConstructor(i0))) {
                w00.isAllowedTypeVariable(i0);
            }
            if(!o0.isSingleClassifierType(i1)) {
                w00.isAllowedTypeVariable(i1);
            }
        }
        if(!o0.isMarkedNullable(i1) && !o0.isDefinitelyNotNullType(i0) && !o0.isNotNullTypeParameter(i0) && (!(i0 instanceof b) || !o0.isProjectionNotNull(((b)i0)))) {
            c c0 = c.INSTANCE;
            if(!c0.hasNotNullSupertype(w00, i0, kotlin.reflect.jvm.internal.impl.types.s0.INSTANCE)) {
                if(o0.isDefinitelyNotNullType(i1)) {
                    return false;
                }
                return c0.hasNotNullSupertype(w00, i1, u0.INSTANCE) || o0.isClassType(i0) ? false : c0.hasPathByNotMarkedNullableNodes(w00, i0, o0.typeConstructor(i1));
            }
        }
        return true;
    }
}

