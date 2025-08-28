package net.daum.android.cafe.activity.search.result.post;

import Ib.U0;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

@d(c = "net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment$initObserve$4", f = "SearchPostResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchPostResultFragment.initObserve.4 extends SuspendLambda implements p {
    boolean Z$0;
    int label;

    public SearchPostResultFragment.initObserve.4(SearchPostResultFragment searchPostResultFragment0, kotlin.coroutines.d d0) {
        SearchPostResultFragment.this = searchPostResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchPostResultFragment.initObserve.4(SearchPostResultFragment.this, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((SearchPostResultFragment.initObserve.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        boolean z = this.Z$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(z) {
            U0 u00 = SearchPostResultFragment.access$getBinding$p(SearchPostResultFragment.this);
            if(u00 != null) {
                ProgressLayout progressLayout0 = u00.progressBar;
                if(progressLayout0 != null) {
                    progressLayout0.show();
                    return L.INSTANCE;
                }
            }
        }
        else {
            U0 u01 = SearchPostResultFragment.access$getBinding$p(SearchPostResultFragment.this);
            if(u01 != null) {
                ProgressLayout progressLayout1 = u01.progressBar;
                if(progressLayout1 != null) {
                    progressLayout1.hide();
                }
            }
        }
        return L.INSTANCE;
    }
}

