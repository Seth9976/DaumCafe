package O1;

import G0.H;
import G0.z;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

public final class p implements H {
    public final r a;

    public p(r r0) {
        super();
        this.a = r0;
    }

    @Override  // G0.H
    public boolean perform(View view0, z z0) {
        int v = ((ViewPager2)view0).getCurrentItem();
        ViewPager2 viewPager20 = this.a.d;
        if(viewPager20.isUserInputEnabled()) {
            viewPager20.c(v - 1, true);
        }
        return true;
    }
}

