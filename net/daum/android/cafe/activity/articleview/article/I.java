package net.daum.android.cafe.activity.articleview.article;

import P8.d;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.t0;

public final class i implements Consumer {
    public final int b;
    public final Serializable c;
    public final Object d;
    public final Object e;

    public i(int v, Serializable serializable0, Object object0, Object object1) {
        this.b = v;
        this.d = object0;
        this.c = serializable0;
        this.e = object1;
        super();
    }

    @Override
    public final void accept(Object object0) {
        Object object1 = this.d;
        Object object2 = this.e;
        Serializable serializable0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((CommentMenu)object0), "menu");
                d d0 = d.Companion.newItem(((CommentMenu)object0));
                Context context0 = ((ArticleViewFragment)object1).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                d0.doAction(context0, ((Comment)serializable0), new m(((Article)object2)));
                return;
            }
            case 1: {
                A.checkNotNullParameter(((CommentMenu)object0), "menu");
                d.Companion.newItem(((CommentMenu)object0)).doAction(((Context)object1), ((Comment)serializable0), ((CafeArticleViewFragment)object2).H);
                return;
            }
            default: {
                t0.a(((Activity)object1), ((String)serializable0), ((String)object2), ((Bitmap)object0));
            }
        }
    }
}

