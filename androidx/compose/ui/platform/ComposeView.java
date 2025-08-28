package androidx.compose.ui.platform;

import U7.p;
import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0017¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u001B\u0010\u0012\u001A\u00020\n2\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u001C\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00148\u0014@RX\u0094\u000E¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001A\u0010\u001B\u001A\u0004\b\u0018\u0010\u0019¨\u0006\u001D"}, d2 = {"Landroidx/compose/ui/platform/ComposeView;", "Landroidx/compose/ui/platform/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "Content", "(Landroidx/compose/runtime/o;I)V", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "Lkotlin/Function0;", "content", "setContent", "(LU7/p;)V", "", "<set-?>", "k", "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "getShouldCreateCompositionOnAttachedToWindow$annotations", "()V", "shouldCreateCompositionOnAttachedToWindow", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ComposeView extends a {
    public static final int $stable = 8;
    public final D0 j;
    public boolean k;

    public ComposeView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public ComposeView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public ComposeView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(null, null, 2, null);
    }

    public ComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x190BF45A);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            p p0 = (p)this.j.getValue();
            if(p0 == null) {
                ((androidx.compose.runtime.s)o1).startReplaceGroup(358373017);
            }
            else {
                ((androidx.compose.runtime.s)o1).startReplaceGroup(150107752);
                p0.invoke(((androidx.compose.runtime.s)o1), 0);
            }
            ((androidx.compose.runtime.s)o1).endReplaceGroup();
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;
                final ComposeView $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = composeView0;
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

    @Override  // android.view.ViewGroup
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override  // androidx.compose.ui.platform.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.k;
    }

    public static void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    public final void setContent(p p0) {
        this.k = true;
        this.j.setValue(p0);
        if(this.isAttachedToWindow()) {
            this.createComposition();
        }
    }
}

