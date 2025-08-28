package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.a;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.E;

final class MemberDeserializer.valueParameters.1.annotations.1 extends Lambda implements a {
    final E $callable;
    final F $containerOfCallable;
    final int $i;
    final AnnotatedCallableKind $kind;
    final ProtoBuf.ValueParameter $proto;

    public MemberDeserializer.valueParameters.1.annotations.1(MemberDeserializer memberDeserializer0, F f0, E e0, AnnotatedCallableKind annotatedCallableKind0, int v, ProtoBuf.ValueParameter protoBuf$ValueParameter0) {
        MemberDeserializer.this = memberDeserializer0;
        this.$containerOfCallable = f0;
        this.$callable = e0;
        this.$kind = annotatedCallableKind0;
        this.$i = v;
        this.$proto = protoBuf$ValueParameter0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        return s0.toList(MemberDeserializer.access$getC$p(MemberDeserializer.this).getComponents().getAnnotationAndConstantLoader().loadValueParameterAnnotations(this.$containerOfCallable, this.$callable, this.$kind, this.$i, this.$proto));
    }
}

