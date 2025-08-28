package net.daum.android.cafe.activity.search.result.comment;

import O7.d;
import Ra.b;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;

@d(c = "net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment$initObserve$8", f = "SearchCommentResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/search/event/SearchErrorEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchCommentResultFragment.initObserve.8 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchCommentResultFragment.initObserve.8(SearchCommentResultFragment searchCommentResultFragment0, kotlin.coroutines.d d0) {
        SearchCommentResultFragment.this = searchCommentResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchCommentResultFragment.initObserve.8(SearchCommentResultFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(b b0, kotlin.coroutines.d d0) {
        return ((SearchCommentResultFragment.initObserve.8)this.create(b0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((b)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        b b0 = (b)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(b0.getType() == SearchErrorEvent.ErrorEventType.LoginSuccess || b0.getType() == SearchErrorEvent.ErrorEventType.DismisssVerifiaction) {
            SearchCommentResultFragment.access$loadInit(SearchCommentResultFragment.this);
        }
        return L.INSTANCE;
    }
}

