package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.a;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.protobuf.E;

final class MemberDeserializer.getReceiverParameterAnnotations.1 extends Lambda implements a {
    final AnnotatedCallableKind $kind;
    final E $proto;

    public MemberDeserializer.getReceiverParameterAnnotations.1(MemberDeserializer memberDeserializer0, E e0, AnnotatedCallableKind annotatedCallableKind0) {
        MemberDeserializer.this = memberDeserializer0;
        this.$proto = e0;
        this.$kind = annotatedCallableKind0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        F f0 = MemberDeserializer.access$asProtoContainer(MemberDeserializer.this, MemberDeserializer.access$getC$p(MemberDeserializer.this).getContainingDeclaration());
        List list0 = f0 == null ? null : MemberDeserializer.access$getC$p(MemberDeserializer.this).getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(f0, this.$proto, this.$kind);
        return list0 == null ? h0.emptyList() : list0;
    }
}

