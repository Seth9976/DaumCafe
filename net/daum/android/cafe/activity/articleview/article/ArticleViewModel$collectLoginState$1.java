package net.daum.android.cafe.activity.articleview.article;

import O7.d;
import U7.p;
import Yb.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;

@d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewModel$collectLoginState$1", f = "ArticleViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ArticleViewModel.collectLoginState.1 extends SuspendLambda implements p {
    int label;

    public ArticleViewModel.collectLoginState.1(ArticleViewModel articleViewModel0, kotlin.coroutines.d d0) {
        ArticleViewModel.this = articleViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ArticleViewModel.collectLoginState.1(ArticleViewModel.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ArticleViewModel.collectLoginState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                e0 e00 = ArticleViewModel.access$getGetLoginStateUseCase$p(ArticleViewModel.this).invoke();
                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.collectLoginState.1.1 articleViewModel$collectLoginState$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        ArticleViewModel.this = articleViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.collectLoginState.1.1(ArticleViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(f f0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.collectLoginState.1.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        f f0 = (f)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.articleview.article.d d0 = new net.daum.android.cafe.activity.articleview.article.d(f0, 4);
                        ArticleViewModel.this.setState(d0);
                        return L.INSTANCE;
                    }

                    private static final ArticleViewUiState invokeSuspend$lambda$0(f f0, ArticleViewUiState articleViewUiState0) {
                        return ArticleViewUiState.copy$default(articleViewUiState0, null, null, null, f0, null, false, false, 0x77, null);
                    }
                };
                this.label = 1;
                return j.collectLatest(e00, articleViewModel$collectLoginState$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

