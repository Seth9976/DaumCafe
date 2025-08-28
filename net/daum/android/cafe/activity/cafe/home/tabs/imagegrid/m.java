package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import Ac.c;
import Ea.d;
import Ib.y1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.read.a;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;

public final class m extends FrameLayout implements a {
    public static final int $stable = 8;
    public y1 b;
    public Article c;

    public m(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        y1 y10 = y1.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(y10, "inflate(...)");
        this.b = y10;
        float f = (float)SettingManager.getArticleTitleFontSizeSP();
        y10.itemImageGridArticleTextTitle.setTextSize(f);
    }

    public final void a() {
        this.b.itemImageGridArticleImageBorderLeft.setVisibility(8);
        this.b.itemImageGridArticleImageBorderRight.setVisibility(8);
        this.b.itemImageGridArticleTextHolder.setVisibility(8);
        this.b.itemImageGridArticleGifImage.setVisibility(8);
        this.b.itemImageGridArticleImage.setImageResource(0);
        this.b.itemImageGridArticleImage.setBackgroundResource(0);
        this.b.itemImageGridArticleTextTitle.setText(" ");
        this.b.itemImageGridArticleDate.setText(" ");
        this.b.itemImageGridArticleCommentCount.setText(" ");
    }

    public final void bind(int v, Article article0) {
        A.checkNotNullParameter(article0, "item");
        this.a();
        this.c = article0;
        this.setBackground(article0);
        this.setImage(article0);
        this.setTitle(article0);
        this.setDate(article0);
        this.setWriter(article0);
        this.setCommentCount(article0);
        this.setBorder(v);
    }

    public final void bindClear() {
        this.a();
        this.b.itemImageGridArticleTextHolder.setVisibility(0);
    }

    public final Article getArticle() {
        return this.c;
    }

    public final y1 getBinding() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public View getReadStateComment() {
        View view0 = this.b.itemImageGridArticleCommentCount;
        A.checkNotNullExpressionValue(view0, "itemImageGridArticleCommentCount");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public i getReadStateViewTarget() {
        TextView textView0 = this.b.itemImageGridArticleTextTitle;
        A.checkNotNullExpressionValue(textView0, "itemImageGridArticleTextTitle");
        return new i(textView0, new c(this, 29));
    }

    public final void setArticle(Article article0) {
        this.c = article0;
    }

    private final void setBackground(Article article0) {
        if(article0.isMine()) {
            this.setBackgroundResource(Q0.bg_my_item);
            return;
        }
        this.setBackgroundResource(Q0.bg_1_white);
    }

    public final void setBinding(y1 y10) {
        A.checkNotNullParameter(y10, "<set-?>");
        this.b = y10;
    }

    private final void setBorder(int v) {
        if(v != 0 && v % 2 != 1) {
            this.b.itemImageGridArticleImageBorderRight.setVisibility(0);
            return;
        }
        this.b.itemImageGridArticleImageBorderLeft.setVisibility(0);
    }

    private final void setCommentCount(Article article0) {
        this.b.itemImageGridArticleCommentCount.setText(String.valueOf(article0.getCommentCount()));
        TextView textView0 = this.b.itemImageGridArticleCommentCount;
        A.checkNotNullExpressionValue(textView0, "itemImageGridArticleCommentCount");
        j.setContentDescriptionWith(textView0, Z0.acc_comment_count_info, new Object[]{String.valueOf(article0.getCommentCount())});
    }

    private final void setDate(Article article0) {
        if(article0.getRegDateTime() > 0L) {
            u0 u00 = new u0(this.getContext());
            Date date0 = K.parse(article0.getRegDateTime());
            String s = K.formatArticleList(date0);
            A.checkNotNullExpressionValue(s, "formatArticleList(...)");
            String s1 = K.defaultTimelineDate(date0);
            A.checkNotNullExpressionValue(s1, "defaultTimelineDate(...)");
            u0.addText$default(u00, s, false, s1, 2, null);
            if(article0.isNewArticle()) {
                u0.addNewBadge$default(u00, true, 0, 2, null);
            }
            Pair pair0 = u00.buildWithContentDescription();
            this.b.itemImageGridArticleDate.setText(((CharSequence)pair0.getFirst()));
            this.b.itemImageGridArticleDate.setContentDescription(((CharSequence)pair0.getSecond()));
        }
    }

    private final void setImage(Article article0) {
        if(z.isNotEmpty(article0.getImgurl())) {
            String s = net.daum.android.cafe.image.c.convertImageSize(article0.getImgurl(), new g(220, 220).stillImage());
            ImageView imageView0 = this.b.itemImageGridArticleImage;
            A.checkNotNullExpressionValue(imageView0, "itemImageGridArticleImage");
            Qb.m.loadImage$default(imageView0, s, null, new d(this, 6), null, null, 26, null);
            Addfile addfiles$Addfile0 = article0.getAttachedItem();
            if(addfiles$Addfile0 != null && addfiles$Addfile0.isGifImage()) {
                this.b.itemImageGridArticleGifImage.setVisibility(0);
            }
        }
    }

    public final void setOnClickListenerFromArticleListAdapter(y9.a a0) {
        A.checkNotNullParameter(a0, "onArticleClickListener");
        A9.a a1 = new A9.a(27, a0, this);
        TextView textView0 = this.b.itemImageGridArticleCommentCount;
        A.checkNotNullExpressionValue(textView0, "itemImageGridArticleCommentCount");
        ViewKt.onClick$default(textView0, 0L, 0, false, false, true, new l(a1, this, 0), 15, null);
        ConstraintLayout constraintLayout0 = this.b.itemImageGridArticle;
        A.checkNotNullExpressionValue(constraintLayout0, "itemImageGridArticle");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, true, new l(a1, this, 1), 15, null);
    }

    private final void setTitle(Article article0) {
        TextView textView0 = this.b.itemImageGridArticleTextTitle;
        Context context0 = this.getContext();
        textView0.setText(vb.d.INSTANCE.getSpannedArticleTitle(context0, article0));
        this.setContentDescription(article0.getPlainTextOfName());
    }

    public final void setWriter(Article article0) {
        A.checkNotNullParameter(article0, "article");
        this.b.itemImageGridArticleWriter.setText((article0.isAnonymous() ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : article0.getUsername()));
    }
}

