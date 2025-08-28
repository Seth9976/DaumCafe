package net.daum.android.cafe.push;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.push.PushMessageHandler", f = "PushMessageHandler.kt", i = {0, 0, 0, 1, 1, 1}, l = {61, 62}, m = "notify", n = {"raw", "notificationData", "validCheck", "raw", "notificationData", "validCheck"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PushMessageHandler.notify.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public PushMessageHandler.notify.1(PushMessageHandler pushMessageHandler0, kotlin.coroutines.d d0) {
        PushMessageHandler.this = pushMessageHandler0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PushMessageHandler.access$notify(PushMessageHandler.this, null, this);
    }
}

