package x8;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.v0;

public interface o extends s {
    boolean areEqualTypeConstructors(l arg1, l arg2);

    int argumentsCount(g arg1);

    j asArgumentList(i arg1);

    b asCapturedType(i arg1);

    c asDefinitelyNotNullType(i arg1);

    d asDynamicType(e arg1);

    e asFlexibleType(g arg1);

    h asRawType(e arg1);

    i asSimpleType(g arg1);

    k asTypeArgument(g arg1);

    i captureFromArguments(i arg1, CaptureStatus arg2);

    CaptureStatus captureStatus(b arg1);

    List fastCorrespondingSupertypes(i arg1, l arg2);

    k get(j arg1, int arg2);

    k getArgument(g arg1, int arg2);

    k getArgumentOrNull(i arg1, int arg2);

    List getArguments(g arg1);

    m getParameter(l arg1, int arg2);

    List getParameters(l arg1);

    g getType(k arg1);

    m getTypeParameter(t arg1);

    m getTypeParameterClassifier(l arg1);

    List getUpperBounds(m arg1);

    TypeVariance getVariance(k arg1);

    TypeVariance getVariance(m arg1);

    boolean hasFlexibleNullability(g arg1);

    boolean hasRecursiveBounds(m arg1, l arg2);

    @Override  // x8.s
    boolean identicalArguments(i arg1, i arg2);

    g intersectTypes(List arg1);

    boolean isAnyConstructor(l arg1);

    boolean isCapturedType(g arg1);

    boolean isClassType(i arg1);

    boolean isClassTypeConstructor(l arg1);

    boolean isCommonFinalClassConstructor(l arg1);

    boolean isDefinitelyNotNullType(g arg1);

    boolean isDenotable(l arg1);

    boolean isDynamic(g arg1);

    boolean isError(g arg1);

    boolean isIntegerLiteralType(i arg1);

    boolean isIntegerLiteralTypeConstructor(l arg1);

    boolean isIntersection(l arg1);

    boolean isMarkedNullable(g arg1);

    boolean isMarkedNullable(i arg1);

    boolean isNotNullTypeParameter(g arg1);

    boolean isNothing(g arg1);

    boolean isNothingConstructor(l arg1);

    boolean isNullableType(g arg1);

    boolean isOldCapturedType(b arg1);

    boolean isPrimitiveType(i arg1);

    boolean isProjectionNotNull(b arg1);

    boolean isSingleClassifierType(i arg1);

    boolean isStarProjection(k arg1);

    boolean isStubType(i arg1);

    boolean isStubTypeForBuilderInference(i arg1);

    boolean isTypeVariableType(g arg1);

    i lowerBound(e arg1);

    i lowerBoundIfFlexible(g arg1);

    g lowerType(b arg1);

    g makeDefinitelyNotNullOrNotNull(g arg1);

    i original(c arg1);

    i originalIfDefinitelyNotNullable(i arg1);

    int parametersCount(l arg1);

    Collection possibleIntegerTypes(i arg1);

    k projection(a arg1);

    int size(j arg1);

    v0 substitutionSupertypePolicy(i arg1);

    Collection supertypes(l arg1);

    a typeConstructor(b arg1);

    l typeConstructor(g arg1);

    l typeConstructor(i arg1);

    i upperBound(e arg1);

    i upperBoundIfFlexible(g arg1);

    g withNullability(g arg1, boolean arg2);

    i withNullability(i arg1, boolean arg2);
}

