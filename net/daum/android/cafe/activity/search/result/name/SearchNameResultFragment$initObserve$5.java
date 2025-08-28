package net.daum.android.cafe.activity.search.result.name;

import Ib.W0;
import O7.d;
import U7.p;
import android.widget.TextView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment$initObserve$5", f = "SearchNameResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchNameResultFragment.initObserve.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public SearchNameResultFragment.initObserve.5(SearchNameResultFragment searchNameResultFragment0, kotlin.coroutines.d d0) {
        SearchNameResultFragment.this = searchNameResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchNameResultFragment.initObserve.5(SearchNameResultFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((SearchNameResultFragment.initObserve.5)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i0 = (i)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        W0 w00 = SearchNameResultFragment.access$getBinding$p(SearchNameResultFragment.this);
        if(w00 != null) {
            TextView textView0 = w00.tvSearchTargetName;
            if(textView0 != null) {
                textView0.setText(i0.getSearchTarget().getDescRes());
            }
        }
        W0 w01 = SearchNameResultFragment.access$getBinding$p(SearchNameResultFragment.this);
        if(w01 != null) {
            TextView textView1 = w01.tvSearchOptionName;
            if(textView1 != null) {
                textView1.setText(i0.getSortOrder().getDescRes());
            }
        }
        return L.INSTANCE;
    }
}

