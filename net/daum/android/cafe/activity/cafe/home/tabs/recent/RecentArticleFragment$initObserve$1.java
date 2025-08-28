package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

@d(c = "net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment$initObserve$1", f = "RecentArticleFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class RecentArticleFragment.initObserve.1 extends SuspendLambda implements p {
    int label;

    public RecentArticleFragment.initObserve.1(RecentArticleFragment recentArticleFragment0, kotlin.coroutines.d d0) {
        RecentArticleFragment.this = recentArticleFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RecentArticleFragment.initObserve.1(RecentArticleFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ViewPagerEvent)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(ViewPagerEvent viewPagerEvent0, kotlin.coroutines.d d0) {
        return ((RecentArticleFragment.initObserve.1)this.create(viewPagerEvent0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!RecentArticleFragment.this.scrollTop()) {
            RecentArticleFragment.this.refresh();
        }
        return L.INSTANCE;
    }
}

