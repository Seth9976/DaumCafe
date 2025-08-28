package F9;

import Ib.l2;
import Qb.m;
import Qb.z;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import w9.a;

public final class f extends LinearLayout implements a {
    public static final int $stable = 8;
    public final l2 b;
    public String c;

    public f(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        l2 l20 = l2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(l20, "inflate(...)");
        this.b = l20;
        this.c = "";
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override  // w9.a
    public void bind(Object object0, View.OnClickListener view$OnClickListener0) {
        this.bind(((Article)object0), view$OnClickListener0);
    }

    public void bind(Article article0, View.OnClickListener view$OnClickListener0) {
        Spanned spanned1;
        String s5;
        Spanned spanned0;
        boolean z2;
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        boolean z = ArticleState.isBlocked(article0.getBbsdepth());
        Addfile addfiles$Addfile0 = article0.getAttachedItem();
        boolean z1 = false;
        if(addfiles$Addfile0 == null) {
            z2 = false;
        }
        else {
            String s = addfiles$Addfile0.getDownurl();
            A.checkNotNullExpressionValue(s, "getDownurl(...)");
            if(s.length() > 0) {
                Addfiles addfiles0 = article0.getAddfiles();
                z2 = addfiles0 == null || !addfiles0.isHasImage() ? false : true;
            }
            else {
                z2 = false;
            }
        }
        l2 l20 = this.b;
        if(!z) {
            if(z2) {
                A.checkNotNull(addfiles$Addfile0);
                String s1 = c.convertImageSize(addfiles$Addfile0.getDownurl(), new g(150, 150).stillImage());
                A.checkNotNullExpressionValue(l20.thumbnailImage, "thumbnailImage");
                z z3 = z.Companion.getArticleThumbnail();
                m.loadBitmap$default(l20.thumbnailImage, s1, z3, null, null, 12, null);
            }
            TextView textView0 = l20.titleText;
            String s2 = U.fromHtml$default(article0.getName(), null, 1, null).toString();
            if(A.areEqual("content", this.c)) {
                String s3 = article0.getSearchQuery();
                A.checkNotNull(s3);
                spanned0 = U.fromHtml$default(U.setBold(s2, s3), null, 1, null);
            }
            else {
                spanned0 = new SpannedString(s2);
            }
            textView0.setText(spanned0);
            float f = (float)SettingManager.getArticleTitleFontSizeSP();
            l20.titleText.setTextSize(f);
            TextView textView1 = l20.nickNameText;
            if(A.areEqual("nick", this.c)) {
                String s4 = article0.getSearchQuery();
                A.checkNotNull(s4);
                s5 = U.setBold(article0.getUsername(), s4);
            }
            else {
                s5 = article0.getUsername();
            }
            if(s5.length() > 0) {
                spanned1 = U.fromHtml$default(s5, null, 1, null);
            }
            else {
                spanned1 = this.getResources().getString(Z0.ArticleItem_text_anonymous);
                A.checkNotNullExpressionValue(spanned1, "getString(...)");
            }
            textView1.setText(spanned1);
            u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
            String s6 = K.formatArticleList(K.parse(article0.getRegDateTime()));
            A.checkNotNullExpressionValue(s6, "formatArticleList(...)");
            u0 u01 = u0.addText$default(u00, s6, true, null, 4, null);
            Spanned spanned2 = net.daum.android.cafe.util.z.getTemplateMessage(this.getContext(), Z0.ArticleView_read_count, new String[]{x.getFormattedCount(article0.getViewCount())});
            A.checkNotNullExpressionValue(spanned2, "getTemplateMessage(...)");
            SpannableStringBuilder spannableStringBuilder0 = u0.addText$default(u01, spanned2, false, null, 6, null).build();
            l20.extraInfoText.setText(spannableStringBuilder0);
            l20.commentButton.setText(String.valueOf(article0.getCommentCount()));
        }
        else if(ArticleState.isBlind(article0.getBbsdepth())) {
            l20.titleText.setText(Z0.SearchContent_text_article_blind);
        }
        else {
            l20.titleText.setText(Z0.SearchContent_text_article_nope);
        }
        ViewKt.setVisibleOrGone(l20.thumbnailImage, !z && z2);
        l20.titleText.setEnabled(!z);
        ViewKt.setVisibleOrGone(l20.nickNameText, !z);
        ViewKt.setVisibleOrGone(l20.extraInfoText, !z);
        TextView textView2 = l20.commentButton;
        if(!z && article0.getCommentCount() > 0) {
            z1 = true;
        }
        ViewKt.setVisibleOrGone(textView2, z1);
        l20.nickNameText.requestLayout();
        this.setOnClickListener(view$OnClickListener0);
        l20.commentButton.setOnClickListener(view$OnClickListener0);
    }

    public final String getSearchCondition() {
        return this.c;
    }

    public final void setSearchCondition(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.c = s;
    }
}

