package x8;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.v0;

public interface r extends n, o {
    @Override  // x8.n, x8.o
    boolean areEqualTypeConstructors(l arg1, l arg2);

    @Override  // x8.n, x8.o
    int argumentsCount(g arg1);

    @Override  // x8.n, x8.o
    j asArgumentList(i arg1);

    @Override  // x8.n, x8.o
    b asCapturedType(i arg1);

    @Override  // x8.n, x8.o
    c asDefinitelyNotNullType(i arg1);

    @Override  // x8.n, x8.o
    d asDynamicType(e arg1);

    @Override  // x8.n, x8.o
    e asFlexibleType(g arg1);

    @Override  // x8.n, x8.o
    h asRawType(e arg1);

    @Override  // x8.n, x8.o
    i asSimpleType(g arg1);

    @Override  // x8.n, x8.o
    k asTypeArgument(g arg1);

    @Override  // x8.n, x8.o
    i captureFromArguments(i arg1, CaptureStatus arg2);

    @Override  // x8.n, x8.o
    CaptureStatus captureStatus(b arg1);

    @Override  // x8.n, x8.o
    List fastCorrespondingSupertypes(i arg1, l arg2);

    @Override  // x8.n, x8.o
    k get(j arg1, int arg2);

    @Override  // x8.n, x8.o
    k getArgument(g arg1, int arg2);

    @Override  // x8.n, x8.o
    k getArgumentOrNull(i arg1, int arg2);

    @Override  // x8.n, x8.o
    List getArguments(g arg1);

    @Override  // x8.n, x8.o
    m getParameter(l arg1, int arg2);

    @Override  // x8.n, x8.o
    List getParameters(l arg1);

    @Override  // x8.n, x8.o
    g getType(k arg1);

    @Override  // x8.n, x8.o
    m getTypeParameter(t arg1);

    @Override  // x8.n, x8.o
    m getTypeParameterClassifier(l arg1);

    @Override  // x8.n, x8.o
    List getUpperBounds(m arg1);

    @Override  // x8.n, x8.o
    TypeVariance getVariance(k arg1);

    @Override  // x8.n, x8.o
    TypeVariance getVariance(m arg1);

    @Override  // x8.n, x8.o
    boolean hasFlexibleNullability(g arg1);

    @Override  // x8.n, x8.o
    boolean hasRecursiveBounds(m arg1, l arg2);

    @Override  // x8.n, x8.o
    boolean identicalArguments(i arg1, i arg2);

    @Override  // x8.n, x8.o
    g intersectTypes(List arg1);

    @Override  // x8.n, x8.o
    boolean isAnyConstructor(l arg1);

    @Override  // x8.n, x8.o
    boolean isCapturedType(g arg1);

    @Override  // x8.n, x8.o
    boolean isClassType(i arg1);

    @Override  // x8.n, x8.o
    boolean isClassTypeConstructor(l arg1);

    @Override  // x8.n, x8.o
    boolean isCommonFinalClassConstructor(l arg1);

    @Override  // x8.n, x8.o
    boolean isDefinitelyNotNullType(g arg1);

    @Override  // x8.n, x8.o
    boolean isDenotable(l arg1);

    @Override  // x8.n, x8.o
    boolean isDynamic(g arg1);

    @Override  // x8.n, x8.o
    boolean isError(g arg1);

    @Override  // x8.n, x8.o
    boolean isIntegerLiteralType(i arg1);

    @Override  // x8.n, x8.o
    boolean isIntegerLiteralTypeConstructor(l arg1);

    @Override  // x8.n, x8.o
    boolean isIntersection(l arg1);

    @Override  // x8.n, x8.o
    boolean isMarkedNullable(g arg1);

    @Override  // x8.n, x8.o
    boolean isMarkedNullable(i arg1);

    @Override  // x8.n, x8.o
    boolean isNotNullTypeParameter(g arg1);

    @Override  // x8.n, x8.o
    boolean isNothing(g arg1);

    @Override  // x8.n, x8.o
    boolean isNothingConstructor(l arg1);

    @Override  // x8.n, x8.o
    boolean isNullableType(g arg1);

    @Override  // x8.n, x8.o
    boolean isOldCapturedType(b arg1);

    @Override  // x8.n, x8.o
    boolean isPrimitiveType(i arg1);

    @Override  // x8.n, x8.o
    boolean isProjectionNotNull(b arg1);

    @Override  // x8.n, x8.o
    boolean isSingleClassifierType(i arg1);

    @Override  // x8.n, x8.o
    boolean isStarProjection(k arg1);

    @Override  // x8.n, x8.o
    boolean isStubType(i arg1);

    @Override  // x8.n, x8.o
    boolean isStubTypeForBuilderInference(i arg1);

    @Override  // x8.n, x8.o
    boolean isTypeVariableType(g arg1);

    @Override  // x8.n, x8.o
    i lowerBound(e arg1);

    @Override  // x8.n, x8.o
    i lowerBoundIfFlexible(g arg1);

    @Override  // x8.n, x8.o
    g lowerType(b arg1);

    @Override  // x8.n, x8.o
    g makeDefinitelyNotNullOrNotNull(g arg1);

    @Override  // x8.n, x8.o
    i original(c arg1);

    @Override  // x8.n, x8.o
    i originalIfDefinitelyNotNullable(i arg1);

    @Override  // x8.n, x8.o
    int parametersCount(l arg1);

    @Override  // x8.n, x8.o
    Collection possibleIntegerTypes(i arg1);

    @Override  // x8.n, x8.o
    k projection(a arg1);

    @Override  // x8.n, x8.o
    int size(j arg1);

    @Override  // x8.n, x8.o
    v0 substitutionSupertypePolicy(i arg1);

    @Override  // x8.n, x8.o
    Collection supertypes(l arg1);

    @Override  // x8.n, x8.o
    a typeConstructor(b arg1);

    @Override  // x8.n, x8.o
    l typeConstructor(g arg1);

    @Override  // x8.n, x8.o
    l typeConstructor(i arg1);

    @Override  // x8.n, x8.o
    i upperBound(e arg1);

    @Override  // x8.n, x8.o
    i upperBoundIfFlexible(g arg1);

    @Override  // x8.n, x8.o
    g withNullability(g arg1, boolean arg2);

    @Override  // x8.n, x8.o
    i withNullability(i arg1, boolean arg2);
}

