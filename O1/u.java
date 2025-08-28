package O1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public final class u extends RecyclerView {
    public final ViewPager2 b;

    public u(ViewPager2 viewPager20, Context context0) {
        this.b = viewPager20;
        super(context0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public CharSequence getAccessibilityClassName() {
        this.b.u.getClass();
        return super.getAccessibilityClassName();
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setFromIndex(this.b.e);
        accessibilityEvent0.setToIndex(this.b.e);
        this.b.u.onRvInitializeAccessibilityEvent(accessibilityEvent0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.RecyclerView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return this.b.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.RecyclerView
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return this.b.isUserInputEnabled() && super.onTouchEvent(motionEvent0);
    }
}

