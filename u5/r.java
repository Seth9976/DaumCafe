package u5;

import androidx.viewpager2.widget.ViewPager2;

public final class r implements f {
    public final ViewPager2 a;
    public final boolean b;

    public r(ViewPager2 viewPager20, boolean z) {
        super();
        this.a = viewPager20;
        this.b = z;
    }

    @Override  // u5.f
    public void onTabReselected(j j0) {
    }

    @Override  // u5.f
    public void onTabSelected(j j0) {
        this.a.setCurrentItem(j0.getPosition(), this.b);
    }

    @Override  // u5.f
    public void onTabUnselected(j j0) {
    }
}

