package kotlinx.serialization.modules;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.b;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001A\u0006\u0012\u0002\b\u00030\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0010\u0010\u0004\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "", "Lkotlinx/serialization/b;", "it", "invoke", "(Ljava/util/List;)Lkotlinx/serialization/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class SerializersModuleCollector.contextual.1 extends Lambda implements l {
    final b $serializer;

    public SerializersModuleCollector.contextual.1(b b0) {
        this.$serializer = b0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((List)object0));
    }

    public final b invoke(List list0) {
        A.checkNotNullParameter(list0, "it");
        return this.$serializer;
    }
}

