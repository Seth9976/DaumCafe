package net.daum.android.cafe.activity.articleview.article;

import U7.p;
import Yb.d;
import Yb.f;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.util.c0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.s;

public final class ArticleViewUiState implements s {
    public static final int $stable = 8;
    public final ArticleData a;
    public final ArticleViewType b;
    public final String c;
    public final f d;
    public final CafeAsyncState e;
    public final boolean f;
    public final boolean g;

    public ArticleViewUiState(ArticleData articleData0, ArticleViewType articleViewType0, String s, f f0, CafeAsyncState cafeAsyncState0, boolean z, boolean z1) {
        A.checkNotNullParameter(articleData0, "articleData");
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(f0, "loginState");
        A.checkNotNullParameter(cafeAsyncState0, "state");
        super();
        this.a = articleData0;
        this.b = articleViewType0;
        this.c = s;
        this.d = f0;
        this.e = cafeAsyncState0;
        this.f = z;
        this.g = z1;
    }

    public ArticleViewUiState(ArticleData articleData0, ArticleViewType articleViewType0, String s, f f0, CafeAsyncState cafeAsyncState0, boolean z, boolean z1, int v, kotlin.jvm.internal.s s1) {
        f f1 = (v & 8) == 0 ? f0 : d.INSTANCE;
        CafeAsyncState cafeAsyncState1 = (v & 16) == 0 ? cafeAsyncState0 : Initial.INSTANCE;
        this(articleData0, articleViewType0, s, f1, cafeAsyncState1, ((v & 0x20) == 0 ? z : false), ((v & 0x40) == 0 ? z1 : false));
    }

    public final Object a(ArticleMeta articleMeta0, p p0, kotlin.coroutines.d d0) {
        ArticleMeta articleMeta1;
        ArticleViewUiState.ifBlankGrpCode.3 articleViewUiState$ifBlankGrpCode$30;
        if(d0 instanceof ArticleViewUiState.ifBlankGrpCode.3) {
            articleViewUiState$ifBlankGrpCode$30 = (ArticleViewUiState.ifBlankGrpCode.3)d0;
            int v = articleViewUiState$ifBlankGrpCode$30.label;
            if((v & 0x80000000) == 0) {
                articleViewUiState$ifBlankGrpCode$30 = new ArticleViewUiState.ifBlankGrpCode.3(this, d0);
            }
            else {
                articleViewUiState$ifBlankGrpCode$30.label = v ^ 0x80000000;
            }
        }
        else {
            articleViewUiState$ifBlankGrpCode$30 = new ArticleViewUiState.ifBlankGrpCode.3(this, d0);
        }
        Object object0 = articleViewUiState$ifBlankGrpCode$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(articleViewUiState$ifBlankGrpCode$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s = articleMeta0.getGrpcode();
                A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                if(T.isBlank(s)) {
                    String s1 = this.c;
                    if(!T.isBlank(s1)) {
                        articleViewUiState$ifBlankGrpCode$30.L$0 = null;
                        articleViewUiState$ifBlankGrpCode$30.L$1 = null;
                        articleViewUiState$ifBlankGrpCode$30.L$2 = articleMeta0;
                        articleViewUiState$ifBlankGrpCode$30.L$3 = null;
                        articleViewUiState$ifBlankGrpCode$30.L$4 = articleMeta0;
                        articleViewUiState$ifBlankGrpCode$30.I$0 = 0;
                        articleViewUiState$ifBlankGrpCode$30.label = 1;
                        object0 = p0.invoke(s1, articleViewUiState$ifBlankGrpCode$30);
                        if(object0 == object1) {
                            return object1;
                        }
                        articleMeta1 = articleMeta0;
                        break;
                    }
                }
                return articleMeta0;
            }
            case 1: {
                articleMeta0 = (ArticleMeta)articleViewUiState$ifBlankGrpCode$30.L$4;
                ArticleMeta articleMeta2 = (ArticleMeta)articleViewUiState$ifBlankGrpCode$30.L$3;
                articleMeta1 = (ArticleMeta)articleViewUiState$ifBlankGrpCode$30.L$2;
                p p1 = (p)articleViewUiState$ifBlankGrpCode$30.L$1;
                ArticleMeta articleMeta3 = (ArticleMeta)articleViewUiState$ifBlankGrpCode$30.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        articleMeta0.setGrpcode(((String)object0));
        return articleMeta1;
    }

    public static final Object access$ifBlankGrpCode(ArticleViewUiState articleViewUiState0, ArticleMeta articleMeta0, p p0, kotlin.coroutines.d d0) {
        return articleViewUiState0.a(articleMeta0, p0, d0);
    }

    public final ArticleData component1() {
        return this.a;
    }

    public final ArticleViewType component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final f component4() {
        return this.d;
    }

    public final CafeAsyncState component5() {
        return this.e;
    }

    public final boolean component6() {
        return this.f;
    }

    public final boolean component7() {
        return this.g;
    }

    public final ArticleViewUiState copy(ArticleData articleData0, ArticleViewType articleViewType0, String s, f f0, CafeAsyncState cafeAsyncState0, boolean z, boolean z1) {
        A.checkNotNullParameter(articleData0, "articleData");
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(f0, "loginState");
        A.checkNotNullParameter(cafeAsyncState0, "state");
        return new ArticleViewUiState(articleData0, articleViewType0, s, f0, cafeAsyncState0, z, z1);
    }

    public static ArticleViewUiState copy$default(ArticleViewUiState articleViewUiState0, ArticleData articleData0, ArticleViewType articleViewType0, String s, f f0, CafeAsyncState cafeAsyncState0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            articleData0 = articleViewUiState0.a;
        }
        if((v & 2) != 0) {
            articleViewType0 = articleViewUiState0.b;
        }
        if((v & 4) != 0) {
            s = articleViewUiState0.c;
        }
        if((v & 8) != 0) {
            f0 = articleViewUiState0.d;
        }
        if((v & 16) != 0) {
            cafeAsyncState0 = articleViewUiState0.e;
        }
        if((v & 0x20) != 0) {
            z = articleViewUiState0.f;
        }
        if((v & 0x40) != 0) {
            z1 = articleViewUiState0.g;
        }
        return articleViewUiState0.copy(articleData0, articleViewType0, s, f0, cafeAsyncState0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ArticleViewUiState)) {
            return false;
        }
        if(!A.areEqual(this.a, ((ArticleViewUiState)object0).a)) {
            return false;
        }
        if(this.b != ((ArticleViewUiState)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((ArticleViewUiState)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((ArticleViewUiState)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((ArticleViewUiState)object0).e)) {
            return false;
        }
        return this.f == ((ArticleViewUiState)object0).f ? this.g == ((ArticleViewUiState)object0).g : false;
    }

    public final ArticleData getArticleData() {
        return this.a;
    }

    public final ArticleMeta getArticleMeta() {
        ArticleMeta articleMeta0 = this.a.getArticlePageInfo().getCurrentArticleMeta();
        A.checkNotNullExpressionValue(articleMeta0, "getCurrentArticleMeta(...)");
        return articleMeta0;
    }

    public final String getGrpId() {
        return this.c;
    }

    public final f getLoginState() {
        return this.d;
    }

    public final int getStartPage() {
        return this.a.getArticlePageInfo().getStartPage();
    }

    public final CafeAsyncState getState() {
        return this.e;
    }

    public final ArticleViewType getViewType() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.g) + j0.f((this.e.hashCode() + (this.d.hashCode() + j0.e((this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F, this.c)) * 0x1F) * 0x1F, 0x1F, this.f);
    }

