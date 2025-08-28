package c0;

import android.text.SegmentFinder;

public final class a extends SegmentFinder {
    public final g a;

    public a(g g0) {
        this.a = g0;
        super();
    }

    @Override  // android.text.SegmentFinder
    public int nextEndBoundary(int v) {
        return this.a.nextEndBoundary(v);
    }

    @Override  // android.text.SegmentFinder
    public int nextStartBoundary(int v) {
        return this.a.nextStartBoundary(v);
    }

    @Override  // android.text.SegmentFinder
    public int previousEndBoundary(int v) {
        return this.a.previousEndBoundary(v);
    }

    @Override  // android.text.SegmentFinder
    public int previousStartBoundary(int v) {
        return this.a.previousStartBoundary(v);
    }
}

