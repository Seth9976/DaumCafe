package kotlin.reflect.jvm.internal.impl.renderer;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.U0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.builtins.h;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f0;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.u;
import kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import kotlin.reflect.jvm.internal.impl.resolve.constants.w;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.V0;
import kotlin.reflect.jvm.internal.impl.types.X;
import kotlin.reflect.jvm.internal.impl.types.b0;
import kotlin.reflect.jvm.internal.impl.types.s;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.text.T;
import kotlin.text.Y;

public final class DescriptorRendererImpl extends i implements o {
    public final DescriptorRendererOptionsImpl a;
    public final l b;

    public DescriptorRendererImpl(DescriptorRendererOptionsImpl descriptorRendererOptionsImpl0) {
        A.checkNotNullParameter(descriptorRendererOptionsImpl0, "options");
        super();
        this.a = descriptorRendererOptionsImpl0;
        descriptorRendererOptionsImpl0.isLocked();
        this.b = n.lazy(new a() {
            {
                DescriptorRendererImpl.this = descriptorRendererImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final DescriptorRendererImpl invoke() {
                i i0 = DescriptorRendererImpl.this.withOptions(kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1.INSTANCE);
                A.checkNotNull(i0, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
                return (DescriptorRendererImpl)i0;

                final class kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1 extends Lambda implements U7.l {
                    public static final kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1 INSTANCE;

                    static {
                        kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1();
                    }

                    public kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.functionTypeAnnotationsRenderer.2.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((o)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0) {
                        A.checkNotNullParameter(o0, "$this$withOptions");
                        o0.setExcludedTypeAnnotationClasses(U0.plus(o0.getExcludedTypeAnnotationClasses(), h0.listOf(new d[]{r.extensionFunctionType, r.contextFunctionTypeParams})));
                    }
                }

            }
        });
    }

    public final void A(B0 b00, StringBuilder stringBuilder0, boolean z) {
        if(z || !(b00 instanceof z0)) {
            stringBuilder0.append(this.j((b00.isVar() ? "var" : "val")));
            stringBuilder0.append(" ");
        }
    }

    public final void B(z0 z00, boolean z, StringBuilder stringBuilder0, boolean z1) {
        boolean z2;
        if(z1) {
            stringBuilder0.append(this.j("value-parameter"));
            stringBuilder0.append(" ");
        }
        if(this.getVerbose()) {
            stringBuilder0.append("/*");
            stringBuilder0.append(((i0)z00).getIndex());
            stringBuilder0.append("*/ ");
        }
        e e0 = null;
        this.c(stringBuilder0, z00, null);
        this.n(stringBuilder0, ((i0)z00).isCrossinline(), "crossinline");
        this.n(stringBuilder0, ((i0)z00).isNoinline(), "noinline");
        if(this.getRenderPrimaryConstructorParametersAsProperties()) {
            b b0 = ((i0)z00).getContainingDeclaration();
            if(b0 instanceof e) {
                e0 = (e)b0;
            }
            z2 = e0 == null || !((kotlin.reflect.jvm.internal.impl.descriptors.impl.n)e0).isPrimary() ? false : true;
        }
        else {
            z2 = false;
        }
        if(z2) {
            this.n(stringBuilder0, this.getActualPropertiesInPrimaryConstructor(), "actual");
        }
        kotlin.reflect.jvm.internal.impl.types.L l0 = ((i0)z00).getType();
        A.checkNotNullExpressionValue(l0, "variable.type");
        kotlin.reflect.jvm.internal.impl.types.L l1 = ((i0)z00).getVarargElementType();
        this.n(stringBuilder0, l1 != null, "vararg");
        if(z2 || z1 && !this.getStartFromName()) {
            this.A(((i0)z00), stringBuilder0, z2);
        }
        if(z) {
            this.o(((i0)z00), stringBuilder0, z1);
            stringBuilder0.append(": ");
        }
        stringBuilder0.append(this.renderType((l1 == null ? l0 : l1)));
        if(this.getIncludePropertyConstant()) {
            g g0 = ((i0)z00).getCompileTimeInitializer();
            if(g0 != null) {
                stringBuilder0.append(" = ");
                stringBuilder0.append(this.a(this.e(g0)));
            }
        }
        if(this.getVerbose() && l1 != null) {
            stringBuilder0.append(" /*");
            stringBuilder0.append(this.renderType(l0));
            stringBuilder0.append("*/");
        }
        if(this.getDefaultParameterValueRenderer() != null && (this.getDebugMode() ? ((i0)z00).declaresDefaultValue() : DescriptorUtilsKt.declaresOrInheritsDefaultValue(((i0)z00)))) {
            U7.l l2 = this.getDefaultParameterValueRenderer();
            A.checkNotNull(l2);
            stringBuilder0.append(" = " + ((String)l2.invoke(((i0)z00))));
        }
    }

    public final void C(Collection collection0, boolean z, StringBuilder stringBuilder0) {
        boolean z1 = true;
        switch(kotlin.reflect.jvm.internal.impl.renderer.l.$EnumSwitchMapping$1[this.getParameterNameRenderingPolicy().ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                if(z) {
                    z1 = false;
                }
                break;
            }
            case 3: {
                z1 = false;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        int v = collection0.size();
        ((kotlin.reflect.jvm.internal.impl.renderer.g)this.getValueParametersHandler()).appendBeforeValueParameters(v, stringBuilder0);
        int v1 = 0;
        for(Object object0: collection0) {
            ((kotlin.reflect.jvm.internal.impl.renderer.g)this.getValueParametersHandler()).appendBeforeValueParameter(((z0)object0), v1, v, stringBuilder0);
            this.B(((z0)object0), z1, stringBuilder0, false);
            ((kotlin.reflect.jvm.internal.impl.renderer.g)this.getValueParametersHandler()).appendAfterValueParameter(((z0)object0), v1, v, stringBuilder0);
            ++v1;
        }
        ((kotlin.reflect.jvm.internal.impl.renderer.g)this.getValueParametersHandler()).appendAfterValueParameters(v, stringBuilder0);
    }

    public final boolean D(G g0, StringBuilder stringBuilder0) {
        if(!this.getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if(this.getNormalizedVisibilities()) {
            g0 = g0.normalize();
        }
        if(!this.getRenderDefaultVisibility() && A.areEqual(g0, F.DEFAULT_VISIBILITY)) {
            return false;
        }
        stringBuilder0.append(this.j(g0.getInternalDisplayName()));
        stringBuilder0.append(" ");
        return true;
    }

    public final void E(List list0, StringBuilder stringBuilder0) {
        if(this.getWithoutTypeParameters()) {
            return;
        }
        ArrayList arrayList0 = new ArrayList(0);
        for(Object object0: list0) {
            v0 v00 = (v0)object0;
            List list1 = v00.getUpperBounds();
            A.checkNotNullExpressionValue(list1, "typeParameter.upperBounds");
            for(Object object1: s0.drop(list1, 1)) {
                kotlin.reflect.jvm.internal.impl.name.i i0 = v00.getName();
                A.checkNotNullExpressionValue(i0, "typeParameter.name");
                A.checkNotNullExpressionValue(((kotlin.reflect.jvm.internal.impl.types.L)object1), "it");
                arrayList0.add(this.renderName(i0, false) + " : " + this.renderType(((kotlin.reflect.jvm.internal.impl.types.L)object1)));
            }
        }
        if(!arrayList0.isEmpty()) {
            stringBuilder0.append(" ");
            stringBuilder0.append(this.j("where"));
            stringBuilder0.append(" ");
            s0.joinTo$default(arrayList0, stringBuilder0, ", ", null, null, 0, null, null, 0x7C, null);
        }
    }

    public static boolean F(kotlin.reflect.jvm.internal.impl.types.L l0) {
        if(h.isBuiltinFunctionalType(l0)) {
            Iterable iterable0 = l0.getArguments();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(((E0)object0).isStarProjection()) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final String a(String s) {
        return this.getTextFormat().escape(s);
    }

    public static final void access$renderAccessorModifiers(DescriptorRendererImpl descriptorRendererImpl0, g0 g00, StringBuilder stringBuilder0) {
        descriptorRendererImpl0.l(g00, stringBuilder0);
    }

    public static final void access$renderClass(DescriptorRendererImpl descriptorRendererImpl0, f f0, StringBuilder stringBuilder0) {
        descriptorRendererImpl0.getClass();
        boolean z = f0.getKind() == ClassKind.ENUM_ENTRY;
        if(!descriptorRendererImpl0.getStartFromName()) {
            descriptorRendererImpl0.c(stringBuilder0, f0, null);
            List list0 = f0.getContextReceivers();
            A.checkNotNullExpressionValue(list0, "klass.contextReceivers");
            descriptorRendererImpl0.f(list0, stringBuilder0);
            if(!z) {
                G g0 = f0.getVisibility();
                A.checkNotNullExpressionValue(g0, "klass.visibility");
                descriptorRendererImpl0.D(g0, stringBuilder0);
            }
            if((f0.getKind() != ClassKind.INTERFACE || f0.getModality() != Modality.ABSTRACT) && (!f0.getKind().isSingleton() || f0.getModality() != Modality.FINAL)) {
                Modality modality0 = f0.getModality();
                A.checkNotNullExpressionValue(modality0, "klass.modality");
                Modality modality1 = DescriptorRendererImpl.b(f0);
                if(descriptorRendererImpl0.getRenderDefaultModality() || modality0 != modality1) {
                    descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.MODALITY), y8.a.toLowerCaseAsciiOnly(modality0.name()));
                }
            }
            descriptorRendererImpl0.l(f0, stringBuilder0);
            descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.INNER) && f0.isInner(), "inner");
            descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.DATA) && f0.isData(), "data");
            descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.INLINE) && f0.isInline(), "inline");
            descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.VALUE) && f0.isValue(), "value");
            descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.FUN) && f0.isFun(), "fun");
            stringBuilder0.append(descriptorRendererImpl0.j(i.Companion.getClassifierKindPrefix(f0)));
        }
        if(kotlin.reflect.jvm.internal.impl.resolve.f.isCompanionObject(f0)) {
            if(descriptorRendererImpl0.getRenderCompanionObjectName()) {
                if(descriptorRendererImpl0.getStartFromName()) {
                    stringBuilder0.append("companion object");
                }
                DescriptorRendererImpl.w(stringBuilder0);
                m m0 = f0.getContainingDeclaration();
                if(m0 != null) {
                    stringBuilder0.append("of ");
                    kotlin.reflect.jvm.internal.impl.name.i i0 = m0.getName();
                    A.checkNotNullExpressionValue(i0, "containingDeclaration.name");
                    stringBuilder0.append(descriptorRendererImpl0.renderName(i0, false));
                }
            }
            if(descriptorRendererImpl0.getVerbose() || !A.areEqual(f0.getName(), k.DEFAULT_NAME_FOR_COMPANION_OBJECT)) {
                if(!descriptorRendererImpl0.getStartFromName()) {
                    DescriptorRendererImpl.w(stringBuilder0);
                }
                kotlin.reflect.jvm.internal.impl.name.i i1 = f0.getName();
                A.checkNotNullExpressionValue(i1, "descriptor.name");
                stringBuilder0.append(descriptorRendererImpl0.renderName(i1, true));
            }
        }
        else {
            if(!descriptorRendererImpl0.getStartFromName()) {
                DescriptorRendererImpl.w(stringBuilder0);
            }
            descriptorRendererImpl0.o(f0, stringBuilder0, true);
        }
        if(!z) {
            List list1 = f0.getDeclaredTypeParameters();
            A.checkNotNullExpressionValue(list1, "klass.declaredTypeParameters");
            descriptorRendererImpl0.z(list1, stringBuilder0, false);
            descriptorRendererImpl0.d(f0, stringBuilder0);
            if(!f0.getKind().isSingleton() && descriptorRendererImpl0.getClassWithPrimaryConstructor()) {
                e e0 = f0.getUnsubstitutedPrimaryConstructor();
                if(e0 != null) {
                    stringBuilder0.append(" ");
                    descriptorRendererImpl0.c(stringBuilder0, e0, null);
                    G g1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getVisibility();
                    A.checkNotNullExpressionValue(g1, "primaryConstructor.visibility");
                    descriptorRendererImpl0.D(g1, stringBuilder0);
                    stringBuilder0.append(descriptorRendererImpl0.j("constructor"));
                    List list2 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getValueParameters();
                    A.checkNotNullExpressionValue(list2, "primaryConstructor.valueParameters");
                    descriptorRendererImpl0.C(list2, e0.hasSynthesizedParameterNames(), stringBuilder0);
                }
            }
            if(!descriptorRendererImpl0.getWithoutSuperTypes() && !kotlin.reflect.jvm.internal.impl.builtins.n.isNothing(f0.getDefaultType())) {
                Collection collection0 = f0.getTypeConstructor().getSupertypes();
                A.checkNotNullExpressionValue(collection0, "klass.typeConstructor.supertypes");
                if(!collection0.isEmpty()) {
                    if(collection0.size() == 1) {
                        Object object0 = collection0.iterator().next();
                        if(!kotlin.reflect.jvm.internal.impl.builtins.n.isAnyOrNullableAny(((kotlin.reflect.jvm.internal.impl.types.L)object0))) {
                            goto label_69;
                        }
                    }
                    else {
                    label_69:
                        DescriptorRendererImpl.w(stringBuilder0);
                        stringBuilder0.append(": ");
                        s0.joinTo$default(collection0, stringBuilder0, ", ", null, null, 0, null, new DescriptorRendererImpl.renderSuperTypes.1(descriptorRendererImpl0), 60, null);
                    }
                }
            }
            descriptorRendererImpl0.E(list1, stringBuilder0);
        }
    }

    public static final String access$renderConstant(DescriptorRendererImpl descriptorRendererImpl0, g g0) {
        return descriptorRendererImpl0.e(g0);
    }

    public static final void access$renderConstructor(DescriptorRendererImpl descriptorRendererImpl0, kotlin.reflect.jvm.internal.impl.descriptors.l l0, StringBuilder stringBuilder0) {
        boolean z;
        descriptorRendererImpl0.getClass();
        descriptorRendererImpl0.c(stringBuilder0, l0, null);
        if(!descriptorRendererImpl0.a.getRenderDefaultVisibility() && l0.getConstructedClass().getModality() == Modality.SEALED) {
            z = false;
        }
        else {
            G g0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)l0).getVisibility();
            A.checkNotNullExpressionValue(g0, "constructor.visibility");
            z = descriptorRendererImpl0.D(g0, stringBuilder0);
        }
        descriptorRendererImpl0.k(stringBuilder0, l0);
        boolean z1 = descriptorRendererImpl0.getRenderConstructorKeyword() || !l0.isPrimary() || z;
        if(z1) {
            stringBuilder0.append(descriptorRendererImpl0.j("constructor"));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i i0 = l0.getContainingDeclaration();
        A.checkNotNullExpressionValue(i0, "constructor.containingDeclaration");
        if(descriptorRendererImpl0.getSecondaryConstructorsAsPrimary()) {
            if(z1) {
                stringBuilder0.append(" ");
            }
            descriptorRendererImpl0.o(i0, stringBuilder0, true);
            List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)l0).getTypeParameters();
            A.checkNotNullExpressionValue(list0, "constructor.typeParameters");
            descriptorRendererImpl0.z(list0, stringBuilder0, false);
        }
        List list1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)l0).getValueParameters();
        A.checkNotNullExpressionValue(list1, "constructor.valueParameters");
        descriptorRendererImpl0.C(list1, l0.hasSynthesizedParameterNames(), stringBuilder0);
        if(descriptorRendererImpl0.getRenderConstructorDelegation() && !l0.isPrimary() && i0 instanceof f) {
            e e0 = ((f)i0).getUnsubstitutedPrimaryConstructor();
            if(e0 != null) {
                List list2 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getValueParameters();
                A.checkNotNullExpressionValue(list2, "primaryConstructor.valueParameters");
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list2) {
                    i0 i00 = (i0)(((z0)object0));
                    if(!i00.declaresDefaultValue() && i00.getVarargElementType() == null) {
                        arrayList0.add(object0);
                    }
                }
                if(!arrayList0.isEmpty()) {
                    stringBuilder0.append(" : ");
                    stringBuilder0.append(descriptorRendererImpl0.j("this"));
                    stringBuilder0.append(s0.joinToString$default(arrayList0, ", ", "(", ")", 0, null, DescriptorRendererImpl.renderConstructor.1.INSTANCE, 24, null));
                }
            }
        }
        if(descriptorRendererImpl0.getSecondaryConstructorsAsPrimary()) {
            List list3 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)l0).getTypeParameters();
            A.checkNotNullExpressionValue(list3, "constructor.typeParameters");
            descriptorRendererImpl0.E(list3, stringBuilder0);
        }
    }

    public static final void access$renderFunction(DescriptorRendererImpl descriptorRendererImpl0, kotlin.reflect.jvm.internal.impl.descriptors.L l0, StringBuilder stringBuilder0) {
        boolean z1;
        if(!descriptorRendererImpl0.getStartFromName()) {
            if(!descriptorRendererImpl0.getStartFromDeclarationKeyword()) {
                descriptorRendererImpl0.c(stringBuilder0, l0, null);
                List list0 = l0.getContextReceiverParameters();
                A.checkNotNullExpressionValue(list0, "function.contextReceiverParameters");
                descriptorRendererImpl0.f(list0, stringBuilder0);
                G g0 = l0.getVisibility();
                A.checkNotNullExpressionValue(g0, "function.visibility");
                descriptorRendererImpl0.D(g0, stringBuilder0);
                descriptorRendererImpl0.m(stringBuilder0, l0);
                if(descriptorRendererImpl0.getIncludeAdditionalModifiers()) {
                    descriptorRendererImpl0.l(l0, stringBuilder0);
                }
                boolean z = false;
                descriptorRendererImpl0.r(stringBuilder0, l0);
                if(descriptorRendererImpl0.getIncludeAdditionalModifiers()) {
                    if(l0.isOperator()) {
                        z1 = true;
                        Collection collection0 = l0.getOverriddenDescriptors();
                        A.checkNotNullExpressionValue(collection0, "functionDescriptor.overriddenDescriptors");
                        if(!collection0.isEmpty()) {
                            for(Object object0: collection0) {
                                if(((kotlin.reflect.jvm.internal.impl.descriptors.L)object0).isOperator()) {
                                    if(descriptorRendererImpl0.getAlwaysRenderModifiers()) {
                                        break;
                                    }
                                    z1 = false;
                                    break;
                                }
                            }
                        }
                    }
                    else {
                        z1 = false;
                    }
                    if(l0.isInfix()) {
                        Collection collection1 = l0.getOverriddenDescriptors();
                        A.checkNotNullExpressionValue(collection1, "functionDescriptor.overriddenDescriptors");
                        if(!collection1.isEmpty()) {
                            for(Object object1: collection1) {
                                if(!((kotlin.reflect.jvm.internal.impl.descriptors.L)object1).isInfix()) {
                                    continue;
                                }
                                if(descriptorRendererImpl0.getAlwaysRenderModifiers()) {
                                    z = true;
                                }
                                goto label_42;
                            }
                        }
                        z = true;
                    }
                label_42:
                    descriptorRendererImpl0.n(stringBuilder0, l0.isTailrec(), "tailrec");
                    descriptorRendererImpl0.n(stringBuilder0, l0.isSuspend(), "suspend");
                    descriptorRendererImpl0.n(stringBuilder0, l0.isInline(), "inline");
                    descriptorRendererImpl0.n(stringBuilder0, z, "infix");
                    descriptorRendererImpl0.n(stringBuilder0, z1, "operator");
                }
                else {
                    descriptorRendererImpl0.n(stringBuilder0, l0.isSuspend(), "suspend");
                }
                descriptorRendererImpl0.k(stringBuilder0, l0);
                if(descriptorRendererImpl0.getVerbose()) {
                    if(l0.isHiddenToOvercomeSignatureClash()) {
                        stringBuilder0.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if(l0.isHiddenForResolutionEverywhereBesideSupercalls()) {
                        stringBuilder0.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            stringBuilder0.append(descriptorRendererImpl0.j("fun"));
            stringBuilder0.append(" ");
            List list1 = l0.getTypeParameters();
            A.checkNotNullExpressionValue(list1, "function.typeParameters");
            descriptorRendererImpl0.z(list1, stringBuilder0, true);
            descriptorRendererImpl0.u(stringBuilder0, l0);
        }
        descriptorRendererImpl0.o(l0, stringBuilder0, true);
        List list2 = l0.getValueParameters();
        A.checkNotNullExpressionValue(list2, "function.valueParameters");
        descriptorRendererImpl0.C(list2, l0.hasSynthesizedParameterNames(), stringBuilder0);
        descriptorRendererImpl0.v(stringBuilder0, l0);
        kotlin.reflect.jvm.internal.impl.types.L l1 = l0.getReturnType();
        if(!descriptorRendererImpl0.getWithoutReturnType() && (descriptorRendererImpl0.getUnitReturnType() || l1 == null || !kotlin.reflect.jvm.internal.impl.builtins.n.isUnit(l1))) {
            stringBuilder0.append(": ");
            stringBuilder0.append((l1 == null ? "[NULL]" : descriptorRendererImpl0.renderType(l1)));
        }
        List list3 = l0.getTypeParameters();
        A.checkNotNullExpressionValue(list3, "function.typeParameters");
        descriptorRendererImpl0.E(list3, stringBuilder0);
    }

    public static final void access$renderPackageFragment(DescriptorRendererImpl descriptorRendererImpl0, Z z0, StringBuilder stringBuilder0) {
        descriptorRendererImpl0.getClass();
        descriptorRendererImpl0.s(((Q)z0).getFqName(), "package-fragment", stringBuilder0);
        if(descriptorRendererImpl0.getDebugMode()) {
            stringBuilder0.append(" in ");
            descriptorRendererImpl0.o(((Q)z0).getContainingDeclaration(), stringBuilder0, false);
        }
    }

    public static final void access$renderPackageView(DescriptorRendererImpl descriptorRendererImpl0, d0 d00, StringBuilder stringBuilder0) {
        descriptorRendererImpl0.getClass();
        descriptorRendererImpl0.s(((LazyPackageViewDescriptorImpl)d00).getFqName(), "package", stringBuilder0);
        if(descriptorRendererImpl0.getDebugMode()) {
            stringBuilder0.append(" in context of ");
            descriptorRendererImpl0.o(((LazyPackageViewDescriptorImpl)d00).getModule(), stringBuilder0, false);
        }
    }

    public static final void access$renderProperty(DescriptorRendererImpl descriptorRendererImpl0, kotlin.reflect.jvm.internal.impl.descriptors.h0 h00, StringBuilder stringBuilder0) {
        if(!descriptorRendererImpl0.getStartFromName()) {
            if(!descriptorRendererImpl0.getStartFromDeclarationKeyword()) {
                if(descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
                    descriptorRendererImpl0.c(stringBuilder0, h00, null);
                    J j0 = h00.getBackingField();
                    if(j0 != null) {
                        descriptorRendererImpl0.c(stringBuilder0, j0, AnnotationUseSiteTarget.FIELD);
                    }
                    J j1 = h00.getDelegateField();
                    if(j1 != null) {
                        descriptorRendererImpl0.c(stringBuilder0, j1, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
                    }
                    if(descriptorRendererImpl0.getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
                        kotlin.reflect.jvm.internal.impl.descriptors.i0 i00 = h00.getGetter();
                        if(i00 != null) {
                            descriptorRendererImpl0.c(stringBuilder0, i00, AnnotationUseSiteTarget.PROPERTY_GETTER);
                        }
                        j0 j00 = h00.getSetter();
                        if(j00 != null) {
                            descriptorRendererImpl0.c(stringBuilder0, j00, AnnotationUseSiteTarget.PROPERTY_SETTER);
                            List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.Z)j00).getValueParameters();
                            A.checkNotNullExpressionValue(list0, "setter.valueParameters");
                            z0 z00 = (z0)s0.single(list0);
                            A.checkNotNullExpressionValue(z00, "it");
                            descriptorRendererImpl0.c(stringBuilder0, z00, AnnotationUseSiteTarget.SETTER_PARAMETER);
                        }
                    }
                }
                List list1 = h00.getContextReceiverParameters();
                A.checkNotNullExpressionValue(list1, "property.contextReceiverParameters");
                descriptorRendererImpl0.f(list1, stringBuilder0);
                G g0 = h00.getVisibility();
                A.checkNotNullExpressionValue(g0, "property.visibility");
                descriptorRendererImpl0.D(g0, stringBuilder0);
                descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.CONST) && h00.isConst(), "const");
                descriptorRendererImpl0.l(h00, stringBuilder0);
                descriptorRendererImpl0.m(stringBuilder0, h00);
                descriptorRendererImpl0.r(stringBuilder0, h00);
                descriptorRendererImpl0.n(stringBuilder0, descriptorRendererImpl0.getModifiers().contains(DescriptorRendererModifier.LATEINIT) && h00.isLateInit(), "lateinit");
                descriptorRendererImpl0.k(stringBuilder0, h00);
            }
            descriptorRendererImpl0.A(h00, stringBuilder0, false);
            List list2 = h00.getTypeParameters();
            A.checkNotNullExpressionValue(list2, "property.typeParameters");
            descriptorRendererImpl0.z(list2, stringBuilder0, true);
            descriptorRendererImpl0.u(stringBuilder0, h00);
        }
        descriptorRendererImpl0.o(h00, stringBuilder0, true);
        stringBuilder0.append(": ");
        kotlin.reflect.jvm.internal.impl.types.L l0 = h00.getType();
        A.checkNotNullExpressionValue(l0, "property.type");
        stringBuilder0.append(descriptorRendererImpl0.renderType(l0));
        descriptorRendererImpl0.v(stringBuilder0, h00);
        if(descriptorRendererImpl0.getIncludePropertyConstant()) {
            g g1 = h00.getCompileTimeInitializer();
            if(g1 != null) {
                stringBuilder0.append(" = ");
                stringBuilder0.append(descriptorRendererImpl0.a(descriptorRendererImpl0.e(g1)));
            }
        }
        List list3 = h00.getTypeParameters();
        A.checkNotNullExpressionValue(list3, "property.typeParameters");
        descriptorRendererImpl0.E(list3, stringBuilder0);
    }

    public static final void access$renderTypeAlias(DescriptorRendererImpl descriptorRendererImpl0, u0 u00, StringBuilder stringBuilder0) {
        descriptorRendererImpl0.getClass();
        descriptorRendererImpl0.c(stringBuilder0, u00, null);
        G g0 = ((AbstractTypeAliasDescriptor)u00).getVisibility();
        A.checkNotNullExpressionValue(g0, "typeAlias.visibility");
        descriptorRendererImpl0.D(g0, stringBuilder0);
        descriptorRendererImpl0.l(((AbstractTypeAliasDescriptor)u00), stringBuilder0);
        stringBuilder0.append(descriptorRendererImpl0.j("typealias"));
        stringBuilder0.append(" ");
        descriptorRendererImpl0.o(((AbstractTypeAliasDescriptor)u00), stringBuilder0, true);
        List list0 = ((AbstractTypeAliasDescriptor)u00).getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list0, "typeAlias.declaredTypeParameters");
        descriptorRendererImpl0.z(list0, stringBuilder0, false);
        descriptorRendererImpl0.d(((AbstractTypeAliasDescriptor)u00), stringBuilder0);
        stringBuilder0.append(" = ");
        stringBuilder0.append(descriptorRendererImpl0.renderType(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m)(((AbstractTypeAliasDescriptor)u00))).getUnderlyingType()));
    }

    public static Modality b(O o0) {
        if(o0 instanceof f) {
            return ((f)o0).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        m m0 = o0.getContainingDeclaration();
        f f0 = m0 instanceof f ? ((f)m0) : null;
        if(f0 == null) {
            return Modality.FINAL;
        }
        if(!(o0 instanceof c)) {
            return Modality.FINAL;
        }
        Collection collection0 = ((c)o0).getOverriddenDescriptors();
        A.checkNotNullExpressionValue(collection0, "this.overriddenDescriptors");
        if(!collection0.isEmpty() && f0.getModality() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if(f0.getKind() == ClassKind.INTERFACE && !A.areEqual(((c)o0).getVisibility(), F.PRIVATE)) {
            return ((c)o0).getModality() == Modality.ABSTRACT ? Modality.ABSTRACT : Modality.OPEN;
        }
        return Modality.FINAL;
    }

    public final void c(StringBuilder stringBuilder0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.a a0, AnnotationUseSiteTarget annotationUseSiteTarget0) {
        if(!this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            return;
        }
        Set set0 = a0 instanceof kotlin.reflect.jvm.internal.impl.types.L ? this.getExcludedTypeAnnotationClasses() : this.getExcludedAnnotationClasses();
        U7.l l0 = this.getAnnotationFilter();
        for(Object object0: a0.getAnnotations()) {
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d0 = (kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0;
            if(!s0.contains(set0, d0.getFqName()) && !A.areEqual(d0.getFqName(), r.parameterName) && (l0 == null || ((Boolean)l0.invoke(d0)).booleanValue())) {
                stringBuilder0.append(this.renderAnnotation(d0, annotationUseSiteTarget0));
                if(this.getEachAnnotationOnNewLine()) {
                    stringBuilder0.append('\n');
                    A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
                }
                else {
                    stringBuilder0.append(" ");
                }
            }
        }
    }

    public final void d(kotlin.reflect.jvm.internal.impl.descriptors.i i0, StringBuilder stringBuilder0) {
        List list0 = i0.getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list0, "classifier.declaredTypeParameters");
        List list1 = i0.getTypeConstructor().getParameters();
        A.checkNotNullExpressionValue(list1, "classifier.typeConstructor.parameters");
        if(this.getVerbose() && i0.isInner() && list1.size() > list0.size()) {
            stringBuilder0.append(" /*captured type parameters: ");
            this.y(list1.subList(list0.size(), list1.size()), stringBuilder0);
            stringBuilder0.append("*/");
        }
    }

    public final String e(g g0) {
        if(g0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            return s0.joinToString$default(((Iterable)((kotlin.reflect.jvm.internal.impl.resolve.constants.b)g0).getValue()), ", ", "{", "}", 0, null, new DescriptorRendererImpl.renderConstant.1(this), 24, null);
        }
        if(g0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.a) {
            return T.removePrefix(i.renderAnnotation$default(this, ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)((kotlin.reflect.jvm.internal.impl.resolve.constants.a)g0).getValue()), null, 2, null), "@");
        }
        if(g0 instanceof x) {
            w w0 = (w)((x)g0).getValue();
            if(w0 instanceof u) {
                return ((u)w0).getType() + "::class";
            }
            if(!(w0 instanceof v)) {
                throw new NoWhenBranchMatchedException();
            }
            String s = ((v)w0).getClassId().asSingleFqName().asString();
            A.checkNotNullExpressionValue(s, "classValue.classId.asSingleFqName().asString()");
            int v = ((v)w0).getArrayDimensions();
            for(int v1 = 0; v1 < v; ++v1) {
                s = "kotlin.Array<" + s + '>';
            }
            return s + "::class";
        }
        return g0.toString();
    }

    public final void f(List list0, StringBuilder stringBuilder0) {
        if(!list0.isEmpty()) {
            stringBuilder0.append("context(");
            int v = 0;
            for(Object object0: list0) {
                this.c(stringBuilder0, ((k0)object0), AnnotationUseSiteTarget.RECEIVER);
                kotlin.reflect.jvm.internal.impl.types.L l0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)(((k0)object0))).getType();
                A.checkNotNullExpressionValue(l0, "contextReceiver.type");
                stringBuilder0.append(this.i(l0));
                if(v == h0.getLastIndex(list0)) {
                    stringBuilder0.append(") ");
                }
                else {
                    stringBuilder0.append(", ");
                }
                ++v;
            }
        }
    }

    public final void g(StringBuilder stringBuilder0, kotlin.reflect.jvm.internal.impl.types.T t0) {
        this.c(stringBuilder0, t0, null);
        s s0 = t0 instanceof s ? ((s)t0) : null;
        kotlin.reflect.jvm.internal.impl.types.T t1 = s0 == null ? null : s0.getOriginal();
        if(N.isError(t0)) {
            if(TypeUtilsKt.isUnresolvedType(t0) && this.getPresentableUnresolvedTypes()) {
                stringBuilder0.append(this.h(v8.i.INSTANCE.unresolvedTypeAsItIs(t0)));
                goto label_22;
            }
            if(!(t0 instanceof v8.g) || this.getInformativeErrorType()) {
                stringBuilder0.append(t0.getConstructor().toString());
            }
            else {
                stringBuilder0.append(((v8.g)t0).getDebugMessage());
            }
            stringBuilder0.append(this.renderTypeArguments(t0.getArguments()));
            goto label_22;
        }
        if(!(t0 instanceof b0)) {
            if(!(t1 instanceof b0)) {
                x0 x00 = t0.getConstructor();
                f0 f00 = TypeParameterUtilsKt.buildPossiblyInnerType(t0);
                if(f00 == null) {
                    stringBuilder0.append(this.renderTypeConstructor(x00));
                    stringBuilder0.append(this.renderTypeArguments(t0.getArguments()));
                }
                else {
                    this.t(stringBuilder0, f00);
                }
            label_22:
                if(t0.isMarkedNullable()) {
                    stringBuilder0.append("?");
                }
                if(X.isDefinitelyNotNullType(t0)) {
                    stringBuilder0.append(" & Any");
                }
                return;
            }
            ((b0)t1).getOriginalTypeVariable();
            throw null;
        }
        ((b0)t0).getOriginalTypeVariable();
        throw null;
    }

    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.a.getActualPropertiesInPrimaryConstructor();
    }

    public boolean getAlwaysRenderModifiers() {
        return this.a.getAlwaysRenderModifiers();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.a.getAnnotationArgumentsRenderingPolicy();
    }

    public U7.l getAnnotationFilter() {
        return this.a.getAnnotationFilter();
    }

    public boolean getBoldOnlyForNamesInHtml() {
        return this.a.getBoldOnlyForNamesInHtml();
    }

    public boolean getClassWithPrimaryConstructor() {
        return this.a.getClassWithPrimaryConstructor();
    }

    public kotlin.reflect.jvm.internal.impl.renderer.d getClassifierNamePolicy() {
        return this.a.getClassifierNamePolicy();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public boolean getDebugMode() {
        return this.a.getDebugMode();
    }

    public U7.l getDefaultParameterValueRenderer() {
        return this.a.getDefaultParameterValueRenderer();
    }

    public boolean getEachAnnotationOnNewLine() {
        return this.a.getEachAnnotationOnNewLine();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public boolean getEnhancedTypes() {
        return this.a.getEnhancedTypes();
    }

    public Set getExcludedAnnotationClasses() {
        return this.a.getExcludedAnnotationClasses();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public Set getExcludedTypeAnnotationClasses() {
        return this.a.getExcludedTypeAnnotationClasses();
    }

    public boolean getIncludeAdditionalModifiers() {
        return this.a.getIncludeAdditionalModifiers();
    }

    public boolean getIncludeAnnotationArguments() {
        return this.a.getIncludeAnnotationArguments();
    }

    public boolean getIncludeEmptyAnnotationArguments() {
        return this.a.getIncludeEmptyAnnotationArguments();
    }

    public boolean getIncludePropertyConstant() {
        return this.a.getIncludePropertyConstant();
    }

    public boolean getInformativeErrorType() {
        return this.a.getInformativeErrorType();
    }

    public Set getModifiers() {
        return this.a.getModifiers();
    }

    public boolean getNormalizedVisibilities() {
        return this.a.getNormalizedVisibilities();
    }

    public final DescriptorRendererOptionsImpl getOptions() {
        return this.a;
    }

    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.a.getOverrideRenderingPolicy();
    }

    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.a.getParameterNameRenderingPolicy();
    }

    public boolean getParameterNamesInFunctionalTypes() {
        return this.a.getParameterNamesInFunctionalTypes();
    }

    public boolean getPresentableUnresolvedTypes() {
        return this.a.getPresentableUnresolvedTypes();
    }

    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.a.getPropertyAccessorRenderingPolicy();
    }

    public boolean getReceiverAfterName() {
        return this.a.getReceiverAfterName();
    }

    public boolean getRenderCompanionObjectName() {
        return this.a.getRenderCompanionObjectName();
    }

    public boolean getRenderConstructorDelegation() {
        return this.a.getRenderConstructorDelegation();
    }

    public boolean getRenderConstructorKeyword() {
        return this.a.getRenderConstructorKeyword();
    }

    public boolean getRenderDefaultAnnotationArguments() {
        return this.a.getRenderDefaultAnnotationArguments();
    }

    public boolean getRenderDefaultModality() {
        return this.a.getRenderDefaultModality();
    }

    public boolean getRenderDefaultVisibility() {
        return this.a.getRenderDefaultVisibility();
    }

    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.a.getRenderPrimaryConstructorParametersAsProperties();
    }

    public boolean getRenderTypeExpansions() {
        return this.a.getRenderTypeExpansions();
    }

    public boolean getRenderUnabbreviatedType() {
        return this.a.getRenderUnabbreviatedType();
    }

    public boolean getSecondaryConstructorsAsPrimary() {
        return this.a.getSecondaryConstructorsAsPrimary();
    }

    public boolean getStartFromDeclarationKeyword() {
        return this.a.getStartFromDeclarationKeyword();
    }

    public boolean getStartFromName() {
        return this.a.getStartFromName();
    }

    public RenderingFormat getTextFormat() {
        return this.a.getTextFormat();
    }

    public U7.l getTypeNormalizer() {
        return this.a.getTypeNormalizer();
    }

    public boolean getUninferredTypeParameterAsName() {
        return this.a.getUninferredTypeParameterAsName();
    }

    public boolean getUnitReturnType() {
        return this.a.getUnitReturnType();
    }

    public kotlin.reflect.jvm.internal.impl.renderer.h getValueParametersHandler() {
        return this.a.getValueParametersHandler();
    }

    public boolean getVerbose() {
        return this.a.getVerbose();
    }

    public boolean getWithDefinedIn() {
        return this.a.getWithDefinedIn();
    }

    public boolean getWithSourceFileForTopLevel() {
        return this.a.getWithSourceFileForTopLevel();
    }

    public boolean getWithoutReturnType() {
        return this.a.getWithoutReturnType();
    }

    public boolean getWithoutSuperTypes() {
        return this.a.getWithoutSuperTypes();
    }

    public boolean getWithoutTypeParameters() {
        return this.a.getWithoutTypeParameters();
    }

    public final String h(String s) {
        switch(kotlin.reflect.jvm.internal.impl.renderer.l.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1: {
                return s;
            }
            case 2: {
                return "<font color=red><b>" + s + "</b></font>";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final String i(kotlin.reflect.jvm.internal.impl.types.L l0) {
        String s = this.renderType(l0);
        return (!DescriptorRendererImpl.F(l0) || R0.isNullableType(l0)) && !(l0 instanceof s) ? s : "(" + s + ')';
    }

    public final String j(String s) {
        switch(kotlin.reflect.jvm.internal.impl.renderer.l.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1: {
                return s;
            }
            case 2: {
                return this.getBoldOnlyForNamesInHtml() ? s : "<b>" + s + "</b>";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void k(StringBuilder stringBuilder0, c c0) {
        if(!this.getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND)) {
            return;
        }
        if(this.getVerbose() && c0.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            stringBuilder0.append("/*");
            stringBuilder0.append(y8.a.toLowerCaseAsciiOnly(c0.getKind().name()));
            stringBuilder0.append("*/ ");
        }
    }

    public final void l(O o0, StringBuilder stringBuilder0) {
        this.n(stringBuilder0, o0.isExternal(), "external");
        boolean z = false;
        this.n(stringBuilder0, this.getModifiers().contains(DescriptorRendererModifier.EXPECT) && o0.isExpect(), "expect");
        if(this.getModifiers().contains(DescriptorRendererModifier.ACTUAL) && o0.isActual()) {
            z = true;
        }
        this.n(stringBuilder0, z, "actual");
    }

    public final void m(StringBuilder stringBuilder0, c c0) {
        if(kotlin.reflect.jvm.internal.impl.resolve.f.isTopLevelDeclaration(c0) && c0.getModality() == Modality.FINAL || this.getOverrideRenderingPolicy() == OverrideRenderingPolicy.RENDER_OVERRIDE && c0.getModality() == Modality.OPEN && !c0.getOverriddenDescriptors().isEmpty()) {
            return;
        }
        Modality modality0 = c0.getModality();
        A.checkNotNullExpressionValue(modality0, "callable.modality");
        Modality modality1 = DescriptorRendererImpl.b(c0);
        if(this.getRenderDefaultModality() || modality0 != modality1) {
            this.n(stringBuilder0, this.getModifiers().contains(DescriptorRendererModifier.MODALITY), y8.a.toLowerCaseAsciiOnly(modality0.name()));
        }
    }

    public final void n(StringBuilder stringBuilder0, boolean z, String s) {
        if(z) {
            stringBuilder0.append(this.j(s));
            stringBuilder0.append(" ");
        }
    }

    public final void o(m m0, StringBuilder stringBuilder0, boolean z) {
        kotlin.reflect.jvm.internal.impl.name.i i0 = m0.getName();
        A.checkNotNullExpressionValue(i0, "descriptor.name");
        stringBuilder0.append(this.renderName(i0, z));
    }

    public final void p(StringBuilder stringBuilder0, kotlin.reflect.jvm.internal.impl.types.L l0) {
        kotlin.reflect.jvm.internal.impl.types.U0 u00 = l0.unwrap();
        kotlin.reflect.jvm.internal.impl.types.a a0 = u00 instanceof kotlin.reflect.jvm.internal.impl.types.a ? ((kotlin.reflect.jvm.internal.impl.types.a)u00) : null;
        if(a0 != null) {
            if(this.getRenderTypeExpansions()) {
                this.q(stringBuilder0, a0.getExpandedType());
                return;
            }
            this.q(stringBuilder0, a0.getAbbreviation());
            if(this.getRenderUnabbreviatedType()) {
                RenderingFormat renderingFormat0 = this.getTextFormat();
                RenderingFormat renderingFormat1 = RenderingFormat.HTML;
                if(renderingFormat0 == renderingFormat1) {
                    stringBuilder0.append("<font color=\"808080\"><i>");
                }
                stringBuilder0.append(" /* = ");
                this.q(stringBuilder0, a0.getExpandedType());
                stringBuilder0.append(" */");
                if(this.getTextFormat() == renderingFormat1) {
                    stringBuilder0.append("</i></font>");
                }
            }
            return;
        }
        this.q(stringBuilder0, l0);
    }

    public final void q(StringBuilder stringBuilder0, kotlin.reflect.jvm.internal.impl.types.L l0) {
        String s;
        kotlin.reflect.jvm.internal.impl.name.i i0;
        if(l0 instanceof V0 && this.getDebugMode() && !((V0)l0).isComputed()) {
            stringBuilder0.append("<Not computed yet>");
            return;
        }
        kotlin.reflect.jvm.internal.impl.types.U0 u00 = l0.unwrap();
        if(u00 instanceof E) {
            stringBuilder0.append(((E)u00).render(this, this));
            return;
        }
        if(u00 instanceof kotlin.reflect.jvm.internal.impl.types.T) {
            if(A.areEqual(((kotlin.reflect.jvm.internal.impl.types.T)u00), R0.CANNOT_INFER_FUNCTION_PARAM_TYPE) || R0.isDontCarePlaceholder(((kotlin.reflect.jvm.internal.impl.types.T)u00))) {
                stringBuilder0.append("???");
            }
            else {
                if(v8.i.isUninferredTypeVariable(((kotlin.reflect.jvm.internal.impl.types.T)u00))) {
                    if(this.getUninferredTypeParameterAsName()) {
                        x0 x00 = ((kotlin.reflect.jvm.internal.impl.types.T)u00).getConstructor();
                        A.checkNotNull(x00, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                        stringBuilder0.append(this.h(((v8.h)x00).getParam(0)));
                        return;
                    }
                    stringBuilder0.append("???");
                    return;
                }
                if(N.isError(((kotlin.reflect.jvm.internal.impl.types.T)u00))) {
                    this.g(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.T)u00));
                    return;
                }
                if(!DescriptorRendererImpl.F(((kotlin.reflect.jvm.internal.impl.types.T)u00))) {
                    this.g(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.T)u00));
                    return;
                }
                int v = stringBuilder0.length();
                ((DescriptorRendererImpl)this.b.getValue()).c(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.T)u00), null);
                boolean z = stringBuilder0.length() != v;
                kotlin.reflect.jvm.internal.impl.types.L l1 = h.getReceiverTypeFromFunctionType(((kotlin.reflect.jvm.internal.impl.types.T)u00));
                List list0 = h.getContextReceiverTypesFromFunctionType(((kotlin.reflect.jvm.internal.impl.types.T)u00));
                if(!list0.isEmpty()) {
                    stringBuilder0.append("context(");
                    for(Object object0: list0.subList(0, h0.getLastIndex(list0))) {
                        this.p(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.L)object0));
                        stringBuilder0.append(", ");
                    }
                    this.p(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.L)s0.last(list0)));
                    stringBuilder0.append(") ");
                }
                boolean z1 = h.isSuspendFunctionType(((kotlin.reflect.jvm.internal.impl.types.T)u00));
                boolean z2 = ((kotlin.reflect.jvm.internal.impl.types.T)u00).isMarkedNullable();
                boolean z3 = z2 || z && l1 != null;
                if(z3) {
                    if(z1) {
                        stringBuilder0.insert(v, '(');
                    }
                    else {
                        if(z) {
                            Y.last(stringBuilder0);
                            if(stringBuilder0.charAt(T.getLastIndex(stringBuilder0) - 1) != 41) {
                                stringBuilder0.insert(T.getLastIndex(stringBuilder0), "()");
                            }
                        }
                        stringBuilder0.append("(");
                    }
                }
                this.n(stringBuilder0, z1, "suspend");
                if(l1 != null) {
                    boolean z4 = DescriptorRendererImpl.F(l1) && !l1.isMarkedNullable() || h.isSuspendFunctionType(l1) || !l1.getAnnotations().isEmpty() || l1 instanceof s;
                    if(z4) {
                        stringBuilder0.append("(");
                    }
                    this.p(stringBuilder0, l1);
                    if(z4) {
                        stringBuilder0.append(")");
                    }
                    stringBuilder0.append(".");
                }
                stringBuilder0.append("(");
                if(!h.isBuiltinExtensionFunctionalType(((kotlin.reflect.jvm.internal.impl.types.T)u00)) || ((kotlin.reflect.jvm.internal.impl.types.T)u00).getArguments().size() > 1) {
                    int v1 = 0;
                    for(Object object1: h.getValueParameterTypesFromFunctionType(((kotlin.reflect.jvm.internal.impl.types.T)u00))) {
                        E0 e00 = (E0)object1;
                        if(v1 > 0) {
                            stringBuilder0.append(", ");
                        }
                        if(this.getParameterNamesInFunctionalTypes()) {
                            kotlin.reflect.jvm.internal.impl.types.L l2 = e00.getType();
                            A.checkNotNullExpressionValue(l2, "typeProjection.type");
                            i0 = h.extractParameterNameFromFunctionTypeArgument(l2);
                        }
                        else {
                            i0 = null;
                        }
                        if(i0 != null) {
                            stringBuilder0.append(this.renderName(i0, false));
                            stringBuilder0.append(": ");
                        }
                        stringBuilder0.append(this.renderTypeProjection(e00));
                        ++v1;
                    }
                }
                else {
                    stringBuilder0.append("???");
                }
                stringBuilder0.append(") ");
                switch(kotlin.reflect.jvm.internal.impl.renderer.l.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
                    case 1: {
                        s = this.a("->");
                        break;
                    }
                    case 2: {
                        s = "&rarr;";
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                stringBuilder0.append(s);
                stringBuilder0.append(" ");
                this.p(stringBuilder0, h.getReturnTypeFromFunctionType(((kotlin.reflect.jvm.internal.impl.types.T)u00)));
                if(z3) {
                    stringBuilder0.append(")");
                }
                if(z2) {
                    stringBuilder0.append("?");
                }
            }
        }
    }

    public final void r(StringBuilder stringBuilder0, c c0) {
        if(!this.getModifiers().contains(DescriptorRendererModifier.OVERRIDE)) {
            return;
        }
        if(!c0.getOverriddenDescriptors().isEmpty() && this.getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            this.n(stringBuilder0, true, "override");
            if(this.getVerbose()) {
                stringBuilder0.append("/*");
                stringBuilder0.append(c0.getOverriddenDescriptors().size());
                stringBuilder0.append("*/ ");
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String render(m m0) {
        A.checkNotNullParameter(m0, "declarationDescriptor");
        StringBuilder stringBuilder0 = new StringBuilder();
        m0.accept(new kotlin.reflect.jvm.internal.impl.renderer.k(this), stringBuilder0);
        if(this.getWithDefinedIn() && !(m0 instanceof Z) && !(m0 instanceof d0)) {
            m m1 = m0.getContainingDeclaration();
            if(m1 != null && !(m1 instanceof U)) {
                stringBuilder0.append(" ");
                stringBuilder0.append(this.renderMessage("defined in"));
                stringBuilder0.append(" ");
                kotlin.reflect.jvm.internal.impl.name.f f0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(m1);
                A.checkNotNullExpressionValue(f0, "getFqName(containingDeclaration)");
                stringBuilder0.append((f0.isRoot() ? "root package" : this.renderFqName(f0)));
                if(this.getWithSourceFileForTopLevel() && m1 instanceof Z && m0 instanceof p) {
                    String s = ((p0)((p)m0).getSource().getContainingFile()).getName();
                    if(s != null) {
                        stringBuilder0.append(" ");
                        stringBuilder0.append(this.renderMessage("in file"));
                        stringBuilder0.append(" ");
                        stringBuilder0.append(s);
                    }
                }
            }
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderAnnotation(kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d0, AnnotationUseSiteTarget annotationUseSiteTarget0) {
        A.checkNotNullParameter(d0, "annotation");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('@');
        if(annotationUseSiteTarget0 != null) {
            stringBuilder0.append(annotationUseSiteTarget0.getRenderName() + ':');
        }
        kotlin.reflect.jvm.internal.impl.types.L l0 = d0.getType();
        stringBuilder0.append(this.renderType(l0));
        if(this.getIncludeAnnotationArguments()) {
            Map map0 = d0.getAllValueArguments();
            List list0 = null;
            f f0 = this.getRenderDefaultAnnotationArguments() ? DescriptorUtilsKt.getAnnotationClass(d0) : null;
            if(f0 != null) {
                e e0 = f0.getUnsubstitutedPrimaryConstructor();
                if(e0 != null) {
                    List list1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)e0).getValueParameters();
                    if(list1 != null) {
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object0: list1) {
                            if(((i0)(((z0)object0))).declaresDefaultValue()) {
                                arrayList0.add(object0);
                            }
                        }
                        ArrayList arrayList1 = new ArrayList(kotlin.collections.i0.collectionSizeOrDefault(arrayList0, 10));
                        for(Object object1: arrayList0) {
                            arrayList1.add(((kotlin.reflect.jvm.internal.impl.descriptors.impl.r)(((z0)object1))).getName());
                        }
                        list0 = arrayList1;
                    }
                }
            }
            if(list0 == null) {
                list0 = h0.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for(Object object2: list0) {
                A.checkNotNullExpressionValue(((kotlin.reflect.jvm.internal.impl.name.i)object2), "it");
                if(!map0.containsKey(((kotlin.reflect.jvm.internal.impl.name.i)object2))) {
                    arrayList2.add(object2);
                }
            }
            ArrayList arrayList3 = new ArrayList(kotlin.collections.i0.collectionSizeOrDefault(arrayList2, 10));
            for(Object object3: arrayList2) {
                arrayList3.add(((kotlin.reflect.jvm.internal.impl.name.i)object3).asString() + " = ...");
            }
            Iterable iterable0 = map0.entrySet();
            ArrayList arrayList4 = new ArrayList(kotlin.collections.i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object4: iterable0) {
                kotlin.reflect.jvm.internal.impl.name.i i0 = (kotlin.reflect.jvm.internal.impl.name.i)((Map.Entry)object4).getKey();
                g g0 = (g)((Map.Entry)object4).getValue();
                arrayList4.add(i0.asString() + " = " + (list0.contains(i0) ? "..." : this.e(g0)));
            }
            List list2 = s0.sorted(s0.plus(arrayList3, arrayList4));
            if(this.getIncludeEmptyAnnotationArguments() || !list2.isEmpty()) {
                s0.joinTo$default(list2, stringBuilder0, ", ", "(", ")", 0, null, null, 0x70, null);
            }
        }
        if(this.getVerbose() && (N.isError(l0) || l0.getConstructor().getDeclarationDescriptor() instanceof kotlin.reflect.jvm.internal.impl.descriptors.Y)) {
            stringBuilder0.append(" /* annotation class not found */");
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public String renderClassifierName(kotlin.reflect.jvm.internal.impl.descriptors.h h0) {
        A.checkNotNullParameter(h0, "klass");
        return v8.i.isError(h0) ? h0.getTypeConstructor().toString() : this.getClassifierNamePolicy().renderClassifier(h0, this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderFlexibleType(String s, String s1, kotlin.reflect.jvm.internal.impl.builtins.n n0) {
        A.checkNotNullParameter(s, "lowerRendered");
        A.checkNotNullParameter(s1, "upperRendered");
        A.checkNotNullParameter(n0, "builtIns");
        if(kotlin.reflect.jvm.internal.impl.renderer.s.typeStringsDifferOnlyInNullability(s, s1)) {
            return kotlin.text.N.startsWith$default(s1, "(", false, 2, null) ? "(" + s + ")!" : s + '!';
        }
        kotlin.reflect.jvm.internal.impl.renderer.d d0 = this.getClassifierNamePolicy();
        f f0 = n0.getCollection();
        A.checkNotNullExpressionValue(f0, "builtIns.collection");
        String s2 = T.substringBefore$default(d0.renderClassifier(f0, this), "Collection", null, 2, null);
        String s3 = kotlin.reflect.jvm.internal.impl.renderer.s.replacePrefixesInTypeRepresentations(s, s2 + "Mutable", s1, s2, s2 + "(Mutable)");
        if(s3 != null) {
            return s3;
        }
        String s4 = kotlin.reflect.jvm.internal.impl.renderer.s.replacePrefixesInTypeRepresentations(s, s2 + "MutableMap.MutableEntry", s1, s2 + "Map.Entry", s2 + "(Mutable)Map.(Mutable)Entry");
        if(s4 != null) {
            return s4;
        }
        kotlin.reflect.jvm.internal.impl.renderer.d d1 = this.getClassifierNamePolicy();
        f f1 = n0.getArray();
        A.checkNotNullExpressionValue(f1, "builtIns.array");
        String s5 = T.substringBefore$default(d1.renderClassifier(f1, this), "Array", null, 2, null);
        StringBuilder stringBuilder0 = androidx.compose.animation.j0.s(s5);
        stringBuilder0.append(this.a("Array<"));
        StringBuilder stringBuilder1 = androidx.compose.animation.j0.s(s5);
        stringBuilder1.append(this.a("Array<out "));
        StringBuilder stringBuilder2 = androidx.compose.animation.j0.s(s5);
        stringBuilder2.append(this.a("Array<(out) "));
        String s6 = kotlin.reflect.jvm.internal.impl.renderer.s.replacePrefixesInTypeRepresentations(s, stringBuilder0.toString(), s1, stringBuilder1.toString(), stringBuilder2.toString());
        return s6 == null ? "(" + s + ".." + s1 + ')' : s6;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderFqName(kotlin.reflect.jvm.internal.impl.name.f f0) {
        A.checkNotNullParameter(f0, "fqName");
        List list0 = f0.pathSegments();
        A.checkNotNullExpressionValue(list0, "fqName.pathSegments()");
        return this.a(kotlin.reflect.jvm.internal.impl.renderer.s.renderFqName(list0));
    }

    public String renderMessage(String s) {
        A.checkNotNullParameter(s, "message");
        switch(kotlin.reflect.jvm.internal.impl.renderer.l.$EnumSwitchMapping$0[this.getTextFormat().ordinal()]) {
            case 1: {
                return s;
            }
            case 2: {
                return "<i>" + s + "</i>";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderName(kotlin.reflect.jvm.internal.impl.name.i i0, boolean z) {
        A.checkNotNullParameter(i0, "name");
        String s = this.a(kotlin.reflect.jvm.internal.impl.renderer.s.render(i0));
        return !this.getBoldOnlyForNamesInHtml() || this.getTextFormat() != RenderingFormat.HTML || !z ? s : "<b>" + s + "</b>";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderType(kotlin.reflect.jvm.internal.impl.types.L l0) {
        A.checkNotNullParameter(l0, "type");
        StringBuilder stringBuilder0 = new StringBuilder();
        this.p(stringBuilder0, ((kotlin.reflect.jvm.internal.impl.types.L)this.getTypeNormalizer().invoke(l0)));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public String renderTypeArguments(List list0) {
        A.checkNotNullParameter(list0, "typeArguments");
        if(list0.isEmpty()) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.a("<"));
        s0.joinTo$default(list0, stringBuilder0, ", ", null, null, 0, null, new DescriptorRendererImpl.appendTypeProjections.1(this), 60, null);
        stringBuilder0.append(this.a(">"));
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public String renderTypeConstructor(x0 x00) {
        A.checkNotNullParameter(x00, "typeConstructor");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = x00.getDeclarationDescriptor();
        if(((h0 instanceof v0 ? true : h0 instanceof f) ? true : h0 instanceof u0)) {
            return this.renderClassifierName(h0);
        }
        if(h0 != null) {
            throw new IllegalStateException(("Unexpected classifier: " + h0.getClass()).toString());
        }
        return x00 instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor)x00).makeDebugNameForIntersectionType(kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1.INSTANCE) : x00.toString();

        final class kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1 extends Lambda implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1();
            }

            public kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderTypeConstructor.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.types.L)object0));
            }

            public final Object invoke(kotlin.reflect.jvm.internal.impl.types.L l0) {
                A.checkNotNullParameter(l0, "it");
                if(l0 instanceof b0) {
                    ((b0)l0).getOriginalTypeVariable();
                    return null;
                }
                return l0;
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.i
    public String renderTypeProjection(E0 e00) {
        A.checkNotNullParameter(e00, "typeProjection");
        StringBuilder stringBuilder0 = new StringBuilder();
        s0.joinTo$default(kotlin.collections.f0.listOf(e00), stringBuilder0, ", ", null, null, 0, null, new DescriptorRendererImpl.appendTypeProjections.1(this), 60, null);
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final void s(d d0, String s, StringBuilder stringBuilder0) {
        stringBuilder0.append(this.j(s));
        kotlin.reflect.jvm.internal.impl.name.f f0 = d0.toUnsafe();
        A.checkNotNullExpressionValue(f0, "fqName.toUnsafe()");
        String s1 = this.renderFqName(f0);
        if(s1.length() > 0) {
            stringBuilder0.append(" ");
            stringBuilder0.append(s1);
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy0) {
        A.checkNotNullParameter(annotationArgumentsRenderingPolicy0, "<set-?>");
        this.a.setAnnotationArgumentsRenderingPolicy(annotationArgumentsRenderingPolicy0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setClassifierNamePolicy(kotlin.reflect.jvm.internal.impl.renderer.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.a.setClassifierNamePolicy(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setDebugMode(boolean z) {
        this.a.setDebugMode(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setExcludedTypeAnnotationClasses(Set set0) {
        A.checkNotNullParameter(set0, "<set-?>");
        this.a.setExcludedTypeAnnotationClasses(set0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setModifiers(Set set0) {
        A.checkNotNullParameter(set0, "<set-?>");
        this.a.setModifiers(set0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy parameterNameRenderingPolicy0) {
        A.checkNotNullParameter(parameterNameRenderingPolicy0, "<set-?>");
        this.a.setParameterNameRenderingPolicy(parameterNameRenderingPolicy0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setReceiverAfterName(boolean z) {
        this.a.setReceiverAfterName(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setRenderCompanionObjectName(boolean z) {
        this.a.setRenderCompanionObjectName(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setStartFromName(boolean z) {
        this.a.setStartFromName(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setTextFormat(RenderingFormat renderingFormat0) {
        A.checkNotNullParameter(renderingFormat0, "<set-?>");
        this.a.setTextFormat(renderingFormat0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setVerbose(boolean z) {
        this.a.setVerbose(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithDefinedIn(boolean z) {
        this.a.setWithDefinedIn(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithoutSuperTypes(boolean z) {
        this.a.setWithoutSuperTypes(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.o
    public void setWithoutTypeParameters(boolean z) {
        this.a.setWithoutTypeParameters(z);
    }

    public final void t(StringBuilder stringBuilder0, f0 f00) {
        f0 f01 = f00.getOuterType();
        if(f01 == null) {
            x0 x00 = f00.getClassifierDescriptor().getTypeConstructor();
            A.checkNotNullExpressionValue(x00, "possiblyInnerType.classi…escriptor.typeConstructor");
            stringBuilder0.append(this.renderTypeConstructor(x00));
        }
        else {
            this.t(stringBuilder0, f01);
            stringBuilder0.append('.');
            kotlin.reflect.jvm.internal.impl.name.i i0 = f00.getClassifierDescriptor().getName();
            A.checkNotNullExpressionValue(i0, "possiblyInnerType.classifierDescriptor.name");
            stringBuilder0.append(this.renderName(i0, false));
        }
        stringBuilder0.append(this.renderTypeArguments(f00.getArguments()));
    }

    public final void u(StringBuilder stringBuilder0, c c0) {
        k0 k00 = c0.getExtensionReceiverParameter();
        if(k00 != null) {
            this.c(stringBuilder0, k00, AnnotationUseSiteTarget.RECEIVER);
            kotlin.reflect.jvm.internal.impl.types.L l0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k00).getType();
            A.checkNotNullExpressionValue(l0, "receiver.type");
            stringBuilder0.append(this.i(l0));
            stringBuilder0.append(".");
        }
    }

    public final void v(StringBuilder stringBuilder0, c c0) {
        if(!this.getReceiverAfterName()) {
            return;
        }
        k0 k00 = c0.getExtensionReceiverParameter();
        if(k00 != null) {
            stringBuilder0.append(" on ");
            kotlin.reflect.jvm.internal.impl.types.L l0 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k00).getType();
            A.checkNotNullExpressionValue(l0, "receiver.type");
            stringBuilder0.append(this.renderType(l0));
        }
    }

    public static void w(StringBuilder stringBuilder0) {
        int v = stringBuilder0.length();
        if(v == 0 || stringBuilder0.charAt(v - 1) != 0x20) {
            stringBuilder0.append(' ');
        }
    }

    public final void x(v0 v00, StringBuilder stringBuilder0, boolean z) {
        if(z) {
            stringBuilder0.append(this.a("<"));
        }
        if(this.getVerbose()) {
            stringBuilder0.append("/*");
            stringBuilder0.append(v00.getIndex());
            stringBuilder0.append("*/ ");
        }
        this.n(stringBuilder0, v00.isReified(), "reified");
        String s = v00.getVariance().getLabel();
        boolean z1 = true;
        this.n(stringBuilder0, s.length() > 0, s);
        this.c(stringBuilder0, v00, null);
        this.o(v00, stringBuilder0, z);
        int v = v00.getUpperBounds().size();
        if(v > 1 && !z || v == 1) {
            Object object0 = v00.getUpperBounds().iterator().next();
            if(!kotlin.reflect.jvm.internal.impl.builtins.n.isDefaultBound(((kotlin.reflect.jvm.internal.impl.types.L)object0))) {
                stringBuilder0.append(" : ");
                A.checkNotNullExpressionValue(((kotlin.reflect.jvm.internal.impl.types.L)object0), "upperBound");
                stringBuilder0.append(this.renderType(((kotlin.reflect.jvm.internal.impl.types.L)object0)));
            }
        }
        else if(z) {
            for(Object object1: v00.getUpperBounds()) {
                kotlin.reflect.jvm.internal.impl.types.L l0 = (kotlin.reflect.jvm.internal.impl.types.L)object1;
                if(!kotlin.reflect.jvm.internal.impl.builtins.n.isDefaultBound(l0)) {
                    if(z1) {
                        stringBuilder0.append(" : ");
                    }
                    else {
                        stringBuilder0.append(" & ");
                    }
                    A.checkNotNullExpressionValue(l0, "upperBound");
                    stringBuilder0.append(this.renderType(l0));
                    z1 = false;
                }
            }
        }
        if(z) {
            stringBuilder0.append(this.a(">"));
        }
    }

    public final void y(List list0, StringBuilder stringBuilder0) {
        Iterator iterator0 = list0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.x(((v0)object0), stringBuilder0, false);
            if(iterator0.hasNext()) {
                stringBuilder0.append(", ");
            }
        }
    }

    public final void z(List list0, StringBuilder stringBuilder0, boolean z) {
        if(this.getWithoutTypeParameters()) {
            return;
        }
        if(!list0.isEmpty()) {
            stringBuilder0.append(this.a("<"));
            this.y(list0, stringBuilder0);
            stringBuilder0.append(this.a(">"));
            if(z) {
                stringBuilder0.append(" ");
            }
        }
    }
}

