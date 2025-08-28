package l9;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.u0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.UrlSpanRemoveLink;

public final class m extends k {
    public static final int $stable = 8;
    public final int k;
    public TextView l;
    public TextView m;

    public m(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.k = context0.getColor(Q0.type_2);
    }

    @Override  // l9.k
    public final SpannableString a(Article article0, String s) {
        A.checkNotNullParameter(article0, "item");
        A.checkNotNullParameter(s, "noticeType");
        return new SpannableString(U.fromHtml$default(j0.p(s, " ", article0.getName()), null, 1, null));
    }

    @Override  // l9.k
    public final void b() {
        View view0 = this.findViewById(T0.item_article_text_nickname);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.l = (TextView)view0;
        View view1 = this.findViewById(T0.item_article_commentbutton);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.m = (TextView)view1;
    }

    @Override  // l9.k
    public final void c(SpannableString spannableString0) {
        A.checkNotNullParameter(spannableString0, "spannableContent");
        for(Object object0: ((URLSpan[])spannableString0.getSpans(0, spannableString0.length(), URLSpan.class))) {
            int v = spannableString0.getSpanStart(((URLSpan)object0));
            int v1 = spannableString0.getSpanEnd(((URLSpan)object0));
            spannableString0.removeSpan(((URLSpan)object0));
            spannableString0.setSpan(new UrlSpanRemoveLink(((URLSpan)object0).getURL(), this.k), v, v1, 0);
        }
    }

    @Override  // l9.k
    public int getItemViewLayout() {
        return V0.item_article_notice_memo_board;
    }

    @Override  // l9.k
    public View getReadStateComment() {
        View view0 = this.m;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            return null;
        }
        return view0;
    }

    @Override  // l9.k
    public void setComment(Article article0) {
        A.checkNotNullParameter(article0, "item");
        TextView textView0 = this.m;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("comment");
            textView0 = null;
        }
        textView0.setText(String.valueOf(article0.getCommentCount()));
    }

    @Override  // l9.k
    public void setExtraInfo(Article article0) {
        A.checkNotNullParameter(article0, "item");
        u0 u00 = new u0(this.getContext(), S0.article_info_seperate_dot);
        TextView textView0 = null;
        String s = article0.isAnonymous() || this.i ? this.getResources().getString(Z0.ArticleItem_text_anonymous) : z.cutStringUpperCase2Byte(U.fromHtml$default(article0.getUsername(), null, 1, null).toString(), 18);
        A.checkNotNull(s);
        u0.addText$default(u00, s, false, null, 6, null);
        String s1 = K.formatArticleList(K.parse(article0.getRegDateTime()));
        A.checkNotNullExpressionValue(s1, "formatArticleList(...)");
        u0.addText$default(u00, s1, false, null, 6, null);
        if(article0.isNewArticle()) {
            u0.addNewBadge$default(u00, true, 0, 2, null);
        }
        TextView textView1 = this.l;
        if(textView1 == null) {
            A.throwUninitializedPropertyAccessException("nickname");
        }
        else {
            textView0 = textView1;
        }
        textView0.setText(u00.build());
    }
}

