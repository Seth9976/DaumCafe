package net.daum.android.cafe.push;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.push.PushMessageHandler", f = "PushMessageHandler.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {0xC7, 206}, m = "getCafeIconBitmap", n = {"grpId", "$this$getCafeIconBitmap_u24lambda_u245", "$i$a$-runCatching-PushMessageHandler$getCafeIconBitmap$result$1", "grpId", "result", "cafeIconResult", "cafeIconUrl", "thumbImageUrl"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PushMessageHandler.getCafeIconBitmap.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;

    public PushMessageHandler.getCafeIconBitmap.1(PushMessageHandler pushMessageHandler0, kotlin.coroutines.d d0) {
        PushMessageHandler.this = pushMessageHandler0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PushMessageHandler.access$getCafeIconBitmap(PushMessageHandler.this, null, this);
    }
}

