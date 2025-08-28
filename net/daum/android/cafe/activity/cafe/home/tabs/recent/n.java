package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import D9.i;
import android.content.Context;
import android.text.Spanned;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z0;
import vb.d;
import w9.a;

public final class n extends LinearLayout implements a {
    public static final int $stable = 8;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;

    public n(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        View.inflate(context0, V0.group_notice_article, this);
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        View view0 = this.findViewById(T0.item_article_notice_icon);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.b = (ImageView)view0;
        View view1 = this.findViewById(T0.item_article_notice_has_new);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.c = (ImageView)view1;
        View view2 = this.findViewById(T0.group_notice_article_title);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.d = (TextView)view2;
        View view3 = this.findViewById(T0.group_notice_article_image_indicator);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.e = (ImageView)view3;
    }

    @Override  // w9.a
    public void bind(Object object0, View.OnClickListener view$OnClickListener0) {
        this.bind(((Article)object0), view$OnClickListener0);
    }

    public void bind(Article article0, View.OnClickListener view$OnClickListener0) {
        this.setOnClickListener(new i(1, view$OnClickListener0));
        if(article0 != null) {
            this.setIcon(article0);
            this.setTitle(article0);
            this.setNewArticle(article0);
        }
    }

    public final void setExpanded(boolean z) {
        this.e.setImageResource((z ? S0.ico_48_arrow_up : S0.ico_48_arrow_down));
        j.applyAccessibilityInfo$default(this, G.getOrCreateKotlinClass(Button.class), null, this.getContext().getString((z ? Z0.acc_fold : Z0.acc_unfold)), null, null, null, 58, null);
    }

    private final void setIcon(Article article0) {
        this.b.setImageResource((article0.getMustreadnoti() ? S0.badge_noti_must : S0.badge_noti));
    }

    private final void setNewArticle(Article article0) {
        TextView textView0 = this.d;
        ImageView imageView0 = this.c;
        if(article0.isNewArticle()) {
            imageView0.setVisibility(0);
            textView0.setPadding(0, 0, z0.dp2px(15), 0);
            return;
        }
        imageView0.setVisibility(8);
        textView0.setPadding(0, 0, 0, 0);
    }

    private final void setTitle(Article article0) {
        Context context0 = this.getContext();
        Spanned spanned0 = d.INSTANCE.getSpannedNoticeArticleTitle(context0, article0.getPlainTextOfName(), article0.getNameBold(), article0.getNameColor());
        this.d.setText(spanned0);
    }
}

