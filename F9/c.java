package F9;

import B.e;
import Ib.j2;
import Qb.m;
import Qb.z;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import w9.a;

public final class c extends LinearLayout implements a {
    public static final int $stable = 8;
    public final j2 b;
    public String c;
    public boolean d;

    public c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        j2 j20 = j2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(j20, "inflate(...)");
        this.b = j20;
        this.c = "";
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    public static String a(Article article0) {
        return article0.getHeadContent().length() <= 0 ? "" : e.o("[ ", article0.getHeadContent(), " ] ");
    }

    @Override  // w9.a
    public void bind(Object object0, View.OnClickListener view$OnClickListener0) {
        this.bind(((Article)object0), view$OnClickListener0);
    }

    public void bind(Article article0, View.OnClickListener view$OnClickListener0) {
        boolean z4;
        boolean z3;
        Spanned spanned2;
        String s7;
        Spanned spanned1;
        Spanned spanned0;
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        boolean z = ArticleState.isBlocked(article0.getBbsdepth());
        boolean z1 = true;
        j2 j20 = this.b;
        if(!z) {
            String s = article0.getImgurl();
            if(s != null && s.length() > 0) {
                String s1 = net.daum.android.cafe.image.c.convertImageSize(article0.getImgurl(), new g(150, 150).stillImage());
                A.checkNotNullExpressionValue(j20.thumbnailImage, "thumbnailImage");
                z z2 = z.Companion.getArticleThumbnail();
                m.loadBitmap$default(j20.thumbnailImage, s1, z2, null, null, 12, null);
            }
            TextView textView0 = j20.titleText;
            String s2 = article0.getPlainTextOfName();
            if(A.areEqual("writer", this.c)) {
                spanned0 = new SpannableStringBuilder(c.a(article0)).append(s2);
            }
            else {
                String s3 = article0.getSearchQuery();
                A.checkNotNull(s3);
                String s4 = U.setBold(s2, s3);
                spanned0 = U.fromHtml$default((c.a(article0) + s4), null, 1, null);
            }
            textView0.setText(spanned0);
            float f = (float)SettingManager.getArticleTitleFontSizeSP();
            j20.titleText.setTextSize(f);
            TextView textView1 = j20.contentText;
            if(A.areEqual("subject", this.c)) {
                String s5 = article0.getSearchQuery();
                A.checkNotNull(s5);
                spanned1 = U.fromHtml$default(U.setBold(article0.getContent(), s5), null, 1, null);
            }
            else {
                spanned1 = U.fromHtml$default(article0.getContent(), null, 1, null);
            }
            textView1.setText(spanned1);
            if(A.areEqual("writer", this.c)) {
                String s6 = article0.getSearchQuery();
                A.checkNotNull(s6);
                s7 = U.setBold(article0.getUsername(), s6);
            }
            else {
                s7 = article0.getUsername();
            }
            if(s7.length() > 0) {
                spanned2 = U.fromHtml$default(s7, null, 1, null);
            }
            else {
                spanned2 = this.getResources().getString(Z0.ArticleItem_text_anonymous);
                A.checkNotNullExpressionValue(spanned2, "getString(...)");
            }
            j20.nickNameText.setText(spanned2);
            String s8 = this.getContext().getString(Z0.acc_writer, new Object[]{spanned2});
            j20.nickNameText.setContentDescription(s8);
            u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
            String s9 = K.formatArticleList(K.parse(article0.getRegDateTime()));
            A.checkNotNullExpressionValue(s9, "formatArticleList(...)");
            u0 u01 = u0.addText$default(u00, s9, true, null, 4, null);
            Spanned spanned3 = net.daum.android.cafe.util.z.getTemplateMessage(this.getContext(), Z0.ArticleView_read_count, new String[]{x.getFormattedCount(article0.getViewCount())});
            A.checkNotNullExpressionValue(spanned3, "getTemplateMessage(...)");
            Pair pair0 = u0.addText$default(u01, spanned3, false, null, 6, null).buildWithContentDescription();
            j20.extraInfoText.setText(((CharSequence)pair0.getFirst()));
            j20.extraInfoText.setContentDescription(((CharSequence)pair0.getSecond()));
            j20.boardNameText.setText(article0.getFldname());
            String s10 = String.valueOf(article0.getCommentCount());
            j20.commentButton.setText(s10);
            String s11 = this.getContext().getString(Z0.acc_comment_count_info, new Object[]{s10});
            j20.commentButton.setContentDescription(s11);
        }
        else if(ArticleState.isBlind(article0.getBbsdepth())) {
            j20.titleText.setText(Z0.SearchContent_text_article_blind);
        }
        else {
            j20.titleText.setText(Z0.SearchContent_text_article_nope);
        }
        ImageView imageView0 = j20.thumbnailImage;
        if(z) {
            z3 = false;
        }
        else {
            String s12 = article0.getImgurl();
            z3 = s12 == null || s12.length() <= 0 ? false : true;
        }
        ViewKt.setVisibleOrGone(imageView0, z3);
        j20.titleText.setEnabled(!z);
        TextView textView2 = j20.contentText;
        if(z) {
            z4 = false;
        }
        else {
            CharSequence charSequence0 = textView2.getText();
            A.checkNotNullExpressionValue(charSequence0, "getText(...)");
            z4 = charSequence0.length() > 0;
        }
        ViewKt.setVisibleOrGone(textView2, z4);
        ViewKt.setVisibleOrGone(j20.nickNameText, !z);
        ViewKt.setVisibleOrGone(j20.extraInfoText, !z);
        ViewKt.setVisibleOrGone(j20.boardNameText, !z && this.d);
        TextView textView3 = j20.commentButton;
        if(z || article0.getCommentCount() <= 0) {
            z1 = false;
        }
        ViewKt.setVisibleOrGone(textView3, z1);
        j20.nickNameText.requestLayout();
        this.setOnClickListener(view$OnClickListener0);
        j.applyAccessibilityInfo$default(this, G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
        j20.commentButton.setOnClickListener(view$OnClickListener0);
        A.checkNotNullExpressionValue(j20.commentButton, "commentButton");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        j.applyAccessibilityInfo$default(j20.commentButton, d0, null, null, null, null, null, 62, null);
    }

    public final String getSearchCondition() {
        return this.c;
    }

    public final boolean getTotalBoardSearch() {
        return this.d;
    }

    public final void setSearchCondition(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.c = s;
    }

    public final void setTotalBoardSearch(boolean z) {
        this.d = z;
    }
}

