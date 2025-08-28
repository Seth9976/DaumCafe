package net.daum.android.cafe.activity.articleview.article.common;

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

@d(c = "net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel$loadPreviousLastReadCommentId$1", f = "CafeArticleViewModel.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeArticleViewModel.loadPreviousLastReadCommentId.1 extends SuspendLambda implements p {
    final Article $article;
    Object L$0;
    int label;

    public CafeArticleViewModel.loadPreviousLastReadCommentId.1(CafeArticleViewModel cafeArticleViewModel0, Article article0, kotlin.coroutines.d d0) {
        CafeArticleViewModel.this = cafeArticleViewModel0;
        this.$article = article0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CafeArticleViewModel.loadPreviousLastReadCommentId.1(CafeArticleViewModel.this, this.$article, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeArticleViewModel.loadPreviousLastReadCommentId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeArticleViewModel cafeArticleViewModel1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                CafeArticleViewModel cafeArticleViewModel0 = CafeArticleViewModel.this;
                String s = this.$article.getGrpid();
                Cafe readUnreadCheckable$Cafe0 = ReadUnreadCheckable.Companion.createCafeParam(s, this.$article.getFldid(), String.valueOf(this.$article.getDataid()));
                this.L$0 = cafeArticleViewModel0;
                this.label = 1;
                Object object2 = cafeArticleViewModel0.getPostLastCommentId(readUnreadCheckable$Cafe0, this);
                if(object2 == object1) {
                    return object1;
                }
                cafeArticleViewModel1 = cafeArticleViewModel0;
                object0 = object2;
                break;
            }
            case 1: {
                cafeArticleViewModel1 = (CafeArticleViewModel)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        cafeArticleViewModel1.setPreviousLastReadCommentId(((LastReadCommentId)object0));
        return L.INSTANCE;
    }
}

