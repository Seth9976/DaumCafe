package net.daum.android.cafe.v5.presentation.screen.view;

import Fa.W;
import U7.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.v5.presentation.screen.composable.common.G0;
import ud.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001D\u001A\u00020\u00172\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0002J\u0016\u0010\u001E\u001A\u00020\u00172\u0006\u0010\u001F\u001A\u00020\u00072\u0006\u0010 \u001A\u00020\u0007J\u000E\u0010!\u001A\u00020\u00072\u0006\u0010\u001F\u001A\u00020\u0007J\u0016\u0010\"\u001A\u00020\u00172\u0006\u0010\u001F\u001A\u00020\u00072\u0006\u0010#\u001A\u00020$J\r\u0010%\u001A\u00020\u0017H\u0017¢\u0006\u0002\u0010&R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000E\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\u00078F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R4\u0010\u0015\u001A\u001C\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0018X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001C¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafeTab2DepthLayoutComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "items", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/common/CafeTab2DepthItem;", "<set-?>", "selectedTabIndex", "getSelectedTabIndex", "()I", "setSelectedTabIndex", "(I)V", "selectedTabIndex$delegate", "Landroidx/compose/runtime/MutableIntState;", "onSelectedTabChange", "Lkotlin/Function1;", "", "Lnet/daum/android/cafe/extension/CafeConsumer;", "getOnSelectedTabChange", "()Lkotlin/jvm/functions/Function1;", "setOnSelectedTabChange", "(Lkotlin/jvm/functions/Function1;)V", "init", "setCount", "index", "count", "getCount", "setBadge", "badge", "", "Content", "(Landroidx/compose/runtime/Composer;I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeTab2DepthLayoutComposeView extends a {
    public static final int $stable = 8;
    public final SnapshotStateList j;
    public final A0 k;
    public l l;

    public CafeTab2DepthLayoutComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeTab2DepthLayoutComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeTab2DepthLayoutComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = N1.mutableStateListOf();
        this.k = D1.mutableIntStateOf(0);
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CafeTab2DepthLayoutComposeView);
            A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
            int v2 = typedArray0.getResourceId(b1.CafeTab2DepthLayoutComposeView_texts, 0);
            if(v2 != 0) {
                String[] arr_s = this.getResources().getStringArray(v2);
                A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                for(int v1 = 0; v1 < arr_s.length; ++v1) {
                    String s = arr_s[v1];
                    A.checkNotNull(s);
                    G0 g00 = new G0(s, 0, false, 4, null);
                    this.j.add(g00);
                }
            }
            typedArray0.recycle();
        }
    }

    public CafeTab2DepthLayoutComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xED3CE171);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, b.rememberComposableLambda(0xDFD411B0, true, new W(this, 21), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 10));
        }
    }

    public final int getCount(int v) {
        G0 g00 = (G0)s0.getOrNull(this.j, v);
        return g00 == null ? 0 : g00.getCount();
    }

    public final l getOnSelectedTabChange() {
        return this.l;
    }

    public final int getSelectedTabIndex() {
        return this.k.getIntValue();
    }

    public final void setBadge(int v, boolean z) {
        SnapshotStateList snapshotStateList0 = this.j;
        Object object0 = s0.getOrNull(snapshotStateList0, v);
        if(((G0)object0) == null) {
            return;
        }
        snapshotStateList0.set(v, G0.copy$default(((G0)object0), null, 0, z, 3, null));
    }

    public final void setCount(int v, int v1) {
        SnapshotStateList snapshotStateList0 = this.j;
        Object object0 = s0.getOrNull(snapshotStateList0, v);
        if(((G0)object0) == null) {
            return;
        }
        snapshotStateList0.set(v, G0.copy$default(((G0)object0), null, v1, false, 5, null));
    }

    public final void setOnSelectedTabChange(l l0) {
        this.l = l0;
    }

    public final void setSelectedTabIndex(int v) {
        this.k.setIntValue(v);
    }
}

