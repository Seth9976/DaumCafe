package U6;

import V6.c;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

public final class f implements c {
    public final ViewPager a;
    public final g b;

    public f(g g0, ViewPager viewPager0) {
        super();
        this.b = g0;
        this.a = viewPager0;
    }

    @Override  // V6.c
    public void onTabClicked(int v) {
        this.a.setCurrentItem(v, false);
    }

    @Override  // V6.c
    public void onTabDeleted(List list0, int v) {
        this.b.c.setItems(list0);
        this.a.setCurrentItem(v);
    }

    @Override  // V6.c
    public void onTabMoved(List list0, int v) {
        g g0 = this.b;
        g0.c.setItems(list0);
        ViewPager viewPager0 = this.a;
        if(viewPager0.getCurrentItem() != v) {
            viewPager0.setCurrentItem(v);
            return;
        }
        V6.f f0 = g0.e.getItem(v);
        if(f0 != null) {
            f0.onSelected();
        }
    }
}

