package wb;

import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a;

public final class b {
    public static final int $stable = 8;
    public final e a;
    public final l b;
    public FrameLayout c;

    public b(e e0) {
        A.checkNotNullParameter(e0, "frameDetector");
        super();
        this.a = e0;
        this.b = n.lazy(new a(15));
    }

    public final PopupWindow a() {
        return (PopupWindow)this.b.getValue();
    }

    public final void dismiss() {
        this.a().dismiss();
        this.c = null;
    }

    public final void show(View view0, View view1) {
        A.checkNotNullParameter(view0, "target");
        A.checkNotNullParameter(view1, "content");
        if(this.c == null) {
            this.c = new FrameLayout(view1.getContext());
        }
        FrameLayout frameLayout0 = this.c;
        if(frameLayout0 != null) {
            frameLayout0.addView(view1);
        }
        this.a().setContentView(this.c);
        if(this.a().isShowing()) {
            return;
        }
        e e0 = this.a;
        if(e0.getHasValidFrame()) {
            this.a().setWidth(e0.getRight() - e0.getLeft());
            this.a().setHeight(e0.getKeyboardHeight());
            this.a().showAtLocation(view0, 0, e0.getLeft(), e0.getTop());
            return;
        }
        Point point0 = new Point();
        view0.getDisplay().getSize(point0);
        this.a().setWidth(point0.x);
        this.a().setHeight(e0.getKeyboardHeight());
        this.a().showAtLocation(view0, 0, e0.getLeft(), e0.getTop() - e0.getKeyboardHeight());
    }
}

