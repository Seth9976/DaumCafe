package pa;

import Ib.E2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.util.z0;

public final class b {
    public b(s s0) {
        super();
    }

    public final d create(ViewGroup viewGroup0, c c0, int v, boolean z) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(c0, "onClickListener");
        E2 e20 = E2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(e20, "inflate(...)");
        int v2 = viewGroup0.getContext().getResources().getDimensionPixelSize(R0.subscribe_popular_page_min_width);
        int v3 = z0.getScreenWidth();
        if(v2 < v3 / 2) {
            LinearLayout linearLayout0 = e20.getRoot();
            A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = linearLayout0.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            viewGroup$LayoutParams0.width = v3 / 2;
            linearLayout0.setLayoutParams(viewGroup$LayoutParams0);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            Context context0 = viewGroup0.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            a a0 = new a(context0, null, 0, 0, 14, null);
            a0.initViewBy(z);
            e20.popularItemLayout.addView(a0);
        }
        return new d(e20, c0, null);
    }
}

