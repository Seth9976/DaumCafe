package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.a;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;

final class MemberDeserializer.getPropertyFieldAnnotations.1 extends Lambda implements a {
    final boolean $isDelegate;
    final ProtoBuf.Property $proto;

    public MemberDeserializer.getPropertyFieldAnnotations.1(MemberDeserializer memberDeserializer0, boolean z, ProtoBuf.Property protoBuf$Property0) {
        MemberDeserializer.this = memberDeserializer0;
        this.$isDelegate = z;
        this.$proto = protoBuf$Property0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        List list0;
        F f0 = MemberDeserializer.access$asProtoContainer(MemberDeserializer.this, MemberDeserializer.access$getC$p(MemberDeserializer.this).getContainingDeclaration());
        if(f0 != null) {
            MemberDeserializer memberDeserializer0 = MemberDeserializer.this;
            ProtoBuf.Property protoBuf$Property0 = this.$proto;
            if(this.$isDelegate) {
                list0 = s0.toList(MemberDeserializer.access$getC$p(memberDeserializer0).getComponents().getAnnotationAndConstantLoader().loadPropertyDelegateFieldAnnotations(f0, protoBuf$Property0));
                return list0 == null ? h0.emptyList() : list0;
            }
            list0 = s0.toList(MemberDeserializer.access$getC$p(memberDeserializer0).getComponents().getAnnotationAndConstantLoader().loadPropertyBackingFieldAnnotations(f0, protoBuf$Property0));
            return list0 == null ? h0.emptyList() : list0;
        }
        return h0.emptyList();
    }
}

