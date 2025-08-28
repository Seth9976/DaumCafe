package net.daum.android.cafe.push;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.push.PushMessageHandler", f = "PushMessageHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {0x75}, m = "sendLog", n = {"resultData", "rawMsg", "status", "dataKey", "notificationType", "queryParams", "requestBody", "$this$sendLog_u24lambda_u241", "measuredTime", "$i$a$-runCatching-PushMessageHandler$sendLog$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PushMessageHandler.sendLog.1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    Object result;

    public PushMessageHandler.sendLog.1(PushMessageHandler pushMessageHandler0, kotlin.coroutines.d d0) {
        PushMessageHandler.this = pushMessageHandler0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PushMessageHandler.access$sendLog(PushMessageHandler.this, null, 0L, null, this);
    }
}

