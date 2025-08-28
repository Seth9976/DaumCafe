package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.n;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.L;
import m8.f;
import m8.k;

public final class MemberDeserializer {
    public final q a;
    public final e b;

    public MemberDeserializer(q q0) {
        A.checkNotNullParameter(q0, "c");
        super();
        this.a = q0;
        this.b = new e(q0.getComponents().getModuleDescriptor(), q0.getComponents().getNotFoundClasses());
    }

    public final F a(m m0) {
        if(m0 instanceof Z) {
            return new E(((Q)(((Z)m0))).getFqName(), this.a.getNameResolver(), this.a.getTypeTable(), this.a.getContainerSource());
        }
        return m0 instanceof DeserializedClassDescriptor ? ((DeserializedClassDescriptor)m0).getThisAsProtoContainer$deserialization() : null;
    }

    public final i b(ExtendableMessage generatedMessageLite$ExtendableMessage0, int v, AnnotatedCallableKind annotatedCallableKind0) {
        return !f.HAS_ANNOTATIONS.get(v).booleanValue() ? i.Companion.getEMPTY() : new n(this.a.getStorageManager(), new MemberDeserializer.getAnnotations.1(this, generatedMessageLite$ExtendableMessage0, annotatedCallableKind0));
    }

    public final i c(ProtoBuf.Property protoBuf$Property0, boolean z) {
        return !f.HAS_ANNOTATIONS.get(protoBuf$Property0.getFlags()).booleanValue() ? i.Companion.getEMPTY() : new n(this.a.getStorageManager(), new MemberDeserializer.getPropertyFieldAnnotations.1(this, z, protoBuf$Property0));
    }

