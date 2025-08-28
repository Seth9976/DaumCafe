package net.daum.android.cafe.activity.cafe.view;

public final class a implements Runnable {
    public final int b;
    public final CafeViewController c;

    public a(CafeViewController cafeViewController0, int v) {
        this.b = v;
        this.c = cafeViewController0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                this.c.b.drawerLayout.closeDrawer(0x800005);
                return;
            }
            case 1: {
                this.c.b.drawerLayout.openDrawer(0x800005);
                return;
            }
            default: {
                this.c.b.menuLayout.sendAccessibilityEventOnCloseButton();
            }
        }
    }
}

