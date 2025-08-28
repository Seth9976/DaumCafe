package net.daum.android.cafe.activity.articleview.article.common;

import M8.g;
import M8.l;
import T8.c;
import U7.a;
import U8.f;
import U8.o;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.util.p;

public final class d implements a {
    public final int b;
    public final CafeArticleViewFragment c;

    public d(CafeArticleViewFragment cafeArticleViewFragment0, int v) {
        this.b = v;
        this.c = cafeArticleViewFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        CafeArticleViewFragment cafeArticleViewFragment0 = this.c;
        switch(this.b) {
            case 0: {
                cafeArticleViewFragment0.m().onCancelGetCommentPhoto();
                return L.INSTANCE;
            }
            case 1: {
                cafeArticleViewFragment0.o().reloadArticle();
                return L.INSTANCE;
            }
            case 2: {
                cafeArticleViewFragment0.o().reloadArticle();
                return L.INSTANCE;
            }
            case 3: {
                ArticleMeta articleMeta0 = cafeArticleViewFragment0.p().getArticleMeta();
                g g0 = p.isMemo(articleMeta0.getCurrentBoardType()) ? new l() : new g();
                O o0 = cafeArticleViewFragment0.getActivity();
                return o0 == null ? new c(cafeArticleViewFragment0, g0, null, articleMeta0) : new c(cafeArticleViewFragment0, g0, o0.getRequestedOrientation(), articleMeta0);
            }
            case 4: {
                return new X8.a(cafeArticleViewFragment0.getContext(), cafeArticleViewFragment0.I);
            }
            case 5: {
                boolean z = p.isMemo(cafeArticleViewFragment0.p().getArticleMeta().getCurrentBoardType());
                kotlin.l l0 = cafeArticleViewFragment0.u;
                if(!z) {
                    O o1 = cafeArticleViewFragment0.requireActivity();
                    A.checkNotNullExpressionValue(o1, "requireActivity(...)");
                    return new f(o1, ((X8.a)l0.getValue()), new d(cafeArticleViewFragment0, 1));
                }
                O o2 = cafeArticleViewFragment0.requireActivity();
                A.checkNotNullExpressionValue(o2, "requireActivity(...)");
                return new o(o2, ((X8.a)l0.getValue()), new d(cafeArticleViewFragment0, 2));
            }
            default: {
                cafeArticleViewFragment0.loadArticle();
                return L.INSTANCE;
            }
        }
    }
}

