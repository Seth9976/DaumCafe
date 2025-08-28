package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import X7.e;
import java.lang.reflect.Field;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.z;
import kotlin.text.N;

public final class DescriptorRendererOptionsImpl implements o {
    public final p A;
    public final p B;
    public final p C;
    public final p D;
    public final p E;
    public final p F;
    public final p G;
    public final p H;
    public final p I;
    public final p J;
    public final p K;
    public final p L;
    public final p M;
    public final p N;
    public final p O;
    public final p P;
    public final p Q;
    public final p R;
    public final p S;
    public final p T;
    public final p U;
    public final p V;
    public static final z[] W;
    public boolean a;
    public final p b;
    public final p c;
    public final p d;
    public final p e;
    public final p f;
    public final p g;
    public final p h;
    public final p i;
    public final p j;
    public final p k;
    public final p l;
    public final p m;
    public final p n;
    public final p o;
    public final p p;
    public final p q;
    public final p r;
    public final p s;
    public final p t;
    public final p u;
    public final p v;
    public final p w;
    public final p x;
    public final p y;
    public final p z;

    static {
        DescriptorRendererOptionsImpl.W = new z[]{G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), G.mutableProperty1(new MutablePropertyReference1Impl(G.getOrCreateKotlinClass(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};
    }

    public DescriptorRendererOptionsImpl() {
        super();
        this.b = new p(c.INSTANCE, this);
        this.c = new p(Boolean.TRUE, this);
        this.d = new p(Boolean.TRUE, this);
        this.e = new p(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS, this);
        this.f = new p(Boolean.FALSE, this);
        this.g = new p(Boolean.FALSE, this);
        this.h = new p(Boolean.FALSE, this);
        this.i = new p(Boolean.FALSE, this);
        this.j = new p(Boolean.FALSE, this);
        this.k = new p(Boolean.TRUE, this);
        this.l = new p(Boolean.FALSE, this);
        this.m = new p(Boolean.FALSE, this);
        this.n = new p(Boolean.FALSE, this);
        this.o = new p(Boolean.TRUE, this);
        this.p = new p(Boolean.TRUE, this);
        this.q = new p(Boolean.FALSE, this);
        this.r = new p(Boolean.FALSE, this);
        this.s = new p(Boolean.FALSE, this);
        this.t = new p(Boolean.FALSE, this);
        this.u = new p(Boolean.FALSE, this);
        this.v = new p(Boolean.FALSE, this);
        this.w = new p(Boolean.FALSE, this);
        this.x = new p(kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2.INSTANCE, this);
        this.y = new p(kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2.INSTANCE, this);
        this.z = new p(Boolean.TRUE, this);
        this.A = new p(OverrideRenderingPolicy.RENDER_OPEN, this);
        this.B = new p(g.INSTANCE, this);
        this.C = new p(RenderingFormat.PLAIN, this);
        this.D = new p(ParameterNameRenderingPolicy.ALL, this);
        this.E = new p(Boolean.FALSE, this);
        this.F = new p(Boolean.FALSE, this);
        this.G = new p(PropertyAccessorRenderingPolicy.DEBUG, this);
        this.H = new p(Boolean.FALSE, this);
        this.I = new p(Boolean.FALSE, this);
        this.J = new p(T0.emptySet(), this);
        this.K = new p(q.INSTANCE.getInternalAnnotationsForResolve(), this);
        this.L = new p(null, this);
        this.M = new p(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS, this);
        this.N = new p(Boolean.FALSE, this);
        this.O = new p(Boolean.TRUE, this);
        this.P = new p(Boolean.TRUE, this);
        this.Q = new p(Boolean.FALSE, this);
        this.R = new p(Boolean.TRUE, this);
        this.S = new p(Boolean.TRUE, this);
        new p(Boolean.FALSE, this);
        this.T = new p(Boolean.FALSE, this);
        this.U = new p(Boolean.FALSE, this);
        this.V = new p(Boolean.TRUE, this);

        final class kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2();
            }

            public kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.defaultParameterValueRenderer.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((z0)object0));
            }

