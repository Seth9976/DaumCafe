package F9;

import Ib.k2;
import Pb.d;
import Qb.m;
import android.content.Context;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.emoticon.model.EmoticonViewParam;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;
import w9.a;

public final class e extends LinearLayout implements a {
    public static final int $stable = 8;
    public final k2 b;
    public String c;
    public boolean d;

    public e(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        k2 k20 = k2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(k20, "inflate(...)");
        this.b = k20;
        this.c = "";
        this.d = true;
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    public final void a(boolean z, boolean z1, boolean z2) {
        ViewKt.setVisibleOrGone(this.b.emoticonView, z);
        ViewKt.setVisibleOrGone(this.b.thumbnailImage, z1);
        ViewKt.setVisibleOrGone(this.b.playImage, z2);
    }

    @Override  // w9.a
    public void bind(Object object0, View.OnClickListener view$OnClickListener0) {
        this.bind(((Article)object0), view$OnClickListener0);
    }

    public void bind(Article article0, View.OnClickListener view$OnClickListener0) {
        Spanned spanned1;
        Spanned spanned0;
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        boolean z = ArticleState.isBlocked(article0.getBbsdepth());
        List list0 = article0.getComment();
        A.checkNotNull(list0);
        Comment comment0 = (Comment)list0.get(0);
        Addfile addfiles$Addfile0 = comment0.getAttachedItem();
        k2 k20 = this.b;
        if(z) {
            if(ArticleState.isBlind(article0.getBbsdepth())) {
                k20.contentText.setText(Z0.SearchContent_text_article_blind_comment);
            }
            else {
                k20.contentText.setText(Z0.SearchContent_text_article_nope_comment);
            }
            int v1 = this.getContext().getColor(Q0.type_3);
            k20.contentText.setTextColor(v1);
        }
        else {
            if(addfiles$Addfile0 != null) {
                boolean z1 = comment0.hasEmoticon();
                boolean z2 = comment0.hasSticker();
                boolean z3 = comment0.hasImage();
                boolean z4 = comment0.hasMovie();
                String s = c.convertImageSize(addfiles$Addfile0.getDownurl(), new g(150, 150).stillImage());
                if(z3 && z2 && z1) {
                    k20.emoticonView.setImageResource(S0.emoticon_loading);
                    EmoticonViewParam emoticonViewParam0 = d.urlToParam(comment0.getFileKey());
                    k20.emoticonView.loadEmoticon(emoticonViewParam0, null);
                    this.a(true, false, false);
                }
                else if(z.isNotEmpty(s)) {
                    if(z3 && z2 && !z1 || z3 && !z2 && !z1) {
                        A.checkNotNullExpressionValue(k20.thumbnailImage, "thumbnailImage");
                        Qb.z z6 = Qb.z.Companion.getArticleThumbnail();
                        m.loadBitmap$default(k20.thumbnailImage, s, z6, null, null, 12, null);
                        this.a(false, true, false);
                    }
                    else if(!z3 && z4) {
                        A.checkNotNullExpressionValue(k20.thumbnailImage, "thumbnailImage");
                        Qb.z z5 = Qb.z.Companion.getArticleThumbnail();
                        m.loadBitmap$default(k20.thumbnailImage, s, z5, null, null, 12, null);
                        this.a(false, true, true);
                    }
                }
            }
            TextView textView0 = k20.contentText;
            String s1 = "";
            if(comment0.getContent().length() > 0) {
                spanned0 = U.fromHtml(comment0.getContent(), new F9.d(0));
            }
            else {
                Addfile addfiles$Addfile1 = comment0.getAttachedItem();
                if(addfiles$Addfile1 == null) {
                    spanned0 = "";
                }
                else if(addfiles$Addfile1.isEmoticon()) {
                    spanned0 = this.getContext().getString(Z0.SearchContent_text_attach_only_emoticon);
                    A.checkNotNullExpressionValue(spanned0, "getString(...)");
                }
                else if(!addfiles$Addfile1.isImage() && !addfiles$Addfile1.isSticker()) {
                    spanned0 = "";
                }
                else {
                    spanned0 = this.getContext().getString(Z0.SearchContent_text_attach_only_image);
                    A.checkNotNullExpressionValue(spanned0, "getString(...)");
                }
            }
            textView0.setText(spanned0);
            Context context0 = this.getContext();
            int v = comment0.getContent().length() <= 0 ? Q0.type_2 : Q0.type_1;
            k20.contentText.setTextColor(context0.getColor(v));
            TextView textView1 = k20.nickNameText;
            String s2 = comment0.username;
            if(s2 != null) {
                s1 = s2;
            }
            String s3 = article0.getSearchQuery();
            A.checkNotNull(s3);
            if(s1.length() > 0) {
                spanned1 = U.fromHtml$default(U.setBold(s1, s3), null, 1, null);
            }
            else {
                spanned1 = this.getContext().getString(Z0.ArticleItem_text_anonymous);
                A.checkNotNullExpressionValue(spanned1, "getString(...)");
            }
            textView1.setText(spanned1);
            u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
            String s4 = K.formatArticleList(K.parse(comment0.regDateTime));
            A.checkNotNullExpressionValue(s4, "formatArticleList(...)");
            Pair pair0 = u0.addText$default(u00, s4, true, null, 4, null).buildWithContentDescription();
            k20.extraInfoText.setText(((CharSequence)pair0.getFirst()));
            k20.extraInfoText.setContentDescription(((CharSequence)pair0.getSecond()));
            String s5 = article0.getPlainTextOfName();
            k20.originalText.setText(s5);
            String s6 = this.getContext().getString(Z0.acc_original, new Object[]{s5});
            k20.originalText.setContentDescription(s6);
        }
        ViewKt.setVisibleOrGone(k20.attachLayout, !z && addfiles$Addfile0 != null);
        ViewKt.setVisibleOrGone(k20.nickNameText, !z);
        ViewKt.setVisibleOrGone(k20.extraInfoText, !z);
        ViewKt.setVisibleOrGone(k20.originalText, !z);
        k20.nickNameText.requestLayout();
        this.setOnClickListener(view$OnClickListener0);
        j.applyAccessibilityInfo$default(this, G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
    }

    public final String getSearchCondition() {
        return this.c;
    }

    public final boolean isBoardComment() {
        return this.d;
    }

    public final void setBoardComment(boolean z) {
        this.d = z;
    }

    public final void setSearchCondition(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.c = s;
    }
}

