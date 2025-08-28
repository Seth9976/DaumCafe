package net.daum.android.cafe.v5.presentation.base;

import android.view.View;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public abstract class d extends z1 {
    public static final int $stable = 8;
    public final ComposeView b;

    public d(ComposeView composeView0) {
        A.checkNotNullParameter(composeView0, "composeView");
        super(composeView0);
        this.b = composeView0;
    }

    public abstract void ComposeView(Object arg1, int arg2, o arg3, int arg4);

    public final void bind(Object object0, int v) {
        a a0 = b.composableLambdaInstance(0xD83DCF6A, true, new c(this, object0, v, 0));
        this.b.setContent(a0);
        View view0 = this.b.getChildAt(0);
        if(view0 != null) {
            view0.requestLayout();
        }
    }

    public static void bind$default(d d0, Object object0, int v, int v1, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bind");
        }
        if((v1 & 2) != 0) {
            v = 0;
        }
        d0.bind(object0, v);
    }

    public final ComposeView getComposeView() {
        return this.b;
    }
}

