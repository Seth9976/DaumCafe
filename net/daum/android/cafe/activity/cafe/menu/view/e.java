package net.daum.android.cafe.activity.cafe.menu.view;

import U7.a;

public final class e implements a {
    public final int b;
    public final CafeMenuProfile c;

    public e(CafeMenuProfile cafeMenuProfile0, int v) {
        this.b = v;
        this.c = cafeMenuProfile0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return CafeMenuProfile.b(this.c);
            }
            case 1: {
                return CafeMenuProfile.a(this.c);
            }
            default: {
                return CafeMenuProfile.c(this.c);
            }
        }
    }
}

