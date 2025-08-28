package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.f1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.v;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.x0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;

public final class i extends N {
    public static final int $stable;
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i(0, 4, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        x0 x00 = (x0)((T)o0).getObject-31yXWZQ(2);
        x0 x01 = (x0)((T)o0).getObject-31yXWZQ(3);
        v v0 = (v)((T)o0).getObject-31yXWZQ(1);
        w0 w00 = (w0)((T)o0).getObject-31yXWZQ(0);
        if(w00 == null) {
            w00 = v0.movableContentStateResolve$runtime_release(x00);
            if(w00 == null) {
                t.composeRuntimeError("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
        }
        List list0 = c10.moveIntoGroupFrom(1, w00.getSlotTable$runtime_release(), 2);
        androidx.compose.runtime.N n0 = x01.getComposition$runtime_release();
        A.checkNotNull(n0, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
        RecomposeScopeImpl.Companion.adoptAnchoredScopes$runtime_release(c10, list0, ((f1)n0));
    }

    public final int getFrom-HpuvwBQ() {
        return 2;
    }

    public final int getParentCompositionContext-HpuvwBQ() {
        return 1;
    }

    public final int getResolvedState-HpuvwBQ() {
        return 0;
    }

    public final int getTo-HpuvwBQ() {
        return 3;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "resolvedState";
        }
        if(x.equals-impl0(v, 1)) {
            return "resolvedCompositionContext";
        }
        if(x.equals-impl0(v, 2)) {
            return "from";
        }
        return x.equals-impl0(v, 3) ? "to" : super.objectParamName-31yXWZQ(v);
    }
}

