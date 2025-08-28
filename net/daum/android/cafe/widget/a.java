package net.daum.android.cafe.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;

public final class a extends k1 {
    public int a;
    public final NewArticleButton b;

    public a(NewArticleButton newArticleButton0) {
        this.b = newArticleButton0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        this.a = v;
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        if(this.a == 1) {
            this.b.setShowState((v1 > 0 ? State.HIDE : State.SHOW));
        }
    }
}

