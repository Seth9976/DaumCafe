package net.daum.android.cafe.activity.cafe.articlelist.read;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;

public final class j implements View.OnAttachStateChangeListener {
    public final k b;

    public j(k k0) {
        super();
        this.b = k0;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        N0 n00 = k.access$collect(this.b);
        k.access$setJob$p(this.b, n00);
        view0.setTag(k.access$getJob$p(this.b));
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        A.checkNotNullParameter(view0, "v");
        k.access$cancel(this.b, view0);
        k.access$detachStateListener(this.b, view0);
        k.access$clear(this.b);
    }
}