    public final Object ifBlankGrpCode(p p0, kotlin.coroutines.d d0) {
        net.daum.android.cafe.activity.articleview.article.ArticleViewUiState.ifBlankGrpCode.1 articleViewUiState$ifBlankGrpCode$10;
        if(d0 instanceof net.daum.android.cafe.activity.articleview.article.ArticleViewUiState.ifBlankGrpCode.1) {
            articleViewUiState$ifBlankGrpCode$10 = (net.daum.android.cafe.activity.articleview.article.ArticleViewUiState.ifBlankGrpCode.1)d0;
            int v = articleViewUiState$ifBlankGrpCode$10.label;
            if((v & 0x80000000) == 0) {
                articleViewUiState$ifBlankGrpCode$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        ArticleViewUiState.this = articleViewUiState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ArticleViewUiState.this.ifBlankGrpCode(null, this);
                    }
                };
            }
            else {
                articleViewUiState$ifBlankGrpCode$10.label = v ^ 0x80000000;
            }
        }
        else {
            articleViewUiState$ifBlankGrpCode$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    ArticleViewUiState.this = articleViewUiState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ArticleViewUiState.this.ifBlankGrpCode(null, this);
                }
            };
        }
        Object object0 = articleViewUiState$ifBlankGrpCode$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(articleViewUiState$ifBlankGrpCode$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                ArticleMeta articleMeta0 = this.getArticleMeta();
                articleViewUiState$ifBlankGrpCode$10.L$0 = null;
                articleViewUiState$ifBlankGrpCode$10.L$1 = this;
                articleViewUiState$ifBlankGrpCode$10.L$2 = null;
                articleViewUiState$ifBlankGrpCode$10.I$0 = 0;
                articleViewUiState$ifBlankGrpCode$10.label = 1;
                return this.a(articleMeta0, p0, articleViewUiState$ifBlankGrpCode$10) == object1 ? object1 : this;
            }
            case 1: {
                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)articleViewUiState$ifBlankGrpCode$10.L$2;
                Object object2 = (ArticleViewUiState)articleViewUiState$ifBlankGrpCode$10.L$1;
                p p1 = (p)articleViewUiState$ifBlankGrpCode$10.L$0;
                r.throwOnFailure(object0);
                return object2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    // 去混淆评级： 低(20)
    public final boolean isBookmarkEnabled() {
        return this.e instanceof Success && this.d.isLogin();
    }

    public final boolean isBookmarked() {
        return this.f;
    }

    public final boolean isNightMode() {
        return this.g;
    }

    public final Article requireArticle() {
        Article article0 = this.a.getArticle();
        A.checkNotNull(article0);
        return article0;
    }

    public final String title(Article article0, String s) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "default");
        if(h0.$EnumSwitchMapping$0[this.b.ordinal()] == 1) {
            return c0.isKo() ? article0.getViewTitle() : s;
        }
        s = article0.getCafeInfo().getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        return s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ArticleViewUiState(articleData=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", viewType=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", grpId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", loginState=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", state=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", isBookmarked=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", isNightMode=");
        return z.l(stringBuilder0, this.g, ")");
    }
}

