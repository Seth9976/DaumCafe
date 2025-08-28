package androidx.compose.ui.scrollcapture;

import U7.l;
import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.semantics.t;
import g0.u;
import g0.y;
import java.util.function.Consumer;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.W;

public final class ScrollCapture implements a {
    public static final int $stable;
    public final D0 a;

    public ScrollCapture() {
        super();
        this.a = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public final boolean getScrollCaptureInProgress() {
        return ((Boolean)this.a.getValue()).booleanValue();
    }

    public final void onScrollCaptureSearch(View view0, t t0, m m0, Consumer consumer0) {
        e e0 = new e(new f[16], 0);
        g.a(t0.getUnmergedRootSemanticsNode(), 0, new l() {
            {
                super(1, object0, e.class, "add", "add(Ljava/lang/Object;)Z", 8);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((f)object0));
                return L.INSTANCE;
            }

            public final void invoke(f f0) {
                ((e)this.receiver).add(f0);
            }
        });
        e0.sortWith(M7.e.compareBy(new l[]{androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2.INSTANCE, androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3.INSTANCE}));
        Object object0 = e0.isEmpty() ? null : e0.getContent()[e0.getSize() - 1];
        if(((f)object0) == null) {
            return;
        }
        ComposeScrollCaptureCallback composeScrollCaptureCallback0 = new ComposeScrollCaptureCallback(((f)object0).getNode(), ((f)object0).getViewportBoundsInWindow(), W.CoroutineScope(m0), this);
        O.l l0 = O.boundsInRoot(((f)object0).getCoordinates());
        long v = ((f)object0).getViewportBoundsInWindow().getTopLeft-nOcc-ac();
        ScrollCaptureTarget scrollCaptureTarget0 = T1.a.k(view0, k1.toAndroidRect(y.roundToIntRect(l0)), new Point(u.getX-impl(v), u.getY-impl(v)), composeScrollCaptureCallback0);
        T1.a.w(scrollCaptureTarget0, k1.toAndroidRect(((f)object0).getViewportBoundsInWindow()));
        consumer0.accept(scrollCaptureTarget0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000F\n\u0002\b\u0003\u0010\u0005\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/scrollcapture/f;", "it", "", "invoke", "(Landroidx/compose/ui/scrollcapture/f;)Ljava/lang/Comparable;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2 extends Lambda implements l {
            public static final androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2 INSTANCE;

            static {
                androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2.INSTANCE = new androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2();
            }

            public androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2() {
                super(1);
            }

            public final Comparable invoke(f f0) {
                return f0.getDepth();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((f)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000F\n\u0002\b\u0003\u0010\u0005\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/scrollcapture/f;", "it", "", "invoke", "(Landroidx/compose/ui/scrollcapture/f;)Ljava/lang/Comparable;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3 extends Lambda implements l {
            public static final androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3 INSTANCE;

            static {
                androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3.INSTANCE = new androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3();
            }

            public androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3() {
                super(1);
            }

            public final Comparable invoke(f f0) {
                return f0.getViewportBoundsInWindow().getHeight();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((f)object0));
            }
        }

    }

    @Override  // androidx.compose.ui.scrollcapture.a
    public void onSessionEnded() {
        this.a.setValue(Boolean.FALSE);
    }

    @Override  // androidx.compose.ui.scrollcapture.a
    public void onSessionStarted() {
        this.a.setValue(Boolean.TRUE);
    }
}

