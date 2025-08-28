package kotlinx.serialization;

import U7.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.A;
import kotlin.reflect.f;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/reflect/f;", "invoke", "()Lkotlin/reflect/f;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SerializersKt__SerializersKt.serializerByKTypeImpl.contextualSerializer.1 extends Lambda implements a {
    final List $typeArguments;

    public SerializersKt__SerializersKt.serializerByKTypeImpl.contextualSerializer.1(List list0) {
        this.$typeArguments = list0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final f invoke() {
        return ((A)this.$typeArguments.get(0)).getClassifier();
    }
}

