package net.daum.android.cafe.activity.cafe.search;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel", f = "SearchContentsViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {93, 94}, m = "getBoardList", n = {"errorHandler", "$this$elze$iv", "$i$f$elze", "$i$a$-elze-SearchContentsViewModel$getBoardList$3", "errorHandler", "$this$elze$iv", "it", "$i$f$elze", "$i$a$-elze-SearchContentsViewModel$getBoardList$3", "$i$a$-also-SearchContentsViewModel$getBoardList$3$2"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "I$1", "I$2"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchContentsViewModel.getBoardList.1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public SearchContentsViewModel.getBoardList.1(SearchContentsViewModel searchContentsViewModel0, kotlin.coroutines.d d0) {
        SearchContentsViewModel.this = searchContentsViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SearchContentsViewModel.access$getBoardList(SearchContentsViewModel.this, null, this);
    }
}

