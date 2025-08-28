package androidx.glance.appwidget;

import O7.d;
import U7.p;
import androidx.glance.session.Session;
import androidx.glance.session.SessionManagerImpl.scope.1;
import androidx.glance.session.i;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$startSessionIfNeededAndWaitUntilReady$job$1$1", f = "GlanceRemoteViewsService.kt", i = {0, 1}, l = {0x85, 0x8A, 140}, m = "invokeSuspend", n = {"$this$runWithLock", "$this$runWithLock"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/glance/session/i;", "Lkotlinx/coroutines/N0;", "<anonymous>", "(Landroidx/glance/session/i;)Lkotlinx/coroutines/N0;"}, k = 3, mv = {1, 8, 0})
final class GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.job.1.1 extends SuspendLambda implements p {
    final f $glanceId;
    final GlanceAppWidget $widget;
    private Object L$0;
    int label;

    public GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.job.1.1(Y y0, f f0, GlanceAppWidget glanceAppWidget0, kotlin.coroutines.d d0) {
        Y.this = y0;
        this.$glanceId = f0;
        this.$widget = glanceAppWidget0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.job.1.1(Y.this, this.$glanceId, this.$widget, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.job.1.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i2;
        Object object2;
        i i1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = (i)this.L$0;
                String s = AppWidgetUtilsKt.toSessionKey(this.$glanceId);
                this.L$0 = i0;
                this.label = 1;
                i1 = (SessionManagerImpl.scope.1)i0;
                object2 = ((SessionManagerImpl.scope.1)i1).isSessionRunning(Y.access$getContext$p(Y.this), s, this);
                if(object2 == object1) {
                    return object1;
                }
                goto label_17;
            }
            case 1: {
                i1 = (i)this.L$0;
                r.throwOnFailure(object0);
                object2 = object0;
            label_17:
                if(((Boolean)object2).booleanValue()) {
                    return null;
                }
                AppWidgetSession appWidgetSession0 = new AppWidgetSession(this.$widget, this.$glanceId, null, null, null, null, false, null, 0xFC, null);
                this.L$0 = i1;
                this.label = 2;
                i2 = (SessionManagerImpl.scope.1)i1;
                if(((SessionManagerImpl.scope.1)i2).startSession(Y.access$getContext$p(Y.this), appWidgetSession0, this) == object1) {
                    return object1;
                }
                goto label_27;
            }
            case 2: {
                break;
            }
            case 3: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        i2 = (i)this.L$0;
        r.throwOnFailure(object0);
    label_27:
        Session session0 = ((SessionManagerImpl.scope.1)i2).getSession(AppWidgetUtilsKt.toSessionKey(this.$glanceId));
        A.checkNotNull(session0, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
        this.L$0 = null;
        this.label = 3;
        Object object3 = ((AppWidgetSession)session0).waitForReady(this);
        return object3 == object1 ? object1 : object3;
    }
}

