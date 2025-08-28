package net.daum.android.cafe.push;

import O7.d;
import Qb.m;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.push.PushMessageHandler$getCafeIconBitmap$2", f = "PushMessageHandler.kt", i = {}, l = {0xCF}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PushMessageHandler.getCafeIconBitmap.2 extends SuspendLambda implements p {
    final String $thumbImageUrl;
    int label;

    public PushMessageHandler.getCafeIconBitmap.2(PushMessageHandler pushMessageHandler0, String s, kotlin.coroutines.d d0) {
        PushMessageHandler.this = pushMessageHandler0;
        this.$thumbImageUrl = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new PushMessageHandler.getCafeIconBitmap.2(PushMessageHandler.this, this.$thumbImageUrl, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((PushMessageHandler.getCafeIconBitmap.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = m.suspendLoadBitmap$default(PushMessageHandler.access$getApplicationContext$p(PushMessageHandler.this), this.$thumbImageUrl, null, this, 2, null);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

