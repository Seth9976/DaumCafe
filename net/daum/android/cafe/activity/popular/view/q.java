package net.daum.android.cafe.activity.popular.view;

import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.model.popular.PopularCardType;

public final class q implements Runnable {
    public final RecyclerView b;

    public q(RecyclerView recyclerView0) {
        super();
        this.b = recyclerView0;
    }

    @Override
    public final void run() {
        this.b.getRecycledViewPool().setMaxRecycledViews(PopularCardType.TYPE_ARTICLE.getViewType(), 5);
    }
}

