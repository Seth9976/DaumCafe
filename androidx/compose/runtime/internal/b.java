package androidx.compose.runtime.internal;

import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final int SLOTS_PER_INT = 10;
    public static final Object a;

    static {
        b.a = new Object();
    }

    public static final int bitsForSlot(int v, int v1) [...] // Inlined contents

    public static final a composableLambda(o o0, int v, boolean z, Object object0) {
        a a0;
        ((s)o0).startMovableGroup(Integer.rotateLeft(v, 1), b.a);
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == o.Companion.getEmpty()) {
            a0 = new ComposableLambdaImpl(v, z, object0);
            ((s)o0).updateRememberedValue(a0);
        }
        else {
            A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            a0 = (ComposableLambdaImpl)object1;
            ((ComposableLambdaImpl)a0).update(object0);
        }
        ((s)o0).endMovableGroup();
        return a0;
    }

    public static final a composableLambdaInstance(int v, boolean z, Object object0) {
        return new ComposableLambdaImpl(v, z, object0);
    }

    public static final int differentBits(int v) {
        return 2 << v % 10 * 3 + 1;
    }

    public static final a rememberComposableLambda(int v, boolean z, Object object0, o o0, int v1) {
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == o.Companion.getEmpty()) {
            object1 = new ComposableLambdaImpl(v, z, object0);
            ((s)o0).updateRememberedValue(object1);
        }
        ((ComposableLambdaImpl)object1).update(object0);
        return (ComposableLambdaImpl)object1;
    }

    // 去混淆评级： 中等(50)
    public static final boolean replacableWith(b1 b10, b1 b11) {
        return b10 == null || b10 instanceof RecomposeScopeImpl && b11 instanceof RecomposeScopeImpl && (!((RecomposeScopeImpl)b10).getValid() || A.areEqual(b10, b11) || A.areEqual(((RecomposeScopeImpl)b10).getAnchor(), ((RecomposeScopeImpl)b11).getAnchor()));
    }

    public static final int sameBits(int v) {
        return 1 << v % 10 * 3 + 1;
    }
}

