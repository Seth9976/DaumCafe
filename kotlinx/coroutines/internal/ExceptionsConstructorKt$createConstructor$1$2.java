package kotlinx.coroutines.internal;

import U7.l;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "E", "e", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ExceptionsConstructorKt.createConstructor.1.2 extends Lambda implements l {
    final Constructor $constructor;

    public ExceptionsConstructorKt.createConstructor.1.2(Constructor constructor0) {
        this.$constructor = constructor0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Throwable)object0));
    }

    public final Throwable invoke(Throwable throwable0) {
        Object object0 = this.$constructor.newInstance(throwable0.getMessage());
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Throwable");
        ((Throwable)object0).initCause(throwable0);
        return (Throwable)object0;
    }
}

