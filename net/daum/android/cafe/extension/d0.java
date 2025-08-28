package net.daum.android.cafe.extension;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.A;

public abstract class d0 {
    public static final RecyclerView getRecyclerView(ViewPager2 viewPager20) {
        A.checkNotNullParameter(viewPager20, "<this>");
        View view0 = ViewGroupKt.get(viewPager20, 0);
        A.checkNotNull(view0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView)view0;
    }
}

