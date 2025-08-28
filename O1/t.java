package O1;

import android.view.View;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.f1;
import androidx.viewpager2.widget.ViewPager2;

public final class t extends I0 {
    public final ViewPager2 f;

    public t(ViewPager2 viewPager20) {
        this.f = viewPager20;
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.I0
    public View findSnapView(f1 f10) {
        return this.f.isFakeDragging() ? null : super.findSnapView(f10);
    }
}

