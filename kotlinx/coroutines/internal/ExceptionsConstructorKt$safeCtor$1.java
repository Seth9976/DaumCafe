package kotlinx.coroutines.internal;

import U7.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "e", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ExceptionsConstructorKt.safeCtor.1 extends Lambda implements l {
    final l $block;

    public ExceptionsConstructorKt.safeCtor.1(l l0) {
        this.$block = l0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Throwable)object0));
    }

    public final Throwable invoke(Throwable throwable0) {
        Object object1;
        Object object0 = null;
        try {
            Throwable throwable2 = (Throwable)this.$block.invoke(throwable0);
            if(!A.areEqual(throwable0.getMessage(), throwable2.getMessage()) && !A.areEqual(throwable2.getMessage(), throwable0.toString())) {
                throwable2 = null;
            }
            object1 = throwable2;
        }
        catch(Throwable throwable1) {
            object1 = Result.constructor-impl(r.createFailure(throwable1));
        }
        if(!Result.isFailure-impl(object1)) {
            object0 = object1;
        }
        return (Throwable)object0;
    }
}

