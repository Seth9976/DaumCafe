package kotlin.reflect.jvm.internal.impl.load.kotlin;

import U7.l;
import U7.p;
import e8.g;
import java.util.HashMap;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.u;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.D;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.F;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.a;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import m8.f;
import o8.n;

public abstract class AbstractBinaryClassAnnotationAndConstantLoader extends h implements a {
    public final w b;

    public AbstractBinaryClassAnnotationAndConstantLoader(E e0, L l0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        super(l0);
        this.b = ((v)e0).createMemoizedFunction(new l() {
            {
                AbstractBinaryClassAnnotationAndConstantLoader.this = abstractBinaryClassAnnotationAndConstantLoader0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((T)object0));
            }

            public final kotlin.reflect.jvm.internal.impl.load.kotlin.a invoke(T t0) {
                A.checkNotNullParameter(t0, "kotlinClass");
                return AbstractBinaryClassAnnotationAndConstantLoader.access$loadAnnotationsAndInitializers(AbstractBinaryClassAnnotationAndConstantLoader.this, t0);
            }
        });
    }

    public static final kotlin.reflect.jvm.internal.impl.load.kotlin.a access$loadAnnotationsAndInitializers(AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader0, T t0) {
        abstractBinaryClassAnnotationAndConstantLoader0.getClass();
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = new HashMap();
        HashMap hashMap2 = new HashMap();
        d d0 = new d(abstractBinaryClassAnnotationAndConstantLoader0, hashMap0, hashMap1);
        A.checkNotNullParameter(t0, "kotlinClass");
        ((g)t0).visitMembers(d0, null);
        return new kotlin.reflect.jvm.internal.impl.load.kotlin.a(hashMap0, hashMap1, hashMap2);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.h
    public e getAnnotationsContainer(T t0) {
        A.checkNotNullParameter(t0, "binaryClass");
        return (kotlin.reflect.jvm.internal.impl.load.kotlin.a)((t)this.b).invoke(t0);
    }

    public final Object j(F f0, ProtoBuf.Property protoBuf$Property0, AnnotatedCallableKind annotatedCallableKind0, kotlin.reflect.jvm.internal.impl.types.L l0, p p0) {
        T t0 = this.d(f0, true, true, f.IS_CONST.get(protoBuf$Property0.getFlags()), n.isMovedFromInterfaceCompanion(protoBuf$Property0));
        A.checkNotNullParameter(f0, "container");
        if(t0 == null) {
            t0 = f0 instanceof D ? h.i(((D)f0)) : null;
        }
        if(t0 == null) {
            return null;
        }
        X x0 = h.c(protoBuf$Property0, f0.getNameResolver(), f0.getTypeTable(), annotatedCallableKind0, ((g)t0).getClassHeader().getMetadataVersion().isAtLeast(DeserializedDescriptorResolver.Companion.getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm()));
        if(x0 == null) {
            return null;
        }
        Object object0 = p0.invoke(((t)this.b).invoke(t0), x0);
        if(object0 == null) {
            return null;
        }
        return u.isUnsignedType(l0) ? this.transformToUnsignedConstant(object0) : object0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public Object loadAnnotationDefaultValue(F f0, ProtoBuf.Property protoBuf$Property0, kotlin.reflect.jvm.internal.impl.types.L l0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(l0, "expectedType");
        return this.j(f0, protoBuf$Property0, AnnotatedCallableKind.PROPERTY_GETTER, l0, kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1 extends Lambda implements p {
            public static final kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadAnnotationDefaultValue.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.load.kotlin.a)object0), ((X)object1));
            }

            public final Object invoke(kotlin.reflect.jvm.internal.impl.load.kotlin.a a0, X x0) {
                A.checkNotNullParameter(a0, "$this$loadConstantFromProperty");
                A.checkNotNullParameter(x0, "it");
                return a0.getAnnotationParametersDefaultValues().get(x0);
            }
        }

    }

    public abstract Object loadConstant(String arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.a
    public Object loadPropertyConstant(F f0, ProtoBuf.Property protoBuf$Property0, kotlin.reflect.jvm.internal.impl.types.L l0) {
        A.checkNotNullParameter(f0, "container");
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(l0, "expectedType");
        return this.j(f0, protoBuf$Property0, AnnotatedCallableKind.PROPERTY, l0, kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1 extends Lambda implements p {
            public static final kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader.loadPropertyConstant.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.load.kotlin.a)object0), ((X)object1));
            }

            public final Object invoke(kotlin.reflect.jvm.internal.impl.load.kotlin.a a0, X x0) {
                A.checkNotNullParameter(a0, "$this$loadConstantFromProperty");
                A.checkNotNullParameter(x0, "it");
                return a0.getPropertyConstants().get(x0);
            }
        }

    }

    public abstract Object transformToUnsignedConstant(Object arg1);
}

