package net.daum.android.cafe.activity.search.result.comment;

import Ib.V0;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

@d(c = "net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment$initObserve$4", f = "SearchCommentResultFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class SearchCommentResultFragment.initObserve.4 extends SuspendLambda implements p {
    boolean Z$0;
    int label;

    public SearchCommentResultFragment.initObserve.4(SearchCommentResultFragment searchCommentResultFragment0, kotlin.coroutines.d d0) {
        SearchCommentResultFragment.this = searchCommentResultFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SearchCommentResultFragment.initObserve.4(SearchCommentResultFragment.this, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((SearchCommentResultFragment.initObserve.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        boolean z = this.Z$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(z) {
            V0 v00 = SearchCommentResultFragment.access$getBinding$p(SearchCommentResultFragment.this);
            if(v00 != null) {
                ProgressLayout progressLayout0 = v00.progressBar;
                if(progressLayout0 != null) {
                    progressLayout0.show();
                    return L.INSTANCE;
                }
            }
        }
        else {
            V0 v01 = SearchCommentResultFragment.access$getBinding$p(SearchCommentResultFragment.this);
            if(v01 != null) {
                ProgressLayout progressLayout1 = v01.progressBar;
                if(progressLayout1 != null) {
                    progressLayout1.hide();
                }
            }
        }
        return L.INSTANCE;
    }
}

