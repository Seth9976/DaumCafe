package androidx.compose.ui.window;

import U7.p;
import android.content.Context;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.platform.a;
import com.google.common.base.z;
import kotlin.L;

public final class DialogLayout extends a implements j {
    public final Window j;
    public final D0 k;
    public boolean l;
    public boolean m;

    public DialogLayout(Context context0, Window window0) {
        super(context0, null, 0, 6, null);
        this.j = window0;
        this.k = S1.mutableStateOf$default(g.INSTANCE.getLambda-1$ui_release(), null, 2, null);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x6770D814);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z = !z.A(((p)this.k.getValue()), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;
                final DialogLayout $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = dialogLayout0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Content(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    @Override  // androidx.compose.ui.platform.a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.m;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.l;
    }

    @Override  // androidx.compose.ui.window.j
    public Window getWindow() {
        return this.j;
    }

    @Override  // androidx.compose.ui.platform.a
    public void internalOnLayout$ui_release(boolean z, int v, int v1, int v2, int v3) {
        super.internalOnLayout$ui_release(z, v, v1, v2, v3);
        if(!this.l) {
            View view0 = this.getChildAt(0);
            if(view0 == null) {
                return;
            }
            this.getWindow().setLayout(view0.getMeasuredWidth(), view0.getMeasuredHeight());
        }
    }

    @Override  // androidx.compose.ui.platform.a
    public void internalOnMeasure$ui_release(int v, int v1) {
        if(this.l) {
            super.internalOnMeasure$ui_release(v, v1);
            return;
        }
        float f = this.getContext().getResources().getDisplayMetrics().density;
        int v2 = View.MeasureSpec.makeMeasureSpec(Math.round(((float)this.getContext().getResources().getConfiguration().screenWidthDp) * f), 0x80000000);
        float f1 = this.getContext().getResources().getDisplayMetrics().density;
        super.internalOnMeasure$ui_release(v2, View.MeasureSpec.makeMeasureSpec(Math.round(((float)this.getContext().getResources().getConfiguration().screenHeightDp) * f1), 0x80000000));
    }

    public final void setContent(v v0, p p0) {
        this.setParentCompositionContext(v0);
        this.k.setValue(p0);
        this.m = true;
        this.createComposition();
    }

    public final void setUsePlatformDefaultWidth(boolean z) {
        this.l = z;
    }
}

