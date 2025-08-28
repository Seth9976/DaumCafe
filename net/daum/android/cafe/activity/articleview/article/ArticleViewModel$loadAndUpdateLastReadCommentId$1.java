package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Cafe;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewModel$loadAndUpdateLastReadCommentId$1", f = "ArticleViewModel.kt", i = {}, l = {282, 289}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewModel.loadAndUpdateLastReadCommentId.1 extends SuspendLambda implements p {
    final Article $article;
    Object L$0;
    int label;

    public ArticleViewModel.loadAndUpdateLastReadCommentId.1(ArticleViewModel articleViewModel0, Article article0, kotlin.coroutines.d d0) {
        ArticleViewModel.this = articleViewModel0;
        this.$article = article0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ArticleViewModel.loadAndUpdateLastReadCommentId.1(ArticleViewModel.this, this.$article, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ArticleViewModel.loadAndUpdateLastReadCommentId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ArticleViewModel articleViewModel0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                articleViewModel0 = ArticleViewModel.this;
                String s = this.$article.getGrpid();
                Cafe readUnreadCheckable$Cafe0 = ReadUnreadCheckable.Companion.createCafeParam(s, this.$article.getFldid(), String.valueOf(this.$article.getDataid()));
                this.L$0 = articleViewModel0;
                this.label = 1;
                object0 = articleViewModel0.getPostLastCommentId(readUnreadCheckable$Cafe0, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                articleViewModel0 = (ArticleViewModel)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        articleViewModel0.setPreviousLastReadCommentId(((LastReadCommentId)object0));
        ReadUnreadCheckable readUnreadCheckable0 = this.$article.getReadUnreadCheckable();
        Long long0 = this.$article.getLatestCmtdataid();
        this.L$0 = null;
        this.label = 2;
        return ArticleViewModel.this.insertReadPostAndComment(readUnreadCheckable0, (long0 == null ? null : long0.toString()), this) == object1 ? object1 : L.INSTANCE;
    }
}

