package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.A;

public final class c1 implements Runnable {
    public final int b;
    public final l1 c;
    public final f1 d;

    public c1(l1 l10, f1 f10, int v) {
        this.b = v;
        this.c = l10;
        this.d = f10;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            A.checkNotNullParameter(this.c, "this$0");
            A.checkNotNullParameter(this.d, "$operation");
            this.c.b.remove(this.d);
            this.c.c.remove(this.d);
            return;
        }
        l1 l10 = this.c;
        A.checkNotNullParameter(l10, "this$0");
        f1 f10 = this.d;
        A.checkNotNullParameter(f10, "$operation");
        if(l10.b.contains(f10)) {
            View view0 = f10.getFragment().mView;
            A.checkNotNullExpressionValue(view0, "operation.fragment.mView");
            f10.getFinalState().applyState(view0, l10.a);
        }
    }
}