    public final List d(List list0, ExtendableMessage generatedMessageLite$ExtendableMessage0, AnnotatedCallableKind annotatedCallableKind0) {
        q q0 = this.a;
        m m0 = q0.getContainingDeclaration();
        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        m m1 = ((b)m0).getContainingDeclaration();
        A.checkNotNullExpressionValue(m1, "callableDescriptor.containingDeclaration");
        F f0 = this.a(m1);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        int v = 0;
        for(Object object0: list0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            int v1 = ((ProtoBuf.ValueParameter)object0).hasFlags() ? ((ProtoBuf.ValueParameter)object0).getFlags() : 0;
            i i0 = f0 == null || !z.C(f.HAS_ANNOTATIONS, v1, "HAS_ANNOTATIONS.get(flags)") ? i.Companion.getEMPTY() : new n(q0.getStorageManager(), new MemberDeserializer.valueParameters.1.annotations.1(this, f0, generatedMessageLite$ExtendableMessage0, annotatedCallableKind0, v, ((ProtoBuf.ValueParameter)object0)));
            kotlin.reflect.jvm.internal.impl.name.i i1 = B.getName(q0.getNameResolver(), ((ProtoBuf.ValueParameter)object0).getName());
            L l0 = q0.getTypeDeserializer().type(k.type(((ProtoBuf.ValueParameter)object0), q0.getTypeTable()));
            boolean z = z.C(f.DECLARES_DEFAULT_VALUE, v1, "DECLARES_DEFAULT_VALUE.get(flags)");
            boolean z1 = z.C(f.IS_CROSSINLINE, v1, "IS_CROSSINLINE.get(flags)");
            boolean z2 = z.C(f.IS_NOINLINE, v1, "IS_NOINLINE.get(flags)");
            ProtoBuf.Type protoBuf$Type0 = k.varargElementType(((ProtoBuf.ValueParameter)object0), q0.getTypeTable());
            L l1 = protoBuf$Type0 == null ? null : q0.getTypeDeserializer().type(protoBuf$Type0);
            A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
            arrayList0.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(((b)m0), null, v, i0, i1, l0, z, z1, z2, l1, o0.NO_SOURCE));
            ++v;
        }
        return s0.toList(arrayList0);
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.e loadConstructor(ProtoBuf.Constructor protoBuf$Constructor0, boolean z) {
        A.checkNotNullParameter(protoBuf$Constructor0, "proto");
        m m0 = this.a.getContainingDeclaration();
        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        d d0 = new d(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0), null, this.b(protoBuf$Constructor0, protoBuf$Constructor0.getFlags(), AnnotatedCallableKind.FUNCTION), z, CallableMemberDescriptor.Kind.DECLARATION, protoBuf$Constructor0, this.a.getNameResolver(), this.a.getTypeTable(), this.a.getVersionRequirementTable(), this.a.getContainerSource(), null, 0x400, null);
        MemberDeserializer memberDeserializer0 = q.childContext$default(this.a, d0, h0.emptyList(), null, null, null, null, 60, null).getMemberDeserializer();
        List list0 = protoBuf$Constructor0.getValueParameterList();
        A.checkNotNullExpressionValue(list0, "proto.valueParameterList");
        List list1 = memberDeserializer0.d(list0, protoBuf$Constructor0, AnnotatedCallableKind.FUNCTION);
        ProtoBuf.Visibility protoBuf$Visibility0 = (ProtoBuf.Visibility)f.VISIBILITY.get(protoBuf$Constructor0.getFlags());
        d0.initialize(list1, J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility0));
        d0.setReturnType(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).getDefaultType());
        d0.setExpect(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).isExpect());
        d0.setHasStableParameterNames(!f.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES.get(protoBuf$Constructor0.getFlags()).booleanValue());
        return d0;
    }

    public final m0 loadFunction(ProtoBuf.Function protoBuf$Function0) {
        k0 k00;
        m0 m00;
        int v;
        A.checkNotNullParameter(protoBuf$Function0, "proto");
        if(protoBuf$Function0.hasFlags()) {
            v = protoBuf$Function0.getFlags();
        }
        else {
            int v1 = protoBuf$Function0.getOldFlags();
            v = (v1 >> 8 << 6) + (v1 & 0x3F);
        }
        AnnotatedCallableKind annotatedCallableKind0 = AnnotatedCallableKind.FUNCTION;
        i i0 = this.b(protoBuf$Function0, v, annotatedCallableKind0);
        boolean z = k.hasReceiver(protoBuf$Function0);
        q q0 = this.a;
        i i1 = z ? new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b(q0.getStorageManager(), new MemberDeserializer.getReceiverParameterAnnotations.1(this, protoBuf$Function0, annotatedCallableKind0)) : i.Companion.getEMPTY();
        m8.n n0 = A.areEqual(DescriptorUtilsKt.getFqNameSafe(q0.getContainingDeclaration()).child(B.getName(q0.getNameResolver(), protoBuf$Function0.getName())), K.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME) ? m8.n.Companion.getEMPTY() : q0.getVersionRequirementTable();
        kotlin.reflect.jvm.internal.impl.name.i i2 = B.getName(q0.getNameResolver(), protoBuf$Function0.getName());
        ProtoBuf.MemberKind protoBuf$MemberKind0 = (ProtoBuf.MemberKind)f.MEMBER_KIND.get(v);
        l l0 = new l(q0.getContainingDeclaration(), null, i0, i2, J.memberKind(H.INSTANCE, protoBuf$MemberKind0), protoBuf$Function0, q0.getNameResolver(), q0.getTypeTable(), n0, q0.getContainerSource(), null, 0x400, null);
        List list0 = protoBuf$Function0.getTypeParameterList();
        A.checkNotNullExpressionValue(list0, "proto.typeParameterList");
        q q1 = q.childContext$default(this.a, l0, list0, null, null, null, null, 60, null);
        ProtoBuf.Type protoBuf$Type0 = k.receiverType(protoBuf$Function0, q0.getTypeTable());
        if(protoBuf$Type0 == null) {
            m00 = l0;
            k00 = null;
        }
        else {
            L l1 = q1.getTypeDeserializer().type(protoBuf$Type0);
            if(l1 == null) {
                m00 = l0;
                k00 = null;
            }
            else {
                m00 = l0;
                k00 = kotlin.reflect.jvm.internal.impl.resolve.e.createExtensionReceiverParameterForCallable(m00, l1, i1);
            }
        }
        m m0 = q0.getContainingDeclaration();
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0) : null;
        k0 k01 = f0 == null ? null : f0.getThisAsReceiverParameter();
        Iterable iterable0 = k.contextReceiverTypes(protoBuf$Function0, q0.getTypeTable());
        ArrayList arrayList0 = new ArrayList();
        int v2 = 0;
        for(Object object0: iterable0) {
            if(v2 < 0) {
                h0.throwIndexOverflow();
            }
            k0 k02 = kotlin.reflect.jvm.internal.impl.resolve.e.createContextReceiverParameterForCallable(m00, q1.getTypeDeserializer().type(((ProtoBuf.Type)object0)), null, i.Companion.getEMPTY(), v2);
            if(k02 != null) {
                arrayList0.add(k02);
            }
            ++v2;
        }
        List list1 = q1.getTypeDeserializer().getOwnTypeParameters();
        List list2 = protoBuf$Function0.getValueParameterList();
        A.checkNotNullExpressionValue(list2, "proto.valueParameterList");
        List list3 = q1.getMemberDeserializer().d(list2, protoBuf$Function0, AnnotatedCallableKind.FUNCTION);
        L l2 = q1.getTypeDeserializer().type(k.returnType(protoBuf$Function0, q0.getTypeTable()));
        ProtoBuf.Modality protoBuf$Modality0 = (ProtoBuf.Modality)f.MODALITY.get(v);
        Modality modality0 = H.INSTANCE.modality(protoBuf$Modality0);
        ProtoBuf.Visibility protoBuf$Visibility0 = (ProtoBuf.Visibility)f.VISIBILITY.get(v);
        ((b0)m00).initialize(k00, k01, arrayList0, list1, list3, l2, modality0, J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility0), G0.emptyMap());
        Boolean boolean0 = f.IS_OPERATOR.get(v);
        A.checkNotNullExpressionValue(boolean0, "IS_OPERATOR.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setOperator(boolean0.booleanValue());
        Boolean boolean1 = f.IS_INFIX.get(v);
        A.checkNotNullExpressionValue(boolean1, "IS_INFIX.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setInfix(boolean1.booleanValue());
        Boolean boolean2 = f.IS_EXTERNAL_FUNCTION.get(v);
        A.checkNotNullExpressionValue(boolean2, "IS_EXTERNAL_FUNCTION.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setExternal(boolean2.booleanValue());
        Boolean boolean3 = f.IS_INLINE.get(v);
        A.checkNotNullExpressionValue(boolean3, "IS_INLINE.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setInline(boolean3.booleanValue());
        Boolean boolean4 = f.IS_TAILREC.get(v);
        A.checkNotNullExpressionValue(boolean4, "IS_TAILREC.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setTailrec(boolean4.booleanValue());
        Boolean boolean5 = f.IS_SUSPEND.get(v);
        A.checkNotNullExpressionValue(boolean5, "IS_SUSPEND.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setSuspend(boolean5.booleanValue());
        Boolean boolean6 = f.IS_EXPECT_FUNCTION.get(v);
        A.checkNotNullExpressionValue(boolean6, "IS_EXPECT_FUNCTION.get(flags)");
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setExpect(boolean6.booleanValue());
        ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).setHasStableParameterNames(!f.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES.get(v).booleanValue());
        Pair pair0 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.k)q0.getComponents().getContractDeserializer()).deserializeContractFromFunction(protoBuf$Function0, m00, q0.getTypeTable(), q1.getTypeDeserializer());
        if(pair0 != null) {
            ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)m00).putInUserDataMap(((a)pair0.getFirst()), pair0.getSecond());
        }
        return m00;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.h0 loadProperty(ProtoBuf.Property protoBuf$Property0) {
        kotlin.reflect.jvm.internal.impl.descriptors.impl.Z z15;
        Y y2;
        kotlin.reflect.jvm.internal.impl.descriptors.h0 h00;
        m8.e e3;
        m8.e e2;
        k0 k01;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k k1;
        int v;
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        if(protoBuf$Property0.hasFlags()) {
            v = protoBuf$Property0.getFlags();
        }
        else {
            int v1 = protoBuf$Property0.getOldFlags();
            v = (v1 >> 8 << 6) + (v1 & 0x3F);
        }
        i i0 = this.b(protoBuf$Property0, v, AnnotatedCallableKind.PROPERTY);
        ProtoBuf.Modality protoBuf$Modality0 = (ProtoBuf.Modality)f.MODALITY.get(v);
        Modality modality0 = H.INSTANCE.modality(protoBuf$Modality0);
        ProtoBuf.Visibility protoBuf$Visibility0 = (ProtoBuf.Visibility)f.VISIBILITY.get(v);
        G g0 = J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility0);
        boolean z = z.C(f.IS_VAR, v, "IS_VAR.get(flags)");
        kotlin.reflect.jvm.internal.impl.name.i i1 = B.getName(this.a.getNameResolver(), protoBuf$Property0.getName());
        ProtoBuf.MemberKind protoBuf$MemberKind0 = (ProtoBuf.MemberKind)f.MEMBER_KIND.get(v);
        CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0 = J.memberKind(H.INSTANCE, protoBuf$MemberKind0);
        boolean z1 = z.C(f.IS_LATEINIT, v, "IS_LATEINIT.get(flags)");
        boolean z2 = z.C(f.IS_CONST, v, "IS_CONST.get(flags)");
        boolean z3 = z.C(f.IS_EXTERNAL_PROPERTY, v, "IS_EXTERNAL_PROPERTY.get(flags)");
        boolean z4 = z.C(f.IS_DELEGATED, v, "IS_DELEGATED.get(flags)");
        q q0 = this.a;
        boolean z5 = z.C(f.IS_EXPECT_PROPERTY, v, "IS_EXPECT_PROPERTY.get(flags)");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k k0 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k(this.a.getContainingDeclaration(), null, i0, modality0, g0, z, i1, callableMemberDescriptor$Kind0, z1, z2, z3, z4, z5, protoBuf$Property0, q0.getNameResolver(), q0.getTypeTable(), q0.getVersionRequirementTable(), q0.getContainerSource());
        List list0 = protoBuf$Property0.getTypeParameterList();
        A.checkNotNullExpressionValue(list0, "proto.typeParameterList");
        q q1 = q.childContext$default(this.a, k0, list0, null, null, null, null, 60, null);
        boolean z6 = z.C(f.HAS_GETTER, v, "HAS_GETTER.get(flags)");
        i i2 = !z6 || !k.hasReceiver(protoBuf$Property0) ? i.Companion.getEMPTY() : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b(q0.getStorageManager(), new MemberDeserializer.getReceiverParameterAnnotations.1(this, protoBuf$Property0, AnnotatedCallableKind.PROPERTY_GETTER));
        L l0 = q1.getTypeDeserializer().type(k.returnType(protoBuf$Property0, q0.getTypeTable()));
        List list1 = q1.getTypeDeserializer().getOwnTypeParameters();
        m m0 = q0.getContainingDeclaration();
        Y y0 = null;
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0) : null;
        k0 k00 = f0 == null ? null : f0.getThisAsReceiverParameter();
        ProtoBuf.Type protoBuf$Type0 = k.receiverType(protoBuf$Property0, q0.getTypeTable());
        if(protoBuf$Type0 == null) {
            k1 = k0;
            k01 = null;
        }
        else {
            L l1 = q1.getTypeDeserializer().type(protoBuf$Type0);
            if(l1 == null) {
                k1 = k0;
                k01 = null;
            }
            else {
                k1 = k0;
                k01 = kotlin.reflect.jvm.internal.impl.resolve.e.createExtensionReceiverParameterForCallable(k1, l1, i2);
            }
        }
        Iterable iterable0 = k.contextReceiverTypes(protoBuf$Property0, q0.getTypeTable());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v2 = 0;
        for(Object object0: iterable0) {
            if(v2 < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(kotlin.reflect.jvm.internal.impl.resolve.e.createContextReceiverParameterForCallable(k1, q1.getTypeDeserializer().type(((ProtoBuf.Type)object0)), null, i.Companion.getEMPTY(), v2));
            ++v2;
        }
        k1.setType(l0, list1, k00, k01, arrayList0);
        boolean z7 = z.C(f.HAS_ANNOTATIONS, v, "HAS_ANNOTATIONS.get(flags)");
        m8.e e0 = f.VISIBILITY;
        Object object1 = e0.get(v);
        m8.e e1 = f.MODALITY;
        int v3 = f.getAccessorFlags(z7, ((ProtoBuf.Visibility)object1), ((ProtoBuf.Modality)e1.get(v)), false, false, false);
        if(z6) {
            int v4 = protoBuf$Property0.hasGetterFlags() ? protoBuf$Property0.getGetterFlags() : v3;
            boolean z8 = z.C(f.IS_NOT_DEFAULT, v4, "IS_NOT_DEFAULT.get(getterFlags)");
            boolean z9 = z.C(f.IS_EXTERNAL_ACCESSOR, v4, "IS_EXTERNAL_ACCESSOR.get(getterFlags)");
            boolean z10 = z.C(f.IS_INLINE_ACCESSOR, v4, "IS_INLINE_ACCESSOR.get(getterFlags)");
            i i3 = this.b(protoBuf$Property0, v4, AnnotatedCallableKind.PROPERTY_GETTER);
            if(z8) {
                ProtoBuf.Modality protoBuf$Modality1 = (ProtoBuf.Modality)e1.get(v4);
                Modality modality1 = H.INSTANCE.modality(protoBuf$Modality1);
                ProtoBuf.Visibility protoBuf$Visibility1 = (ProtoBuf.Visibility)e0.get(v4);
                e2 = e0;
                e3 = e1;
                h00 = k1;
                y0 = new Y(k1, i3, modality1, J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility1), false, z9, z10, k1.getKind(), null, o0.NO_SOURCE);
            }
            else {
                e2 = e0;
                e3 = e1;
                h00 = k1;
                Y y1 = kotlin.reflect.jvm.internal.impl.resolve.e.createDefaultGetter(h00, i3);
                A.checkNotNullExpressionValue(y1, "{\n                Descri…nnotations)\n            }");
                y0 = y1;
            }
            y0.initialize(((X)h00).getReturnType());
        }
        else {
            e2 = e0;
            e3 = e1;
            h00 = k1;
        }
        if(z.C(f.HAS_SETTER, v, "HAS_SETTER.get(flags)")) {
            if(protoBuf$Property0.hasSetterFlags()) {
                v3 = protoBuf$Property0.getSetterFlags();
            }
            boolean z11 = z.C(f.IS_NOT_DEFAULT, v3, "IS_NOT_DEFAULT.get(setterFlags)");
            boolean z12 = z.C(f.IS_EXTERNAL_ACCESSOR, v3, "IS_EXTERNAL_ACCESSOR.get(setterFlags)");
            boolean z13 = z.C(f.IS_INLINE_ACCESSOR, v3, "IS_INLINE_ACCESSOR.get(setterFlags)");
            AnnotatedCallableKind annotatedCallableKind0 = AnnotatedCallableKind.PROPERTY_SETTER;
            i i4 = this.b(protoBuf$Property0, v3, annotatedCallableKind0);
            if(z11) {
                ProtoBuf.Modality protoBuf$Modality2 = (ProtoBuf.Modality)e3.get(v3);
                Modality modality2 = H.INSTANCE.modality(protoBuf$Modality2);
                ProtoBuf.Visibility protoBuf$Visibility2 = (ProtoBuf.Visibility)e2.get(v3);
                y2 = y0;
                kotlin.reflect.jvm.internal.impl.descriptors.impl.Z z14 = new kotlin.reflect.jvm.internal.impl.descriptors.impl.Z(h00, i4, modality2, J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility2), false, z12, z13, ((X)h00).getKind(), null, o0.NO_SOURCE);
                z14.initialize(((z0)s0.single(q.childContext$default(q1, z14, h0.emptyList(), null, null, null, null, 60, null).getMemberDeserializer().d(f0.listOf(protoBuf$Property0.getSetterValueParameter()), protoBuf$Property0, annotatedCallableKind0))));
                z15 = z14;
            }
            else {
                y2 = y0;
                z15 = kotlin.reflect.jvm.internal.impl.resolve.e.createDefaultSetter(h00, i4, i.Companion.getEMPTY());
                A.checkNotNullExpressionValue(z15, "{\n                Descri…          )\n            }");
            }
        }
        else {
            y2 = y0;
            z15 = null;
        }
        if(z.C(f.HAS_CONSTANT, v, "HAS_CONSTANT.get(flags)")) {
            ((kotlin.reflect.jvm.internal.impl.descriptors.impl.k0)h00).setCompileTimeInitializerFactory(new U7.a(protoBuf$Property0, ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k)h00)) {
                final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k $property;
                final ProtoBuf.Property $proto;

                {
                    MemberDeserializer.this = memberDeserializer0;
                    this.$proto = protoBuf$Property0;
                    this.$property = k0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final kotlin.reflect.jvm.internal.impl.storage.z invoke() {
                    return ((v)MemberDeserializer.this.a.getStorageManager()).createNullableLazyValue(new U7.a(this.$proto, this.$property) {
                        final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k $property;
                        final ProtoBuf.Property $proto;

                        {
                            MemberDeserializer.this = memberDeserializer0;
                            this.$proto = protoBuf$Property0;
                            this.$property = k0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final g invoke() {
                            F f0 = MemberDeserializer.this.a(MemberDeserializer.this.a.getContainingDeclaration());
                            A.checkNotNull(f0);
                            kotlin.reflect.jvm.internal.impl.serialization.deserialization.a a0 = MemberDeserializer.this.a.getComponents().getAnnotationAndConstantLoader();
                            L l0 = this.$property.getReturnType();
                            A.checkNotNullExpressionValue(l0, "property.returnType");
                            return (g)a0.loadPropertyConstant(f0, this.$proto, l0);
                        }
                    });
                }
            });
        }
        m m1 = q0.getContainingDeclaration();
        kotlin.reflect.jvm.internal.impl.descriptors.f f1 = m1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)m1) : null;
        if((f1 == null ? null : f1.getKind()) == ClassKind.ANNOTATION_CLASS) {
            ((kotlin.reflect.jvm.internal.impl.descriptors.impl.k0)h00).setCompileTimeInitializerFactory(new U7.a(protoBuf$Property0, ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k)h00)) {
                final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k $property;
                final ProtoBuf.Property $proto;

                {
                    MemberDeserializer.this = memberDeserializer0;
                    this.$proto = protoBuf$Property0;
                    this.$property = k0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final kotlin.reflect.jvm.internal.impl.storage.z invoke() {
                    return ((v)MemberDeserializer.this.a.getStorageManager()).createNullableLazyValue(new U7.a(this.$proto, this.$property) {
                        final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k $property;
                        final ProtoBuf.Property $proto;

                        {
                            MemberDeserializer.this = memberDeserializer0;
                            this.$proto = protoBuf$Property0;
                            this.$property = k0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final g invoke() {
                            F f0 = MemberDeserializer.this.a(MemberDeserializer.this.a.getContainingDeclaration());
                            A.checkNotNull(f0);
                            kotlin.reflect.jvm.internal.impl.serialization.deserialization.a a0 = MemberDeserializer.this.a.getComponents().getAnnotationAndConstantLoader();
                            L l0 = this.$property.getReturnType();
                            A.checkNotNullExpressionValue(l0, "property.returnType");
                            return (g)a0.loadAnnotationDefaultValue(f0, this.$proto, l0);
                        }
                    });
                }
            });
        }
        ((X)h00).initialize(y2, z15, new kotlin.reflect.jvm.internal.impl.descriptors.impl.B(this.c(protoBuf$Property0, false), h00), new kotlin.reflect.jvm.internal.impl.descriptors.impl.B(this.c(protoBuf$Property0, true), h00));
        return h00;
    }

    public final u0 loadTypeAlias(ProtoBuf.TypeAlias protoBuf$TypeAlias0) {
        q q0;
        A.checkNotNullParameter(protoBuf$TypeAlias0, "proto");
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g g0 = i.Companion;
        List list0 = protoBuf$TypeAlias0.getAnnotationList();
        A.checkNotNullExpressionValue(list0, "proto.annotationList");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        Iterator iterator0 = list0.iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            q0 = this.a;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            A.checkNotNullExpressionValue(((ProtoBuf.Annotation)object0), "it");
            arrayList0.add(this.b.deserializeAnnotation(((ProtoBuf.Annotation)object0), q0.getNameResolver()));
        }
        i i0 = g0.create(arrayList0);
        ProtoBuf.Visibility protoBuf$Visibility0 = (ProtoBuf.Visibility)f.VISIBILITY.get(protoBuf$TypeAlias0.getFlags());
        G g1 = J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility0);
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m m0 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m(q0.getStorageManager(), q0.getContainingDeclaration(), i0, B.getName(q0.getNameResolver(), protoBuf$TypeAlias0.getName()), g1, protoBuf$TypeAlias0, q0.getNameResolver(), q0.getTypeTable(), q0.getVersionRequirementTable(), q0.getContainerSource());
        List list1 = protoBuf$TypeAlias0.getTypeParameterList();
        A.checkNotNullExpressionValue(list1, "proto.typeParameterList");
        q q1 = q.childContext$default(this.a, m0, list1, null, null, null, null, 60, null);
        m0.initialize(q1.getTypeDeserializer().getOwnTypeParameters(), q1.getTypeDeserializer().simpleType(k.underlyingType(protoBuf$TypeAlias0, q0.getTypeTable()), false), q1.getTypeDeserializer().simpleType(k.expandedType(protoBuf$TypeAlias0, q0.getTypeTable()), false));
        return m0;
    }
}

