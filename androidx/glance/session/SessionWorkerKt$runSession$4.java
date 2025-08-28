package androidx.glance.session;

import O7.d;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.Recomposer.State;
import androidx.compose.runtime.Recomposer;
import androidx.glance.n;
import androidx.glance.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.j;

@d(c = "androidx.glance.session.SessionWorkerKt$runSession$4", f = "SessionWorker.kt", i = {}, l = {0xC6}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SessionWorkerKt.runSession.4 extends SuspendLambda implements p {
    final Context $context;
    final Recomposer $recomposer;
    final s $root;
    final Session $session;
    final q $this_runSession;
    final androidx.glance.session.p $timeouts;
    final P $uiReady;
    private Object L$0;
    int label;

    public SessionWorkerKt.runSession.4(Recomposer recomposer0, Session session0, P p0, Context context0, s s0, q q0, androidx.glance.session.p p1, kotlin.coroutines.d d0) {
        this.$recomposer = recomposer0;
        this.$session = session0;
        this.$uiReady = p0;
        this.$context = context0;
        this.$root = s0;
        this.$this_runSession = q0;
        this.$timeouts = p1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SessionWorkerKt.runSession.4(this.$recomposer, this.$session, this.$uiReady, this.$context, this.$root, this.$this_runSession, this.$timeouts, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SessionWorkerKt.runSession.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = this.$recomposer.getChangeCount();
                androidx.glance.session.SessionWorkerKt.runSession.4.1 sessionWorkerKt$runSession$4$10 = new p(this.$recomposer, ref$LongRef0, this.$uiReady, this.$context, this.$root, this.$this_runSession, this.$timeouts, v0, null) {
                    final V $$this$launch;
                    final Context $context;
                    final Ref.LongRef $lastRecomposeCount;
                    final Recomposer $recomposer;
                    final s $root;
                    final Session $session;
                    final q $this_runSession;
                    final androidx.glance.session.p $timeouts;
                    final P $uiReady;
                    Object L$0;
                    int label;

                    {
                        this.$session = session0;
                        this.$recomposer = recomposer0;
                        this.$lastRecomposeCount = ref$LongRef0;
                        this.$uiReady = p0;
                        this.$context = context0;
                        this.$root = s0;
                        this.$this_runSession = q0;
                        this.$timeouts = p1;
                        this.$$this$launch = v0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.glance.session.SessionWorkerKt.runSession.4.1(this.$session, this.$recomposer, this.$lastRecomposeCount, this.$uiReady, this.$context, this.$root, this.$this_runSession, this.$timeouts, this.$$this$launch, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(Recomposer.State recomposer$State0, kotlin.coroutines.d d0) {
                        return ((androidx.glance.session.SessionWorkerKt.runSession.4.1)this.create(recomposer$State0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Recomposer.State)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                switch(l.$EnumSwitchMapping$0[((Recomposer.State)this.L$0).ordinal()]) {
                                    case 1: {
                                        goto label_8;
                                    }
                                    case 2: {
                                        W.cancel$default(this.$$this$launch, null, 1, null);
                                        return L.INSTANCE;
                                    }
                                }
                                return L.INSTANCE;
                            label_8:
                                if(this.$recomposer.getChangeCount() > this.$lastRecomposeCount.element || !((Boolean)((StateFlowImpl)this.$uiReady).getValue()).booleanValue()) {
                                    n n0 = this.$root.copy();
                                    A.checkNotNull(n0, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
                                    this.label = 1;
                                    object0 = this.$session.processEmittableTree(this.$context, ((s)n0), this);
                                    if(object0 == object1) {
                                        return object1;
                                    }
                                    goto label_16;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                            label_16:
                                if(!((Boolean)((StateFlowImpl)this.$uiReady).getValue()).booleanValue() && ((Boolean)object0).booleanValue()) {
                                    this.label = 2;
                                    if(((StateFlowImpl)this.$uiReady).emit(O7.a.boxBoolean(true), this) == object1) {
                                        return object1;
                                    }
                                    this.$this_runSession.startTimer-LRDsOJo(this.$timeouts.getInitialTimeout-UwyO8pc());
                                }
                                break;
                            }
                            case 2: {
                                r.throwOnFailure(object0);
                                this.$this_runSession.startTimer-LRDsOJo(this.$timeouts.getInitialTimeout-UwyO8pc());
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.$lastRecomposeCount.element = this.$recomposer.getChangeCount();
                        return L.INSTANCE;
                    }
                };
                this.label = 1;
                return j.collectLatest(this.$recomposer.getCurrentState(), sessionWorkerKt$runSession$4$10, this) == object1 ? object1 : L.INSTANCE;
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
}

