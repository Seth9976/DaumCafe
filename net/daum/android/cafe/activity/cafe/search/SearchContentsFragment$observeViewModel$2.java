package net.daum.android.cafe.activity.cafe.search;

import G9.o;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.cafe.search.SearchContentsFragment$observeViewModel$2", f = "SearchContentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchContentsFragment.observeViewModel.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchContentsFragment.observeViewModel.2(SearchContentsFragment searchContentsFragment0, kotlin.coroutines.d d0) {
        SearchContentsFragment.this = searchContentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchContentsFragment.observeViewModel.2(SearchContentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((q)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(q q0, kotlin.coroutines.d d0) {
        return ((SearchContentsFragment.observeViewModel.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        q q0 = (q)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        G9.d d0 = null;
        if(q0 instanceof net.daum.android.cafe.activity.cafe.search.p) {
            G9.d d1 = SearchContentsFragment.access$getHeaderView$p(SearchContentsFragment.this);
            if(d1 == null) {
                A.throwUninitializedPropertyAccessException("headerView");
            }
            else {
                d0 = d1;
            }
            ((o)d0).showBoardSelectDialog(((net.daum.android.cafe.activity.cafe.search.p)q0).getBoardList());
            return L.INSTANCE;
        }
        if(!(q0 instanceof net.daum.android.cafe.activity.cafe.search.o)) {
            throw new NoWhenBranchMatchedException();
        }
        G9.d d2 = SearchContentsFragment.access$getHeaderView$p(SearchContentsFragment.this);
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d0 = d2;
        }
        ((o)d0).showBoardMultiSelectDialog(((net.daum.android.cafe.activity.cafe.search.o)q0).getBoardList());
        return L.INSTANCE;
    }
}

