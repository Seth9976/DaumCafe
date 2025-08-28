package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import O.l;
import O.m;
import Z7.B;
import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.text.h0;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class G {
    public static final l a;

    static {
        G.a = new l(Infinityf, Infinityf, -Infinityf, -Infinityf);
    }

    public static final long a(SelectionManager selectionManager0, long v, n n0) {
        float f1;
        androidx.compose.foundation.text.selection.l l0 = selectionManager0.getAnchorSelectable$foundation_release(n0);
        if(l0 == null) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        N n1 = selectionManager0.getContainerLayoutCoordinates();
        if(n1 == null) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        N n2 = ((androidx.compose.foundation.text.selection.i)l0).getLayoutCoordinates();
        if(n2 == null) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        int v1 = n0.getOffset();
        if(v1 > ((androidx.compose.foundation.text.selection.i)l0).getLastVisibleOffset()) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        i i0 = selectionManager0.getCurrentDragPosition-_m7T9-E();
        A.checkNotNull(i0);
        float f = i.getX-impl(n2.localPositionOf-R5De75A(n1, i0.unbox-impl()));
        long v2 = ((androidx.compose.foundation.text.selection.i)l0).getRangeOfLineContaining--jx7JFs(v1);
        if(h0.getCollapsed-impl(v2)) {
            f1 = ((androidx.compose.foundation.text.selection.i)l0).getLineLeft(v1);
        }
        else {
            float f2 = ((androidx.compose.foundation.text.selection.i)l0).getLineLeft(h0.getStart-impl(v2));
            float f3 = ((androidx.compose.foundation.text.selection.i)l0).getLineRight(h0.getEnd-impl(v2) - 1);
            f1 = B.coerceIn(f, Math.min(f2, f3), Math.max(f2, f3));
        }
        if(f1 == -1.0f) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        if(!g0.A.equals-impl0(v, g0.A.Companion.getZero-YbymL2g()) && Math.abs(f - f1) > ((float)(g0.A.getWidth-impl(v) / 2))) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        float f4 = ((androidx.compose.foundation.text.selection.i)l0).getCenterYForOffset(v1);
        return f4 == -1.0f ? i.Companion.getUnspecified-F1C5BW0() : n1.localPositionOf-R5De75A(n2, j.Offset(f1, f4));
    }

    public static final List access$firstAndLast(List list0) {
        switch(list0.size()) {
            case 0: 
            case 1: {
                return list0;
            }
            default: {
                return kotlin.collections.h0.listOf(new Object[]{s0.first(list0), s0.last(list0)});
            }
        }
    }

    public static final long calculateSelectionMagnifierCenterAndroid-O0kMr_c(SelectionManager selectionManager0, long v) {
        o o0 = selectionManager0.getSelection();
        if(o0 == null) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        Handle handle0 = selectionManager0.getDraggingHandle();
        switch((handle0 == null ? -1 : F.$EnumSwitchMapping$0[handle0.ordinal()])) {
            case -1: {
                return i.Companion.getUnspecified-F1C5BW0();
            }
            case 1: {
                return G.a(selectionManager0, v, o0.getStart());
            }
            case 2: {
                return G.a(selectionManager0, v, o0.getEnd());
            }
            case 3: {
                throw new IllegalStateException("SelectionContainer does not support cursor");
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final boolean containsInclusive-Uv8p0NA(l l0, long v) {
        float f = i.getX-impl(v);
        if(l0.getLeft() <= f && f <= l0.getRight()) {
            float f1 = i.getY-impl(v);
            return l0.getTop() <= f1 && f1 <= l0.getBottom();
        }
        return false;
    }

    public static final l getSelectedRegionRect(List list0, N n0) {
        int v6;
        l l0 = G.a;
        if(list0.isEmpty()) {
            return l0;
        }
        float f = l0.component1();
        float f1 = l0.component2();
        float f2 = l0.component3();
        float f3 = l0.component4();
        int v = list0.size();
        int v1 = 0;
        while(v1 < v) {
            Pair pair0 = (Pair)list0.get(v1);
            androidx.compose.foundation.text.selection.l l1 = (androidx.compose.foundation.text.selection.l)pair0.component1();
            o o0 = (o)pair0.component2();
            int v2 = o0.getStart().getOffset();
            int v3 = o0.getEnd().getOffset();
            if(v2 == v3) {
                v6 = v;
            }
            else {
                androidx.compose.foundation.text.selection.i i0 = (androidx.compose.foundation.text.selection.i)l1;
                N n1 = i0.getLayoutCoordinates();
                if(n1 != null) {
                    int v4 = Math.min(v2, v3);
                    int v5 = Math.max(v2, v3) - 1;
                    int[] arr_v = v4 == v5 ? new int[]{v4} : new int[]{v4, v5};
                    float f4 = l0.component1();
                    float f5 = l0.component2();
                    float f6 = l0.component3();
                    v6 = v;
                    float f7 = l0.component4();
                    for(int v7 = 0; v7 < arr_v.length; ++v7) {
                        l l2 = i0.getBoundingBox(arr_v[v7]);
                        f4 = Math.min(f4, l2.getLeft());
                        f5 = Math.min(f5, l2.getTop());
                        f6 = Math.max(f6, l2.getRight());
                        f7 = Math.max(f7, l2.getBottom());
                    }
                    long v8 = n0.localPositionOf-R5De75A(n1, j.Offset(f4, f5));
                    long v9 = n0.localPositionOf-R5De75A(n1, j.Offset(f6, f7));
                    f = Math.min(f, i.getX-impl(v8));
                    f3 = Math.max(f3, i.getY-impl(v9));
                    f2 = Math.max(f2, i.getX-impl(v9));
                    f1 = Math.min(f1, i.getY-impl(v8));
                }
            }
            ++v1;
            v = v6;
        }
        return new l(f, f1, f2, f3);
    }

    public static final o merge(o o0, o o1) {
        if(o0 != null) {
            o o2 = o0.merge(o1);
            return o2 == null ? o1 : o2;
        }
        return o1;
    }

    public static final l visibleBounds(N n0) {
        l l0 = O.boundsInWindow(n0);
        return m.Rect-0a9Yr6o(n0.windowToLocal-MK-Hz9U(l0.getTopLeft-F1C5BW0()), n0.windowToLocal-MK-Hz9U(l0.getBottomRight-F1C5BW0()));
    }
}

