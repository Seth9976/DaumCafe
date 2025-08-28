package androidx.compose.material3;

import U7.p;
import android.content.Context;
import android.os.Build.VERSION;
import android.view.Window;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.window.j;
import com.google.common.base.z;
import kotlin.L;
import kotlinx.coroutines.V;

public final class ModalBottomSheetDialogLayout extends a implements j {
    public final Window j;
    public final boolean k;
    public final U7.a l;
    public final Animatable m;
    public final V n;
    public final D0 o;
    public Object p;
    public boolean q;

    public ModalBottomSheetDialogLayout(Context context0, Window window0, boolean z, U7.a a0, Animatable animatable0, V v0) {
        super(context0, null, 0, 6, null);
        this.j = window0;
        this.k = z;
        this.l = a0;
        this.m = animatable0;
        this.n = v0;
        this.o = S1.mutableStateOf$default(Q.INSTANCE.getLambda-2$material3_release(), null, 2, null);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x225FDEDF);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z = !z.A(((p)this.o.getValue()), o1, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;
                final ModalBottomSheetDialogLayout $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = modalBottomSheetDialogLayout0;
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
        return this.q;
    }

    public final boolean getShouldDismissOnBackPress() {
        return this.k;
    }

    @Override  // androidx.compose.ui.window.j
    public Window getWindow() {
        return this.j;
    }

    @Override  // androidx.compose.ui.platform.a
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.k) {
            int v = Build.VERSION.SDK_INT;
            if(v >= 33) {
                if(this.p == null) {
                    this.p = v < 34 ? d1.createBackCallback(this.l) : com.kakao.sdk.auth.a.e(e1.createBackCallback(this.l, this.m, this.n));
                }
                d1.maybeRegisterBackCallback(this, this.p);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if(Build.VERSION.SDK_INT >= 33) {
            d1.maybeUnregisterBackCallback(this, this.p);
        }
        this.p = null;
    }

    public final void setContent(v v0, p p0) {
        this.setParentCompositionContext(v0);
        this.o.setValue(p0);
        this.q = true;
        this.createComposition();
    }
}

