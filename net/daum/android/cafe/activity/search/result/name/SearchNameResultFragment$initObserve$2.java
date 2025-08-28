package net.daum.android.cafe.activity.search.result.name;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment$initObserve$2", f = "SearchNameResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchNameResultFragment.initObserve.2 extends SuspendLambda implements p {
    int label;

    public SearchNameResultFragment.initObserve.2(SearchNameResultFragment searchNameResultFragment0, kotlin.coroutines.d d0) {
        SearchNameResultFragment.this = searchNameResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SearchNameResultFragment.initObserve.2(SearchNameResultFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(String s, kotlin.coroutines.d d0) {
        return ((SearchNameResultFragment.initObserve.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        SearchNameResultFragment.access$loadInit(SearchNameResultFragment.this);
        return L.INSTANCE;
    }
}

