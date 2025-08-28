package kotlin.reflect.jvm.internal.impl.types.checker;

import com.google.common.base.z;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.a;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.A0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.s;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.c;
import x8.e;
import x8.g;
import x8.h;
import x8.i;
import x8.j;
import x8.k;
import x8.l;
import x8.q;
import x8.t;

public abstract class b {
    public static boolean areEqualTypeConstructors(d d0, l l0, l l1) {
        A.checkNotNullParameter(l0, "c1");
        A.checkNotNullParameter(l1, "c2");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        if(!(l1 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l1 + ", " + G.getOrCreateKotlinClass(l1.getClass())).toString());
        }
        return A.areEqual(l0, l1);
    }

    public static int argumentsCount(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return ((L)g0).getArguments().size();
    }

    public static j asArgumentList(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return (j)i0;
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static x8.b asCapturedType(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            if(i0 instanceof W) {
                return d0.asCapturedType(((W)i0).getOrigin());
            }
            return i0 instanceof m ? ((m)i0) : null;
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static c asDefinitelyNotNullType(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return i0 instanceof s ? ((s)i0) : null;
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static x8.d asDynamicType(d d0, e e0) {
        A.checkNotNullParameter(e0, "$receiver");
        if(!(e0 instanceof E)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + e0 + ", " + G.getOrCreateKotlinClass(e0.getClass())).toString());
        }
        return e0 instanceof kotlin.reflect.jvm.internal.impl.types.z ? ((kotlin.reflect.jvm.internal.impl.types.z)e0) : null;
    }

    public static e asFlexibleType(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        U0 u00 = ((L)g0).unwrap();
        return u00 instanceof E ? ((E)u00) : null;
    }

    public static h asRawType(d d0, e e0) {
        A.checkNotNullParameter(e0, "$receiver");
        if(!(e0 instanceof E)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + e0 + ", " + G.getOrCreateKotlinClass(e0.getClass())).toString());
        }
        return e0 instanceof S ? ((S)e0) : null;
    }

    public static i asSimpleType(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        U0 u00 = ((L)g0).unwrap();
        return u00 instanceof T ? ((T)u00) : null;
    }

    public static k asTypeArgument(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return TypeUtilsKt.asTypeProjection(((L)g0));
    }

    public static i captureFromArguments(d d0, i i0, CaptureStatus captureStatus0) {
        A.checkNotNullParameter(i0, "type");
        A.checkNotNullParameter(captureStatus0, "status");
        if(i0 instanceof T) {
            return n.captureFromArguments(((T)i0), captureStatus0);
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static CaptureStatus captureStatus(d d0, x8.b b0) {
        A.checkNotNullParameter(b0, "$receiver");
        if(!(b0 instanceof m)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + b0 + ", " + G.getOrCreateKotlinClass(b0.getClass())).toString());
        }
        return ((m)b0).getCaptureStatus();
    }

    public static g createFlexibleType(d d0, i i0, i i1) {
        A.checkNotNullParameter(i0, "lowerBound");
        A.checkNotNullParameter(i1, "upperBound");
        if(!(i0 instanceof T) || !(i1 instanceof T)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + d0 + ", " + G.getOrCreateKotlinClass(d0.getClass())).toString());
        }
        return KotlinTypeFactory.flexibleType(((T)i0), ((T)i1));
    }

    public static k getArgument(d d0, g g0, int v) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return (k)((L)g0).getArguments().get(v);
    }

    public static List getArguments(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return ((L)g0).getArguments();
    }

    public static f getClassFqNameUnsafe(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        A.checkNotNull(h0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return DescriptorUtilsKt.getFqNameUnsafe(((kotlin.reflect.jvm.internal.impl.descriptors.f)h0));
    }

    public static x8.m getParameter(d d0, l l0, int v) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        Object object0 = ((x0)l0).getParameters().get(v);
        A.checkNotNullExpressionValue(object0, "this.parameters[index]");
        return (x8.m)object0;
    }

    public static List getParameters(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        List list0 = ((x0)l0).getParameters();
        A.checkNotNullExpressionValue(list0, "this.parameters");
        return list0;
    }

    public static PrimitiveType getPrimitiveArrayType(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        A.checkNotNull(h0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return kotlin.reflect.jvm.internal.impl.builtins.n.getPrimitiveArrayType(((kotlin.reflect.jvm.internal.impl.descriptors.f)h0));
    }

    public static PrimitiveType getPrimitiveType(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        A.checkNotNull(h0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return kotlin.reflect.jvm.internal.impl.builtins.n.getPrimitiveType(((kotlin.reflect.jvm.internal.impl.descriptors.f)h0));
    }

    public static g getRepresentativeUpperBound(d d0, x8.m m0) {
        A.checkNotNullParameter(m0, "$receiver");
        if(!(m0 instanceof v0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + m0 + ", " + G.getOrCreateKotlinClass(m0.getClass())).toString());
        }
        return TypeUtilsKt.getRepresentativeUpperBound(((v0)m0));
    }

    public static g getType(d d0, k k0) {
        A.checkNotNullParameter(k0, "$receiver");
        if(!(k0 instanceof E0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + k0 + ", " + G.getOrCreateKotlinClass(k0.getClass())).toString());
        }
        return ((E0)k0).getType().unwrap();
    }

    public static x8.m getTypeParameter(d d0, t t0) {
        A.checkNotNullParameter(t0, "$receiver");
        throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + t0 + ", " + G.getOrCreateKotlinClass(t0.getClass())).toString());
    }

    public static x8.m getTypeParameterClassifier(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        return h0 instanceof v0 ? ((v0)h0) : null;
    }

    public static g getUnsubstitutedUnderlyingType(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return kotlin.reflect.jvm.internal.impl.resolve.h.unsubstitutedUnderlyingType(((L)g0));
    }

    public static List getUpperBounds(d d0, x8.m m0) {
        A.checkNotNullParameter(m0, "$receiver");
        if(!(m0 instanceof v0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + m0 + ", " + G.getOrCreateKotlinClass(m0.getClass())).toString());
        }
        List list0 = ((v0)m0).getUpperBounds();
        A.checkNotNullExpressionValue(list0, "this.upperBounds");
        return list0;
    }

    public static TypeVariance getVariance(d d0, k k0) {
        A.checkNotNullParameter(k0, "$receiver");
        if(!(k0 instanceof E0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + k0 + ", " + G.getOrCreateKotlinClass(k0.getClass())).toString());
        }
        Variance variance0 = ((E0)k0).getProjectionKind();
        A.checkNotNullExpressionValue(variance0, "this.projectionKind");
        return q.convertVariance(variance0);
    }

    public static TypeVariance getVariance(d d0, x8.m m0) {
        A.checkNotNullParameter(m0, "$receiver");
        if(!(m0 instanceof v0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + m0 + ", " + G.getOrCreateKotlinClass(m0.getClass())).toString());
        }
        Variance variance0 = ((v0)m0).getVariance();
        A.checkNotNullExpressionValue(variance0, "this.variance");
        return q.convertVariance(variance0);
    }

    public static boolean hasAnnotation(d d0, g g0, kotlin.reflect.jvm.internal.impl.name.d d1) {
        A.checkNotNullParameter(g0, "$receiver");
        A.checkNotNullParameter(d1, "fqName");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return ((L)g0).getAnnotations().hasAnnotation(d1);
    }

    public static boolean hasRecursiveBounds(d d0, x8.m m0, l l0) {
        A.checkNotNullParameter(m0, "$receiver");
        if(!(m0 instanceof v0) || !(l0 == null ? true : l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + m0 + ", " + G.getOrCreateKotlinClass(m0.getClass())).toString());
        }
        return TypeUtilsKt.hasTypeParameterRecursiveBounds$default(((v0)m0), ((x0)l0), null, 4, null);
    }

    public static boolean identicalArguments(d d0, i i0, i i1) {
        A.checkNotNullParameter(i0, "a");
        A.checkNotNullParameter(i1, "b");
        if(i0 instanceof T) {
            if(i1 instanceof T) {
                return ((T)i0).getArguments() == ((T)i1).getArguments();
            }
            StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i1, ", ");
            stringBuilder0.append(G.getOrCreateKotlinClass(i1.getClass()));
            throw new IllegalArgumentException(stringBuilder0.toString().toString());
        }
        StringBuilder stringBuilder1 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder1.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder1.toString().toString());
    }

    public static g intersectTypes(d d0, List list0) {
        A.checkNotNullParameter(list0, "types");
        return kotlin.reflect.jvm.internal.impl.types.checker.f.intersectTypes(list0);
    }

    public static boolean isAnyConstructor(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return kotlin.reflect.jvm.internal.impl.builtins.n.isTypeConstructorForGivenClass(((x0)l0), r.any);
    }

    public static boolean isClassTypeConstructor(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return ((x0)l0).getDeclarationDescriptor() instanceof kotlin.reflect.jvm.internal.impl.descriptors.f;
    }

    public static boolean isCommonFinalClassConstructor(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
        return f0 == null ? false : Q.isFinalClass(f0) && f0.getKind() != ClassKind.ENUM_ENTRY && f0.getKind() != ClassKind.ANNOTATION_CLASS;
    }

    public static boolean isDenotable(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return ((x0)l0).isDenotable();
    }

    public static boolean isError(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return N.isError(((L)g0));
    }

    public static boolean isInlineClass(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        w0 w00 = null;
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
        if(f0 != null) {
            w00 = f0.getValueClassRepresentation();
        }
        return w00 instanceof M;
    }

    public static boolean isIntegerLiteralTypeConstructor(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return l0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r;
    }

    public static boolean isIntersection(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return l0 instanceof IntersectionTypeConstructor;
    }

    public static boolean isMarkedNullable(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return ((T)i0).isMarkedNullable();
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static boolean isNotNullTypeParameter(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        return g0 instanceof P;
    }

    public static boolean isNothingConstructor(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return kotlin.reflect.jvm.internal.impl.builtins.n.isTypeConstructorForGivenClass(((x0)l0), r.nothing);
    }

    public static boolean isNullableType(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof L)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return R0.isNullableType(((L)g0));
    }

    public static boolean isOldCapturedType(d d0, x8.b b0) {
        A.checkNotNullParameter(b0, "$receiver");
        return b0 instanceof a;
    }

    public static boolean isPrimitiveType(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof L) {
            return kotlin.reflect.jvm.internal.impl.builtins.n.isPrimitiveType(((L)i0));
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static boolean isProjectionNotNull(d d0, x8.b b0) {
        A.checkNotNullParameter(b0, "$receiver");
        if(!(b0 instanceof m)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + b0 + ", " + G.getOrCreateKotlinClass(b0.getClass())).toString());
        }
        return ((m)b0).isProjectionNotNull();
    }

    public static boolean isSingleClassifierType(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return !N.isError(((L)i0)) && !(((T)i0).getConstructor().getDeclarationDescriptor() instanceof u0) && (((T)i0).getConstructor().getDeclarationDescriptor() != null || i0 instanceof a || i0 instanceof m || i0 instanceof s || ((T)i0).getConstructor() instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r || i0 instanceof W && d0.isSingleClassifierType(((W)i0).getOrigin()));
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static boolean isStarProjection(d d0, k k0) {
        A.checkNotNullParameter(k0, "$receiver");
        if(!(k0 instanceof E0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + k0 + ", " + G.getOrCreateKotlinClass(k0.getClass())).toString());
        }
        return ((E0)k0).isStarProjection();
    }

    public static boolean isStubType(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return TypeUtilsKt.isStubType(((L)i0));
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static boolean isStubTypeForBuilderInference(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return TypeUtilsKt.isStubTypeForBuilderInference(((L)i0));
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static boolean isTypeVariableType(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(g0 instanceof U0) {
            ((U0)g0).getConstructor();
        }
        return false;
    }

    public static boolean isUnderKotlinPackage(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = ((x0)l0).getDeclarationDescriptor();
        return h0 != null && kotlin.reflect.jvm.internal.impl.builtins.n.isUnderKotlinPackage(h0);
    }

    public static i lowerBound(d d0, e e0) {
        A.checkNotNullParameter(e0, "$receiver");
        if(!(e0 instanceof E)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + e0 + ", " + G.getOrCreateKotlinClass(e0.getClass())).toString());
        }
        return ((E)e0).getLowerBound();
    }

    public static g lowerType(d d0, x8.b b0) {
        A.checkNotNullParameter(b0, "$receiver");
        if(!(b0 instanceof m)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + b0 + ", " + G.getOrCreateKotlinClass(b0.getClass())).toString());
        }
        return ((m)b0).getLowerType();
    }

    public static g makeDefinitelyNotNullOrNotNull(d d0, g g0) {
        A.checkNotNullParameter(g0, "$receiver");
        if(!(g0 instanceof U0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + g0 + ", " + G.getOrCreateKotlinClass(g0.getClass())).toString());
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.e.access$makeDefinitelyNotNullOrNotNullInternal(((U0)g0));
    }

    public static kotlin.reflect.jvm.internal.impl.types.w0 newTypeCheckerState(d d0, boolean z, boolean z1) {
        return kotlin.reflect.jvm.internal.impl.types.checker.a.createClassicTypeCheckerState$default(z, z1, d0, null, null, 24, null);
    }

    public static i original(d d0, c c0) {
        A.checkNotNullParameter(c0, "$receiver");
        if(!(c0 instanceof s)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + c0 + ", " + G.getOrCreateKotlinClass(c0.getClass())).toString());
        }
        return ((s)c0).getOriginal();
    }

    public static int parametersCount(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        return ((x0)l0).getParameters().size();
    }

    public static Collection possibleIntegerTypes(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        l l0 = d0.typeConstructor(i0);
        if(l0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r) {
            return ((kotlin.reflect.jvm.internal.impl.resolve.constants.r)l0).getPossibleTypes();
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static k projection(d d0, x8.a a0) {
        A.checkNotNullParameter(a0, "$receiver");
        if(!(a0 instanceof NewCapturedTypeConstructor)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + a0 + ", " + G.getOrCreateKotlinClass(a0.getClass())).toString());
        }
        return ((NewCapturedTypeConstructor)a0).getProjection();
    }

    public static kotlin.reflect.jvm.internal.impl.types.v0 substitutionSupertypePolicy(d d0, i i0) {
        A.checkNotNullParameter(i0, "type");
        if(i0 instanceof T) {
            return new kotlin.reflect.jvm.internal.impl.types.checker.c(d0, A0.Companion.create(((L)i0)).buildSubstitutor());
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static Collection supertypes(d d0, l l0) {
        A.checkNotNullParameter(l0, "$receiver");
        if(!(l0 instanceof x0)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + l0 + ", " + G.getOrCreateKotlinClass(l0.getClass())).toString());
        }
        Collection collection0 = ((x0)l0).getSupertypes();
        A.checkNotNullExpressionValue(collection0, "this.supertypes");
        return collection0;
    }

    public static x8.a typeConstructor(d d0, x8.b b0) {
        A.checkNotNullParameter(b0, "$receiver");
        if(!(b0 instanceof m)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + b0 + ", " + G.getOrCreateKotlinClass(b0.getClass())).toString());
        }
        return ((m)b0).getConstructor();
    }

    public static l typeConstructor(d d0, i i0) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return ((T)i0).getConstructor();
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static i upperBound(d d0, e e0) {
        A.checkNotNullParameter(e0, "$receiver");
        if(!(e0 instanceof E)) {
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn\'t handle: " + e0 + ", " + G.getOrCreateKotlinClass(e0.getClass())).toString());
        }
        return ((E)e0).getUpperBound();
    }

    public static g withNullability(d d0, g g0, boolean z) {
        A.checkNotNullParameter(g0, "$receiver");
        if(g0 instanceof i) {
            return d0.withNullability(((i)g0), z);
        }
        if(!(g0 instanceof e)) {
            throw new IllegalStateException("sealed");
        }
        return d0.createFlexibleType(d0.withNullability(d0.lowerBound(((e)g0)), z), d0.withNullability(d0.upperBound(((e)g0)), z));
    }

    public static i withNullability(d d0, i i0, boolean z) {
        A.checkNotNullParameter(i0, "$receiver");
        if(i0 instanceof T) {
            return ((T)i0).makeNullableAsSpecified(z);
        }
        StringBuilder stringBuilder0 = z.o("ClassicTypeSystemContext couldn\'t handle: ", i0, ", ");
        stringBuilder0.append(G.getOrCreateKotlinClass(i0.getClass()));
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }
}

