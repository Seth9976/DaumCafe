package C;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.s;

public final class g {
    public static final int $stable;
    public static final f Companion;
    public final int a;
    public final SnapshotStateList b;
    public final SnapshotStateList c;

    static {
        g.Companion = new f(null);
        g.$stable = 8;
    }

    public g() {
        this(null, null, 0, 7, null);
    }

    public g(List list0, List list1, int v) {
        super();
        this.a = v;
        SnapshotStateList snapshotStateList0 = new SnapshotStateList();
        snapshotStateList0.addAll(list0);
        this.b = snapshotStateList0;
        SnapshotStateList snapshotStateList1 = new SnapshotStateList();
        snapshotStateList1.addAll(list1);
        this.c = snapshotStateList1;
        if(v < 0) {
            throw new IllegalArgumentException("Capacity must be a positive integer");
        }
        if(this.getSize() > v) {
            throw new IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + this.getSize() + ") greater than the given capacity=(" + v + ").").toString());
        }
    }

    public g(List list0, List list1, int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 2) != 0) {
            list1 = h0.emptyList();
        }
        if((v1 & 4) != 0) {
            v = 100;
        }
        this(list0, list1, v);
    }

    public final void clearHistory() {
        this.b.clear();
        this.c.clear();
    }

    public final boolean getCanRedo$foundation_release() {
        return !this.c.isEmpty();
    }

    public final boolean getCanUndo$foundation_release() {
        return !this.b.isEmpty();
    }

    public final int getSize() {
        return this.c.size() + this.b.size();
    }

    public final void record(Object object0) {
        SnapshotStateList snapshotStateList0;
        this.c.clear();
        while(true) {
            snapshotStateList0 = this.b;
            if(this.getSize() <= this.a - 1) {
                break;
            }
            n0.removeFirst(snapshotStateList0);
        }
        snapshotStateList0.add(object0);
    }

    public final Object redo() {
        if(!this.getCanRedo$foundation_release()) {
            throw new IllegalStateException("It\'s an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        Object object0 = n0.removeLast(this.c);
        this.b.add(object0);
        return object0;
    }

    public final Object undo() {
        if(!this.getCanUndo$foundation_release()) {
            throw new IllegalStateException("It\'s an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        Object object0 = n0.removeLast(this.b);
        this.c.add(object0);
        return object0;
    }
}

