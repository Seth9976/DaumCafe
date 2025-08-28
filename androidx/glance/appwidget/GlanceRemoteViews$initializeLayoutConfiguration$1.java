package androidx.glance.appwidget;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.glance.appwidget.GlanceRemoteViews", f = "GlanceRemoteViews.kt", i = {0, 0, 0}, l = {0x86}, m = "initializeLayoutConfiguration", n = {"this", "context", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class GlanceRemoteViews.initializeLayoutConfiguration.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public GlanceRemoteViews.initializeLayoutConfiguration.1(GlanceRemoteViews glanceRemoteViews0, kotlin.coroutines.d d0) {
        GlanceRemoteViews.this = glanceRemoteViews0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return GlanceRemoteViews.access$initializeLayoutConfiguration(GlanceRemoteViews.this, null, this);
    }
}

