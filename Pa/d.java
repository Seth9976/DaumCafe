package pa;

import Ib.E2;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import qa.i;
import qa.j;

public final class d extends z1 {
    public static final int $stable;
    public static final b Companion;
    public final E2 b;
    public final c c;

    static {
        d.Companion = new b(null);
        d.$stable = 8;
    }

    public d(E2 e20, c c0, s s0) {
        super(e20.getRoot());
        this.b = e20;
        this.c = c0;
        e20.categoryText.setAccessibilityHeading(true);
    }

    public final void bind(j j0) {
        A.checkNotNullParameter(j0, "page");
        E2 e20 = this.b;
        e20.categoryText.setText(j0.getCategory());
        int v = e20.popularItemLayout.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            i i0 = (i)s0.getOrNull(j0.getItemList(), v1);
            View view0 = e20.popularItemLayout.getChildAt(v1);
            A.checkNotNull(view0, "null cannot be cast to non-null type net.daum.android.cafe.activity.myfeed.subscribe.adapter.viewholder.PopularItemView");
            a a0 = (a)view0;
            ViewKt.setVisibleOrInVisible(a0, i0 != null);
            if(i0 != null) {
                a0.bind(i0);
                ViewKt.onClick$default(a0, 0L, 0, false, false, true, new Tc.d(this, 9, i0, j0), 15, null);
            }
        }
    }
}

