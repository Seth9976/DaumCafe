package androidx.glance.appwidget;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.glance.appwidget.GlanceAppWidgetManager", f = "GlanceAppWidgetManager.kt", i = {0}, l = {108, 109}, m = "getState", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class GlanceAppWidgetManager.getState.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public GlanceAppWidgetManager.getState.1(GlanceAppWidgetManager glanceAppWidgetManager0, kotlin.coroutines.d d0) {
        GlanceAppWidgetManager.this = glanceAppWidgetManager0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return GlanceAppWidgetManager.access$getState(GlanceAppWidgetManager.this, this);
    }
}

