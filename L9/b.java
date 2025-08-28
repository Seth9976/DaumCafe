package l9;

import Ac.c;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z;

public final class b extends e {
    public static final int $stable = 8;
    public final TextView o;

    public b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        View view0 = this.findViewById(T0.item_article_text_boardname);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.o = (TextView)view0;
    }

    @Override  // l9.e
    public void bind(Article article0) {
        A.checkNotNullParameter(article0, "item");
        super.bind(article0);
        this.setMoreInfoView(article0);
    }

    @Override  // l9.e
    public int getItemViewLayout() {
        return V0.item_article_cafehome_general_board;
    }

    @Override  // l9.e
    public i getReadStateViewTarget() {
        return new i(this.getTitle(), new c(this, 23));
    }

    private final void setMoreInfoView(Article article0) {
        TextView textView0 = this.o;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("boardName");
            textView0 = null;
        }
        String s = z.replaceFullSpaceToHalfSpace(article0.getFldname());
        A.checkNotNullExpressionValue(s, "replaceFullSpaceToHalfSpace(...)");
        textView0.setText(U.fromHtml$default(s, null, 1, null));
    }
}

