package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewModel$loadBookmarkState$1$2", f = "ArticleViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewUiState;", "state", "<unused var>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewModel.loadBookmarkState.1.2 extends SuspendLambda implements q {
    Object L$0;
    int label;

    public ArticleViewModel.loadBookmarkState.1.2(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((ArticleViewUiState)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(ArticleViewUiState articleViewUiState0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
        ArticleViewModel.loadBookmarkState.1.2 articleViewModel$loadBookmarkState$1$20 = new ArticleViewModel.loadBookmarkState.1.2(d0);
        articleViewModel$loadBookmarkState$1$20.L$0 = articleViewUiState0;
        return articleViewModel$loadBookmarkState$1$20.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        return ArticleViewUiState.copy$default(articleViewUiState0, null, null, null, null, null, false, false, 0x5F, null);
    }
}

