package L1;

import G0.u;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.b;
import androidx.viewpager.widget.ViewPager;

public final class i extends b {
    public final ViewPager d;

    public i(ViewPager viewPager0) {
        this.d = viewPager0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        boolean z = true;
        super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
        accessibilityEvent0.setClassName(ViewPager.class.getName());
        ViewPager viewPager0 = this.d;
        if(viewPager0.f == null || viewPager0.f.getCount() <= 1) {
            z = false;
        }
        accessibilityEvent0.setScrollable(z);
        if(accessibilityEvent0.getEventType() == 0x1000) {
            a a0 = viewPager0.f;
            if(a0 != null) {
                accessibilityEvent0.setItemCount(a0.getCount());
                accessibilityEvent0.setFromIndex(viewPager0.g);
                accessibilityEvent0.setToIndex(viewPager0.g);
            }
        }
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setClassName(ViewPager.class.getName());
        ViewPager viewPager0 = this.d;
        u0.setScrollable(viewPager0.f != null && viewPager0.f.getCount() > 1);
        if(viewPager0.canScrollHorizontally(1)) {
            u0.addAction(0x1000);
        }
        if(viewPager0.canScrollHorizontally(-1)) {
            u0.addAction(0x2000);
        }
    }

    @Override  // androidx.core.view.b
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        if(super.performAccessibilityAction(view0, v, bundle0)) {
            return true;
        }
        ViewPager viewPager0 = this.d;
        switch(v) {
            case 0x1000: {
                if(viewPager0.canScrollHorizontally(1)) {
                    viewPager0.setCurrentItem(viewPager0.g + 1);
                    return true;
                }
                return false;
            }
            case 0x2000: {
                if(viewPager0.canScrollHorizontally(-1)) {
                    viewPager0.setCurrentItem(viewPager0.g - 1);
                    return true;
                }
                return false;
            }
            default: {
                return false;
            }
        }
    }
}