            public final String invoke(z0 z00) {
                A.checkNotNullParameter(z00, "it");
                return "...";
            }
        }


        final class kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2();
            }

            public kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl.typeNormalizer.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }

            public final L invoke(L l0) {
                A.checkNotNullParameter(l0, "it");
                return l0;
            }
        }

    }

    public final DescriptorRendererOptionsImpl copy() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl0 = new DescriptorRendererOptionsImpl();
        Class class0 = DescriptorRendererOptionsImpl.class;
        Field[] arr_field = class0.getDeclaredFields();
        A.checkNotNullExpressionValue(arr_field, "this::class.java.declaredFields");
        for(int v = 0; v < arr_field.length; ++v) {
            Field field0 = arr_field[v];
            if((field0.getModifiers() & 8) == 0) {
                field0.setAccessible(true);
                Object object0 = field0.get(this);
                e e0 = object0 instanceof e ? ((e)object0) : null;
                if(e0 != null) {
                    String s = field0.getName();
                    A.checkNotNullExpressionValue(s, "field.name");
                    N.startsWith$default(s, "is", false, 2, null);
                    d d0 = G.getOrCreateKotlinClass(class0);
                    String s1 = field0.getName();
                    StringBuilder stringBuilder0 = new StringBuilder("get");
                    String s2 = field0.getName();
                    A.checkNotNullExpressionValue(s2, "field.name");
                    if(s2.length() > 0) {
                        String s3 = s2.substring(1);
                        A.checkNotNullExpressionValue(s3, "this as java.lang.String).substring(startIndex)");
                        s2 = Character.toUpperCase(s2.charAt(0)) + s3;
                    }
                    stringBuilder0.append(s2);
                    field0.set(descriptorRendererOptionsImpl0, new p(e0.getValue(this, new PropertyReference1Impl(d0, s1, stringBuilder0.toString())), descriptorRendererOptionsImpl0));
                }
            }
        }
        return descriptorRendererOptionsImpl0;
    }

    public boolean getActualPropertiesInPrimaryConstructor() {
        return ((Boolean)this.s.getValue(this, DescriptorRendererOptionsImpl.W[17])).booleanValue();
    }

    public boolean getAlwaysRenderModifiers() {
        return ((Boolean)this.N.getValue(this, DescriptorRendererOptionsImpl.W[38])).booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return (AnnotationArgumentsRenderingPolicy)this.M.getValue(this, DescriptorRendererOptionsImpl.W[37]);
    }

    public l getAnnotationFilter() {
        return (l)this.L.getValue(this, DescriptorRendererOptionsImpl.W[36]);
    }

    public boolean getBoldOnlyForNamesInHtml() {
        return ((Boolean)this.U.getValue(this, DescriptorRendererOptionsImpl.W[46])).booleanValue();
    }

    public boolean getClassWithPrimaryConstructor() {
        return ((Boolean)this.i.getValue(this, DescriptorRendererOptionsImpl.W[7])).booleanValue();
    }

    public kotlin.reflect.jvm.internal.impl.renderer.d getClassifierNamePolicy() {
        return (kotlin.reflect.jvm.internal.impl.renderer.d)this.b.getValue(this, DescriptorRendererOptionsImpl.W[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public boolean getDebugMode() {
        return ((Boolean)this.h.getValue(this, DescriptorRendererOptionsImpl.W[6])).booleanValue();
    }

    public l getDefaultParameterValueRenderer() {
        return (l)this.y.getValue(this, DescriptorRendererOptionsImpl.W[23]);
    }

    public boolean getEachAnnotationOnNewLine() {
        return ((Boolean)this.I.getValue(this, DescriptorRendererOptionsImpl.W[33])).booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public boolean getEnhancedTypes() {
        return ((Boolean)this.m.getValue(this, DescriptorRendererOptionsImpl.W[11])).booleanValue();
    }

    public Set getExcludedAnnotationClasses() {
        return (Set)this.J.getValue(this, DescriptorRendererOptionsImpl.W[34]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public Set getExcludedTypeAnnotationClasses() {
        return (Set)this.K.getValue(this, DescriptorRendererOptionsImpl.W[35]);
    }

    public boolean getIncludeAdditionalModifiers() {
        return ((Boolean)this.R.getValue(this, DescriptorRendererOptionsImpl.W[42])).booleanValue();
    }

    public boolean getIncludeAnnotationArguments() {
        return n.getIncludeAnnotationArguments(this);
    }

    public boolean getIncludeEmptyAnnotationArguments() {
        return n.getIncludeEmptyAnnotationArguments(this);
    }

    public boolean getIncludePropertyConstant() {
        return ((Boolean)this.u.getValue(this, DescriptorRendererOptionsImpl.W[19])).booleanValue();
    }

    public boolean getInformativeErrorType() {
        return ((Boolean)this.V.getValue(this, DescriptorRendererOptionsImpl.W[0x2F])).booleanValue();
    }

    public Set getModifiers() {
        return (Set)this.e.getValue(this, DescriptorRendererOptionsImpl.W[3]);
    }

    public boolean getNormalizedVisibilities() {
        return ((Boolean)this.n.getValue(this, DescriptorRendererOptionsImpl.W[12])).booleanValue();
    }

    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return (OverrideRenderingPolicy)this.A.getValue(this, DescriptorRendererOptionsImpl.W[25]);
    }

    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return (ParameterNameRenderingPolicy)this.D.getValue(this, DescriptorRendererOptionsImpl.W[28]);
    }

    public boolean getParameterNamesInFunctionalTypes() {
        return ((Boolean)this.S.getValue(this, DescriptorRendererOptionsImpl.W[43])).booleanValue();
    }

    public boolean getPresentableUnresolvedTypes() {
        return ((Boolean)this.T.getValue(this, DescriptorRendererOptionsImpl.W[45])).booleanValue();
    }

    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return (PropertyAccessorRenderingPolicy)this.G.getValue(this, DescriptorRendererOptionsImpl.W[0x1F]);
    }

    public boolean getReceiverAfterName() {
        return ((Boolean)this.E.getValue(this, DescriptorRendererOptionsImpl.W[29])).booleanValue();
    }

    public boolean getRenderCompanionObjectName() {
        return ((Boolean)this.F.getValue(this, DescriptorRendererOptionsImpl.W[30])).booleanValue();
    }

    public boolean getRenderConstructorDelegation() {
        return ((Boolean)this.q.getValue(this, DescriptorRendererOptionsImpl.W[15])).booleanValue();
    }

    public boolean getRenderConstructorKeyword() {
        return ((Boolean)this.O.getValue(this, DescriptorRendererOptionsImpl.W[39])).booleanValue();
    }

    public boolean getRenderDefaultAnnotationArguments() {
        return ((Boolean)this.H.getValue(this, DescriptorRendererOptionsImpl.W[0x20])).booleanValue();
    }

    public boolean getRenderDefaultModality() {
        return ((Boolean)this.p.getValue(this, DescriptorRendererOptionsImpl.W[14])).booleanValue();
    }

    public boolean getRenderDefaultVisibility() {
        return ((Boolean)this.o.getValue(this, DescriptorRendererOptionsImpl.W[13])).booleanValue();
    }

    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return ((Boolean)this.r.getValue(this, DescriptorRendererOptionsImpl.W[16])).booleanValue();
    }

    public boolean getRenderTypeExpansions() {
        return ((Boolean)this.Q.getValue(this, DescriptorRendererOptionsImpl.W[41])).booleanValue();
    }

    public boolean getRenderUnabbreviatedType() {
        return ((Boolean)this.P.getValue(this, DescriptorRendererOptionsImpl.W[40])).booleanValue();
    }

    public boolean getSecondaryConstructorsAsPrimary() {
        return ((Boolean)this.z.getValue(this, DescriptorRendererOptionsImpl.W[24])).booleanValue();
    }

    public boolean getStartFromDeclarationKeyword() {
        return ((Boolean)this.g.getValue(this, DescriptorRendererOptionsImpl.W[5])).booleanValue();
    }

    public boolean getStartFromName() {
        return ((Boolean)this.f.getValue(this, DescriptorRendererOptionsImpl.W[4])).booleanValue();
    }

    public RenderingFormat getTextFormat() {
        return (RenderingFormat)this.C.getValue(this, DescriptorRendererOptionsImpl.W[27]);
    }

    public l getTypeNormalizer() {
        return (l)this.x.getValue(this, DescriptorRendererOptionsImpl.W[22]);
    }

    public boolean getUninferredTypeParameterAsName() {
        return ((Boolean)this.t.getValue(this, DescriptorRendererOptionsImpl.W[18])).booleanValue();
    }

    public boolean getUnitReturnType() {
        return ((Boolean)this.k.getValue(this, DescriptorRendererOptionsImpl.W[9])).booleanValue();
    }

    public h getValueParametersHandler() {
        return (h)this.B.getValue(this, DescriptorRendererOptionsImpl.W[26]);
    }

    public boolean getVerbose() {
        return ((Boolean)this.j.getValue(this, DescriptorRendererOptionsImpl.W[8])).booleanValue();
    }

    public boolean getWithDefinedIn() {
        return ((Boolean)this.c.getValue(this, DescriptorRendererOptionsImpl.W[1])).booleanValue();
    }

    public boolean getWithSourceFileForTopLevel() {
        return ((Boolean)this.d.getValue(this, DescriptorRendererOptionsImpl.W[2])).booleanValue();
    }

    public boolean getWithoutReturnType() {
        return ((Boolean)this.l.getValue(this, DescriptorRendererOptionsImpl.W[10])).booleanValue();
    }

    public boolean getWithoutSuperTypes() {
        return ((Boolean)this.w.getValue(this, DescriptorRendererOptionsImpl.W[21])).booleanValue();
    }

    public boolean getWithoutTypeParameters() {
        return ((Boolean)this.v.getValue(this, DescriptorRendererOptionsImpl.W[20])).booleanValue();
    }

    public final boolean isLocked() {
        return this.a;
    }

    public final void lock() {
        this.a = true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy0) {
        A.checkNotNullParameter(annotationArgumentsRenderingPolicy0, "<set-?>");
        this.M.setValue(this, DescriptorRendererOptionsImpl.W[37], annotationArgumentsRenderingPolicy0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setClassifierNamePolicy(kotlin.reflect.jvm.internal.impl.renderer.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.b.setValue(this, DescriptorRendererOptionsImpl.W[0], d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setDebugMode(boolean z) {
        this.h.setValue(this, DescriptorRendererOptionsImpl.W[6], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setExcludedTypeAnnotationClasses(Set set0) {
        A.checkNotNullParameter(set0, "<set-?>");
        this.K.setValue(this, DescriptorRendererOptionsImpl.W[35], set0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setModifiers(Set set0) {
        A.checkNotNullParameter(set0, "<set-?>");
        this.e.setValue(this, DescriptorRendererOptionsImpl.W[3], set0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy parameterNameRenderingPolicy0) {
        A.checkNotNullParameter(parameterNameRenderingPolicy0, "<set-?>");
        this.D.setValue(this, DescriptorRendererOptionsImpl.W[28], parameterNameRenderingPolicy0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setReceiverAfterName(boolean z) {
        this.E.setValue(this, DescriptorRendererOptionsImpl.W[29], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setRenderCompanionObjectName(boolean z) {
        this.F.setValue(this, DescriptorRendererOptionsImpl.W[30], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setStartFromName(boolean z) {
        this.f.setValue(this, DescriptorRendererOptionsImpl.W[4], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setTextFormat(RenderingFormat renderingFormat0) {
        A.checkNotNullParameter(renderingFormat0, "<set-?>");
        this.C.setValue(this, DescriptorRendererOptionsImpl.W[27], renderingFormat0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setVerbose(boolean z) {
        this.j.setValue(this, DescriptorRendererOptionsImpl.W[8], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithDefinedIn(boolean z) {
        this.c.setValue(this, DescriptorRendererOptionsImpl.W[1], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithoutSuperTypes(boolean z) {
        this.w.setValue(this, DescriptorRendererOptionsImpl.W[21], Boolean.valueOf(z));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithoutTypeParameters(boolean z) {
        this.v.setValue(this, DescriptorRendererOptionsImpl.W[20], Boolean.valueOf(z));
    }
}

