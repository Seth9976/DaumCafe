package app.cash.molecule;

import U7.a;
import U7.p;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/coroutines/m;", "invoke", "()Lkotlin/coroutines/m;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class AndroidUiDispatcher.Companion.Main.2 extends Lambda implements a {
    public static final AndroidUiDispatcher.Companion.Main.2 INSTANCE;

    static {
        AndroidUiDispatcher.Companion.Main.2.INSTANCE = new AndroidUiDispatcher.Companion.Main.2();
    }

    public AndroidUiDispatcher.Companion.Main.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final m invoke() {
        Choreographer choreographer0 = d.access$isMainThread() ? Choreographer.getInstance() : ((Choreographer)j.runBlocking(j0.getMain(), new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new app.cash.molecule.AndroidUiDispatcher.Companion.Main.2.dispatcher.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((app.cash.molecule.AndroidUiDispatcher.Companion.Main.2.dispatcher.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return Choreographer.getInstance();
            }
        }));
        A.checkNotNull(choreographer0);
        Handler handler0 = androidx.core.os.m.createAsync(Looper.getMainLooper());
        A.checkNotNullExpressionValue(handler0, "createAsync(...)");
        c c0 = new c(choreographer0, handler0, null);
        return c0.plus(c0.getFrameClock());
    }
}

