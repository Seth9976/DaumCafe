package androidx.compose.ui;

import U7.l;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.f;

public abstract class n {
    public static final w a(o o0, w w0) {
        if(w0.all(ComposedModifierKt.materializeImpl.1.INSTANCE)) {
            return w0;
        }
        ((s)o0).startReplaceableGroup(1219399079);
        ComposedModifierKt.materializeImpl.result.1 composedModifierKt$materializeImpl$result$10 = new ComposedModifierKt.materializeImpl.result.1(((s)o0));
        w w1 = (w)w0.foldIn(w.Companion, composedModifierKt$materializeImpl$result$10);
        ((s)o0).endReplaceableGroup();
        return w1;
    }

    public static final w access$materializeImpl(o o0, w w0) {
        return n.a(o0, w0);
    }

    public static final w composed(w w0, l l0, q q0) {
        return w0.then(new m(l0, q0));
    }

    public static final w composed(w w0, String s, Object object0, l l0, q q0) {
        return w0.then(new p(s, object0, l0, q0));
    }

    public static final w composed(w w0, String s, Object object0, Object object1, l l0, q q0) {
        return w0.then(new androidx.compose.ui.q(s, object0, object1, l0, q0));
    }

    public static final w composed(w w0, String s, Object object0, Object object1, Object object2, l l0, q q0) {
        return w0.then(new r(s, object0, object1, object2, l0, q0));
    }

    public static final w composed(w w0, String s, Object[] arr_object, l l0, q q0) {
        return w0.then(new androidx.compose.ui.s(s, arr_object, l0, q0));
    }

    public static w composed$default(w w0, l l0, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = InspectableValueKt.getNoInspectorInfo();
        }
        return n.composed(w0, l0, q0);
    }

    public static w composed$default(w w0, String s, Object object0, l l0, q q0, int v, Object object1) {
        if((v & 4) != 0) {
            l0 = InspectableValueKt.getNoInspectorInfo();
        }
        return n.composed(w0, s, object0, l0, q0);
    }

    public static w composed$default(w w0, String s, Object object0, Object object1, l l0, q q0, int v, Object object2) {
        if((v & 8) != 0) {
            l0 = InspectableValueKt.getNoInspectorInfo();
        }
        return n.composed(w0, s, object0, object1, l0, q0);
    }

    public static w composed$default(w w0, String s, Object object0, Object object1, Object object2, l l0, q q0, int v, Object object3) {
        if((v & 16) != 0) {
            l0 = InspectableValueKt.getNoInspectorInfo();
        }
        return n.composed(w0, s, object0, object1, object2, l0, q0);
    }

    public static w composed$default(w w0, String s, Object[] arr_object, l l0, q q0, int v, Object object0) {
        if((v & 4) != 0) {
            l0 = InspectableValueKt.getNoInspectorInfo();
        }
        return n.composed(w0, s, arr_object, l0, q0);
    }

    @f
    public static final w materialize(o o0, w w0) {
        return n.materializeWithCompositionLocalInjectionInternal(o0, w0);
    }

    public static final w materializeModifier(o o0, w w0) {
        ((s)o0).startReplaceGroup(0x1A365F2C);
        w w1 = n.a(((s)o0), w0);
        ((s)o0).endReplaceGroup();
        return w1;
    }

    public static final w materializeWithCompositionLocalInjectionInternal(o o0, w w0) {
        return w0 == w.Companion ? w0 : n.materializeModifier(((s)o0), new CompositionLocalMapInjectionElement(((s)o0).getCurrentCompositionLocalMap()).then(w0));
    }
}

