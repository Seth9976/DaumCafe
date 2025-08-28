package net.daum.android.cafe.activity.notice.cafeaction;

import Ib.n0;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment$initObserve$3", f = "NoticeCafeActionFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NoticeCafeActionFragment.initObserve.3 extends SuspendLambda implements p {
    int I$0;
    int label;

    public NoticeCafeActionFragment.initObserve.3(NoticeCafeActionFragment noticeCafeActionFragment0, kotlin.coroutines.d d0) {
        NoticeCafeActionFragment.this = noticeCafeActionFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new NoticeCafeActionFragment.initObserve.3(NoticeCafeActionFragment.this, d0);
        d1.I$0 = ((Number)object0).intValue();
        return d1;
    }

    public final Object invoke(int v, kotlin.coroutines.d d0) {
        return ((NoticeCafeActionFragment.initObserve.3)this.create(v, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v = this.I$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        n0 n00 = NoticeCafeActionFragment.this.getBinding();
        int v1 = NoticeCafeActionFragment.access$getNewCommentIndex$p(NoticeCafeActionFragment.this);
        n00.noticeCafeActionTab2DepthLayout.setCount(v1, v);
        NoticeCafeActionFragment.access$updateCafeTabCount(NoticeCafeActionFragment.this);
        return L.INSTANCE;
    }
}

