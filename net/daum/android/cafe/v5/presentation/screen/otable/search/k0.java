package net.daum.android.cafe.v5.presentation.screen.otable.search;

import net.daum.android.cafe.activity.search.result.post.y;

public final class k0 extends i0 {
    public static final int $stable;
    public static final j0 Companion;

    static {
        k0.Companion = new j0(null);
        k0.$stable = 8;
    }

    public k0() {
        super(null, false, 0, 7, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final boolean contains(Object object0) {
        return object0 instanceof y ? this.contains(((y)object0)) : false;
    }

    public boolean contains(y y0) {
        return super.contains(y0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final int indexOf(Object object0) {
        return object0 instanceof y ? this.indexOf(((y)object0)) : -1;
    }

    public int indexOf(y y0) {
        return super.indexOf(y0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final int lastIndexOf(Object object0) {
        return object0 instanceof y ? this.lastIndexOf(((y)object0)) : -1;
    }

    public int lastIndexOf(y y0) {
        return super.lastIndexOf(y0);
    }

    public final y remove(int v) {
        return this.removeAt(v);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final boolean remove(Object object0) {
        return object0 instanceof y ? this.remove(((y)object0)) : false;
    }

    public boolean remove(y y0) {
        return super.remove(y0);
    }

    public y removeAt(int v) {
        return (y)super.removeAt(v);
    }
}

