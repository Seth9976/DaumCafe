package kotlinx.coroutines.channels;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.selects.n;

public final class LazyActorCoroutine extends a {
    public final d f;

    public LazyActorCoroutine(m m0, k k0, p p0) {
        super(m0, k0, false);
        this.f = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(p0, this, this);
    }

    public static final void access$onSendRegFunction(LazyActorCoroutine lazyActorCoroutine0, n n0, Object object0) {
        lazyActorCoroutine0.w();
        ((j)lazyActorCoroutine0.super.getOnSend()).getRegFunc().invoke(lazyActorCoroutine0, n0, object0);
    }

    @Override  // kotlinx.coroutines.channels.l
    public boolean close(Throwable throwable0) {
        boolean z = super.close(throwable0);
        this.start();
        return z;
    }

    @Override  // kotlinx.coroutines.channels.l
    public i getOnSend() {
        A.checkNotNull(kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        return new j(this, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1.INSTANCE, 3)), ((j)super.getOnSend()).getProcessResFunc(), null, 8, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1.INSTANCE = new kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1();
            }

            public kotlinx.coroutines.channels.LazyActorCoroutine.onSend.1() {
                super(3, LazyActorCoroutine.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((LazyActorCoroutine)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(LazyActorCoroutine lazyActorCoroutine0, n n0, Object object0) {
                LazyActorCoroutine.access$onSendRegFunction(lazyActorCoroutine0, n0, object0);
            }
        }

    }

    public static void getOnSend$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.l
    @f
    public boolean offer(Object object0) {
        this.start();
        return super.offer(object0);
    }

    @Override  // kotlinx.coroutines.channels.l
    public Object send(Object object0, d d0) {
        this.start();
        Object object1 = super.send(object0, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.l
    public Object trySend-JP2dKIU(Object object0) {
        this.start();
        return super.trySend-JP2dKIU(object0);
    }

    @Override  // kotlinx.coroutines.JobSupport
    public final void w() {
        G8.a.startCoroutineCancellable(this.f, this);
    }
}

