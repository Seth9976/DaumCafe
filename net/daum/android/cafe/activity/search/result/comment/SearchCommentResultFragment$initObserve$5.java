package net.daum.android.cafe.activity.search.result.comment;

import Ib.V0;
import O7.d;
import U7.p;
import android.widget.TextView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment$initObserve$5", f = "SearchCommentResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/search/result/comment/OcafeCommentSearchFilter;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchCommentResultFragment.initObserve.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchCommentResultFragment.initObserve.5(SearchCommentResultFragment searchCommentResultFragment0, kotlin.coroutines.d d0) {
        SearchCommentResultFragment.this = searchCommentResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchCommentResultFragment.initObserve.5(SearchCommentResultFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((SearchCommentResultFragment.initObserve.5)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        c c0 = (c)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        V0 v00 = SearchCommentResultFragment.access$getBinding$p(SearchCommentResultFragment.this);
        if(v00 != null) {
            TextView textView0 = v00.tvSearchOptionName;
            if(textView0 != null) {
                textView0.setText(c0.getSortOrder().getDescRes());
            }
        }
        return L.INSTANCE;
    }
}

