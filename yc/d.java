package Yc;

import Ib.B;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.y0;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableRecommendName;

public final class d extends y0 {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final int VIEW_TYPE_DUPLICATE_ITEM = 0;
    public static final int VIEW_TYPE_RECOMMEND_ITEM = 2;
    public static final int VIEW_TYPE_RECOMMEND_TABLE_LABEL = 1;
    public final l c;

    static {
        d.Companion = new a(null);
        d.$stable = 8;
    }

    public d(l l0) {
        A.checkNotNullParameter(l0, "onSelectVisit");
        super(new b());
        this.c = l0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof c) {
            Object object0 = this.a(v);
            A.checkNotNullExpressionValue(object0, "getItem(...)");
            ((c)z10).bind(((OtableRecommendName)object0));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        B b0 = B.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(b0, "inflate(...)");
        return new c(this.c, b0);
    }
}

