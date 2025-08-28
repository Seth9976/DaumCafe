package androidx.compose.runtime;

import U7.l;
import kotlin.jvm.internal.A;

public final class v1 {
    public final o a;

    public v1(o o0) {
        super();
        this.a = o0;
    }

    public static final v1 box-impl(o o0) {
        return new v1(o0);
    }

    public static o constructor-impl(o o0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return v1.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(o o0, Object object0) {
        return object0 instanceof v1 ? A.areEqual(o0, ((v1)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(o o0, o o1) {
        return A.areEqual(o0, o1);
    }

    public static void getComposer$annotations() {
    }

    @Override
    public int hashCode() {
        return v1.hashCode-impl(this.a);
    }

    public static int hashCode-impl(o o0) {
        return o0.hashCode();
    }

    @Override
    public String toString() {
        return "SkippableUpdater(composer=" + this.a + ')';
    }

    public static String toString-impl(o o0) [...] // Inlined contents

    public final o unbox-impl() {
        return this.a;
    }

    public static final void update-impl(o o0, l l0) {
        ((s)o0).startReplaceableGroup(509942095);
        l0.invoke(Updater.box-impl(Updater.constructor-impl(((s)o0))));
        ((s)o0).endReplaceableGroup();
    }
}

