package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.a;
import U7.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.X;
import kotlin.reflect.jvm.internal.impl.types.Y;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.k0;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.r;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import m8.k;

public final class TypeDeserializer {
    public final q a;
    public final TypeDeserializer b;
    public final String c;
    public final String d;
    public final x e;
    public final x f;
    public final Map g;

    public TypeDeserializer(q q0, TypeDeserializer typeDeserializer0, List list0, String s, String s1) {
        A.checkNotNullParameter(q0, "c");
        Map map0;
        A.checkNotNullParameter(list0, "typeParameterProtos");
        A.checkNotNullParameter(s, "debugName");
        A.checkNotNullParameter(s1, "containerPresentableName");
        super();
        this.a = q0;
        this.b = typeDeserializer0;
        this.c = s;
        this.d = s1;
        this.e = ((v)q0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                TypeDeserializer.this = typeDeserializer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final h invoke(int v) {
                return TypeDeserializer.access$computeClassifierDescriptor(TypeDeserializer.this, v);
            }
        });
        this.f = ((v)q0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                TypeDeserializer.this = typeDeserializer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final h invoke(int v) {
                return TypeDeserializer.access$computeTypeAliasDescriptor(TypeDeserializer.this, v);
            }
        });
        if(list0.isEmpty()) {
            map0 = G0.emptyMap();
        }
        else {
            map0 = new LinkedHashMap();
            int v = 0;
            for(Object object0: list0) {
                map0.put(((ProtoBuf.TypeParameter)object0).getId(), new DeserializedTypeParameterDescriptor(this.a, ((ProtoBuf.TypeParameter)object0), v));
                ++v;
            }
        }
        this.g = map0;
    }

    public static T a(T t0, L l0) {
        n n0 = TypeUtilsKt.getBuiltIns(t0);
        i i0 = t0.getAnnotations();
        L l1 = kotlin.reflect.jvm.internal.impl.builtins.h.getReceiverTypeFromFunctionType(t0);
        List list0 = kotlin.reflect.jvm.internal.impl.builtins.h.getContextReceiverTypesFromFunctionType(t0);
        Iterable iterable0 = s0.dropLast(kotlin.reflect.jvm.internal.impl.builtins.h.getValueParameterTypesFromFunctionType(t0), 1);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((E0)object0).getType());
        }
        return kotlin.reflect.jvm.internal.impl.builtins.h.createFunctionType(n0, i0, l1, list0, arrayList0, null, l0, true).makeNullableAsSpecified(t0.isMarkedNullable());
    }

    public static final h access$computeClassifierDescriptor(TypeDeserializer typeDeserializer0, int v) {
        q q0 = typeDeserializer0.a;
        c c0 = B.getClassId(q0.getNameResolver(), v);
        return c0.isLocal() ? q0.getComponents().deserializeClass(c0) : FindClassInModuleKt.findClassifierAcrossModuleDependencies(q0.getComponents().getModuleDescriptor(), c0);
    }

    public static final h access$computeTypeAliasDescriptor(TypeDeserializer typeDeserializer0, int v) {
        q q0 = typeDeserializer0.a;
        c c0 = B.getClassId(q0.getNameResolver(), v);
        return c0.isLocal() ? null : FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(q0.getComponents().getModuleDescriptor(), c0);
    }

    public final v0 b(int v) {
        v0 v00 = (v0)this.g.get(v);
        if(v00 == null) {
            return this.b == null ? null : this.b.b(v);
        }
        return v00;
    }

    public static final List c(TypeDeserializer typeDeserializer0, ProtoBuf.Type protoBuf$Type0) {
        List list0 = protoBuf$Type0.getArgumentList();
        A.checkNotNullExpressionValue(list0, "argumentList");
        ProtoBuf.Type protoBuf$Type1 = k.outerType(protoBuf$Type0, typeDeserializer0.a.getTypeTable());
        List list1 = protoBuf$Type1 == null ? null : TypeDeserializer.c(typeDeserializer0, protoBuf$Type1);
        if(list1 == null) {
            list1 = h0.emptyList();
        }
        return s0.plus(list0, list1);
    }

    public static m0 d(List list0, i i0, x0 x00, m m0) {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((kotlin.reflect.jvm.internal.impl.types.q)(((k0)object0))).toAttributes(i0, x00, m0));
        }
        List list1 = i0.flatten(arrayList0);
        return m0.Companion.create(list1);
    }

    public static final f e(TypeDeserializer typeDeserializer0, ProtoBuf.Type protoBuf$Type0, int v) {
        c c0 = B.getClassId(typeDeserializer0.a.getNameResolver(), v);
        List list0 = SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.map(SequencesKt__SequencesKt.generateSequence(protoBuf$Type0, new TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.1(typeDeserializer0)), TypeDeserializer.typeConstructor.notFoundClass.typeParametersCount.2.INSTANCE));
        int v1 = SequencesKt___SequencesKt.count(SequencesKt__SequencesKt.generateSequence(c0, TypeDeserializer.typeConstructor.notFoundClass.classNestingLevel.1.INSTANCE));
        while(list0.size() < v1) {
            list0.add(0);
        }
        return typeDeserializer0.a.getComponents().getNotFoundClasses().getClass(c0, list0);
    }

    public final List getOwnTypeParameters() {
        return s0.toList(this.g.values());
    }

    public final T simpleType(ProtoBuf.Type protoBuf$Type0, boolean z) {
        T t3;
        List list3;
        StarProjectionImpl starProjectionImpl0;
        Y y0;
        x0 x00;
        h h0;
        T t1;
        A.checkNotNullParameter(protoBuf$Type0, "proto");
        q q0 = this.a;
        T t0 = null;
        if(!protoBuf$Type0.hasClassName()) {
            t1 = !protoBuf$Type0.hasTypeAliasName() || !B.getClassId(q0.getNameResolver(), protoBuf$Type0.getTypeAliasName()).isLocal() ? null : ((z)q0.getComponents().getLocalClassifierTypeSettings()).getReplacementTypeForLocalClassifiers();
        }
        else if(B.getClassId(q0.getNameResolver(), protoBuf$Type0.getClassName()).isLocal()) {
            t1 = ((z)q0.getComponents().getLocalClassifierTypeSettings()).getReplacementTypeForLocalClassifiers();
        }
        else {
            t1 = null;
        }
        if(t1 != null) {
            return t1;
        }
        if(protoBuf$Type0.hasClassName()) {
            h0 = (h)this.e.invoke(protoBuf$Type0.getClassName());
            if(h0 == null) {
                h0 = TypeDeserializer.e(this, protoBuf$Type0, protoBuf$Type0.getClassName());
            }
            x00 = h0.getTypeConstructor();
            A.checkNotNullExpressionValue(x00, "classifier.typeConstructor");
        }
        else if(protoBuf$Type0.hasTypeParameter()) {
            h0 = this.b(protoBuf$Type0.getTypeParameter());
            if(h0 == null) {
                x00 = v8.i.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, new String[]{String.valueOf(protoBuf$Type0.getTypeParameter()), this.d});
            }
            else {
                x00 = h0.getTypeConstructor();
                A.checkNotNullExpressionValue(x00, "classifier.typeConstructor");
            }
        }
        else if(protoBuf$Type0.hasTypeParameterName()) {
            Object object0 = null;
            String s = q0.getNameResolver().getString(protoBuf$Type0.getTypeParameterName());
            for(Object object1: this.getOwnTypeParameters()) {
                if(A.areEqual(((v0)object1).getName().asString(), s)) {
                    object0 = object1;
                    break;
                }
            }
            if(((v0)object0) == null) {
                x00 = v8.i.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, new String[]{s, q0.getContainingDeclaration().toString()});
            }
            else {
                x00 = ((v0)object0).getTypeConstructor();
                A.checkNotNullExpressionValue(x00, "classifier.typeConstructor");
            }
        }
        else if(protoBuf$Type0.hasTypeAliasName()) {
            h0 = (h)this.f.invoke(protoBuf$Type0.getTypeAliasName());
            if(h0 == null) {
                h0 = TypeDeserializer.e(this, protoBuf$Type0, protoBuf$Type0.getTypeAliasName());
            }
            x00 = h0.getTypeConstructor();
            A.checkNotNullExpressionValue(x00, "classifier.typeConstructor");
        }
        else {
            x00 = v8.i.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
        }
        if(v8.i.isError(x00.getDeclarationDescriptor())) {
            return v8.i.INSTANCE.createErrorType(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, x00, new String[]{x00.toString()});
        }
        b b0 = new b(q0.getStorageManager(), new a(protoBuf$Type0) {
            final ProtoBuf.Type $proto;

            {
                TypeDeserializer.this = typeDeserializer0;
                this.$proto = protoBuf$Type0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return TypeDeserializer.this.a.getComponents().getAnnotationAndConstantLoader().loadTypeAnnotations(this.$proto, TypeDeserializer.this.a.getNameResolver());
            }
        });
        m0 m00 = TypeDeserializer.d(q0.getComponents().getTypeAttributeTranslators(), b0, x00, q0.getContainingDeclaration());
        Iterable iterable0 = TypeDeserializer.c(this, protoBuf$Type0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v = 0;
        for(Object object2: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            List list0 = x00.getParameters();
            A.checkNotNullExpressionValue(list0, "constructor.parameters");
            v0 v00 = (v0)s0.getOrNull(list0, v);
            if(((Argument)object2).getProjection() == Projection.STAR) {
                if(v00 == null) {
                    y0 = new Y(q0.getComponents().getModuleDescriptor().getBuiltIns());
                    goto label_79;
                }
                else {
                    starProjectionImpl0 = new StarProjectionImpl(v00);
                    goto label_78;
                }
                goto label_70;
            }
            else {
            label_70:
                Projection protoBuf$Type$Argument$Projection0 = ((Argument)object2).getProjection();
                A.checkNotNullExpressionValue(protoBuf$Type$Argument$Projection0, "typeArgumentProto.projection");
                Variance variance0 = H.INSTANCE.variance(protoBuf$Type$Argument$Projection0);
                ProtoBuf.Type protoBuf$Type1 = k.type(((Argument)object2), q0.getTypeTable());
                if(protoBuf$Type1 == null) {
                    y0 = new kotlin.reflect.jvm.internal.impl.types.G0(v8.i.createErrorType(ErrorTypeKind.NO_RECORDED_TYPE, new String[]{((Argument)object2).toString()}));
                    goto label_79;
                }
                else {
                    starProjectionImpl0 = new kotlin.reflect.jvm.internal.impl.types.G0(variance0, this.type(protoBuf$Type1));
                }
            }
        label_78:
            y0 = starProjectionImpl0;
        label_79:
            arrayList0.add(y0);
            ++v;
        }
        List list1 = s0.toList(arrayList0);
        h h1 = x00.getDeclarationDescriptor();
        boolean z1 = true;
        if(!z || !(h1 instanceof u0)) {
            Boolean boolean0 = m8.f.SUSPEND_TYPE.get(protoBuf$Type0.getFlags());
            A.checkNotNullExpressionValue(boolean0, "SUSPEND_TYPE.get(proto.flags)");
            if(boolean0.booleanValue()) {
                boolean z2 = protoBuf$Type0.getNullable();
                switch(x00.getParameters().size() - list1.size()) {
                    case 0: {
                        list3 = list1;
                        T t4 = KotlinTypeFactory.simpleType$default(m00, x00, list1, z2, null, 16, null);
                        if(kotlin.reflect.jvm.internal.impl.builtins.h.isFunctionType(t4)) {
                            E0 e00 = (E0)s0.lastOrNull(kotlin.reflect.jvm.internal.impl.builtins.h.getValueParameterTypesFromFunctionType(t4));
                            if(e00 != null) {
                                L l0 = e00.getType();
                                if(l0 != null) {
                                    h h2 = l0.getConstructor().getDeclarationDescriptor();
                                    d d0 = h2 == null ? null : DescriptorUtilsKt.getFqNameSafe(h2);
                                    if(l0.getArguments().size() != 1 || !A.areEqual(d0, s.CONTINUATION_INTERFACE_FQ_NAME) && !A.areEqual(d0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.L.a)) {
                                        t0 = t4;
                                    }
                                    else {
                                        L l1 = ((E0)s0.single(l0.getArguments())).getType();
                                        A.checkNotNullExpressionValue(l1, "continuationArgumentType.arguments.single().type");
                                        m m0 = q0.getContainingDeclaration();
                                        kotlin.reflect.jvm.internal.impl.descriptors.b b1 = m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.b ? ((kotlin.reflect.jvm.internal.impl.descriptors.b)m0) : null;
                                        if(b1 != null) {
                                            t0 = DescriptorUtilsKt.fqNameOrNull(b1);
                                        }
                                        if(!A.areEqual(t0, K.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
                                        }
                                        t0 = TypeDeserializer.a(t4, l1);
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 1: {
                        int v1 = list1.size();
                        if(v1 - 1 >= 0) {
                            x0 x01 = x00.getBuiltIns().getSuspendFunction(v1 - 1).getTypeConstructor();
                            A.checkNotNullExpressionValue(x01, "functionTypeConstructor.…on(arity).typeConstructor");
                            t0 = KotlinTypeFactory.simpleType$default(m00, x01, list1, z2, null, 16, null);
                        }
                        list3 = list1;
                        break;
                    }
                    default: {
                        list3 = list1;
                    }
                }
                t3 = t0 == null ? v8.i.INSTANCE.createErrorTypeWithArguments(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, list3, x00, new String[0]) : t0;
            }
            else {
                t3 = KotlinTypeFactory.simpleType$default(m00, x00, list1, protoBuf$Type0.getNullable(), null, 16, null);
                Boolean boolean1 = m8.f.DEFINITELY_NOT_NULL_TYPE.get(protoBuf$Type0.getFlags());
                A.checkNotNullExpressionValue(boolean1, "DEFINITELY_NOT_NULL_TYPE.get(proto.flags)");
                if(boolean1.booleanValue()) {
                    t0 = r.makeDefinitelyNotNull$default(kotlin.reflect.jvm.internal.impl.types.s.Companion, t3, true, false, 4, null);
                    if(t0 == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for \'" + t3 + '\'').toString());
                    }
                    t3 = t0;
                }
            }
        }
        else {
            T t2 = KotlinTypeFactory.computeExpandedType(((u0)h1), list1);
            List list2 = s0.plus(b0, t2.getAnnotations());
            m0 m01 = TypeDeserializer.d(q0.getComponents().getTypeAttributeTranslators(), i.Companion.create(list2), x00, q0.getContainingDeclaration());
            if(!N.isNullable(t2) && !protoBuf$Type0.getNullable()) {
                z1 = false;
            }
            t3 = t2.makeNullableAsSpecified(z1).replaceAttributes(m01);
        }
        ProtoBuf.Type protoBuf$Type2 = k.abbreviatedType(protoBuf$Type0, q0.getTypeTable());
        if(protoBuf$Type2 != null) {
            T t5 = X.withAbbreviation(t3, this.simpleType(protoBuf$Type2, false));
            if(t5 != null) {
                t3 = t5;
            }
        }
        return protoBuf$Type0.hasClassName() ? ((c8.h)q0.getComponents().getPlatformDependentTypeTransformer()).transformPlatformType(B.getClassId(q0.getNameResolver(), protoBuf$Type0.getClassName()), t3) : t3;
    }

    public static T simpleType$default(TypeDeserializer typeDeserializer0, ProtoBuf.Type protoBuf$Type0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return typeDeserializer0.simpleType(protoBuf$Type0, z);
    }

    @Override
    public String toString() {
        return this.c + (this.b == null ? "" : ". Child of " + this.b.c);
    }

    public final L type(ProtoBuf.Type protoBuf$Type0) {
        A.checkNotNullParameter(protoBuf$Type0, "proto");
        if(protoBuf$Type0.hasFlexibleTypeCapabilitiesId()) {
            String s = this.a.getNameResolver().getString(protoBuf$Type0.getFlexibleTypeCapabilitiesId());
            T t0 = TypeDeserializer.simpleType$default(this, protoBuf$Type0, false, 2, null);
            ProtoBuf.Type protoBuf$Type1 = k.flexibleUpperBound(protoBuf$Type0, this.a.getTypeTable());
            A.checkNotNull(protoBuf$Type1);
            T t1 = TypeDeserializer.simpleType$default(this, protoBuf$Type1, false, 2, null);
            return this.a.getComponents().getFlexibleTypeDeserializer().create(protoBuf$Type0, s, t0, t1);
        }
        return this.simpleType(protoBuf$Type0, true);
    }
}

