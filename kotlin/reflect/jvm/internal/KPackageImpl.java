package kotlin.reflect.jvm.internal;

import U7.a;
import U7.p;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import m8.j;
import m8.l;
import n8.n;
import o8.h;

public final class KPackageImpl extends KDeclarationContainerImpl {
    public final Class d;
    public final O e;

    public KPackageImpl(Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        super();
        this.d = class0;
        O o0 = Q.lazy(new a() {
            {
                KPackageImpl.this = kPackageImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final KPackageImpl.Data invoke() {
                return new KPackageImpl.Data(KPackageImpl.this);
            }
        });
        A.checkNotNullExpressionValue(o0, "lazy { Data() }");
        this.e = o0;
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public final Class c() {
        Class class0 = ((KPackageImpl.Data)this.e.invoke()).getMultifileFacade();
        return class0 == null ? this.getJClass() : class0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KPackageImpl && A.areEqual(this.getJClass(), ((KPackageImpl)object0).getJClass());
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getConstructorDescriptors() {
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getFunctions(i i0) {
        A.checkNotNullParameter(i0, "name");
        return ((KPackageImpl.Data)this.e.invoke()).getScope().getContributedFunctions(i0, NoLookupLocation.FROM_REFLECTION);
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Class getJClass() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public kotlin.reflect.jvm.internal.impl.descriptors.h0 getLocalProperty(int v) {
        Triple triple0 = ((KPackageImpl.Data)this.e.invoke()).getMetadata();
        if(triple0 != null) {
            Object object0 = triple0.component1();
            ProtoBuf.Package protoBuf$Package0 = (ProtoBuf.Package)triple0.component2();
            Object object1 = triple0.component3();
            A.checkNotNullExpressionValue(n.packageLocalVariable, "packageLocalVariable");
            Object object2 = j.getExtensionOrNull(protoBuf$Package0, n.packageLocalVariable, v);
            if(((ProtoBuf.Property)object2) != null) {
                ProtoBuf.TypeTable protoBuf$TypeTable0 = protoBuf$Package0.getTypeTable();
                A.checkNotNullExpressionValue(protoBuf$TypeTable0, "packageProto.typeTable");
                return (kotlin.reflect.jvm.internal.impl.descriptors.h0)Z.deserializeToDescriptor(this.getJClass(), ((ProtoBuf.Property)object2), ((o8.i)object0), new l(protoBuf$TypeTable0), ((h)object1), kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1.INSTANCE);
            }
        }
        return null;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1 extends FunctionReference implements p {
            public static final kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1.INSTANCE = new kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1();
            }

            public kotlin.reflect.jvm.internal.KPackageImpl.getLocalProperty.1.1.1() {
                super(2);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "loadProperty";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final g getOwner() {
                return G.getOrCreateKotlinClass(MemberDeserializer.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MemberDeserializer)object0), ((ProtoBuf.Property)object1));
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.h0 invoke(MemberDeserializer memberDeserializer0, ProtoBuf.Property protoBuf$Property0) {
                A.checkNotNullParameter(memberDeserializer0, "p0");
                A.checkNotNullParameter(protoBuf$Property0, "p1");
                return memberDeserializer0.loadProperty(protoBuf$Property0);
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getMembers() {
        return ((KPackageImpl.Data)this.e.invoke()).getMembers();
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getProperties(i i0) {
        A.checkNotNullParameter(i0, "name");
        return ((KPackageImpl.Data)this.e.invoke()).getScope().getContributedVariables(i0, NoLookupLocation.FROM_REFLECTION);
    }

    @Override
    public int hashCode() {
        return this.getJClass().hashCode();
    }

    @Override
    public String toString() {
        return "file class " + ReflectClassUtilKt.getClassId(this.getJClass()).asSingleFqName();
    }
}

