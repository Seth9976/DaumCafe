package k9;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import db.o;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import xd.m;

public final class e implements View.OnClickListener {
    public final int b;
    public final g c;

    public e(g g0, int v) {
        this.b = v;
        this.c = g0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(view0, "view");
                this.c.onClickButtonNotice(view0);
                return;
            }
            case 1: {
                this.c.onClickButtonHeadings();
                return;
            }
            default: {
                g g0 = this.c;
                g0.getClass();
                t.click$default(Section.Companion.getSectionByBoard(g0.n), Page.article_list, Layer.board_sorting_option, null, null, null, 56, null);
                Context context0 = g0.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                TextView textView0 = null;
                m m0 = new m(context0, 0, 2, null).setTitle(Z0.SearchContent_title_select_sorttype);
                ArrayList arrayList0 = g0.j;
                TextView textView1 = g0.h;
                if(textView1 == null) {
                    A.throwUninitializedPropertyAccessException("sortTypeButton");
                }
                else {
                    textView0 = textView1;
                }
                Object object0 = textView0.getTag();
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
                db.m m1 = new db.m();
                m1.initialize(g0.getContext(), o.getBuilder());
                m1.setItem(arrayList0);
                m1.setSelectedPosition(((int)(((Integer)object0))));
                m0.setAdapter(m1, new f(g0, 1)).setCancelable(true).show();
            }
        }
    }
}

