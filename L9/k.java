package l9;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.g1;
import java.text.DecimalFormat;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.read.a;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;
import vb.d;

public class k extends LinearLayout implements a {
    public static final int $stable = 8;
    public DecimalFormat b;
    public y9.a c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public Article h;
    public boolean i;
    public final f j;

    public k(Context context0) {
        super(context0);
        this.b = new DecimalFormat("#,###,###");
        this.j = new f(this, 2);
        View.inflate(this.getContext(), this.getItemViewLayout(), this);
        this.setLayoutParams(new g1(-1, -2));
        View view0 = this.findViewById(T0.item_article_text_nickname);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.e = (TextView)view0;
        View view1 = this.findViewById(T0.item_article_commentbutton);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.g = (TextView)view1;
        View view2 = this.findViewById(T0.item_article_text_title);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.d = (TextView)view2;
        View view3 = this.findViewById(T0.item_article_text_extra_info);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.f = (TextView)view3;
        ViewKt.onClick$default(this, 0L, 0, false, false, true, new j(this, 0), 15, null);
        TextView textView0 = this.g;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            textView0 = null;
        }
        ViewKt.onClick$default(textView0, 0L, 0, false, false, true, new j(this, 1), 15, null);
        this.b();
    }

    public SpannableString a(Article article0, String s) {
        A.checkNotNullParameter(article0, "item");
        A.checkNotNullParameter(s, "noticeType");
        Context context0 = this.getContext();
        return new SpannableString(d.INSTANCE.getSpannedNoticeArticleTitle(context0, s + " " + article0.getPlainTextOfName(), article0.getNameBold(), article0.getNameColor()));
    }

    public void b() {
        TextView textView0 = this.d;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("title");
            textView0 = null;
        }
        textView0.setTextSize(((float)SettingManager.getArticleTitleFontSizeSP()));
    }

    public final void bind(Article article0) {
        if(article0 == null) {
            return;
        }
        this.h = article0;
        this.setBackground(article0);
        this.setTitle(article0);
        this.setExtraInfo(article0);
        this.setComment(article0);
        this.setMoreInfoView(article0);
    }

    public void c(SpannableString spannableString0) {
        A.checkNotNullParameter(spannableString0, "spannableContent");
    }

    public final DecimalFormat getDecimalFormat() {
        return this.b;
    }

    public int getItemViewLayout() {
        return V0.item_article_notice_general_board;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public View getReadStateComment() {
        View view0 = this.g;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            return null;
        }
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public i getReadStateViewTarget() {
        return a.super.getReadStateViewTarget();
    }

    public final void setAnonymousBoard(boolean z) {
        this.i = z;
    }

    private final void setBackground(Article article0) {
        if(article0.isMine()) {
            this.setBackgroundResource(S0.ripple_item_bgmyitem);
            return;
        }
        this.setBackgroundResource(S0.ripple_item_btnwhite);
    }

    public final void setBoardInfo(boolean z) {
        this.i = z;
    }

    public void setComment(Article article0) {
        A.checkNotNullParameter(article0, "item");
        int v = article0.getCommentCount();
        TextView textView0 = null;
        if(v > 0) {
            TextView textView1 = this.g;
            if(textView1 == null) {
                A.throwUninitializedPropertyAccessException("comment");
                textView1 = null;
            }
            textView1.setText(String.valueOf(v));
            TextView textView2 = this.g;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("comment");
                textView2 = null;
            }
            net.daum.android.cafe.extension.j.setContentDescriptionWith(textView2, Z0.acc_comment_count_info, new Object[]{String.valueOf(v)});
            TextView textView3 = this.g;
            if(textView3 == null) {
                A.throwUninitializedPropertyAccessException("comment");
            }
            else {
                textView0 = textView3;
            }
            textView0.setVisibility(0);
            return;
        }
        TextView textView4 = this.g;
        if(textView4 == null) {
            A.throwUninitializedPropertyAccessException("comment");
        }
        else {
            textView0 = textView4;
        }
        textView0.setVisibility(8);
    }

    public final void setDecimalFormat(DecimalFormat decimalFormat0) {
        A.checkNotNullParameter(decimalFormat0, "<set-?>");
        this.b = decimalFormat0;
    }

    public void setExtraInfo(Article article0) {
        A.checkNotNullParameter(article0, "item");
        u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
        String s = K.formatArticleList(K.parse(article0.getRegDateTime()));
        A.checkNotNullExpressionValue(s, "formatArticleList(...)");
        u0.addText$default(u00, s, true, null, 4, null);
        TextView textView0 = null;
        if(article0.isNewArticle()) {
            u0.addNewBadge$default(u00, true, 0, 2, null);
        }
        Spanned spanned0 = z.getTemplateMessage(this.getContext(), Z0.ArticleView_read_count, new String[]{this.b.format(article0.getViewCount())});
        A.checkNotNullExpressionValue(spanned0, "getTemplateMessage(...)");
        u0.addText$default(u00, spanned0, false, null, 6, null);
        TextView textView1 = this.f;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("extraInfo");
            textView1 = null;
        }
        textView1.setText(u00.build());
        String s1 = article0.isAnonymous() || this.i ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : z.replaceSpaceToNoBlockSpace((z.isEmpty(article0.getUsername()) ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : article0.getUsername()));
        TextView textView2 = this.e;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("nickname");
            textView2 = null;
        }
        textView2.setText((s1 == null ? null : U.fromHtml$default(s1, null, 1, null)));
        TextView textView3 = this.e;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("nickname");
        }
        else {
            textView0 = textView3;
        }
        textView0.requestLayout();
    }

    public void setMoreInfoView(Article article0) {
    }

    public final void setOnArticleClickListener(y9.a a0) {
        this.c = a0;
    }

    private final void setTitle(Article article0) {
        boolean z = article0.getMustreadnoti();
        ImageSpan imageSpan0 = new ImageSpan(this.getContext(), (z ? S0.badge_noti_must : S0.badge_noti), 2);
        String s = this.getContext().getString((z ? Z0.ArticleListFragment_icon_must_read_notice : Z0.ArticleListFragment_icon_notice));
        A.checkNotNullExpressionValue(s, "getString(...)");
        SpannableString spannableString0 = this.a(article0, s);
        spannableString0.setSpan(imageSpan0, 0, s.length(), 33);
        this.c(spannableString0);
        TextView textView0 = this.d;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("title");
            textView0 = null;
        }
        textView0.setText(spannableString0);
    }
}

