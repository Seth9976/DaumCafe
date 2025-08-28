package net.daum.android.cafe.activity.search.result.post;

import Ib.U0;
import O7.d;
import U7.p;
import android.widget.TextView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment$initObserve$5", f = "SearchPostResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchPostResultFragment.initObserve.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchPostResultFragment.initObserve.5(SearchPostResultFragment searchPostResultFragment0, kotlin.coroutines.d d0) {
        SearchPostResultFragment.this = searchPostResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchPostResultFragment.initObserve.5(SearchPostResultFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(f f0, kotlin.coroutines.d d0) {
        return ((SearchPostResultFragment.initObserve.5)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0 = (f)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        U0 u00 = SearchPostResultFragment.access$getBinding$p(SearchPostResultFragment.this);
        if(u00 != null) {
            TextView textView0 = u00.tvSearchTargetName;
            if(textView0 != null) {
                textView0.setText(f0.getSearchTarget().getDescRes());
            }
        }
        U0 u01 = SearchPostResultFragment.access$getBinding$p(SearchPostResultFragment.this);
        if(u01 != null) {
            TextView textView1 = u01.tvSearchOptionName;
            if(textView1 != null) {
                textView1.setText(f0.getSortOrder().getDescRes());
            }
        }
        return L.INSTANCE;
    }
}

