package androidx.glance.session;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.time.g;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SessionWorkerKt.runSession.6 extends Lambda implements l {
    final InteractiveFrameClock $frameClock;
    final Session $session;
    final q $this_runSession;
    final p $timeouts;

    public SessionWorkerKt.runSession.6(q q0, p p0, Session session0, InteractiveFrameClock interactiveFrameClock0) {
        this.$this_runSession = q0;
        this.$timeouts = p0;
        this.$session = session0;
        this.$frameClock = interactiveFrameClock0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(object0);
        return L.INSTANCE;
    }

    public final void invoke(Object object0) {
        if(g.compareTo-LRDsOJo(this.$this_runSession.getTimeLeft-UwyO8pc(), this.$timeouts.getAdditionalTime-UwyO8pc()) < 0) {
            long v = this.$timeouts.getAdditionalTime-UwyO8pc();
            this.$this_runSession.addTime-LRDsOJo(v);
        }
        androidx.glance.session.SessionWorkerKt.runSession.6.1 sessionWorkerKt$runSession$6$10 = new U7.p(null) {
            final InteractiveFrameClock $frameClock;
            int label;

            {
                this.$frameClock = interactiveFrameClock0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.glance.session.SessionWorkerKt.runSession.6.1(this.$frameClock, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.SessionWorkerKt.runSession.6.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$frameClock.startInteractive(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        kotlinx.coroutines.l.launch$default(this.$this_runSession, null, null, sessionWorkerKt$runSession$6$10, 3, null);
    }
}

