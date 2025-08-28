package net.daum.android.cafe.activity.comment;

import android.view.View.OnLayoutChangeListener;
import android.view.View;
import io.reactivex.subjects.f;

public final class h implements View.OnLayoutChangeListener {
    public final f b;

    public h(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public final void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        this.b.onNext(v3);
    }
}

