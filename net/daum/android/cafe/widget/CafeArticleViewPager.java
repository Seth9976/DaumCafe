package net.daum.android.cafe.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class CafeArticleViewPager extends ViewPager {
    public boolean i0;

    public CafeArticleViewPager(Context context0) {
        super(context0);
        this.i0 = true;
    }

    public CafeArticleViewPager(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.i0 = true;
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        if(this.i0) {
            try {
                return super.onInterceptTouchEvent(motionEvent0);
            }
            catch(IllegalArgumentException unused_ex) {
            }
        }
        return false;
    }

    @Override  // androidx.viewpager.widget.ViewPager
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.i0) {
            try {
                return super.onTouchEvent(motionEvent0);
            }
            catch(IllegalArgumentException unused_ex) {
            }
        }
        return false;
    }

    public void setEnablePager(boolean z) {
        this.i0 = z;
    }
}

