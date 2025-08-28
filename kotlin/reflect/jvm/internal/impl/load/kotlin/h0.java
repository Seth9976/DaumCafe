package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.e;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.u;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.P0;
import r8.d;
import x8.g;
import x8.l;

public abstract class h0 {
    public static final Object boxTypeIfNeeded(G g0, Object object0, boolean z) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(object0, "possiblyPrimitiveType");
        return z ? ((I)g0).boxType(object0) : object0;
    }

    public static final Object mapBuiltInType(P0 p00, g g0, G g1, g0 g00) {
        A.checkNotNullParameter(p00, "<this>");
        A.checkNotNullParameter(g0, "type");
        A.checkNotNullParameter(g1, "typeFactory");
        A.checkNotNullParameter(g00, "mode");
        l l0 = p00.typeConstructor(g0);
        if(!p00.isClassTypeConstructor(l0)) {
            return null;
        }
        PrimitiveType primitiveType0 = p00.getPrimitiveType(l0);
        if(primitiveType0 != null) {
            Object object0 = ((I)g1).createPrimitiveType(primitiveType0);
            return p00.isNullableType(g0) || u.hasEnhancedNullability(p00, g0) ? h0.boxTypeIfNeeded(((I)g1), object0, true) : h0.boxTypeIfNeeded(((I)g1), object0, false);
        }
        PrimitiveType primitiveType1 = p00.getPrimitiveArrayType(l0);
        if(primitiveType1 != null) {
            return ((I)g1).createFromString("[" + JvmPrimitiveType.get(primitiveType1).getDesc());
        }
        if(p00.isUnderKotlinPackage(l0)) {
            f f0 = p00.getClassFqNameUnsafe(l0);
            c c0 = f0 == null ? null : kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.mapKotlinToJava(f0);
            if(c0 != null) {
                if(!g00.getKotlinCollectionsToJavaCollections()) {
                    Iterable iterable0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.getMutabilityMappings();
                    if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                        for(Object object1: iterable0) {
                            if(A.areEqual(((e)object1).getJavaClass(), c0)) {
                                return null;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                }
                String s = d.byClassId(c0).getInternalName();
                A.checkNotNullExpressionValue(s, "byClassId(classId).internalName");
                return ((I)g1).createObjectType(s);
            }
        }
        return null;
    }
}

