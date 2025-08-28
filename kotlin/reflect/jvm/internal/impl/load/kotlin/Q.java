package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.h;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.t;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.types.D;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.text.N;
import v8.i;
import x8.g;

public abstract class q {
    public static final String computeInternalName(f f0, c0 c00) {
        A.checkNotNullParameter(f0, "klass");
        A.checkNotNullParameter(c00, "typeMappingConfiguration");
        String s = ((d0)c00).getPredefinedFullInternalNameForClass(f0);
        if(s != null) {
            return s;
        }
        m m0 = f0.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "klass.containingDeclaration");
        String s1 = k.safeIdentifier(f0.getName()).getIdentifier();
        A.checkNotNullExpressionValue(s1, "safeIdentifier(klass.name).identifier");
        if(m0 instanceof Z) {
            d d0 = ((Q)(((Z)m0))).getFqName();
            if(!d0.isRoot()) {
                String s2 = d0.asString();
                A.checkNotNullExpressionValue(s2, "fqName.asString()");
                return N.replace$default(s2, '.', '/', false, 4, null) + '/' + s1;
            }
            return s1;
        }
        f f1 = m0 instanceof f ? ((f)m0) : null;
        if(f1 == null) {
            throw new IllegalArgumentException("Unexpected container: " + m0 + " for " + f0);
        }
        String s3 = ((d0)c00).getPredefinedInternalNameForClass(f1);
        if(s3 == null) {
            s3 = q.computeInternalName(f1, ((d0)c00));
        }
        return s3 + '$' + s1;
    }

    public static String computeInternalName$default(f f0, c0 c00, int v, Object object0) {
        if((v & 2) != 0) {
            c00 = d0.INSTANCE;
        }
        return q.computeInternalName(f0, c00);
    }

    public static final boolean hasVoidReturnType(b b0) {
        A.checkNotNullParameter(b0, "descriptor");
        if(b0 instanceof l) {
            return true;
        }
        L l0 = b0.getReturnType();
        A.checkNotNull(l0);
        if(n.isUnit(l0)) {
            L l1 = b0.getReturnType();
            A.checkNotNull(l1);
            return !R0.isNullableType(l1) && !(b0 instanceof i0);
        }
        return false;
    }

    public static final Object mapType(L l0, G g0, g0 g00, c0 c00, z z0, U7.q q0) {
        Object object3;
        A.checkNotNullParameter(l0, "kotlinType");
        A.checkNotNullParameter(g0, "factory");
        A.checkNotNullParameter(g00, "mode");
        A.checkNotNullParameter(c00, "typeMappingConfiguration");
        A.checkNotNullParameter(q0, "writeGenericType");
        L l1 = ((d0)c00).preprocessType(l0);
        if(l1 != null) {
            return q.mapType(l1, g0, g00, ((d0)c00), z0, q0);
        }
        if(h.isSuspendFunctionType(l0)) {
            return q.mapType(t.transformSuspendFunctionToRuntimeFunctionType(l0), g0, g00, ((d0)c00), z0, q0);
        }
        kotlin.reflect.jvm.internal.impl.types.checker.t t0 = kotlin.reflect.jvm.internal.impl.types.checker.t.INSTANCE;
        Object object0 = h0.mapBuiltInType(t0, l0, g0, g00);
        if(object0 != null) {
            Object object1 = h0.boxTypeIfNeeded(g0, object0, g00.getNeedPrimitiveBoxing());
            q0.invoke(l0, object1, g00);
            return object1;
        }
        x0 x00 = l0.getConstructor();
        if(x00 instanceof IntersectionTypeConstructor) {
            L l2 = ((IntersectionTypeConstructor)x00).getAlternativeType();
            if(l2 == null) {
                l2 = ((d0)c00).commonSupertype(((IntersectionTypeConstructor)x00).getSupertypes());
            }
            return q.mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(l2), g0, g00, ((d0)c00), z0, q0);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = x00.getDeclarationDescriptor();
        if(h0 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + l0);
        }
        if(i.isError(h0)) {
            Object object2 = ((I)g0).createObjectType("error/NonExistentClass");
            ((d0)c00).processErrorType(l0, ((f)h0));
            return object2;
        }
        if(h0 instanceof f && n.isArray(l0)) {
            if(l0.getArguments().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            E0 e00 = (E0)l0.getArguments().get(0);
            L l3 = e00.getType();
            A.checkNotNullExpressionValue(l3, "memberProjection.type");
            if(e00.getProjectionKind() == Variance.IN_VARIANCE) {
                return ((I)g0).createFromString("[" + ((I)g0).toString(((I)g0).createObjectType("java/lang/Object")));
            }
            Variance variance0 = e00.getProjectionKind();
            A.checkNotNullExpressionValue(variance0, "memberProjection.projectionKind");
            return ((I)g0).createFromString("[" + ((I)g0).toString(q.mapType(l3, g0, g00.toGenericArgumentMode(variance0, true), ((d0)c00), z0, q0)));
        }
        if(h0 instanceof f) {
            if(kotlin.reflect.jvm.internal.impl.resolve.h.isInlineClass(h0) && !g00.getNeedInlineClassWrapping()) {
                g g1 = D.computeExpandedTypeForInlineClass(t0, l0);
                if(((L)g1) != null) {
                    return q.mapType(((L)g1), g0, g00.wrapInlineClassesMode(), ((d0)c00), z0, q0);
                }
            }
            if(!g00.isForAnnotationParameter() || !n.isKClass(((f)h0))) {
                f f0 = (f)h0;
                f f1 = f0.getOriginal();
                A.checkNotNullExpressionValue(f1, "descriptor.original");
                Object object4 = ((d0)c00).getPredefinedTypeForClass(f1);
                if(object4 == null) {
                    if(f0.getKind() == ClassKind.ENUM_ENTRY) {
                        m m0 = f0.getContainingDeclaration();
                        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        f0 = (f)m0;
                    }
                    f f2 = f0.getOriginal();
                    A.checkNotNullExpressionValue(f2, "enumClassIfEnumEntry.original");
                    object3 = ((I)g0).createObjectType(q.computeInternalName(f2, ((d0)c00)));
                }
                else {
                    object3 = object4;
                }
            }
            else {
                object3 = ((I)g0).getJavaLangClassType();
            }
            q0.invoke(l0, object3, g00);
            return object3;
        }
        if(h0 instanceof v0) {
            L l4 = TypeUtilsKt.getRepresentativeUpperBound(((v0)h0));
            return l0.isMarkedNullable() ? q.mapType(TypeUtilsKt.makeNullable(l4), g0, g00, ((d0)c00), null, kotlin.reflect.jvm.internal.impl.utils.l.getDO_NOTHING_3()) : q.mapType(l4, g0, g00, ((d0)c00), null, kotlin.reflect.jvm.internal.impl.utils.l.getDO_NOTHING_3());
        }
        if(!(h0 instanceof u0) || !g00.getMapTypeAliases()) {
            throw new UnsupportedOperationException("Unknown type " + l0);
        }
        return q.mapType(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m)(((u0)h0))).getExpandedType(), g0, g00, ((d0)c00), z0, q0);
    }

    public static Object mapType$default(L l0, G g0, g0 g00, c0 c00, z z0, U7.q q0, int v, Object object0) {
        if((v & 0x20) != 0) {
            q0 = kotlin.reflect.jvm.internal.impl.utils.l.getDO_NOTHING_3();
        }
        return q.mapType(l0, g0, g00, c00, z0, q0);
    }
}

