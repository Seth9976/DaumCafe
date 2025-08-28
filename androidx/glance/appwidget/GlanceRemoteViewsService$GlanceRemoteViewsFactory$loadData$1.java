package androidx.glance.appwidget;

import O7.d;
import U7.p;
import android.util.Log;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.ClosedSendChannelException;

@d(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$loadData$1", f = "GlanceRemoteViewsService.kt", i = {}, l = {0x72}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "", "<anonymous>", "(Lkotlinx/coroutines/V;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
final class GlanceRemoteViewsService.GlanceRemoteViewsFactory.loadData.1 extends SuspendLambda implements p {
    int label;

    public GlanceRemoteViewsService.GlanceRemoteViewsFactory.loadData.1(Y y0, kotlin.coroutines.d d0) {
        Y.this = y0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new GlanceRemoteViewsService.GlanceRemoteViewsFactory.loadData.1(Y.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((GlanceRemoteViewsService.GlanceRemoteViewsFactory.loadData.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                f f0 = new f(Y.access$getAppWidgetId$p(Y.this));
                try {
                    this.label = 1;
                    return Y.access$startSessionIfNeededAndWaitUntilReady(Y.this, f0, this) == object1 ? object1 : L.INSTANCE;
                label_9:
                    r.throwOnFailure(object0);
                    return L.INSTANCE;
                }
                catch(ClosedSendChannelException closedSendChannelException0) {
                    return O7.a.boxInt(Log.e("GlanceRemoteViewService", "Error when trying to start session for list items", closedSendChannelException0));
                }
            }
            case 1: {
                goto label_9;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

