package u5;

import L1.a;
import L1.j;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

public final class d implements j {
    public boolean a;
    public final TabLayout b;

    public d(TabLayout tabLayout0) {
        super();
        this.b = tabLayout0;
    }

    @Override  // L1.j
    public void onAdapterChanged(ViewPager viewPager0, a a0, a a1) {
        TabLayout tabLayout0 = this.b;
        if(tabLayout0.P == viewPager0) {
            tabLayout0.i(a1, this.a);
        }
    }
}

