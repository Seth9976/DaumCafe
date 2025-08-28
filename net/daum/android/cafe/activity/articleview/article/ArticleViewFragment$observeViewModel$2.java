package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewFragment$observeViewModel$2", f = "ArticleViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "errorLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewFragment.observeViewModel.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public ArticleViewFragment.observeViewModel.2(ArticleViewFragment articleViewFragment0, kotlin.coroutines.d d0) {
        ArticleViewFragment.this = articleViewFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ArticleViewFragment.observeViewModel.2(ArticleViewFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ErrorLayoutType)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(ErrorLayoutType errorLayoutType0, kotlin.coroutines.d d0) {
        return ((ArticleViewFragment.observeViewModel.2)this.create(errorLayoutType0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ErrorLayoutType errorLayoutType0 = (ErrorLayoutType)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(errorLayoutType0 != null) {
            ArticleViewFragment.access$getBinding(ArticleViewFragment.this).errorLayout.show(errorLayoutType0);
            return L.INSTANCE;
        }
        ArticleViewFragment.access$getBinding(ArticleViewFragment.this).errorLayout.hide();
        return L.INSTANCE;
    }
}

