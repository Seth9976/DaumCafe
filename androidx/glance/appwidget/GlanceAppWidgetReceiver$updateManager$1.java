package androidx.glance.appwidget;

import O7.d;
import U7.p;
import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$updateManager$1", f = "GlanceAppWidgetReceiver.kt", i = {}, l = {0x89}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class GlanceAppWidgetReceiver.updateManager.1 extends SuspendLambda implements p {
    final Context $context;
    int label;

    public GlanceAppWidgetReceiver.updateManager.1(Context context0, GlanceAppWidgetReceiver glanceAppWidgetReceiver0, kotlin.coroutines.d d0) {
        this.$context = context0;
        GlanceAppWidgetReceiver.this = glanceAppWidgetReceiver0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new GlanceAppWidgetReceiver.updateManager.1(this.$context, GlanceAppWidgetReceiver.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((GlanceAppWidgetReceiver.updateManager.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    GlanceAppWidgetManager glanceAppWidgetManager0 = new GlanceAppWidgetManager(this.$context);
                    GlanceAppWidget glanceAppWidget0 = GlanceAppWidgetReceiver.this.getGlanceAppWidget();
                    this.label = 1;
                    return glanceAppWidgetManager0.updateReceiver$glance_appwidget_release(GlanceAppWidgetReceiver.this, glanceAppWidget0, this) == object1 ? object1 : L.INSTANCE;
                }
                catch(CancellationException unused_ex) {
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                }
                AppWidgetUtilsKt.logException(throwable0);
                return L.INSTANCE;
            }
            case 1: {
                try {
                    r.throwOnFailure(object0);
                }
                catch(CancellationException unused_ex) {
                }
                catch(Throwable throwable0) {
                    AppWidgetUtilsKt.logException(throwable0);
                }
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

