package net.daum.android.cafe.activity.cafe.articlelist;

import O7.d;
import U7.p;
import android.widget.LinearLayout;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment$initObserve$3$6$1$1", f = "ArticleListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleListFragment.initObserve.3.6.1.1 extends SuspendLambda implements p {
    final a2 $state$delegate;
    final int $tabBarHeight;
    int label;

    public ArticleListFragment.initObserve.3.6.1.1(ArticleListFragment articleListFragment0, int v, a2 a20, kotlin.coroutines.d d0) {
        ArticleListFragment.this = articleListFragment0;
        this.$tabBarHeight = v;
        this.$state$delegate = a20;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ArticleListFragment.initObserve.3.6.1.1(ArticleListFragment.this, this.$tabBarHeight, this.$state$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ArticleListFragment.initObserve.3.6.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        LinearLayout linearLayout0 = ArticleListFragment.access$getContentLayout$p(ArticleListFragment.this);
        if(linearLayout0 != null) {
            int v = ArticleListFragment.access$initObserve$lambda$24$lambda$19$lambda$15(this.$state$delegate).isVisible() ? this.$tabBarHeight : 0;
            linearLayout0.setPadding(linearLayout0.getPaddingLeft(), linearLayout0.getPaddingTop(), linearLayout0.getPaddingRight(), v);
        }
        return L.INSTANCE;
    }
}

