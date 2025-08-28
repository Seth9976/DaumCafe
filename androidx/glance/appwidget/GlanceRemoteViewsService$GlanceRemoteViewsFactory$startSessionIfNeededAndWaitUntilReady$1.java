package androidx.glance.appwidget;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory", f = "GlanceRemoteViewsService.kt", i = {0}, l = {0x84, 0x8E, 0x91}, m = "startSessionIfNeededAndWaitUntilReady", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public GlanceRemoteViewsService.GlanceRemoteViewsFactory.startSessionIfNeededAndWaitUntilReady.1(Y y0, kotlin.coroutines.d d0) {
        Y.this = y0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return Y.access$startSessionIfNeededAndWaitUntilReady(Y.this, null, this);
    }
}

