package net.daum.android.cafe.widget.cafelayout.tabbar.main;

import Ad.d;
import Ad.g;
import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import ud.i;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u0016J\r\u0010\u001A\u001A\u00020\u0018H\u0017¢\u0006\u0002\u0010\u001BR+\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001A\u0004\u0018\u00010\u0016X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/CafeMainTabBarComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarState;", "state", "getState", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarState;", "setState", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarState;)V", "state$delegate", "Landroidx/compose/runtime/MutableState;", "defaultButtonClickListener", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTabBarDefaultButtonClickListener;", "customButtonClickHandler", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTabBarButtonClickHandler;", "setButtonClickHandler", "", "handler", "Content", "(Landroidx/compose/runtime/Composer;I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeMainTabBarComposeView extends a {
    public static final int $stable = 8;
    public final D0 j;
    public final g k;
    public d l;

    public CafeMainTabBarComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeMainTabBarComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeMainTabBarComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(new net.daum.android.cafe.v5.domain.feature.d(false, null, null, 7, null), null, 2, null);
        this.k = g.INSTANCE;
        this.setBackgroundColor(context0.getColor(Q0.tabbar_main_bg));
        this.setElevation(this.getResources().getDimension(R0.tab_bar_elevation));
    }

    public CafeMainTabBarComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xD53FC217);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, b.rememberComposableLambda(-1672568490, true, new Ad.a(this, 0), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 0));
        }
    }

    public final net.daum.android.cafe.v5.domain.feature.d getState() {
        return (net.daum.android.cafe.v5.domain.feature.d)this.j.getValue();
    }

    public final void setButtonClickHandler(d d0) {
        A.checkNotNullParameter(d0, "handler");
        this.l = d0;
    }

    public final void setState(net.daum.android.cafe.v5.domain.feature.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.j.setValue(d0);
    }
}

