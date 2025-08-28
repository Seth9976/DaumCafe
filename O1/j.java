package O1;

import androidx.viewpager2.widget.ViewPager2;

public final class j extends n {
    public final ViewPager2 a;

    public j(ViewPager2 viewPager20) {
        this.a = viewPager20;
        super();
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        ViewPager2 viewPager20 = this.a;
        viewPager20.clearFocus();
        if(viewPager20.hasFocus()) {
            viewPager20.k.requestFocus(2);
        }
    }
}

