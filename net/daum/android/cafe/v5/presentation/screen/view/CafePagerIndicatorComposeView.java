package net.daum.android.cafe.v5.presentation.screen.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.a;
import androidx.recyclerview.widget.Q0;
import androidx.viewpager2.widget.ViewPager2;
import cd.q;
import com.kakao.common.util.UnitConversionKt;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import ud.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000B\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002$%B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001A\u001A\u00020\u001B2\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005J\u000E\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001D\u001A\u00020\u0017J\b\u0010\u001E\u001A\u00020\u001BH\u0002J\u0016\u0010\u001F\u001A\u00020\u001B2\u0006\u0010 \u001A\u00020\u00072\u0006\u0010!\u001A\u00020\u0014J\r\u0010\"\u001A\u00020\u001BH\u0017¢\u0006\u0002\u0010#R+\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0014X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafePagerIndicatorComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "Lnet/daum/android/cafe/v5/presentation/screen/view/CafePagerIndicatorComposeView$PagerState;", "pagerState", "getPagerState", "()Lnet/daum/android/cafe/v5/presentation/screen/view/CafePagerIndicatorComposeView$PagerState;", "setPagerState", "(Lnet/daum/android/cafe/v5/presentation/screen/view/CafePagerIndicatorComposeView$PagerState;)V", "pagerState$delegate", "Landroidx/compose/runtime/MutableState;", "activeIndicatorSize", "", "indicatorSize", "attachedPager", "Landroidx/viewpager2/widget/ViewPager2;", "onPageChangeCallback", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "init", "", "attachToPager", "pager", "detachFromPager", "updateIndicatorOnPagerScrolled", "position", "positionOffset", "Content", "(Landroidx/compose/runtime/Composer;I)V", "PagerState", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafePagerIndicatorComposeView extends a {
    public static final int $stable;
    public static final b Companion;
    public final D0 j;
    public float k;
    public float l;
    public ViewPager2 m;
    public d n;

    static {
        CafePagerIndicatorComposeView.Companion = new b(null);
        CafePagerIndicatorComposeView.$stable = 8;
    }

    public CafePagerIndicatorComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafePagerIndicatorComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafePagerIndicatorComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(new c(0, 0.0f, 0, 7, null), null, 2, null);
        this.k = UnitConversionKt.dp2px(15.0f);
        this.l = UnitConversionKt.dp2px(5.0f);
        this.init(attributeSet0);
    }

    public CafePagerIndicatorComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x2E3E07CD);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            e e0 = (e)((androidx.compose.runtime.s)o1).consume(CompositionLocalsKt.getLocalDensity());
            i.CafeTheme(false, false, androidx.compose.runtime.internal.b.rememberComposableLambda(-2062402612, true, new q(this, e0.toDp-u2uoSUM(this.k), e0.toDp-u2uoSUM(this.l)), ((androidx.compose.runtime.s)o1), 54), ((androidx.compose.runtime.s)o1), 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 8));
        }
    }

    public final void attachToPager(ViewPager2 viewPager20) {
        A.checkNotNullParameter(viewPager20, "pager");
        d d0 = this.n;
        if(d0 != null) {
            ViewPager2 viewPager21 = this.m;
            if(viewPager21 != null) {
                viewPager21.unregisterOnPageChangeCallback(d0);
            }
            this.m = null;
            this.n = null;
        }
        Q0 q00 = viewPager20.getAdapter();
        if(q00 == null) {
            return;
        }
        this.m = viewPager20;
        d d1 = new d(this, q00);
        viewPager20.registerOnPageChangeCallback(d1);
        this.n = d1;
    }

    public static L c(CafePagerIndicatorComposeView cafePagerIndicatorComposeView0, float f, float f1, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        int v1 = cafePagerIndicatorComposeView0.getPagerState().getPageCount();
        boolean z = ((androidx.compose.runtime.s)o0).changedInstance(cafePagerIndicatorComposeView0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d(cafePagerIndicatorComposeView0, 5);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(null, v1, ((U7.a)object0), 0L, 0L, f, f1, 0.0f, 0.0f, ((androidx.compose.runtime.s)o0), 0, 409);
        return L.INSTANCE;
    }

    public static float d(CafePagerIndicatorComposeView cafePagerIndicatorComposeView0) {
        float f = (float)cafePagerIndicatorComposeView0.getPagerState().getCurrentPage();
        return cafePagerIndicatorComposeView0.getPagerState().getCurrentPageOffsetFraction() + f;
    }

    private final c getPagerState() {
        return (c)this.j.getValue();
    }

    public final void init(AttributeSet attributeSet0) {
        if(attributeSet0 == null) {
            return;
        }
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CafePagerIndicatorComposeView);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        this.k = typedArray0.getDimension(b1.CafePagerIndicatorComposeView_active_indicator_size, this.k);
        this.l = typedArray0.getDimension(b1.CafePagerIndicatorComposeView_indicator_size, this.l);
        typedArray0.recycle();
    }

    private final void setPagerState(c c0) {
        this.j.setValue(c0);
    }

    public final void updateIndicatorOnPagerScrolled(int v, float f) {
        float f1;
        if(f < 0.0f) {
            f1 = 0.0f;
        }
        else if(f <= 1.0f) {
            f1 = f;
        }
        else {
            f1 = 0.0f;
        }
        this.setPagerState(c.copy$default(this.getPagerState(), v, f1, 0, 4, null));
    }
}

