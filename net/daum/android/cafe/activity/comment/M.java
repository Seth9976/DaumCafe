package net.daum.android.cafe.activity.comment;

import Bd.c;
import Ib.Z;
import S9.f;
import U7.a;
import android.content.Context;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.ArticleInfo;

public final class m implements a {
    public final int b;
    public final CommentsFragment c;

    public m(CommentsFragment commentsFragment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Z z0 = null;
        CommentsFragment commentsFragment0 = this.c;
        switch(this.b) {
            case 0: {
                Context context0 = commentsFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                return new Md.a(context0, new s(commentsFragment0));
            }
            case 1: {
                Context context1 = commentsFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                Z z1 = commentsFragment0.s;
                if(z1 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z0 = z1;
                }
                A.checkNotNullExpressionValue(z0.writerView, "writerView");
                return new c(context1, z0.writerView, commentsFragment0.B);
            }
            case 2: {
                commentsFragment0.o().cancelAttachImage();
                return L.INSTANCE;
            }
            case 3: {
                return new I(commentsFragment0.n());
            }
            case 4: {
                Z z2 = commentsFragment0.s;
                if(z2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z0 = z2;
                }
                A.checkNotNullExpressionValue(z0.commentFindView, "commentFindView");
                return new f(z0.commentFindView, commentsFragment0.z);
            }
            default: {
                commentsFragment0.n().goToLastReadComment();
                ArticleInfo articleInfo0 = commentsFragment0.n().getArticleInfo();
                Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(articleInfo0.getGrpcode()).fldId(articleInfo0.getFldid()).dataId(articleInfo0.getDataid()).build();
                t.click(commentsFragment0.H, Page.comment_view, Layer.last_comment_move_btn, map0);
                return L.INSTANCE;
            }
        }
    }
}

