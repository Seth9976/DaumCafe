package net.daum.android.cafe.widget.cafelayout.tabbar;

import Id.f;
import U7.p;
import U7.q;
import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.domain.feature.d;
import ud.i;
import zd.b;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001E\u0010$\u001A\u00020\u00142\u0011\u0010\u0016\u001A\r\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\u0010\u001AJ,\u0010$\u001A\u00020\u00142\u0006\u0010\f\u001A\u00020\u000B2\u0017\u0010\u0016\u001A\u0013\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00140\u001C¢\u0006\u0002\b\u0015¢\u0006\u0002\u0010%J\r\u0010&\u001A\u00020\u0014H\u0017¢\u0006\u0002\u0010\'R/\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\u0010\n\u001A\u0004\u0018\u00010\u000B8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010RA\u0010\u0016\u001A\r\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b\u00152\u0011\u0010\n\u001A\r\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0002\b\u00158B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u001B\u0010\u0012\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001ARM\u0010\u001E\u001A\u0013\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00140\u001C¢\u0006\u0002\b\u00152\u0017\u0010\n\u001A\u0013\u0012\u0004\u0012\u00020\u001D\u0012\u0004\u0012\u00020\u00140\u001C¢\u0006\u0002\b\u00158B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b#\u0010\u0012\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"¨\u0006(²\u0006\n\u0010)\u001A\u00020\u001DX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/CafeBottomTabBarComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "mainTabBarController", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "mainTabBarController$delegate", "Landroidx/compose/runtime/MutableState;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "tabBarContent", "getTabBarContent", "()Lkotlin/jvm/functions/Function2;", "setTabBarContent", "(Lkotlin/jvm/functions/Function2;)V", "tabBarContent$delegate", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarState;", "tabBarContentWithState", "getTabBarContentWithState", "()Lkotlin/jvm/functions/Function3;", "setTabBarContentWithState", "(Lkotlin/jvm/functions/Function3;)V", "tabBarContentWithState$delegate", "setContent", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;Lkotlin/jvm/functions/Function3;)V", "Content", "(Landroidx/compose/runtime/Composer;I)V", "app_prodRelease", "mainTabBarState"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeBottomTabBarComposeView extends a {
    public static final int $stable;
    public final D0 j;
    public final D0 k;
    public final D0 l;

    static {
        CafeBottomTabBarComposeView.$stable = a.$stable;
    }

    public CafeBottomTabBarComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeBottomTabBarComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeBottomTabBarComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(null, null, 2, null);
        this.k = S1.mutableStateOf$default(b.INSTANCE.getLambda$795501810$app_prodRelease(), null, 2, null);
        this.l = S1.mutableStateOf$default(b.INSTANCE.getLambda$1753355967$app_prodRelease(), null, 2, null);
        this.setBackgroundColor(context0.getColor(Q0.tabbar_sub_bg));
        this.setElevation(this.getResources().getDimension(R0.tab_bar_elevation));
    }

    public CafeBottomTabBarComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-1039023392);
        if((((v & 6) == 0 ? (((v & 8) == 0 ? ((androidx.compose.runtime.s)o1).changed(this) : ((androidx.compose.runtime.s)o1).changedInstance(this)) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, androidx.compose.runtime.internal.b.rememberComposableLambda(1008369601, true, new f(16, this.getMainTabBarController(), this), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 13));
        }
    }

    public static L c(MainTabBarController mainTabBarController0, CafeBottomTabBarComposeView cafeBottomTabBarComposeView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(mainTabBarController0 != null) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0x4FB9AB56);
            a2 a20 = FlowKt.collectAsStateWithLifecycle(mainTabBarController0.getStateFlow(), null, null, ((androidx.compose.runtime.s)o0), 0, 3);
            cafeBottomTabBarComposeView0.getTabBarContentWithState().invoke(((d)a20.getValue()), ((androidx.compose.runtime.s)o0), 0);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return L.INSTANCE;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x4FBC4A32);
        cafeBottomTabBarComposeView0.getTabBarContent().invoke(((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return L.INSTANCE;
    }

    private final MainTabBarController getMainTabBarController() {
        return (MainTabBarController)this.j.getValue();
    }

    private final p getTabBarContent() {
        return (p)this.k.getValue();
    }

    private final q getTabBarContentWithState() {
        return (q)this.l.getValue();
    }

    public final void setContent(p p0) {
        A.checkNotNullParameter(p0, "tabBarContent");
        this.setTabBarContent(p0);
    }

    public final void setContent(MainTabBarController mainTabBarController0, q q0) {
        A.checkNotNullParameter(mainTabBarController0, "mainTabBarController");
        A.checkNotNullParameter(q0, "tabBarContent");
        this.setMainTabBarController(mainTabBarController0);
        this.setTabBarContentWithState(q0);
    }

    private final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        this.j.setValue(mainTabBarController0);
    }

    private final void setTabBarContent(p p0) {
        this.k.setValue(p0);
    }

    private final void setTabBarContentWithState(q q0) {
        this.l.setValue(q0);
    }
}

