package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewUiState", f = "ArticleViewModel.kt", i = {0, 0, 0, 0}, l = {331}, m = "ifBlankGrpCode", n = {"$this$ifBlankGrpCode", "action", "$this$ifBlankGrpCode_u24lambda_u241", "$i$a$-apply-ArticleViewUiState$ifBlankGrpCode$4"}, s = {"L$0", "L$1", "L$3", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewUiState.ifBlankGrpCode.3 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;

    public ArticleViewUiState.ifBlankGrpCode.3(ArticleViewUiState articleViewUiState0, kotlin.coroutines.d d0) {
        ArticleViewUiState.this = articleViewUiState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ArticleViewUiState.access$ifBlankGrpCode(ArticleViewUiState.this, null, null, this);
    }
}

