package y3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import vd.g;
import x3.m;
import x3.q;
import z3.c;

public final class a implements g, q {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // vd.g
    public Object build(Context context0) {
        Object object0 = new za.a(context0);  // 初始化器: Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V
        View.inflate(((View)object0).getContext(), V0.item_edit_my_board, ((ViewGroup)object0));
        object0.b = (TextView)((View)object0).findViewById(T0.item_edit_my_board_text_title);
        object0.c = (TextView)((View)object0).findViewById(T0.item_edit_my_board_text_subtitle);
        return object0;
    }

    @Override  // x3.q
    public m[] createExtractors() {
        return this.b == 0 ? new m[]{new b()} : new m[]{new c()};
    }
}

