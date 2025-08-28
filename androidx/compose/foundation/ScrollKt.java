package androidx.compose.foundation;

import U7.a;
import androidx.compose.foundation.gestures.E;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.w;

public abstract class ScrollKt {
    // 去混淆评级： 低(20)
    public static final w horizontalScroll(w w0, ScrollState scrollState0, boolean z, E e0, boolean z1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new ScrollKt.scroll..inlined.debugInspectorInfo.1(scrollState0, z1, e0, z, false), new ScrollKt.scroll.2(scrollState0, z1, e0, z, false)) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new ScrollKt.scroll.2(scrollState0, z1, e0, z, false));
    }

    public static w horizontalScroll$default(w w0, ScrollState scrollState0, boolean z, E e0, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            e0 = null;
        }
        if((v & 8) != 0) {
            z1 = false;
        }
        return ScrollKt.horizontalScroll(w0, scrollState0, z, e0, z1);
    }

    public static final ScrollState rememberScrollState(int v, o o0, int v1, int v2) {
        boolean z = true;
        if((v2 & 1) != 0) {
            v = 0;
        }
        i i0 = ScrollState.Companion.getSaver();
        if(((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(v)) && (v1 & 6) != 4) {
            z = false;
        }
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new a(v) {
                final int $initial;

                {
                    this.$initial = v;
                    super(0);
                }

                public final ScrollState invoke() {
                    return new ScrollState(this.$initial);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (ScrollState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
    }

    // 去混淆评级： 低(20)
    public static final w verticalScroll(w w0, ScrollState scrollState0, boolean z, E e0, boolean z1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new ScrollKt.scroll..inlined.debugInspectorInfo.1(scrollState0, z1, e0, z, true), new ScrollKt.scroll.2(scrollState0, z1, e0, z, true)) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new ScrollKt.scroll.2(scrollState0, z1, e0, z, true));
    }

    public static w verticalScroll$default(w w0, ScrollState scrollState0, boolean z, E e0, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            e0 = null;
        }
        if((v & 8) != 0) {
            z1 = false;
        }
        return ScrollKt.verticalScroll(w0, scrollState0, z, e0, z1);
    }
}

