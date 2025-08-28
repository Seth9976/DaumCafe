package net.daum.android.cafe.v5.presentation.screen.view;

import Fa.W;
import U7.p;
import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import ud.i;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001E\u0010\u0015\u001A\u00020\f2\u0011\u0010\u0016\u001A\r\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0012J\r\u0010\u0017\u001A\u00020\fH\u0017¢\u0006\u0002\u0010\u0018RA\u0010\u000E\u001A\r\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0002\b\r2\u0011\u0010\n\u001A\r\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0002\b\r8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafeComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "composable", "getComposable", "()Lkotlin/jvm/functions/Function2;", "setComposable", "(Lkotlin/jvm/functions/Function2;)V", "composable$delegate", "Landroidx/compose/runtime/MutableState;", "setContent", "content", "Content", "(Landroidx/compose/runtime/Composer;I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeComposeView extends a {
    public static final int $stable;
    public final D0 j;

    static {
        CafeComposeView.$stable = a.$stable;
    }

    public CafeComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(f.INSTANCE.getLambda$-276130041$app_prodRelease(), null, 2, null);
    }

    public CafeComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-1202100403);
        if((((v & 6) == 0 ? (((v & 8) == 0 ? ((androidx.compose.runtime.s)o1).changed(this) : ((androidx.compose.runtime.s)o1).changedInstance(this)) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, b.rememberComposableLambda(0xC13F3FCC, true, new W(this, 19), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 7));
        }
    }

    public static L c(CafeComposeView cafeComposeView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        boolean z = !z.A(cafeComposeView0.getComposable(), o0, 0);
        return L.INSTANCE;
    }

    private final p getComposable() {
        return (p)this.j.getValue();
    }

    private final void setComposable(p p0) {
        this.j.setValue(p0);
    }

    public final void setContent(p p0) {
        A.checkNotNullParameter(p0, "content");
        this.setComposable(p0);
    }
}

