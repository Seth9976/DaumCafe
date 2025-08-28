package l9;

import Ac.c;
import Bb.h;
import Qb.m;
import android.content.Context;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.g1;
import java.text.DecimalFormat;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.read.a;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.a0;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;

public class e extends LinearLayout implements a {
    public static final int $stable = 8;
    public y9.a b;
    public DecimalFormat c;
    public final ImageView d;
    public final ImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public Article k;
    public final boolean l;
    public boolean m;
    public final h n;

    public e(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.c = new DecimalFormat("#,###,###");
        this.n = new h(this, 29);
        View.inflate(this.getContext(), this.getItemViewLayout(), this);
        this.setLayoutParams(new g1(-1, -2));
        View view0 = this.findViewById(T0.item_article_text_nickname);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.setNickname(((TextView)view0));
        View view1 = this.findViewById(T0.item_article_text_extra_info);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.setExtraInfo(((TextView)view1));
        View view2 = this.findViewById(T0.item_article_text_attach_info);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.setAttachInfo(((TextView)view2));
        View view3 = this.findViewById(T0.item_article_commentbutton);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.setComment(((TextView)view3));
        View view4 = this.findViewById(T0.item_article_text_title);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.setTitle(((TextView)view4));
        this.getTitle().setTextSize(((float)SettingManager.getArticleTitleFontSizeSP()));
        View view5 = this.findViewById(T0.item_article_image);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.e = (ImageView)view5;
        View view6 = this.findViewById(T0.item_article_img_reply);
        A.checkNotNullExpressionValue(view6, "findViewById(...)");
        this.d = (ImageView)view6;
        ViewKt.onClick$default(this, 0L, 0, false, false, true, new d(this, 0), 15, null);
        ViewKt.onClick$default(this.getComment(), 0L, 0, false, false, true, new d(this, 1), 15, null);
        this.l = SettingManager.isAllowPreviewSetting();
    }

    public void bind(Article article0) {
        A.checkNotNullParameter(article0, "item");
        this.k = article0;
        this.setBackground(article0);
        this.setReply(article0);
        this.setImage(article0);
        this.setTitle(article0);
        this.setExtraInfo(article0);
        this.setAttachInfo(article0);
        this.setComment(article0);
    }

    public final Article getArticle() {
        return this.k;
    }

    public final TextView getAttachInfo() {
        TextView textView0 = this.i;
        if(textView0 != null) {
            return textView0;
        }
        A.throwUninitializedPropertyAccessException("attachInfo");
        return null;
    }

    public final TextView getComment() {
        TextView textView0 = this.j;
        if(textView0 != null) {
            return textView0;
        }
        A.throwUninitializedPropertyAccessException("comment");
        return null;
    }

    public final DecimalFormat getDecimalFormat() {
        return this.c;
    }

    public final TextView getExtraInfo() {
        TextView textView0 = this.h;
        if(textView0 != null) {
            return textView0;
        }
        A.throwUninitializedPropertyAccessException("extraInfo");
        return null;
    }

    public int getItemViewLayout() {
        return V0.item_article_general_board;
    }

