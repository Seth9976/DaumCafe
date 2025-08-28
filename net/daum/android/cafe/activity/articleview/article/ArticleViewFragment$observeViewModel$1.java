package net.daum.android.cafe.activity.articleview.article;

import Ib.T;
import O7.d;
import U7.p;
import android.view.View;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.widget.cafelayout.navigationbar.a;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewFragment$observeViewModel$1", f = "ArticleViewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public ArticleViewFragment.observeViewModel.1(ArticleViewFragment articleViewFragment0, kotlin.coroutines.d d0) {
        ArticleViewFragment.this = articleViewFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ArticleViewFragment.observeViewModel.1(ArticleViewFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Pair)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Pair pair0, kotlin.coroutines.d d0) {
        return ((ArticleViewFragment.observeViewModel.1)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Pair pair0 = (Pair)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        boolean z = ((Boolean)pair0.component1()).booleanValue();
        boolean z1 = ((Boolean)pair0.component2()).booleanValue();
        T t0 = ArticleViewFragment.access$getBinding(ArticleViewFragment.this);
        A.checkNotNullExpressionValue(t0.naviBar, "naviBar");
        View view0 = a.bookmarkButton(t0.naviBar);
        if(view0 != null) {
            view0.setEnabled(z);
            view0.setSelected(z1);
        }
        return L.INSTANCE;
    }
}

