package kotlin.reflect.jvm;

import U7.p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.Z;
import kotlin.reflect.jvm.internal.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.y;
import m8.l;
import o8.i;
import o8.n;

public abstract class ReflectLambdaKt {
    public static final h reflect(kotlin.h h0) {
        A.checkNotNullParameter(h0, "<this>");
        Metadata metadata0 = (Metadata)h0.getClass().getAnnotation(Metadata.class);
        if(metadata0 == null) {
            return null;
        }
        String[] arr_s = metadata0.d1();
        if(arr_s.length == 0) {
            arr_s = null;
        }
        if(arr_s == null) {
            return null;
        }
        Pair pair0 = n.readFunctionDataFrom(arr_s, metadata0.d2());
        Object object0 = pair0.component2();
        o8.h h1 = new o8.h(metadata0.mv(), (metadata0.xi() & 8) != 0);
        Class class0 = h0.getClass();
        ProtoBuf.TypeTable protoBuf$TypeTable0 = ((ProtoBuf.Function)object0).getTypeTable();
        A.checkNotNullExpressionValue(protoBuf$TypeTable0, "proto.typeTable");
        m0 m00 = (m0)Z.deserializeToDescriptor(class0, ((ProtoBuf.Function)object0), ((i)pair0.component1()), new l(protoBuf$TypeTable0), h1, kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1.INSTANCE);
        return new y(f.INSTANCE, m00);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1 extends FunctionReference implements p {
            public static final kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1 INSTANCE;

            static {
                kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1.INSTANCE = new kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1();
            }

            public kotlin.reflect.jvm.ReflectLambdaKt.reflect.descriptor.1() {
                super(2);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "loadFunction";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final g getOwner() {
                return G.getOrCreateKotlinClass(MemberDeserializer.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MemberDeserializer)object0), ((ProtoBuf.Function)object1));
            }

            public final m0 invoke(MemberDeserializer memberDeserializer0, ProtoBuf.Function protoBuf$Function0) {
                A.checkNotNullParameter(memberDeserializer0, "p0");
                A.checkNotNullParameter(protoBuf$Function0, "p1");
                return memberDeserializer0.loadFunction(protoBuf$Function0);
            }
        }

    }
}

