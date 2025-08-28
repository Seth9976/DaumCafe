package net.daum.android.cafe.activity.write.article;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import xd.y;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$initViewModelObserve$1", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/write/article/CafePostProgressStatus;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.initViewModelObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeWriteArticleActivity.initViewModelObserve.1(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeWriteArticleActivity.initViewModelObserve.1(CafeWriteArticleActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g g0, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.initViewModelObserve.1)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g g0 = (g)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        y y0 = null;
        if(g0 instanceof net.daum.android.cafe.activity.write.article.d) {
            y y1 = CafeWriteArticleActivity.access$getUploadProgressDialog$p(CafeWriteArticleActivity.this);
            if(y1 == null) {
                A.throwUninitializedPropertyAccessException("uploadProgressDialog");
            }
            else {
                y0 = y1;
            }
            y0.hide();
            return L.INSTANCE;
        }
        if(g0 instanceof f) {
            y y2 = CafeWriteArticleActivity.access$getUploadProgressDialog$p(CafeWriteArticleActivity.this);
            if(y2 == null) {
                A.throwUninitializedPropertyAccessException("uploadProgressDialog");
            }
            else {
                y0 = y2;
            }
            if(!y0.isShowing()) {
                y0.show();
            }
            y0.setProgress(((f)g0).getUploadedCount(), ((f)g0).getPercentage(), ((f)g0).getTotalCount());
            return L.INSTANCE;
        }
        if(!(g0 instanceof e)) {
            throw new NoWhenBranchMatchedException();
        }
        y y3 = CafeWriteArticleActivity.access$getUploadProgressDialog$p(CafeWriteArticleActivity.this);
        if(y3 == null) {
            A.throwUninitializedPropertyAccessException("uploadProgressDialog");
        }
        else {
            y0 = y3;
        }
        y0.hide();
        c c0 = ((e)g0).getAction();
        CafeWriteArticleActivity.access$doAfterUpload(CafeWriteArticleActivity.this, c0);
        return L.INSTANCE;
    }
}

