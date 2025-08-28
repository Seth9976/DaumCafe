package androidx.compose.ui.viewinterop;

import U7.l;
import android.view.ViewGroup.LayoutParams;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.LayoutNode;
import g0.c;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class AndroidViewHolder.layoutNode.1.5 implements n0 {
    public final AndroidViewHolder a;
    public final LayoutNode b;

    public AndroidViewHolder.layoutNode.1.5(AndroidViewHolder androidViewHolder0, LayoutNode layoutNode0) {
        super();
        this.a = androidViewHolder0;
        this.b = layoutNode0;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.a.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0);
        int v1 = AndroidViewHolder.access$obtainMeasureSpec(this.a, 0, v, viewGroup$LayoutParams0.width);
        this.a.measure(v1, 0);
        return this.a.getMeasuredHeight();
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.a.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0);
        int v1 = AndroidViewHolder.access$obtainMeasureSpec(this.a, 0, v, viewGroup$LayoutParams0.height);
        this.a.measure(0, v1);
        return this.a.getMeasuredWidth();
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        AndroidViewHolder androidViewHolder0 = this.a;
        if(androidViewHolder0.getChildCount() == 0) {
            return q0.layout$default(q00, c.getMinWidth-impl(v), c.getMinHeight-impl(v), null, androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1.INSTANCE, 4, null);
        }
        if(c.getMinWidth-impl(v) != 0) {
            androidViewHolder0.getChildAt(0).setMinimumWidth(c.getMinWidth-impl(v));
        }
        if(c.getMinHeight-impl(v) != 0) {
            androidViewHolder0.getChildAt(0).setMinimumHeight(c.getMinHeight-impl(v));
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = androidViewHolder0.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0);
        int v1 = AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder0, c.getMinWidth-impl(v), c.getMaxWidth-impl(v), viewGroup$LayoutParams0.width);
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = androidViewHolder0.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams1);
        androidViewHolder0.measure(v1, AndroidViewHolder.access$obtainMeasureSpec(androidViewHolder0, c.getMinHeight-impl(v), c.getMaxHeight-impl(v), viewGroup$LayoutParams1.height));
        return q0.layout$default(q00, androidViewHolder0.getMeasuredWidth(), androidViewHolder0.getMeasuredHeight(), null, new l(this.b) {
            final LayoutNode $layoutNode;
            final AndroidViewHolder $this_run;

            {
                this.$this_run = androidViewHolder0;
                this.$layoutNode = layoutNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                d.access$layoutAccordingTo(this.$this_run, this.$layoutNode);
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1 extends Lambda implements l {
            public static final androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1 INSTANCE;

            static {
                androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1.INSTANCE = new androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1();
            }

            public androidx.compose.ui.viewinterop.AndroidViewHolder.layoutNode.1.5.measure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.a.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0);
        int v1 = AndroidViewHolder.access$obtainMeasureSpec(this.a, 0, v, viewGroup$LayoutParams0.width);
        this.a.measure(v1, 0);
        return this.a.getMeasuredHeight();
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.a.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0);
        int v1 = AndroidViewHolder.access$obtainMeasureSpec(this.a, 0, v, viewGroup$LayoutParams0.height);
        this.a.measure(0, v1);
        return this.a.getMeasuredWidth();
    }
}

