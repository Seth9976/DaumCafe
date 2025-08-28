package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.D;
import kotlin.reflect.jvm.internal.impl.load.java.b;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.c;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.checker.q;
import kotlin.reflect.jvm.internal.impl.types.checker.t;
import x8.m;
import x8.o;
import x8.r;

public final class p extends AbstractSignatureParts {
    public final a a;
    public final boolean b;
    public final g c;
    public final AnnotationQualifierApplicabilityType d;
    public final boolean e;

    public p(a a0, boolean z, g g0, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType0, boolean z1) {
        A.checkNotNullParameter(g0, "containerContext");
        A.checkNotNullParameter(annotationQualifierApplicabilityType0, "containerApplicabilityType");
        super();
        this.a = a0;
        this.b = z;
        this.c = g0;
        this.d = annotationQualifierApplicabilityType0;
        this.e = z1;
    }

    public p(a a0, boolean z, g g0, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType0, boolean z1, int v, s s0) {
        if((v & 16) != 0) {
            z1 = false;
        }
        this(a0, z, g0, annotationQualifierApplicabilityType0, z1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean forceWarning(Object object0, x8.g g0) {
        return this.forceWarning(((d)object0), g0);
    }

    // 去混淆评级： 低(40)
    public boolean forceWarning(d d0, x8.g g0) {
        A.checkNotNullParameter(d0, "<this>");
        return d0 instanceof h && ((h)d0).isIdeExternalAnnotation() || d0 instanceof LazyJavaAnnotationDescriptor && !this.getEnableImprovementsInStrictMode() && (((LazyJavaAnnotationDescriptor)d0).isFreshlySupportedTypeUseAnnotation() || this.getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) || g0 != null && n.isPrimitiveArray(((L)g0)) && this.getAnnotationTypeQualifierResolver().isTypeUseAnnotation(d0) && !((c)this.c.getComponents().getSettings()).getEnhancePrimitiveArrays();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public b getAnnotationTypeQualifierResolver() {
        return this.getAnnotationTypeQualifierResolver();
    }

    public kotlin.reflect.jvm.internal.impl.load.java.d getAnnotationTypeQualifierResolver() {
        return this.c.getComponents().getAnnotationTypeQualifierResolver();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public Iterable getAnnotations(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return ((L)g0).getAnnotations();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public Iterable getContainerAnnotations() {
        a a0 = this.a;
        if(a0 != null) {
            Iterable iterable0 = a0.getAnnotations();
            if(iterable0 != null) {
                return iterable0;
            }
        }
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public AnnotationQualifierApplicabilityType getContainerApplicabilityType() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public D getContainerDefaultTypeQualifiers() {
        return this.c.getDefaultTypeQualifiers();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean getContainerIsVarargParameter() {
        return this.a instanceof z0 && ((i0)(((z0)this.a))).getVarargElementType() != null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean getEnableImprovementsInStrictMode() {
        return ((c)this.c.getComponents().getSettings()).getTypeEnhancementImprovementsInStrictMode();
    }

    public L getEnhancedForWarnings(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return T0.getEnhancement(((L)g0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public x8.g getEnhancedForWarnings(x8.g g0) {
        return this.getEnhancedForWarnings(g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public f getFqNameUnsafe(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = R0.getClassDescriptor(((L)g0));
        return f0 == null ? null : kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean getSkipRawTypeArguments() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public o getTypeSystem() {
        return this.getTypeSystem();
    }

    public r getTypeSystem() {
        return t.INSTANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean isArrayOrPrimitiveArray(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return n.isArrayOrPrimitiveArray(((L)g0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean isCovariant() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean isEqual(x8.g g0, x8.g g1) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(g1, "other");
        return ((q)this.c.getComponents().getKotlinTypeChecker()).equalTypes(((L)g0), ((L)g1));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean isFromJava(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return m0 instanceof kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts
    public boolean isNotNullTypeParameterCompat(x8.g g0) {
        A.checkNotNullParameter(g0, "<this>");
        return ((L)g0).unwrap() instanceof i;
    }
}

