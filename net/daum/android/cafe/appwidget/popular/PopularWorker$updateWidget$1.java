package net.daum.android.cafe.appwidget.popular;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.appwidget.popular.PopularWorker", f = "PopularWorker.kt", i = {1, 1, 1, 1, 1}, l = {45, 0x2F}, m = "updateWidget", n = {"$this$forEach$iv", "element$iv", "glanceId", "$i$f$forEach", "$i$a$-forEach-PopularWorker$updateWidget$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularWorker.updateWidget.1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public PopularWorker.updateWidget.1(PopularWorker popularWorker0, kotlin.coroutines.d d0) {
        PopularWorker.this = popularWorker0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PopularWorker.access$updateWidget(PopularWorker.this, this);
    }
}

