package androidx.compose.foundation.text.selection;

import U7.l;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Ref.BooleanRef;

public abstract class SelectionLayoutKt {
    public static final int UNASSIGNED_SLOT = -1;

    public static final ResolvedTextDirection a(a0 a00, int v) {
        if(a00.getLayoutInput().getText().length() != 0) {
            int v1 = a00.getLineForOffset(v);
            return (v == 0 || v1 != a00.getLineForOffset(v - 1)) && (v == a00.getLayoutInput().getText().length() || v1 != a00.getLineForOffset(v + 1)) ? a00.getParagraphDirection(v) : a00.getBidiRunDirection(v);
        }
        return a00.getParagraphDirection(v);
    }

    // 去混淆评级： 低(20)
    public static final z getTextFieldSelectionLayout-RcvT-LA(a0 a00, int v, int v1, int v2, long v3, boolean z, boolean z1) {
        return z ? new M(z1, 1, 1, null, new m(1L, 1, v, v1, v2, a00)) : new M(z1, 1, 1, new o(new n(SelectionLayoutKt.a(a00, h0.getStart-impl(v3)), h0.getStart-impl(v3), 1L), new n(SelectionLayoutKt.a(a00, h0.getEnd-impl(v3)), h0.getEnd-impl(v3), 1L), h0.getReversed-impl(v3)), new m(1L, 1, v, v1, v2, a00));
    }

    public static final boolean isCollapsed(o o0, z z0) {
        if(o0 == null) {
            return true;
        }
        if(z0 == null) {
            return true;
        }
        if(Long.compare(o0.getStart().getSelectableId(), o0.getEnd().getSelectableId()) == 0) {
            return o0.getStart().getOffset() == o0.getEnd().getOffset();
        }
        if((o0.getHandlesCrossed() ? o0.getStart() : o0.getEnd()).getOffset() != 0) {
            return false;
        }
        if(z0.getFirstInfo().getTextLength() != (o0.getHandlesCrossed() ? o0.getEnd() : o0.getStart()).getOffset()) {
            return false;
        }
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ref$BooleanRef0.element = true;
        z0.forEachMiddleInfo(new l(ref$BooleanRef0) {
            final Ref.BooleanRef $allTextsEmpty;

            {
                this.$allTextsEmpty = ref$BooleanRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m)object0));
                return L.INSTANCE;
            }

            public final void invoke(m m0) {
                if(m0.getInputText().length() > 0) {
                    this.$allTextsEmpty.element = false;
                }
            }
        });
        return ref$BooleanRef0.element;
    }

    public static final Direction resolve2dDirection(Direction direction0, Direction direction1) {
        int[] arr_v = C.$EnumSwitchMapping$0;
        int v = arr_v[direction1.ordinal()];
        if(v != 1) {
            switch(v) {
                case 2: {
                    switch(arr_v[direction0.ordinal()]) {
                        case 1: {
                            return Direction.BEFORE;
                        }
                        case 2: {
                            return Direction.ON;
                        }
                        case 3: {
                            return Direction.AFTER;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                case 3: {
                    return Direction.AFTER;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return Direction.BEFORE;
    }
}

