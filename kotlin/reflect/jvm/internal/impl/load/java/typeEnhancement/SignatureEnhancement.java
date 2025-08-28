package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.s;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.O;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.t;

public final class SignatureEnhancement {
    public final f a;

    public SignatureEnhancement(f f0) {
        A.checkNotNullParameter(f0, "typeEnhancement");
        super();
        this.a = f0;
    }

    public final L a(a a0, b b0, boolean z, g g0, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType0, r r0, boolean z1, l l0) {
        p p0 = new p(b0, z, g0, annotationQualifierApplicabilityType0, false, 16, null);
        L l1 = (L)l0.invoke(a0);
        Collection collection0 = a0.getOverriddenDescriptors();
        A.checkNotNullExpressionValue(collection0, "overriddenDescriptors");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            A.checkNotNullExpressionValue(((c)object0), "it");
            arrayList0.add(((L)l0.invoke(((c)object0))));
        }
        l l2 = p0.computeIndexedQualifiers(l1, arrayList0, r0, z1);
        return this.a.enhance(l1, l2, p0.getSkipRawTypeArguments());
    }

    public final Collection enhanceSignatures(g g0, Collection collection0) {
        L l7;
        boolean z4;
        boolean z2;
        g g5;
        r r0;
        kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.l l2;
        L l1;
        g g3;
        c c1;
        i i0;
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(collection0, "platformSignatures");
        Collection collection1 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            c c0 = (c)object0;
            if(c0 instanceof a) {
                a a0 = (a)c0;
                boolean z = true;
                if(a0.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE || a0.getOriginal().getOverriddenDescriptors().size() != 1) {
                    h h0 = s.getTopLevelContainingClassifier(c0);
                    if(h0 == null) {
                        i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)c0).getAnnotations();
                    }
                    else {
                        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = h0 instanceof LazyJavaClassDescriptor ? ((LazyJavaClassDescriptor)h0) : null;
                        List list0 = lazyJavaClassDescriptor0 == null ? null : lazyJavaClassDescriptor0.getModuleAnnotations();
                        if(list0 == null || list0.isEmpty()) {
                            i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)c0).getAnnotations();
                        }
                        else {
                            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                            for(Object object1: list0) {
                                arrayList0.add(new LazyJavaAnnotationDescriptor(g0, ((i8.a)object1), true));
                            }
                            List list1 = s0.plus(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)c0).getAnnotations(), arrayList0);
                            i0 = i.Companion.create(list1);
                        }
                    }
                    g g1 = ContextKt.copyWithNewDefaultTypeQualifiers(g0, i0);
                    if(c0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.g) {
                        Y y0 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.g)c0).getGetter();
                        if(y0 != null && !y0.isDefault()) {
                            Y y1 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.g)c0).getGetter();
                            A.checkNotNull(y1);
                            c1 = y1;
                        }
                    }
                    else {
                        c1 = c0;
                    }
                    if(a0.getExtensionReceiverParameter() == null) {
                        l1 = null;
                    }
                    else {
                        kotlin.reflect.jvm.internal.impl.descriptors.L l0 = c1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L ? ((kotlin.reflect.jvm.internal.impl.descriptors.L)c1) : null;
                        z0 z00 = l0 == null ? null : ((z0)l0.getUserData(kotlin.reflect.jvm.internal.impl.load.java.descriptors.f.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER));
                        SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1 signatureEnhancement$enhanceSignature$receiverTypeEnhancement$10 = SignatureEnhancement.enhanceSignature.receiverTypeEnhancement.1.INSTANCE;
                        if(z00 == null) {
                            g3 = g1;
                        }
                        else {
                            g g2 = ContextKt.copyWithNewDefaultTypeQualifiers(g1, ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)z00).getAnnotations());
                            if(g2 != null) {
                                g3 = g2;
                            }
                        }
                        l1 = this.a(((a)c0), z00, false, g3, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, null, false, signatureEnhancement$enhanceSignature$receiverTypeEnhancement$10);
                    }
                    kotlin.reflect.jvm.internal.impl.load.java.descriptors.f f0 = c0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)c0) : null;
                    if(f0 == null) {
                        l2 = null;
                    }
                    else {
                        m m0 = f0.getContainingDeclaration();
                        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String s = Z.computeJvmDescriptor$default(f0, false, false, 3, null);
                        String s1 = kotlin.reflect.jvm.internal.impl.load.kotlin.Y.signature(SignatureBuildingComponents.INSTANCE, ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0), s);
                        if(s1 != null) {
                            l2 = (kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.l)k.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(s1);
                        }
                    }
                    if(l2 != null) {
                        l2.getParametersInfo().size();
                        a0.getValueParameters().size();
                    }
                    boolean z1 = (O.isJspecifyEnabledInStrictMode(g0.getComponents().getJavaTypeEnhancementState()) || ((kotlin.reflect.jvm.internal.impl.load.java.lazy.c)g1.getComponents().getSettings()).getIgnoreNullabilityForErasedValueParameters()) && O.hasErasedValueParameters(c0);
                    List list2 = c1.getValueParameters();
                    A.checkNotNullExpressionValue(list2, "annotationOwnerForMember.valueParameters");
                    ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
                    for(Object object2: list2) {
                        z0 z01 = (z0)object2;
                        if(l2 == null) {
                            r0 = null;
                        }
                        else {
                            List list3 = l2.getParametersInfo();
                            if(list3 != null) {
                                r0 = (r)s0.getOrNull(list3, ((kotlin.reflect.jvm.internal.impl.descriptors.impl.i0)z01).getIndex());
                            }
                        }
                        SignatureEnhancement.enhanceSignature.valueParameterEnhancements.1.1 signatureEnhancement$enhanceSignature$valueParameterEnhancements$1$10 = new SignatureEnhancement.enhanceSignature.valueParameterEnhancements.1.1(z01);
                        if(z01 == null) {
                            g5 = g1;
                        }
                        else {
                            g g4 = ContextKt.copyWithNewDefaultTypeQualifiers(g1, ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.b)z01).getAnnotations());
                            if(g4 != null) {
                                g5 = g4;
                            }
                        }
                        arrayList1.add(this.a(((a)c0), z01, false, g5, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, r0, z1, signatureEnhancement$enhanceSignature$valueParameterEnhancements$1$10));
                    }
                    h0 h00 = c0 instanceof h0 ? ((h0)c0) : null;
                    L l3 = this.a(((a)c0), c1, true, g1, (h00 == null || !kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c.isJavaField(h00) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD), (l2 == null ? null : l2.getReturnTypeInfo()), false, SignatureEnhancement.enhanceSignature.returnTypeEnhancement.1.INSTANCE);
                    L l4 = a0.getReturnType();
                    A.checkNotNull(l4);
                    SignatureEnhancement.containsFunctionN.1 signatureEnhancement$containsFunctionN$10 = SignatureEnhancement.containsFunctionN.1.INSTANCE;
                    if(R0.contains(l4, signatureEnhancement$containsFunctionN$10)) {
                        z4 = true;
                    }
                    else {
                        k0 k00 = a0.getExtensionReceiverParameter();
                        if(k00 == null) {
                            z2 = false;
                        }
                        else {
                            L l5 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k00).getType();
                            if(l5 != null) {
                                z2 = R0.contains(l5, signatureEnhancement$containsFunctionN$10);
                            }
                        }
                        if(!z2) {
                            boolean z3 = false;
                            List list4 = a0.getValueParameters();
                            A.checkNotNullExpressionValue(list4, "valueParameters");
                            Iterable iterable0 = list4;
                            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                                for(Object object3: iterable0) {
                                    L l6 = ((j0)(((z0)object3))).getType();
                                    A.checkNotNullExpressionValue(l6, "it.type");
                                    if(R0.contains(l6, SignatureEnhancement.containsFunctionN.1.INSTANCE)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if(!z3) {
                                z4 = false;
                            }
                        }
                    }
                    Pair pair0 = z4 ? t.to(q8.c.getDEPRECATED_FUNCTION_KEY(), new kotlin.reflect.jvm.internal.impl.load.java.g(c0)) : null;
                    if(l1 != null || l3 != null) {
                    label_126:
                        if(l1 == null) {
                            k0 k01 = a0.getExtensionReceiverParameter();
                            l7 = k01 == null ? null : ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k01).getType();
                        }
                        else {
                            l7 = l1;
                        }
                        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
                        int v = 0;
                        for(Object object5: arrayList1) {
                            if(v < 0) {
                                kotlin.collections.h0.throwIndexOverflow();
                            }
                            L l8 = (L)object5;
                            if(l8 == null) {
                                l8 = ((j0)(((z0)a0.getValueParameters().get(v)))).getType();
                                A.checkNotNullExpressionValue(l8, "valueParameters[index].type");
                            }
                            arrayList2.add(l8);
                            ++v;
                        }
                        if(l3 == null) {
                            l3 = a0.getReturnType();
                            A.checkNotNull(l3);
                        }
                        c0 = a0.enhance(l7, arrayList2, l3, pair0);
                        A.checkNotNull(c0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
                    }
                    else {
                        if(!arrayList1.isEmpty()) {
                            for(Object object4: arrayList1) {
                                if(((L)object4) == null) {
                                    continue;
                                }
                                goto label_125;
                            }
                        }
                        z = false;
                    label_125:
                        if(z || pair0 != null) {
                            goto label_126;
                        }
                    }
                }
            }
            ((ArrayList)collection1).add(c0);
        }
        return collection1;
    }

    public final L enhanceSuperType(L l0, g g0) {
        A.checkNotNullParameter(l0, "type");
        A.checkNotNullParameter(g0, "context");
        p p0 = new p(null, false, g0, AnnotationQualifierApplicabilityType.TYPE_USE, true);
        l l1 = p0.computeIndexedQualifiers(l0, kotlin.collections.h0.emptyList(), null, false);
        L l2 = this.a.enhance(l0, l1, p0.getSkipRawTypeArguments());
        return l2 == null ? l0 : l2;
    }

    public final List enhanceTypeParameterBounds(v0 v00, List list0, g g0) {
        A.checkNotNullParameter(v00, "typeParameter");
        A.checkNotNullParameter(list0, "bounds");
        A.checkNotNullParameter(g0, "context");
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            L l0 = (L)object0;
            if(!TypeUtilsKt.contains(l0, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1.INSTANCE)) {
                p p0 = new p(v00, false, g0, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null);
                l l1 = p0.computeIndexedQualifiers(l0, kotlin.collections.h0.emptyList(), null, false);
                L l2 = this.a.enhance(l0, l1, p0.getSkipRawTypeArguments());
                if(l2 != null) {
                    l0 = l2;
                }
            }
            ((ArrayList)list1).add(l0);
        }
        return list1;

        final class kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceTypeParameterBounds.1.1() {
                super(1);
            }

            public final Boolean invoke(U0 u00) {
                A.checkNotNullParameter(u00, "it");
                return Boolean.valueOf(u00 instanceof S);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U0)object0));
            }
        }

    }
}

