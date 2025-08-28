package androidx.compose.foundation.text.selection;

import O.i;
import O.l;
import androidx.compose.ui.text.a0;
import g0.A;

public abstract class j {
    public static final Direction a(Direction direction0, Direction direction1, B b0, long v, n n0) {
        if(n0 != null) {
            int v1 = b0.getSelectableIdOrderingComparator().compare(n0.getSelectableId(), v);
            if(v1 < 0) {
                return Direction.BEFORE == null ? SelectionLayoutKt.resolve2dDirection(direction0, direction1) : Direction.BEFORE;
            }
            Direction direction2 = v1 <= 0 ? Direction.ON : Direction.AFTER;
            return direction2 == null ? SelectionLayoutKt.resolve2dDirection(direction0, direction1) : direction2;
        }
        return SelectionLayoutKt.resolve2dDirection(direction0, direction1);
    }

    public static final void appendSelectableInfo-Parwq6A(B b0, a0 a00, long v, long v1, long v2) {
        int v7;
        int v6;
        Direction direction6;
        Direction direction5;
        Direction direction4;
        Direction direction3;
        Direction direction2;
        Direction direction1;
        Direction direction0;
        l l0 = new l(0.0f, 0.0f, ((float)A.getWidth-impl(a00.getSize-YbymL2g())), ((float)A.getHeight-impl(a00.getSize-YbymL2g())));
        if(i.getX-impl(v) < l0.getLeft()) {
            direction0 = Direction.BEFORE;
        }
        else {
            direction0 = i.getX-impl(v) > l0.getRight() ? Direction.AFTER : Direction.ON;
        }
        if(i.getY-impl(v) < l0.getTop()) {
            direction1 = Direction.BEFORE;
        }
        else {
            direction1 = i.getY-impl(v) > l0.getBottom() ? Direction.AFTER : Direction.ON;
        }
        if(b0.isStartHandle()) {
            o o0 = b0.getPreviousSelection();
            direction2 = j.a(direction0, direction1, b0, v2, (o0 == null ? null : o0.getEnd()));
            direction3 = direction1;
            direction4 = direction0;
            direction5 = direction2;
            direction6 = direction5;
        }
        else {
            o o1 = b0.getPreviousSelection();
            direction2 = j.a(direction0, direction1, b0, v2, (o1 == null ? null : o1.getStart()));
            direction6 = direction1;
            direction5 = direction0;
            direction4 = direction2;
            direction3 = direction4;
        }
        Direction direction7 = SelectionLayoutKt.resolve2dDirection(direction0, direction1);
        if(direction7 != Direction.ON && direction7 == direction2) {
            return;
        }
        int v3 = a00.getLayoutInput().getText().length();
        if(b0.isStartHandle()) {
            int v4 = j.b(v, a00);
            o o2 = b0.getPreviousSelection();
            if(o2 == null) {
                v3 = v4;
            }
            else {
                n n0 = o2.getEnd();
                if(n0 == null) {
                    v3 = v4;
                }
                else {
                    int v5 = b0.getSelectableIdOrderingComparator().compare(n0.getSelectableId(), v2);
                    if(v5 < 0) {
                        v3 = 0;
                    }
                    else if(v5 <= 0) {
                        v3 = n0.getOffset();
                    }
                }
            }
            v6 = v4;
            v7 = v3;
        }
        else {
            int v8 = j.b(v, a00);
            o o3 = b0.getPreviousSelection();
            if(o3 == null) {
                v3 = v8;
            }
            else {
                n n1 = o3.getStart();
                if(n1 == null) {
                    v3 = v8;
                }
                else {
                    int v9 = b0.getSelectableIdOrderingComparator().compare(n1.getSelectableId(), v2);
                    if(v9 < 0) {
                        v3 = 0;
                    }
                    else if(v9 <= 0) {
                        v3 = n1.getOffset();
                    }
                }
            }
            v7 = v8;
            v6 = v3;
        }
        b0.appendInfo(v2, v6, direction4, direction3, v7, direction5, direction6, (O.j.isUnspecified-k-4lQ0M(v1) ? -1 : j.b(v1, a00)), a00);
    }

    public static final int b(long v, a0 a00) {
        if(i.getY-impl(v) <= 0.0f) {
            return 0;
        }
        return i.getY-impl(v) >= a00.getMultiParagraph().getHeight() ? a00.getLayoutInput().getText().length() : a00.getOffsetForPosition-k-4lQ0M(v);
    }
}

