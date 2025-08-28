package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Mc.e;
import Mc.f;
import Mc.g;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeEventBus$1", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/v5/presentation/event/OtablePostUpdateEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeEventBus.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeEventBus.1(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeEventBus.1(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(g g0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeEventBus.1)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g g0 = (g)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!A.areEqual(g0.getPostId(), OtablePostFragment.this.requirePostId(OtablePostFragment.this))) {
            return L.INSTANCE;
        }
        if(g0 instanceof e) {
            OtablePostFragment.access$getViewModel(OtablePostFragment.this).onUpdateCommentCount(((e)g0).getCommentCount());
            OtablePostFragment.access$setTabBarCommentCount(OtablePostFragment.this, ((e)g0).getCommentCount());
            return L.INSTANCE;
        }
        if(g0 instanceof f) {
            OtablePostFragment.access$getViewModel(OtablePostFragment.this).onUpdateRecommendCount(((f)g0).getRecommendCount(), ((f)g0).getDidIRecommend());
            OtablePostFragment.access$updateWebViewPostRecommend(OtablePostFragment.this, ((f)g0).getRecommendCount(), ((f)g0).getDidIRecommend());
            return L.INSTANCE;
        }
        if(!(g0 instanceof Mc.d)) {
            throw new NoWhenBranchMatchedException();
        }
        boolean z = ((Mc.d)g0).getCommentInputStatus() == CommentInputStatus.CLOSED;
        OtablePostFragment.access$updateWebViewCommentInputClosed(OtablePostFragment.this, z);
        OtablePostFragment.access$getViewModel(OtablePostFragment.this).onUpdateCommentInputClosed(((Mc.d)g0).getCommentInputStatus());
        return L.INSTANCE;
    }
}

