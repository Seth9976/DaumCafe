package net.daum.android.cafe.activity.cafe.search;

import G9.o;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.cafe.search.SearchContentsFragment$observeViewModel$1", f = "SearchContentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchContentsFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchContentsFragment.observeViewModel.1(SearchContentsFragment searchContentsFragment0, kotlin.coroutines.d d0) {
        SearchContentsFragment.this = searchContentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchContentsFragment.observeViewModel.1(SearchContentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((SearchContentsFragment.observeViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        v v0 = (v)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        G9.d d0 = SearchContentsFragment.access$getHeaderView$p(SearchContentsFragment.this);
        G9.d d1 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            d0 = null;
        }
        ((o)d0).setSelectorText(v0);
        G9.d d2 = SearchContentsFragment.access$getHeaderView$p(SearchContentsFragment.this);
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d1 = d2;
        }
        ((o)d1).setDetailedSearchEnabled(v0.isDetailedSearchEnabled());
        return L.INSTANCE;
    }
}

