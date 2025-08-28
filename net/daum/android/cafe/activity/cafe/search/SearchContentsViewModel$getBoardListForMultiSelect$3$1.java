package net.daum.android.cafe.activity.cafe.search;

import O7.d;
import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.search.SearchableBoard;
import net.daum.android.cafe.model.search.SearchableBoards;

@d(c = "net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel$getBoardListForMultiSelect$3$1", f = "SearchContentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/activity/cafe/search/BoardListForMultiSelect;", "it", "Lnet/daum/android/cafe/model/search/SearchableBoards;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchContentsViewModel.getBoardListForMultiSelect.3.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchContentsViewModel.getBoardListForMultiSelect.3.1(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchContentsViewModel.getBoardListForMultiSelect.3.1(d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((SearchableBoards)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(SearchableBoards searchableBoards0, kotlin.coroutines.d d0) {
        return ((SearchContentsViewModel.getBoardListForMultiSelect.3.1)this.create(searchableBoards0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        SearchableBoards searchableBoards0 = (SearchableBoards)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Iterable iterable0 = searchableBoards0.getBoardList();
        net.daum.android.cafe.activity.cafe.search.d d0 = e.Companion;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            arrayList0.add(d0.from(((SearchableBoard)object1)));
        }
        return a.box-impl(a.constructor-impl(arrayList0));
    }
}

