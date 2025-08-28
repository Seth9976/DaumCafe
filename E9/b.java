package e9;

import Ac.c;
import Bb.h;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import l9.e;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.articlelist.read.i;
import net.daum.android.cafe.activity.cafe.articlelist.read.n;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.Article;
import vd.a;
import vd.f;

public final class b extends e implements f {
    public static final int $stable = 8;
    public final TextView o;
    public final RelativeLayout p;
    public final RelativeLayout q;
    public final RelativeLayout r;
    public final FrameLayout s;

    public b(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        h h0 = new h(this, 19);
        View view0 = this.findViewById(T0.item_article_text_boardname);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.o = (TextView)view0;
        View view1 = this.findViewById(T0.expandable_toggle_button);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        ImageView imageView0 = (ImageView)view1;
        View view2 = this.findViewById(T0.item_manage_article_layout_manage_siren);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.p = (RelativeLayout)view2;
        View view3 = this.findViewById(T0.item_manage_article_layout_manage_move);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.q = (RelativeLayout)view3;
        View view4 = this.findViewById(T0.item_manage_article_layout_manage_delete);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.r = (RelativeLayout)view4;
        View view5 = this.findViewById(T0.item_article_comment_layout);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.s = (FrameLayout)view5;
        this.setOnClickListener(h0);
        FrameLayout frameLayout0 = this.s;
        RelativeLayout relativeLayout0 = null;
        if(frameLayout0 == null) {
            A.throwUninitializedPropertyAccessException("commentLayout");
            frameLayout0 = null;
        }
        frameLayout0.setOnClickListener(h0);
        this.getComment().setClickable(false);
        RelativeLayout relativeLayout1 = this.p;
        if(relativeLayout1 == null) {
            A.throwUninitializedPropertyAccessException("sirenLayout");
            relativeLayout1 = null;
        }
        relativeLayout1.setOnClickListener(h0);
        RelativeLayout relativeLayout2 = this.q;
        if(relativeLayout2 == null) {
            A.throwUninitializedPropertyAccessException("moveLayout");
            relativeLayout2 = null;
        }
        relativeLayout2.setOnClickListener(h0);
        RelativeLayout relativeLayout3 = this.r;
        if(relativeLayout3 == null) {
            A.throwUninitializedPropertyAccessException("deleteLayout");
        }
        else {
            relativeLayout0 = relativeLayout3;
        }
        relativeLayout0.setOnClickListener(h0);
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((Article)object0), v);
    }

    public void bind(a a0, Article article0, int v) {
        if(article0 != null) {
            d9.a a1 = a0 instanceof d9.a ? ((d9.a)a0) : null;
            if(a1 != null) {
                n n0 = a1.getReadUnreadExecutorManager();
                if(n0 != null) {
                    n0.applyReadState(this.getReadStateViewTarget(), article0.getReadUnreadCheckable());
                    n0.applyLastIdState(this.getReadStateComment(), article0.getReadUnreadCheckable(), article0.getLatestCmtdataid());
                }
            }
            this.bind(article0);
            this.setBoardName(article0);
            this.setManageTag(article0);
        }
    }

    @Override  // l9.e
    public int getItemViewLayout() {
        return V0.item_manage_article;
    }

    @Override  // l9.e
    public i getReadStateViewTarget() {
        return new i(this.getTitle(), new c(this, 10));
    }

    private final void setBoardName(Article article0) {
        TextView textView0 = this.o;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("boardName");
            textView0 = null;
        }
        textView0.setText(U.fromHtml$default(article0.getFldname(), null, 1, null));
    }

    private final void setManageTag(Article article0) {
        this.setTag(article0);
        FrameLayout frameLayout0 = this.s;
        RelativeLayout relativeLayout0 = null;
        if(frameLayout0 == null) {
            A.throwUninitializedPropertyAccessException("commentLayout");
            frameLayout0 = null;
        }
        frameLayout0.setTag(article0);
        RelativeLayout relativeLayout1 = this.p;
        if(relativeLayout1 == null) {
            A.throwUninitializedPropertyAccessException("sirenLayout");
            relativeLayout1 = null;
        }
        relativeLayout1.setTag(article0);
        RelativeLayout relativeLayout2 = this.q;
        if(relativeLayout2 == null) {
            A.throwUninitializedPropertyAccessException("moveLayout");
            relativeLayout2 = null;
        }
        relativeLayout2.setTag(article0);
        RelativeLayout relativeLayout3 = this.r;
        if(relativeLayout3 == null) {
            A.throwUninitializedPropertyAccessException("deleteLayout");
        }
        else {
            relativeLayout0 = relativeLayout3;
        }
        relativeLayout0.setTag(article0);
    }
}

