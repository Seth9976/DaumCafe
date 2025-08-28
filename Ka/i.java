package Ka;

import D6.a;
import Ib.f2;
import Qb.m;
import Qb.z;
import android.text.Spanned;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.model.profile.Article;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.widget.CommentButton;

public final class i extends z1 {
    public static final int $stable;
    public static final g Companion;
    public final f2 b;
    public final h c;

    static {
        i.Companion = new g(null);
        i.$stable = 8;
    }

    public i(f2 f20, h h0, s s0) {
        super(f20.getRoot());
        this.b = f20;
        this.c = h0;
    }

    public final void bind(Article article0, int v) {
        String s4;
        Spanned spanned1;
        A.checkNotNullParameter(article0, "article");
        f2 f20 = this.b;
        f20.getRoot().setBackgroundResource((article0.isMyArticle() ? S0.ripple_item_bgmyitem : S0.ripple_item_btnwhite));
        String s = article0.getImgurl();
        int v1 = 0;
        boolean z = true;
        boolean z1 = s != null && s.length() > 0;
        A.checkNotNullExpressionValue(f20.thumbnailImage, "thumbnailImage");
        f20.thumbnailImage.setVisibility((z1 ? 0 : 8));
        if(z1) {
            String s1 = c.convertImageSize(article0.getImgurl(), new net.daum.android.cafe.image.g(150, 150).stillImage());
            A.checkNotNullExpressionValue(f20.thumbnailImage, "thumbnailImage");
            z z2 = new z().placeholder(S0.popular_image_loading);
            m.loadImage$default(f20.thumbnailImage, s1, z2, null, null, null, 28, null);
        }
        Spanned spanned0 = U.fromHtml$default(article0.getName(), null, 1, null);
        f20.titleText.setText(spanned0);
        TextView textView0 = f20.subTitleText;
        String s2 = "";
        if(article0.getDataid() > 0) {
            u0 u00 = new u0(this.itemView.getContext(), S0.article_info_seperate_dot);
            if(article0.getUsername().length() > 0) {
                spanned1 = U.fromHtml$default(article0.getUsername(), null, 1, null);
            }
            else {
                spanned1 = this.itemView.getContext().getString(Z0.ProfileCommentArticle_view_anonymous);
                A.checkNotNull(spanned1);
            }
            u0.addText$default(u00, spanned1, false, null, 6, null);
            String s3 = K.formatArticleList(article0.getRegDateTime());
            A.checkNotNullExpressionValue(s3, "formatArticleList(...)");
            u0.addText$default(u00, s3, false, null, 6, null);
            u0.addNewBadge$default(u00, article0.getNew(), 0, 2, null);
            u0.addText$default(u00, this.itemView.getContext().getString(Z0.ProfileArticle_view_count) + " " + article0.getViewCount(), false, null, 6, null);
            s4 = u00.build();
        }
        else {
            s4 = "";
        }
        textView0.setText(s4);
        TextView textView1 = f20.fldnameText;
        String s5 = article0.getFldname();
        if(s5 != null) {
            Spanned spanned2 = U.fromHtml$default(s5, null, 1, null);
            if(spanned2 != null) {
                s2 = spanned2;
            }
        }
        textView1.setText(s2);
        if(article0.getCommentCount() <= 0) {
            z = false;
        }
        CommentButton commentButton0 = f20.commentButton;
        A.checkNotNullExpressionValue(commentButton0, "commentButton");
        if(!z) {
            v1 = 8;
        }
        commentButton0.setVisibility(v1);
        if(z) {
            f20.commentButton.setCount(article0.getCommentCount());
            a a0 = new a(this, article0, v % 20, 2);
            f20.commentButton.setOnClickListener(a0);
        }
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        Ka.a a1 = new Ka.a(this, article0, v, 1);
        ViewKt.onClick$default(this.itemView, 0L, 0, false, false, true, a1, 15, null);
    }
}

