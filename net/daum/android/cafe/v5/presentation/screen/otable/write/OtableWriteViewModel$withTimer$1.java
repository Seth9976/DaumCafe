package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel$withTimer$1", f = "OtableWriteViewModel.kt", i = {0}, l = {0xD9}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "T", "", "Lkotlinx/coroutines/channels/ProducerScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteViewModel.withTimer.1 extends SuspendLambda implements p {
    final l $block;
    private Object L$0;
    int label;

    public OtableWriteViewModel.withTimer.1(OtableWriteViewModel otableWriteViewModel0, l l0, kotlin.coroutines.d d0) {
        OtableWriteViewModel.this = otableWriteViewModel0;
        this.$block = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteViewModel.withTimer.1(OtableWriteViewModel.this, this.$block, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(y y0, kotlin.coroutines.d d0) {
        return ((OtableWriteViewModel.withTimer.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        y y0 = (y)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = OtableWriteViewModel.access$getTimerUseCase$p(OtableWriteViewModel.this).invoke(500L, this.$block);
                OtableWriteViewModel.withTimer.1.1 otableWriteViewModel$withTimer$1$10 = new OtableWriteViewModel.withTimer.1.1(OtableWriteViewModel.this, y0);
                this.L$0 = null;
                this.label = 1;
                return h0.collect(otableWriteViewModel$withTimer$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

