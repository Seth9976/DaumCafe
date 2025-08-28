package L1;

import androidx.viewpager.widget.ViewPager;

public final class d implements Runnable {
    public final ViewPager b;

    public d(ViewPager viewPager0) {
        super();
        this.b = viewPager0;
    }

    @Override
    public void run() {
        this.b.setScrollState(0);
        this.b.q();
    }
}