    public final TextView getNickname() {
        TextView textView0 = this.g;
        if(textView0 != null) {
            return textView0;
        }
        A.throwUninitializedPropertyAccessException("nickname");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public View getReadStateComment() {
        return this.getComment();
    }

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.read.a
    public i getReadStateViewTarget() {
        return new i(this.getTitle(), new c(this, 24));
    }

    public final TextView getTitle() {
        TextView textView0 = this.f;
        if(textView0 != null) {
            return textView0;
        }
        A.throwUninitializedPropertyAccessException("title");
        return null;
    }

    public final void setArticle(Article article0) {
        this.k = article0;
    }

    private final void setAttachInfo(Article article0) {
        TextView textView0 = this.getAttachInfo();
        a0.INSTANCE.setAttachInfoText(textView0, article0);
    }

    public final void setAttachInfo(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.i = textView0;
    }

    private final void setBackground(Article article0) {
        if(article0.isMine()) {
            this.setBackgroundResource(S0.ripple_item_bgmyitem);
            return;
        }
        this.setBackgroundResource(S0.ripple_item_btnwhite);
    }

    public final void setBoardInfo(boolean z) {
        this.m = z;
    }

    private final void setComment(Article article0) {
        int v = article0.getCommentCount();
        if(v > 0) {
            this.getComment().setText(String.valueOf(v));
            j.setContentDescriptionWith(this.getComment(), Z0.acc_comment_count_info, new Object[]{String.valueOf(v)});
            this.getComment().setVisibility(0);
            return;
        }
        this.getComment().setVisibility(8);
    }

    public final void setComment(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.j = textView0;
    }

    public final void setDecimalFormat(DecimalFormat decimalFormat0) {
        A.checkNotNullParameter(decimalFormat0, "<set-?>");
        this.c = decimalFormat0;
    }

    private final void setExtraInfo(Article article0) {
        u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
        Date date0 = K.parse(article0.getRegDateTime());
        String s = K.formatArticleList(date0);
        A.checkNotNullExpressionValue(s, "formatArticleList(...)");
        String s1 = K.defaultTimelineDate(date0);
        A.checkNotNullExpressionValue(s1, "defaultTimelineDate(...)");
        u00.addText(s, true, s1);
        Spanned spanned0 = null;
        if(article0.isNewArticle()) {
            u0.addNewBadge$default(u00, true, 0, 2, null);
        }
        Spanned spanned1 = z.getTemplateMessage(this.getContext(), Z0.ArticleView_read_count, new String[]{this.c.format(article0.getViewCount())});
        A.checkNotNullExpressionValue(spanned1, "getTemplateMessage(...)");
        u0.addText$default(u00, spanned1, false, null, 6, null);
        Pair pair0 = u00.buildWithContentDescription();
        this.getExtraInfo().setText(((CharSequence)pair0.getFirst()));
        this.getExtraInfo().setContentDescription(((CharSequence)pair0.getSecond()));
        String s2 = article0.isAnonymous() || this.m ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : z.replaceSpaceToNoBlockSpace((z.isEmpty(article0.getUsername()) ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : article0.getUsername()));
        TextView textView0 = this.getNickname();
        if(s2 != null) {
            spanned0 = U.fromHtml$default(s2, null, 1, null);
        }
        textView0.setText(spanned0);
        this.getNickname().requestLayout();
    }

    public final void setExtraInfo(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.h = textView0;
    }

    private final void setImage(Article article0) {
        ImageView imageView7;
        ImageView imageView4;
        ImageView imageView0 = null;
        if(!this.l) {
            ImageView imageView1 = this.e;
            if(imageView1 == null) {
                A.throwUninitializedPropertyAccessException("image");
            }
            else {
                imageView0 = imageView1;
            }
            imageView0.setVisibility(8);
            return;
        }
        Addfile addfiles$Addfile0 = article0.getAddFileAt(0);
        if(addfiles$Addfile0 != null) {
            String s = addfiles$Addfile0.getDownurl();
            if(s != null && s.length() > 0) {
                ImageView imageView2 = this.e;
                if(imageView2 == null) {
                    A.throwUninitializedPropertyAccessException("image");
                    imageView2 = null;
                }
                imageView2.setVisibility(0);
                Addfile addfiles$Addfile1 = article0.getAddFileAt(0);
                A.checkNotNull(addfiles$Addfile1);
                String s1 = net.daum.android.cafe.image.c.convertImageSize(addfiles$Addfile1.getDownurl(), new g(150, 150).stillImage());
                ImageView imageView3 = this.e;
                if(imageView3 == null) {
                    A.throwUninitializedPropertyAccessException("image");
                    imageView4 = null;
                }
                else {
                    imageView4 = imageView3;
                }
                m.loadBitmap$default(imageView4, s1, Qb.z.Companion.getArticleThumbnail(), null, null, 12, null);
                return;
            }
        }
        if(z.isNotEmpty(article0.getImgurl())) {
            ImageView imageView5 = this.e;
            if(imageView5 == null) {
                A.throwUninitializedPropertyAccessException("image");
                imageView5 = null;
            }
            imageView5.setVisibility(0);
            String s2 = net.daum.android.cafe.image.c.convertImageSize(article0.getImgurl(), new g(150, 150).stillImage());
            ImageView imageView6 = this.e;
            if(imageView6 == null) {
                A.throwUninitializedPropertyAccessException("image");
                imageView7 = null;
            }
            else {
                imageView7 = imageView6;
            }
            m.loadBitmap$default(imageView7, s2, Qb.z.Companion.getArticleThumbnail(), null, null, 12, null);
            return;
        }
        ImageView imageView8 = this.e;
        if(imageView8 == null) {
            A.throwUninitializedPropertyAccessException("image");
        }
        else {
            imageView0 = imageView8;
        }
        imageView0.setVisibility(8);
    }

    public final void setNickname(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.g = textView0;
    }

    public final void setOnArticleClickListener(y9.a a0) {
        this.b = a0;
    }

    private final void setReply(Article article0) {
        ImageView imageView0 = this.d;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("replyImg");
            imageView0 = null;
        }
        imageView0.setVisibility((article0.getParid() <= 0 ? 8 : 0));
    }

    private final void setTitle(Article article0) {
        TextView textView0 = this.getTitle();
        Context context0 = this.getContext();
        textView0.setText(vb.d.INSTANCE.getSpannedArticleTitle(context0, article0));
    }

    public final void setTitle(TextView textView0) {
        A.checkNotNullParameter(textView0, "<set-?>");
        this.f = textView0;
    }
}

