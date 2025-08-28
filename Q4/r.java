package Q4;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import q0.c;

public class r extends c {
    public s b;
    public int c;
    public int d;

    public r() {
        super();
        this.c = 0;
        this.d = 0;
    }

    public r(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.c = 0;
        this.d = 0;
    }

    public int a() {
        return this.getTopAndBottomOffset();
    }

    public void b(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        coordinatorLayout0.onLayoutChild(view0, v);
    }

    public int getLeftAndRightOffset() {
        return this.b == null ? 0 : this.b.getLeftAndRightOffset();
    }

    public int getTopAndBottomOffset() {
        return this.b == null ? 0 : this.b.getTopAndBottomOffset();
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.b != null && this.b.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        return this.b != null && this.b.isVerticalOffsetEnabled();
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        this.b(coordinatorLayout0, view0, v);
        if(this.b == null) {
            this.b = new s(view0);
        }
        s s0 = this.b;
        s0.b = s0.a.getTop();
        s0.c = s0.a.getLeft();
        this.b.a();
        int v1 = this.c;
        if(v1 != 0) {
            this.b.setTopAndBottomOffset(v1);
            this.c = 0;
        }
        int v2 = this.d;
        if(v2 != 0) {
            this.b.setLeftAndRightOffset(v2);
            this.d = 0;
        }
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        s s0 = this.b;
        if(s0 != null) {
            s0.setHorizontalOffsetEnabled(z);
        }
    }

    public boolean setLeftAndRightOffset(int v) {
        s s0 = this.b;
        if(s0 != null) {
            return s0.setLeftAndRightOffset(v);
        }
        this.d = v;
        return false;
    }

    public boolean setTopAndBottomOffset(int v) {
        s s0 = this.b;
        if(s0 != null) {
            return s0.setTopAndBottomOffset(v);
        }
        this.c = v;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        s s0 = this.b;
        if(s0 != null) {
            s0.setVerticalOffsetEnabled(z);
        }
    }
}

