package l9;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.g1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.setting.SettingManager;
import vb.d;
import y9.a;

public final class i extends LinearLayout {
    public static final int $stable = 8;
    public a b;
    public final TextView c;
    public Article d;

    public i(Context context0) {
        super(context0);
        f f0 = new f(this, 1);
        View.inflate(this.getContext(), this.getItemViewLayout(), this);
        this.setLayoutParams(new g1(-1, -2));
        View view0 = this.findViewById(T0.item_article_text_title);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        TextView textView0 = (TextView)view0;
        this.c = textView0;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("title");
            textView0 = null;
        }
        textView0.setTextSize(((float)SettingManager.getArticleTitleFontSizeSP()));
        this.setOnClickListener(f0);
    }

    public final void bind(Article article0) {
        if(article0 == null) {
            return;
        }
        this.d = article0;
        this.setBackground(article0);
        this.setTitle(article0);
    }

    private final int getItemViewLayout() {
        return V0.item_article_header_notice_general_board;
    }

    private final void setBackground(Article article0) {
        if(article0.isMine()) {
            this.setBackgroundResource(S0.ripple_item_bgmyitem);
            return;
        }
        this.setBackgroundResource(S0.ripple_item_btnwhite);
    }

    public final void setOnArticleClickListener(a a0) {
        this.b = a0;
    }

    private final void setTitle(Article article0) {
        boolean z = article0.getMustreadnoti();
        ImageSpan imageSpan0 = new ImageSpan(this.getContext(), (z ? S0.badge_noti_must : S0.badge_noti), 2);
        String s = this.getContext().getString((z ? Z0.ArticleListFragment_icon_must_read_notice : Z0.ArticleListFragment_icon_notice));
        A.checkNotNullExpressionValue(s, "getString(...)");
        Context context0 = this.getContext();
        SpannableString spannableString0 = new SpannableString(d.INSTANCE.getSpannedNoticeArticleTitle(context0, s + " " + article0.getPlainTextOfName(), article0.getNameBold(), article0.getNameColor()));
        spannableString0.setSpan(imageSpan0, 0, s.length(), 33);
        TextView textView0 = this.c;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("title");
            textView0 = null;
        }
        textView0.setText(spannableString0);
    }
}

