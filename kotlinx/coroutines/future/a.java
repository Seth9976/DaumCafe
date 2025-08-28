package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.r;

public final class a implements BiFunction {
    public volatile d cont;

    public a(d d0) {
        super();
        this.cont = d0;
    }

    @Override
    public Object apply(Object object0, Object object1) {
        this.apply(object0, ((Throwable)object1));
        return L.INSTANCE;
    }

    public void apply(Object object0, Throwable throwable0) {
        d d0 = this.cont;
        if(d0 == null) {
            return;
        }
        if(throwable0 == null) {
            d0.resumeWith(object0);
            return;
        }
        CompletionException completionException0 = throwable0 instanceof CompletionException ? ((CompletionException)throwable0) : null;
        if(completionException0 != null) {
            Throwable throwable1 = completionException0.getCause();
            if(throwable1 != null) {
                throwable0 = throwable1;
            }
        }
        d0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
    }
}

