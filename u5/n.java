package u5;

import androidx.viewpager.widget.ViewPager;

public final class n implements f {
    public final ViewPager a;

    public n(ViewPager viewPager0) {
        super();
        this.a = viewPager0;
    }

    @Override  // u5.f
    public void onTabReselected(j j0) {
    }

    @Override  // u5.f
    public void onTabSelected(j j0) {
        this.a.setCurrentItem(j0.getPosition());
    }

    @Override  // u5.f
    public void onTabUnselected(j j0) {
    }
}

