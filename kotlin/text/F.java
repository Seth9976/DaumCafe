package kotlin.text;

import V7.a;
import Z7.B;
import Z7.q;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.A;

public final class f implements a, Iterator {
    public int b;
    public int c;
    public int d;
    public q e;
    public int f;
    public final g g;

    public f(g g0) {
        super();
        this.g = g0;
        this.b = -1;
        int v = B.coerceIn(g.access$getStartIndex$p(g0), 0, g.access$getInput$p(g0).length());
        this.c = v;
        this.d = v;
    }

    public final void a() {
        int v = 0;
        if(this.d < 0) {
            this.b = 0;
            this.e = null;
            return;
        }
        g g0 = this.g;
        if(g.access$getLimit$p(g0) > 0) {
            int v1 = this.f + 1;
            this.f = v1;
            if(v1 >= g.access$getLimit$p(g0)) {
                this.e = new q(this.c, T.getLastIndex(g.access$getInput$p(g0)));
                this.d = -1;
                this.b = 1;
                return;
            }
            goto label_13;
        }
        else {
        label_13:
            if(this.d > g.access$getInput$p(g0).length()) {
                this.e = new q(this.c, T.getLastIndex(g.access$getInput$p(g0)));
                this.d = -1;
            }
            else {
                Pair pair0 = (Pair)g.access$getGetNextMatch$p(g0).invoke(g.access$getInput$p(g0), this.d);
                if(pair0 == null) {
                    this.e = new q(this.c, T.getLastIndex(g.access$getInput$p(g0)));
                    this.d = -1;
                }
                else {
                    int v2 = ((Number)pair0.component1()).intValue();
                    int v3 = ((Number)pair0.component2()).intValue();
                    this.e = B.until(this.c, v2);
                    int v4 = v2 + v3;
                    this.c = v4;
                    if(v3 == 0) {
                        v = 1;
                    }
                    this.d = v4 + v;
                }
            }
        }
        this.b = 1;
    }

    public final int getCounter() {
        return this.f;
    }

    public final int getCurrentStartIndex() {
        return this.c;
    }

    public final q getNextItem() {
        return this.e;
    }

    public final int getNextSearchIndex() {
        return this.d;
    }

    public final int getNextState() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        if(this.b == -1) {
            this.a();
        }
        return this.b == 1;
    }

    public q next() {
        if(this.b == -1) {
            this.a();
        }
        if(this.b == 0) {
            throw new NoSuchElementException();
        }
        q q0 = this.e;
        A.checkNotNull(q0, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.e = null;
        this.b = -1;
        return q0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setCounter(int v) {
        this.f = v;
    }

    public final void setCurrentStartIndex(int v) {
        this.c = v;
    }

    public final void setNextItem(q q0) {
        this.e = q0;
    }

    public final void setNextSearchIndex(int v) {
        this.d = v;
    }

    public final void setNextState(int v) {
        this.b = v;
    }
}

