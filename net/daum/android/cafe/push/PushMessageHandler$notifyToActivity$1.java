package net.daum.android.cafe.push;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.push.PushMessageHandler", f = "PushMessageHandler.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {0x7D, 130, 0x88, 0x89}, m = "notifyToActivity", n = {"data", "pushType", "data", "pushType", "data", "pushType", "data", "pushType"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PushMessageHandler.notifyToActivity.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public PushMessageHandler.notifyToActivity.1(PushMessageHandler pushMessageHandler0, kotlin.coroutines.d d0) {
        PushMessageHandler.this = pushMessageHandler0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PushMessageHandler.access$notifyToActivity(PushMessageHandler.this, null, this);
    }
}

