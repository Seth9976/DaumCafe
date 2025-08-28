package kotlin.reflect.jvm.internal.impl.resolve;

import U7.p;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.a;
import kotlin.reflect.jvm.internal.impl.types.checker.b;
import kotlin.reflect.jvm.internal.impl.types.checker.d;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.v0;
import kotlin.reflect.jvm.internal.impl.types.w0;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.c;
import x8.e;
import x8.h;
import x8.i;
import x8.j;
import x8.l;
import x8.m;
import x8.t;

public final class w implements d {
    public final Map a;
    public final g b;
    public final k c;
    public final KotlinTypePreparator d;
    public final p e;

    public w(Map map0, g g0, k k0, KotlinTypePreparator kotlinTypePreparator0, p p0) {
        A.checkNotNullParameter(g0, "equalityAxioms");
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        A.checkNotNullParameter(kotlinTypePreparator0, "kotlinTypePreparator");
        super();
        this.a = map0;
        this.b = g0;
        this.c = k0;
        this.d = kotlinTypePreparator0;
        this.e = p0;
    }

    public static final p access$getCustomSubtype$p(w w0) {
        return w0.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean areEqualTypeConstructors(l l0, l l1) {
        A.checkNotNullParameter(l0, "c1");
        A.checkNotNullParameter(l1, "c2");
        if(!(l0 instanceof x0) || !(l1 instanceof x0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(!b.areEqualTypeConstructors(this, l0, l1) && !this.b.equals(((x0)l0), ((x0)l1))) {
            Map map0 = this.a;
            if(map0 != null) {
                x0 x00 = (x0)map0.get(((x0)l0));
                x0 x01 = (x0)map0.get(((x0)l1));
                return x00 != null && A.areEqual(x00, ((x0)l1)) || x01 != null && A.areEqual(x01, ((x0)l0));
            }
            return false;
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public int argumentsCount(x8.g g0) {
        return b.argumentsCount(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public j asArgumentList(i i0) {
        return b.asArgumentList(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.b asCapturedType(i i0) {
        return b.asCapturedType(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public c asDefinitelyNotNullType(i i0) {
        return b.asDefinitelyNotNullType(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.d asDynamicType(e e0) {
        return b.asDynamicType(this, e0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public e asFlexibleType(x8.g g0) {
        return b.asFlexibleType(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public h asRawType(e e0) {
        return b.asRawType(this, e0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i asSimpleType(x8.g g0) {
        return b.asSimpleType(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.k asTypeArgument(x8.g g0) {
        return b.asTypeArgument(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i captureFromArguments(i i0, CaptureStatus captureStatus0) {
        return b.captureFromArguments(this, i0, captureStatus0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public CaptureStatus captureStatus(x8.b b0) {
        return b.captureStatus(this, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g createFlexibleType(i i0, i i1) {
        return b.createFlexibleType(this, i0, i1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public List fastCorrespondingSupertypes(i i0, l l0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(l0, "constructor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.k get(j j0, int v) {
        A.checkNotNullParameter(j0, "<this>");
        if(j0 instanceof i) {
            return this.getArgument(((x8.g)j0), v);
        }
        if(!(j0 instanceof ArgumentList)) {
            throw new IllegalStateException(("unknown type argument list type: " + j0 + ", " + G.getOrCreateKotlinClass(j0.getClass())).toString());
        }
        Object object0 = ((ArgumentList)j0).get(v);
        A.checkNotNullExpressionValue(object0, "get(index)");
        return (x8.k)object0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.k getArgument(x8.g g0, int v) {
        return b.getArgument(this, g0, v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.k getArgumentOrNull(i i0, int v) {
        A.checkNotNullParameter(i0, "<this>");
        return v < 0 || v >= this.argumentsCount(i0) ? null : this.getArgument(i0, v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public List getArguments(x8.g g0) {
        return b.getArguments(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public f getClassFqNameUnsafe(l l0) {
        return b.getClassFqNameUnsafe(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public m getParameter(l l0, int v) {
        return b.getParameter(this, l0, v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public List getParameters(l l0) {
        return b.getParameters(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public PrimitiveType getPrimitiveArrayType(l l0) {
        return b.getPrimitiveArrayType(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public PrimitiveType getPrimitiveType(l l0) {
        return b.getPrimitiveType(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g getRepresentativeUpperBound(m m0) {
        return b.getRepresentativeUpperBound(this, m0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g getType(x8.k k0) {
        return b.getType(this, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public m getTypeParameter(t t0) {
        return b.getTypeParameter(this, t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public m getTypeParameterClassifier(l l0) {
        return b.getTypeParameterClassifier(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g getUnsubstitutedUnderlyingType(x8.g g0) {
        return b.getUnsubstitutedUnderlyingType(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public List getUpperBounds(m m0) {
        return b.getUpperBounds(this, m0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public TypeVariance getVariance(x8.k k0) {
        return b.getVariance(this, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public TypeVariance getVariance(m m0) {
        return b.getVariance(this, m0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean hasAnnotation(x8.g g0, kotlin.reflect.jvm.internal.impl.name.d d0) {
        return b.hasAnnotation(this, g0, d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean hasFlexibleNullability(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return this.isMarkedNullable(this.lowerBoundIfFlexible(g0)) != this.isMarkedNullable(this.upperBoundIfFlexible(g0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean hasRecursiveBounds(m m0, l l0) {
        return b.hasRecursiveBounds(this, m0, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean identicalArguments(i i0, i i1) {
        return b.identicalArguments(this, i0, i1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g intersectTypes(List list0) {
        return b.intersectTypes(this, list0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isAnyConstructor(l l0) {
        return b.isAnyConstructor(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isCapturedType(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        i i0 = this.asSimpleType(g0);
        return (i0 == null ? null : this.asCapturedType(i0)) != null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isClassType(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        return this.isClassTypeConstructor(this.typeConstructor(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isClassTypeConstructor(l l0) {
        return b.isClassTypeConstructor(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isCommonFinalClassConstructor(l l0) {
        return b.isCommonFinalClassConstructor(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isDefinitelyNotNullType(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        i i0 = this.asSimpleType(g0);
        return (i0 == null ? null : this.asDefinitelyNotNullType(i0)) != null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isDenotable(l l0) {
        return b.isDenotable(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isDynamic(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        e e0 = this.asFlexibleType(g0);
        return (e0 == null ? null : this.asDynamicType(e0)) != null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isError(x8.g g0) {
        return b.isError(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isInlineClass(l l0) {
        return b.isInlineClass(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isIntegerLiteralType(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        return this.isIntegerLiteralTypeConstructor(this.typeConstructor(i0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isIntegerLiteralTypeConstructor(l l0) {
        return b.isIntegerLiteralTypeConstructor(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isIntersection(l l0) {
        return b.isIntersection(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isMarkedNullable(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return g0 instanceof i && this.isMarkedNullable(((i)g0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isMarkedNullable(i i0) {
        return b.isMarkedNullable(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isNotNullTypeParameter(x8.g g0) {
        return b.isNotNullTypeParameter(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isNothing(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return this.isNothingConstructor(this.typeConstructor(g0)) && !this.isNullableType(g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isNothingConstructor(l l0) {
        return b.isNothingConstructor(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isNullableType(x8.g g0) {
        return b.isNullableType(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isOldCapturedType(x8.b b0) {
        return b.isOldCapturedType(this, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isPrimitiveType(i i0) {
        return b.isPrimitiveType(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isProjectionNotNull(x8.b b0) {
        return b.isProjectionNotNull(this, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isSingleClassifierType(i i0) {
        return b.isSingleClassifierType(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isStarProjection(x8.k k0) {
        return b.isStarProjection(this, k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isStubType(i i0) {
        return b.isStubType(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isStubTypeForBuilderInference(i i0) {
        return b.isStubTypeForBuilderInference(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isTypeVariableType(x8.g g0) {
        return b.isTypeVariableType(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public boolean isUnderKotlinPackage(l l0) {
        return b.isUnderKotlinPackage(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i lowerBound(e e0) {
        return b.lowerBound(this, e0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i lowerBoundIfFlexible(x8.g g0) {
        i i0;
        A.checkNotNullParameter(g0, "<this>");
        e e0 = this.asFlexibleType(g0);
        if(e0 == null) {
            i0 = this.asSimpleType(g0);
            A.checkNotNull(i0);
        }
        else {
            i0 = this.lowerBound(e0);
            if(i0 == null) {
                i0 = this.asSimpleType(g0);
                A.checkNotNull(i0);
                return i0;
            }
        }
        return i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g lowerType(x8.b b0) {
        return b.lowerType(this, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g makeDefinitelyNotNullOrNotNull(x8.g g0) {
        return b.makeDefinitelyNotNullOrNotNull(this, g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g makeNullable(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        i i0 = this.asSimpleType(g0);
        if(i0 != null) {
            i i1 = this.withNullability(i0, true);
            if(i1 != null) {
                return i1;
            }
        }
        return g0;
    }

    public w0 newTypeCheckerState(boolean z, boolean z1) {
        return this.e == null ? a.createClassicTypeCheckerState(z, z1, this, this.d, this.c) : new v(z, z1, this, this.d, this.c);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i original(c c0) {
        return b.original(this, c0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i originalIfDefinitelyNotNullable(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        c c0 = this.asDefinitelyNotNullType(i0);
        if(c0 != null) {
            i i1 = this.original(c0);
            return i1 == null ? i0 : i1;
        }
        return i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public int parametersCount(l l0) {
        return b.parametersCount(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public Collection possibleIntegerTypes(i i0) {
        return b.possibleIntegerTypes(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.k projection(x8.a a0) {
        return b.projection(this, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public int size(j j0) {
        A.checkNotNullParameter(j0, "<this>");
        if(j0 instanceof i) {
            return this.argumentsCount(((x8.g)j0));
        }
        if(!(j0 instanceof ArgumentList)) {
            throw new IllegalStateException(("unknown type argument list type: " + j0 + ", " + G.getOrCreateKotlinClass(j0.getClass())).toString());
        }
        return ((ArgumentList)j0).size();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public v0 substitutionSupertypePolicy(i i0) {
        return b.substitutionSupertypePolicy(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public Collection supertypes(l l0) {
        return b.supertypes(this, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.a typeConstructor(x8.b b0) {
        return b.typeConstructor(this, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public l typeConstructor(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        i i0 = this.asSimpleType(g0);
        if(i0 == null) {
            i0 = this.lowerBoundIfFlexible(g0);
        }
        return this.typeConstructor(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public l typeConstructor(i i0) {
        return b.typeConstructor(this, i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i upperBound(e e0) {
        return b.upperBound(this, e0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i upperBoundIfFlexible(x8.g g0) {
        i i0;
        A.checkNotNullParameter(g0, "<this>");
        e e0 = this.asFlexibleType(g0);
        if(e0 == null) {
            i0 = this.asSimpleType(g0);
            A.checkNotNull(i0);
        }
        else {
            i0 = this.upperBound(e0);
            if(i0 == null) {
                i0 = this.asSimpleType(g0);
                A.checkNotNull(i0);
                return i0;
            }
        }
        return i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public x8.g withNullability(x8.g g0, boolean z) {
        return b.withNullability(this, g0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.d
    public i withNullability(i i0, boolean z) {
        return b.withNullability(this, i0, z);
    }
}

