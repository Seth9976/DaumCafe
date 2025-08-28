package net.daum.android.cafe.activity.articleview.article;

import Ib.T;
import U7.a;
import U8.f;
import android.content.Context;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements a {
    public final int b;
    public final ArticleViewFragment c;

    public c(ArticleViewFragment articleViewFragment0, int v) {
        this.b = v;
        this.c = articleViewFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        ArticleViewFragment articleViewFragment0 = this.c;
        switch(this.b) {
            case 0: {
                Context context0 = articleViewFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                T t0 = articleViewFragment0.s;
                A.checkNotNull(t0);
                A.checkNotNullExpressionValue(t0.commentWriter, "commentWriter");
                return new Bd.c(context0, t0.commentWriter, articleViewFragment0.x);
            }
            case 1: {
                articleViewFragment0.m().cancelAttachImage();
                return L.INSTANCE;
            }
            case 2: {
                ArticleViewModel.loadArticle$default(articleViewFragment0.n(), false, 1, null);
                return L.INSTANCE;
            }
            case 3: {
                return (ArticleViewType)articleViewFragment0.requireSerializable("VIEW_TYPE", ArticleViewType.class);
            }
            case 4: {
                Context context1 = articleViewFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                return new f(context1, ((X8.a)articleViewFragment0.u.getValue()), new c(articleViewFragment0, 2));
            }
            default: {
                return new X8.a(articleViewFragment0.getContext(), articleViewFragment0.A);
            }
        }
    }
}

