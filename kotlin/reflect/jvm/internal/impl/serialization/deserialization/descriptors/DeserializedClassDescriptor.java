package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.p;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.B;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.D;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.H;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.J;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.M;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.q;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.storage.z;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;
import m8.b;
import m8.f;
import m8.g;
import m8.l;
import m8.n;

public final class DeserializedClassDescriptor extends e implements I {
    public final ProtoBuf.Class f;
    public final b g;
    public final o0 h;
    public final c i;
    public final Modality j;
    public final G k;
    public final ClassKind l;
    public final q m;
    public final p n;
    public final DeserializedClassDescriptor.DeserializedClassTypeConstructor o;
    public final ScopesHolderForClass p;
    public final DeserializedClassDescriptor.EnumEntryClassDescriptors q;
    public final m r;
    public final z s;
    public final y t;
    public final z u;
    public final y v;
    public final z w;
    public final D x;
    public final i y;

    public DeserializedClassDescriptor(q q0, ProtoBuf.Class protoBuf$Class0, g g0, b b0, o0 o00) {
        A.checkNotNullParameter(q0, "outerContext");
        A.checkNotNullParameter(protoBuf$Class0, "classProto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(b0, "metadataVersion");
        A.checkNotNullParameter(o00, "sourceElement");
        super(q0.getStorageManager(), B.getClassId(g0, protoBuf$Class0.getFqName()).getShortClassName());
        this.f = protoBuf$Class0;
        this.g = b0;
        this.h = o00;
        this.i = B.getClassId(g0, protoBuf$Class0.getFqName());
        ProtoBuf.Modality protoBuf$Modality0 = (ProtoBuf.Modality)f.MODALITY.get(protoBuf$Class0.getFlags());
        this.j = H.INSTANCE.modality(protoBuf$Modality0);
        ProtoBuf.Visibility protoBuf$Visibility0 = (ProtoBuf.Visibility)f.VISIBILITY.get(protoBuf$Class0.getFlags());
        this.k = J.descriptorVisibility(H.INSTANCE, protoBuf$Visibility0);
        Kind protoBuf$Class$Kind0 = (Kind)f.CLASS_KIND.get(protoBuf$Class0.getFlags());
        ClassKind classKind0 = H.INSTANCE.classKind(protoBuf$Class$Kind0);
        this.l = classKind0;
        List list0 = protoBuf$Class0.getTypeParameterList();
        A.checkNotNullExpressionValue(list0, "classProto.typeParameterList");
        ProtoBuf.TypeTable protoBuf$TypeTable0 = protoBuf$Class0.getTypeTable();
        A.checkNotNullExpressionValue(protoBuf$TypeTable0, "classProto.typeTable");
        l l0 = new l(protoBuf$TypeTable0);
        ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0 = protoBuf$Class0.getVersionRequirementTable();
        A.checkNotNullExpressionValue(protoBuf$VersionRequirementTable0, "classProto.versionRequirementTable");
        q q1 = q0.childContext(this, list0, g0, l0, n.Companion.create(protoBuf$VersionRequirementTable0), b0);
        this.m = q1;
        ClassKind classKind1 = ClassKind.ENUM_CLASS;
        StaticScopeForKotlinEnum staticScopeForKotlinEnum0 = classKind0 == classKind1 ? new StaticScopeForKotlinEnum(q1.getStorageManager(), this) : kotlin.reflect.jvm.internal.impl.resolve.scopes.n.INSTANCE;
        this.n = staticScopeForKotlinEnum0;
        this.o = new DeserializedClassDescriptor.DeserializedClassTypeConstructor(this);
        E e0 = q1.getStorageManager();
        k k0 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)q1.getComponents().getKotlinTypeChecker()).getKotlinTypeRefiner();
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor.memberScopeHolder.1 deserializedClassDescriptor$memberScopeHolder$10 = new U7.l() {
            {
                super(1, object0);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "<init>";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return kotlin.jvm.internal.G.getOrCreateKotlinClass(DeserializedClassDescriptor.DeserializedClassMemberScope.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((k)object0));
            }

            public final DeserializedClassDescriptor.DeserializedClassMemberScope invoke(k k0) {
                A.checkNotNullParameter(k0, "p0");
                return new DeserializedClassDescriptor.DeserializedClassMemberScope(((DeserializedClassDescriptor)this.receiver), k0);
            }
        };
        this.p = ScopesHolderForClass.Companion.create(this, e0, k0, deserializedClassDescriptor$memberScopeHolder$10);
        D d0 = null;
        this.q = classKind0 == classKind1 ? new DeserializedClassDescriptor.EnumEntryClassDescriptors(this) : null;
        m m0 = q0.getContainingDeclaration();
        this.r = m0;
        this.s = ((v)q1.getStorageManager()).createNullableLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.e invoke() {
                return DeserializedClassDescriptor.access$computePrimaryConstructor(DeserializedClassDescriptor.this);
            }
        });
        this.t = ((v)q1.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                return DeserializedClassDescriptor.access$computeConstructors(DeserializedClassDescriptor.this);
            }
        });
        this.u = ((v)q1.getStorageManager()).createNullableLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.f invoke() {
                return DeserializedClassDescriptor.access$computeCompanionObjectDescriptor(DeserializedClassDescriptor.this);
            }
        });
        this.v = ((v)q1.getStorageManager()).createLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                return DeserializedClassDescriptor.access$computeSubclassesForSealedClass(DeserializedClassDescriptor.this);
            }
        });
        this.w = ((v)q1.getStorageManager()).createNullableLazyValue(new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final w0 invoke() {
                return DeserializedClassDescriptor.access$computeValueClassRepresentation(DeserializedClassDescriptor.this);
            }
        });
        g g1 = q1.getNameResolver();
        l l1 = q1.getTypeTable();
        DeserializedClassDescriptor deserializedClassDescriptor0 = m0 instanceof DeserializedClassDescriptor ? ((DeserializedClassDescriptor)m0) : null;
        if(deserializedClassDescriptor0 != null) {
            d0 = deserializedClassDescriptor0.x;
        }
        this.x = new D(protoBuf$Class0, g1, l1, o00, d0);
        i i0 = f.HAS_ANNOTATIONS.get(protoBuf$Class0.getFlags()).booleanValue() ? new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.n(q1.getStorageManager(), new a() {
            {
                DeserializedClassDescriptor.this = deserializedClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.toList(DeserializedClassDescriptor.this.getC().getComponents().getAnnotationAndConstantLoader().loadClassAnnotations(DeserializedClassDescriptor.this.getThisAsProtoContainer$deserialization()));
            }
        }) : i.Companion.getEMPTY();
        this.y = i0;
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.f access$computeCompanionObjectDescriptor(DeserializedClassDescriptor deserializedClassDescriptor0) {
        ProtoBuf.Class protoBuf$Class0 = deserializedClassDescriptor0.f;
        if(protoBuf$Class0.hasCompanionObjectName()) {
            kotlin.reflect.jvm.internal.impl.name.i i0 = B.getName(deserializedClassDescriptor0.m.getNameResolver(), protoBuf$Class0.getCompanionObjectName());
            h h0 = deserializedClassDescriptor0.b().getContributedClassifier(i0, NoLookupLocation.FROM_DESERIALIZATION);
            return h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
        }
        return null;
    }

    public static final Collection access$computeConstructors(DeserializedClassDescriptor deserializedClassDescriptor0) {
        q q0;
        List list0 = deserializedClassDescriptor0.f.getConstructorList();
        A.checkNotNullExpressionValue(list0, "classProto.constructorList");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            Boolean boolean0 = f.IS_SECONDARY.get(((ProtoBuf.Constructor)object0).getFlags());
            A.checkNotNullExpressionValue(boolean0, "IS_SECONDARY.get(it.flags)");
            if(boolean0.booleanValue()) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        Iterator iterator1 = arrayList0.iterator();
        while(true) {
            boolean z = iterator1.hasNext();
            q0 = deserializedClassDescriptor0.m;
            if(!z) {
                break;
            }
            Object object1 = iterator1.next();
            A.checkNotNullExpressionValue(((ProtoBuf.Constructor)object1), "it");
            arrayList1.add(q0.getMemberDeserializer().loadConstructor(((ProtoBuf.Constructor)object1), false));
        }
        return s0.plus(s0.plus(arrayList1, h0.listOfNotNull(deserializedClassDescriptor0.getUnsubstitutedPrimaryConstructor())), q0.getComponents().getAdditionalClassPartsProvider().getConstructors(deserializedClassDescriptor0));
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.e access$computePrimaryConstructor(DeserializedClassDescriptor deserializedClassDescriptor0) {
        if(deserializedClassDescriptor0.l.isSingleton()) {
            kotlin.reflect.jvm.internal.impl.descriptors.e e0 = kotlin.reflect.jvm.internal.impl.resolve.e.createPrimaryConstructorForObject(deserializedClassDescriptor0, o0.NO_SOURCE);
            ((F)e0).setReturnType(deserializedClassDescriptor0.getDefaultType());
            return e0;
        }
        List list0 = deserializedClassDescriptor0.f.getConstructorList();
        A.checkNotNullExpressionValue(list0, "classProto.constructorList");
        for(Object object0: list0) {
            if(!f.IS_SECONDARY.get(((ProtoBuf.Constructor)object0).getFlags()).booleanValue()) {
                return ((ProtoBuf.Constructor)object0) == null ? null : deserializedClassDescriptor0.m.getMemberDeserializer().loadConstructor(((ProtoBuf.Constructor)object0), true);
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static final Collection access$computeSubclassesForSealedClass(DeserializedClassDescriptor deserializedClassDescriptor0) {
        if(deserializedClassDescriptor0.j != Modality.SEALED) {
            return h0.emptyList();
        }
        List list0 = deserializedClassDescriptor0.f.getSealedSubclassFqNameList();
        A.checkNotNullExpressionValue(list0, "fqNames");
        if(!list0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: list0) {
                A.checkNotNullExpressionValue(((Integer)object0), "index");
                c c0 = B.getClassId(deserializedClassDescriptor0.m.getNameResolver(), ((int)(((Integer)object0))));
                kotlin.reflect.jvm.internal.impl.descriptors.f f0 = deserializedClassDescriptor0.m.getComponents().deserializeClass(c0);
                if(f0 != null) {
                    arrayList0.add(f0);
                }
            }
            return arrayList0;
        }
        return kotlin.reflect.jvm.internal.impl.resolve.b.INSTANCE.computeSealedSubclasses(deserializedClassDescriptor0, false);
    }

    public static final w0 access$computeValueClassRepresentation(DeserializedClassDescriptor deserializedClassDescriptor0) {
        if(deserializedClassDescriptor0.isInline() || deserializedClassDescriptor0.isValue()) {
            DeserializedClassDescriptor.computeValueClassRepresentation.1 deserializedClassDescriptor$computeValueClassRepresentation$10 = new DeserializedClassDescriptor.computeValueClassRepresentation.1(deserializedClassDescriptor0.m.getTypeDeserializer());
            DeserializedClassDescriptor.computeValueClassRepresentation.2 deserializedClassDescriptor$computeValueClassRepresentation$20 = new DeserializedClassDescriptor.computeValueClassRepresentation.2(deserializedClassDescriptor0);
            w0 w00 = M.loadValueClassRepresentation(deserializedClassDescriptor0.f, deserializedClassDescriptor0.m.getNameResolver(), deserializedClassDescriptor0.m.getTypeTable(), deserializedClassDescriptor$computeValueClassRepresentation$10, deserializedClassDescriptor$computeValueClassRepresentation$20);
            if(w00 != null) {
                return w00;
            }
            if(!deserializedClassDescriptor0.g.isAtLeast(1, 5, 1)) {
                kotlin.reflect.jvm.internal.impl.descriptors.e e0 = deserializedClassDescriptor0.getUnsubstitutedPrimaryConstructor();
                if(e0 == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + deserializedClassDescriptor0).toString());
                }
                List list0 = ((F)e0).getValueParameters();
                A.checkNotNullExpressionValue(list0, "constructor.valueParameters");
                kotlin.reflect.jvm.internal.impl.name.i i0 = ((r)(((z0)s0.first(list0)))).getName();
                A.checkNotNullExpressionValue(i0, "constructor.valueParameters.first().name");
                T t0 = deserializedClassDescriptor0.c(i0);
                if(t0 == null) {
                    throw new IllegalStateException(("Value class has no underlying property: " + deserializedClassDescriptor0).toString());
                }
                return new kotlin.reflect.jvm.internal.impl.descriptors.M(i0, t0);
            }
        }
        return null;
    }

    public static final c access$getClassId$p(DeserializedClassDescriptor deserializedClassDescriptor0) {
        return deserializedClassDescriptor0.i;
    }

    public static final DeserializedClassDescriptor.EnumEntryClassDescriptors access$getEnumEntries$p(DeserializedClassDescriptor deserializedClassDescriptor0) {
        return deserializedClassDescriptor0.q;
    }

    public static final DeserializedClassDescriptor.DeserializedClassTypeConstructor access$getTypeConstructor$p(DeserializedClassDescriptor deserializedClassDescriptor0) {
        return deserializedClassDescriptor0.o;
    }

    public static final T access$getValueClassPropertyType(DeserializedClassDescriptor deserializedClassDescriptor0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        return deserializedClassDescriptor0.c(i0);
    }

    public final DeserializedClassDescriptor.DeserializedClassMemberScope b() {
        k k0 = ((kotlin.reflect.jvm.internal.impl.types.checker.q)this.m.getComponents().getKotlinTypeChecker()).getKotlinTypeRefiner();
        return (DeserializedClassDescriptor.DeserializedClassMemberScope)this.p.getScope(k0);
    }

    public final T c(kotlin.reflect.jvm.internal.impl.name.i i0) {
        L l0 = null;
        boolean z = false;
        Object object0 = null;
        for(Object object1: this.b().getContributedVariables(i0, NoLookupLocation.FROM_DESERIALIZATION)) {
            if(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object1).getExtensionReceiverParameter() != null) {
                continue;
            }
            if(!z) {
                z = true;
                object0 = object1;
                continue;
            }
            object0 = null;
            goto label_15;
        }
        if(!z) {
            object0 = null;
        }
    label_15:
        if(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0) != null) {
            l0 = ((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0).getType();
        }
        return (T)l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e, kotlin.reflect.jvm.internal.impl.descriptors.I
    public i getAnnotations() {
        return this.y;
    }

    public final q getC() {
        return this.m;
    }

    public final ProtoBuf.Class getClassProto() {
        return this.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.f getCompanionObjectDescriptor() {
        return (kotlin.reflect.jvm.internal.impl.descriptors.f)this.u.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Collection getConstructors() {
        return (Collection)this.t.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e, kotlin.reflect.jvm.internal.impl.descriptors.I
    public m getContainingDeclaration() {
        return this.r;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public List getContextReceivers() {
        q q0 = this.m;
        Iterable iterable0 = m8.k.contextReceiverTypes(this.f, q0.getTypeTable());
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            L l0 = q0.getTypeDeserializer().type(((ProtoBuf.Type)object0));
            list0.add(new a0(this.getThisAsReceiverParameter(), new t8.b(this, l0, null, null), i.Companion.getEMPTY()));
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public List getDeclaredTypeParameters() {
        return this.m.getTypeDeserializer().getOwnTypeParameters();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public ClassKind getKind() {
        return this.l;
    }

    public final b getMetadataVersion() {
        return this.g;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Modality getModality() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public Collection getSealedSubclasses() {
        return (Collection)this.v.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public o0 getSource() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public o getStaticScope() {
        return this.getStaticScope();
    }

    public p getStaticScope() {
        return this.n;
    }

    public final D getThisAsProtoContainer$deserialization() {
        return this.x;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public x0 getTypeConstructor() {
        return this.o;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.L
    public final o getUnsubstitutedMemberScope(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this.p.getScope(k0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public kotlin.reflect.jvm.internal.impl.descriptors.e getUnsubstitutedPrimaryConstructor() {
        return (kotlin.reflect.jvm.internal.impl.descriptors.e)this.s.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public w0 getValueClassRepresentation() {
        return (w0)this.w.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public G getVisibility() {
        return this.k;
    }

    public final boolean hasNestedClass$deserialization(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return this.b().getClassNames$deserialization().contains(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isActual() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isCompanionObject() {
        return f.CLASS_KIND.get(this.f.getFlags()) == Kind.COMPANION_OBJECT;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isData() {
        Boolean boolean0 = f.IS_DATA.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_DATA.get(classProto.flags)");
        return boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isExpect() {
        Boolean boolean0 = f.IS_EXPECT_CLASS.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_EXPECT_CLASS.get(classProto.flags)");
        return boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isExternal() {
        Boolean boolean0 = f.IS_EXTERNAL_CLASS.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_EXTERNAL_CLASS.get(classProto.flags)");
        return boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isFun() {
        Boolean boolean0 = f.IS_FUN_INTERFACE.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_FUN_INTERFACE.get(classProto.flags)");
        return boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isInline() {
        Boolean boolean0 = f.IS_VALUE_CLASS.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolean0.booleanValue() && this.g.isAtMost(1, 4, 1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isInner() {
        Boolean boolean0 = f.IS_INNER.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_INNER.get(classProto.flags)");
        return boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.e
    public boolean isValue() {
        Boolean boolean0 = f.IS_VALUE_CLASS.get(this.f.getFlags());
        A.checkNotNullExpressionValue(boolean0, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolean0.booleanValue() && this.g.isAtLeast(1, 4, 2);
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return "deserialized " + (this.isExpect() ? "expect " : "") + "class " + this.getName();
    }
}

