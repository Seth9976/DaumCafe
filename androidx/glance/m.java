package androidx.glance;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.e;
import kotlin.jvm.internal.A;

public abstract class m {
    public static final Z0 a;
    public static final Z0 b;
    public static final Z0 c;
    public static final Z0 d;
    public static final Z0 e;

    static {
        m.a = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalSize.1.INSTANCE);
        m.b = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalContext.1.INSTANCE);
        m.c = CompositionLocalKt.compositionLocalOf$default(null, CompositionLocalsKt.LocalState.1.INSTANCE, 1, null);
        m.d = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalGlanceId.1.INSTANCE);
        m.e = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalColors.1.INSTANCE);
    }

    public static final Object currentState(o o0, int v) {
        ((s)o0).startReplaceableGroup(0xE02106FD);
        Object object0 = ((s)o0).consume(m.getLocalState());
        A.reifiedOperationMarker(1, "T");
        ((s)o0).endReplaceableGroup();
        return object0;
    }

    public static final Object currentState(c c0, o o0, int v) {
        ((s)o0).startReplaceableGroup(0x4F828278);
        ((s)o0).startReplaceableGroup(0xE02106FD);
        Object object0 = ((s)o0).consume(m.getLocalState());
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences");
        }
        ((s)o0).endReplaceableGroup();
        Object object1 = ((e)object0).get(c0);
        ((s)o0).endReplaceableGroup();
        return object1;
    }

    public static final Z0 getLocalColors() {
        return m.e;
    }

    public static final Z0 getLocalContext() {
        return m.b;
    }

    public static final Z0 getLocalGlanceId() {
        return m.d;
    }

    public static final Z0 getLocalSize() {
        return m.a;
    }

    public static final Z0 getLocalState() {
        return m.c;
    }
}

