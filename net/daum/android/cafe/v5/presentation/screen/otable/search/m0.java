package net.daum.android.cafe.v5.presentation.screen.otable.search;

import net.daum.android.cafe.activity.search.result.post.D;

public final class m0 extends i0 {
    public static final int $stable;
    public static final l0 Companion;

    static {
        m0.Companion = new l0(null);
        m0.$stable = 8;
    }

    public m0() {
        super(null, false, 0, 7, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final boolean contains(Object object0) {
        return object0 instanceof D ? this.contains(((D)object0)) : false;
    }

    public boolean contains(D d0) {
        return super.contains(d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final int indexOf(Object object0) {
        return object0 instanceof D ? this.indexOf(((D)object0)) : -1;
    }

    public int indexOf(D d0) {
        return super.indexOf(d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final int lastIndexOf(Object object0) {
        return object0 instanceof D ? this.lastIndexOf(((D)object0)) : -1;
    }

    public int lastIndexOf(D d0) {
        return super.lastIndexOf(d0);
    }

    public final D remove(int v) {
        return this.removeAt(v);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.i0
    public final boolean remove(Object object0) {
        return object0 instanceof D ? this.remove(((D)object0)) : false;
    }

    public boolean remove(D d0) {
        return super.remove(d0);
    }

    public D removeAt(int v) {
        return (D)super.removeAt(v);
    }
}

