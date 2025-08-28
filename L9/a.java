package l9;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleState;

public final class a extends FrameLayout {
    public static final int $stable = 8;
    public final TextView b;

    public a(Context context0) {
        A.checkNotNull(context0);
        super(context0);
        View.inflate(this.getContext(), this.getItemViewLayout(), this);
        View view0 = this.findViewById(T0.item_article_text_blind);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.b = (TextView)view0;
    }

    public final void bind(Article article0) {
        TextView textView0 = null;
        A.checkNotNullParameter(article0, "item");
        String s = article0.getBbsdepth();
        if(ArticleState.isBlocked(s)) {
            if(ArticleState.isBlind(s)) {
                TextView textView1 = this.b;
                if(textView1 == null) {
                    A.throwUninitializedPropertyAccessException("blindStateText");
                }
                else {
                    textView0 = textView1;
                }
                textView0.setText(Z0.SearchContent_text_article_blind);
                return;
            }
            if(ArticleState.isNope(s)) {
                TextView textView2 = this.b;
                if(textView2 == null) {
                    A.throwUninitializedPropertyAccessException("blindStateText");
                }
                else {
                    textView0 = textView2;
                }
                textView0.setText(Z0.ArticleListFragment_article_nope);
            }
        }
    }

    private final int getItemViewLayout() {
        return V0.item_article_blind;
    }
}

