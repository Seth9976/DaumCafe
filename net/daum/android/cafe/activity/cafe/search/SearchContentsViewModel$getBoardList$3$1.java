package net.daum.android.cafe.activity.cafe.search;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;

@d(c = "net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel$getBoardList$3$1", f = "SearchContentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/activity/cafe/search/BoardListForSingleSelect;", "it", "Lnet/daum/android/cafe/model/Boards;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchContentsViewModel.getBoardList.3.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchContentsViewModel.getBoardList.3.1(SearchContentsViewModel searchContentsViewModel0, kotlin.coroutines.d d0) {
        SearchContentsViewModel.this = searchContentsViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchContentsViewModel.getBoardList.3.1(SearchContentsViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boards)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Boards boards0, kotlin.coroutines.d d0) {
        return ((SearchContentsViewModel.getBoardList.3.1)this.create(boards0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Boards boards0 = (Boards)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        SearchContentsViewModel.this.setMember(boards0.getMember());
        return b.box-impl(b.constructor-impl(s0.plus(f0.listOf(new Board()), SearchContentsViewModel.access$filterSearchableBoardList(SearchContentsViewModel.this, boards0))));
    }
}

