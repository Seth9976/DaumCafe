package net.daum.android.cafe.activity.myfeed.bookmark;

import Ib.V;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.myfeed.m;
import net.daum.android.cafe.activity.myfeed.n;

@d(c = "net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment$initFeedViewModel$1", f = "BookmarkFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class BookmarkFragment.initFeedViewModel.1 extends SuspendLambda implements p {
    final V $binding;
    Object L$0;
    int label;

    public BookmarkFragment.initFeedViewModel.1(V v0, kotlin.coroutines.d d0) {
        this.$binding = v0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new BookmarkFragment.initFeedViewModel.1(this.$binding, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((n)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(n n0, kotlin.coroutines.d d0) {
        return ((BookmarkFragment.initFeedViewModel.1)this.create(n0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        n n0 = (n)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(n0 instanceof m) {
            this.$binding.bookmarksList.scrollToPosition(0);
        }
        return L.INSTANCE;
    }
}

