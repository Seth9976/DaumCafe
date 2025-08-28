package v9;

import O1.n;

public final class q extends n {
    public final r a;

    public q(r r0) {
        this.a = r0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        r r0 = this.a;
        if(v == 0) {
            r.access$startAutoSlide(r0);
            return;
        }
        r.access$stopAutoSlide(r0);
    }
}

