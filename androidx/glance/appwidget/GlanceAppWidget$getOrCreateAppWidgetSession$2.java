package androidx.glance.appwidget;

import O7.d;
import U7.p;
import U7.q;
import android.content.Context;
import android.os.Bundle;
import androidx.glance.session.Session;
import androidx.glance.session.SessionManagerImpl.scope.1;
import androidx.glance.session.i;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2", f = "GlanceAppWidget.kt", i = {0, 1}, l = {0xED, 0xEE, 0xF1}, m = "invokeSuspend", n = {"$this$runWithLock", "$this$runWithLock"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/glance/session/i;", "Lkotlin/L;", "<anonymous>", "(Landroidx/glance/session/i;)V"}, k = 3, mv = {1, 8, 0})
final class GlanceAppWidget.getOrCreateAppWidgetSession.2 extends SuspendLambda implements p {
    final q $block;
    final Context $context;
    final f $glanceId;
    final Bundle $options;
    private Object L$0;
    int label;

    public GlanceAppWidget.getOrCreateAppWidgetSession.2(Context context0, f f0, GlanceAppWidget glanceAppWidget0, Bundle bundle0, q q0, kotlin.coroutines.d d0) {
        this.$context = context0;
        this.$glanceId = f0;
        GlanceAppWidget.this = glanceAppWidget0;
        this.$options = bundle0;
        this.$block = q0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new GlanceAppWidget.getOrCreateAppWidgetSession.2(this.$context, this.$glanceId, GlanceAppWidget.this, this.$options, this.$block, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((GlanceAppWidget.getOrCreateAppWidgetSession.2)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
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
                object2 = ((SessionManagerImpl.scope.1)i1).isSessionRunning(this.$context, s, this);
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
                if(!((Boolean)object2).booleanValue()) {
                    AppWidgetSession appWidgetSession0 = new AppWidgetSession(GlanceAppWidget.this, this.$glanceId, this.$options, null, null, null, false, null, 0xF8, null);
                    this.L$0 = i1;
                    this.label = 2;
                    i1 = (SessionManagerImpl.scope.1)i1;
                    if(((SessionManagerImpl.scope.1)i1).startSession(this.$context, appWidgetSession0, this) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                i1 = (i)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Session session0 = ((SessionManagerImpl.scope.1)i1).getSession(AppWidgetUtilsKt.toSessionKey(this.$glanceId));
        A.checkNotNull(session0, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
        this.L$0 = null;
        this.label = 3;
        return this.$block.invoke(((SessionManagerImpl.scope.1)i1), ((AppWidgetSession)session0), this) == object1 ? object1 : L.INSTANCE;
    }
}

