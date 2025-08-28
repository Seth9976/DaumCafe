package androidx.compose.runtime;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final void ComposeNode(a a0, l l0, p p0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        j0.x(v >> 6 & 14, p0, ((s)o0));
    }

    public static final void ComposeNode(a a0, l l0, q q0, p p0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        q0.invoke(v1.box-impl(v1.constructor-impl(((s)o0))), ((s)o0), ((int)(v >> 3 & 0x70)));
        ((s)o0).startReplaceableGroup(2058660585);
        p0.invoke(((s)o0), ((int)(v >> 9 & 14)));
        ((s)o0).endReplaceableGroup();
        ((s)o0).endNode();
    }

    public static final void ComposeNode(a a0, l l0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        ((s)o0).endNode();
    }

    public static final void ReusableComposeNode(a a0, l l0, p p0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        j0.x(v >> 6 & 14, p0, ((s)o0));
    }

    public static final void ReusableComposeNode(a a0, l l0, q q0, p p0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        q0.invoke(v1.box-impl(v1.constructor-impl(((s)o0))), ((s)o0), ((int)(v >> 3 & 0x70)));
        ((s)o0).startReplaceableGroup(2058660585);
        p0.invoke(((s)o0), ((int)(v >> 9 & 14)));
        ((s)o0).endReplaceableGroup();
        ((s)o0).endNode();
    }

    public static final void ReusableComposeNode(a a0, l l0, o o0, int v) {
        A.reifiedOperationMarker(3, "E");
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        ((s)o0).endNode();
    }

    public static final void ReusableContent(Object object0, p p0, o o0, int v) {
        ((s)o0).startReusableGroup(0xCF, object0);
        p0.invoke(((s)o0), ((int)(v >> 3 & 14)));
        ((s)o0).endReusableGroup();
    }

    public static final void ReusableContentHost(boolean z, p p0, o o0, int v) {
        ((s)o0).startReusableGroup(0xCF, Boolean.valueOf(z));
        boolean z1 = ((s)o0).changed(z);
        ((s)o0).startReplaceGroup(0xCC294FAD);
        if(z) {
            p0.invoke(((s)o0), ((int)(v >> 3 & 14)));
        }
        else {
            ((s)o0).deactivateToEndGroup(z1);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReusableGroup();
    }

    public static final o getCurrentComposer(o o0, int v) {
        throw new NotImplementedError("Implemented as an intrinsic");
    }

    public static final int getCurrentCompositeKeyHash(o o0, int v) {
        return ((s)o0).getCompoundKeyHash();
    }

    public static final D getCurrentCompositionLocalContext(o o0, int v) {
        return new D(((s)o0).buildContext().getCompositionLocalScope$runtime_release());
    }

    public static void getCurrentCompositionLocalContext$annotations() {
    }

    public static final b1 getCurrentRecomposeScope(o o0, int v) {
        b1 b10 = ((s)o0).getRecomposeScope();
        if(b10 == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        ((s)o0).recordUsed(b10);
        return b10;
    }

    public static final void invalidApplier() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final Object key(Object[] arr_object, p p0, o o0, int v) {
        return p0.invoke(o0, ((int)(v >> 3 & 14)));
    }

    public static final Object remember(a a0, o o0, int v) {
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = a0.invoke();
            ((s)o0).updateRememberedValue(object0);
        }
        return object0;
    }

    public static final Object remember(Object object0, a a0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            object1 = a0.invoke();
            ((s)o0).updateRememberedValue(object1);
        }
        return object1;
    }

    public static final Object remember(Object object0, Object object1, a a0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        Object object2 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = a0.invoke();
            ((s)o0).updateRememberedValue(object2);
        }
        return object2;
    }

    public static final Object remember(Object object0, Object object1, Object object2, a a0, o o0, int v) {
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(object1);
        boolean z2 = ((s)o0).changed(object2);
        Object object3 = ((s)o0).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = a0.invoke();
            ((s)o0).updateRememberedValue(object3);
        }
        return object3;
    }

    public static final Object remember(Object[] arr_object, a a0, o o0, int v) {
        boolean z = false;
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            z |= ((s)o0).changed(arr_object[v1]);
        }
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = a0.invoke();
            ((s)o0).updateRememberedValue(object0);
        }
        return object0;
    }

    public static final v rememberCompositionContext(o o0, int v) {
        return ((s)o0).buildContext();
    }
}

