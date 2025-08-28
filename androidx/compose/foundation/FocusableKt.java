package androidx.compose.foundation;

import U7.l;
import androidx.compose.foundation.interaction.o;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.n;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.K0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class FocusableKt {
    public static final K0 a;
    public static final FocusableKt.FocusableInNonTouchModeElement.1 b;

    static {
        l l0 = InspectableValueKt.isDebugInspectorInfoEnabled() ? new FocusableKt.special..inlined.debugInspectorInfo.1() : InspectableValueKt.getNoInspectorInfo();
        FocusableKt.a = new K0(l0);
        FocusableKt.b = new FocusableKt.FocusableInNonTouchModeElement.1();
    }

    public static final w focusGroup(w w0) {
        return n.focusTarget(t.focusProperties(w0.then(FocusableKt.a), androidx.compose.foundation.FocusableKt.focusGroup.1.INSTANCE));

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/focus/FocusProperties;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.FocusableKt.focusGroup.1 extends Lambda implements l {
            public static final androidx.compose.foundation.FocusableKt.focusGroup.1 INSTANCE;

            static {
                androidx.compose.foundation.FocusableKt.focusGroup.1.INSTANCE = new androidx.compose.foundation.FocusableKt.focusGroup.1();
            }

            public androidx.compose.foundation.FocusableKt.focusGroup.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FocusProperties)object0));
                return L.INSTANCE;
            }

            public final void invoke(FocusProperties focusProperties0) {
                focusProperties0.setCanFocus(false);
            }
        }

    }

    // 去混淆评级： 低(20)
    public static final w focusable(w w0, boolean z, o o0) {
        return z ? w0.then(new FocusableElement(o0)) : w0.then(w.Companion);
    }

    public static w focusable$default(w w0, boolean z, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            o0 = null;
        }
        return FocusableKt.focusable(w0, z, o0);
    }

    // 去混淆评级： 低(20)
    public static final w focusableInNonTouchMode(w w0, boolean z, o o0) {
        return z ? FocusableKt.focusable(w0.then(FocusableKt.b), true, o0) : FocusableKt.focusable(w0.then(w.Companion), false, o0);
    }
}

