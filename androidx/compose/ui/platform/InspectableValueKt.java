package androidx.compose.ui.platform;

import U7.l;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.f;

public abstract class InspectableValueKt {
    public static final l a;
    public static boolean b;

    static {
        InspectableValueKt.a = InspectableValueKt.NoInspectorInfo.1.INSTANCE;
    }

    public static final l debugInspectorInfo(l l0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? new l(l0) {
            final l $definitions;

            {
                this.$definitions = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                this.$definitions.invoke(n00);
            }
        } : InspectableValueKt.getNoInspectorInfo();
    }

    public static final l getNoInspectorInfo() {
        return InspectableValueKt.a;
    }

    @f
    public static final w inspectable(w w0, l l0, l l1) {
        return InspectableValueKt.inspectableWrapper(w0, l0, ((w)l1.invoke(w.Companion)));
    }

    public static final w inspectableWrapper(w w0, l l0, w w1) {
        K0 k00 = new K0(l0);
        return w0.then(k00).then(w1).then(k00.getEnd());
    }

    public static final boolean isDebugInspectorInfoEnabled() {
        return InspectableValueKt.b;
    }

    public static final void setDebugInspectorInfoEnabled(boolean z) {
        InspectableValueKt.b = z;
    }
}

