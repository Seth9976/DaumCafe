package l9;

import android.content.Context;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.Article;

public final class c extends k {
    public static final int $stable = 8;
    public TextView k;

    public c(Context context0) {
        super(context0);
    }

    @Override  // l9.k
    public final void b() {
        this.k = (TextView)this.findViewById(T0.item_article_text_type);
    }

    @Override  // l9.k
    public int getItemViewLayout() {
        return V0.item_article_cafehome_notice_general_board;
    }

    @Override  // l9.k
    public void setMoreInfoView(Article article0) {
        TextView textView0 = this.k;
        if(textView0 != null) {
            textView0.setText((article0 == null ? null : article0.getFldname()));
        }
    }
}

