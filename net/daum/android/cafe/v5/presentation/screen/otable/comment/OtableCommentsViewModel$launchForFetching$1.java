package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel$launchForFetching$1", f = "OtableCommentsViewModel.kt", i = {0}, l = {0xB1}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.launchForFetching.1 extends SuspendLambda implements p {
    final p $block;
    private Object L$0;
    int label;

    public OtableCommentsViewModel.launchForFetching.1(OtableCommentsViewModel otableCommentsViewModel0, p p0, kotlin.coroutines.d d0) {
        OtableCommentsViewModel.this = otableCommentsViewModel0;
        this.$block = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsViewModel.launchForFetching.1(OtableCommentsViewModel.this, this.$block, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableCommentsViewModel.launchForFetching.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        V v0 = (V)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                OtableCommentsViewModel.this.setFetching(true);
                this.L$0 = null;
                this.label = 1;
                if(this.$block.invoke(v0, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        OtableCommentsViewModel.this.setFetching(false);
        return L.INSTANCE;
    }
}

