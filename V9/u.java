package v9;

import O1.n;

public final class u extends n {
    public final v a;

    public u(v v0) {
        this.a = v0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        v v1 = this.a;
        if(v == 0) {
            v.access$startAutoSlide(v1);
            return;
        }
        v.access$stopAutoSlide(v1);
    }
}

