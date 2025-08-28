package Q4;

import android.view.View;
import androidx.core.view.G0;

public final class s {
    public final View a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;

    public s(View view0) {
        super();
        this.f = true;
        this.g = true;
        this.a = view0;
    }

    public final void a() {
        int v = this.d;
        int v1 = this.a.getTop();
        G0.offsetTopAndBottom(this.a, v - (v1 - this.b));
        int v2 = this.e;
        int v3 = this.a.getLeft();
        G0.offsetLeftAndRight(this.a, v2 - (v3 - this.c));
    }

    public int getLayoutLeft() {
        return this.c;
    }

    public int getLayoutTop() {
        return this.b;
    }

    public int getLeftAndRightOffset() {
        return this.e;
    }

    public int getTopAndBottomOffset() {
        return this.d;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.g;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.f;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        this.g = z;
    }

    public boolean setLeftAndRightOffset(int v) {
        if(this.g && this.e != v) {
            this.e = v;
            this.a();
            return true;
        }
        return false;
    }

    public boolean setTopAndBottomOffset(int v) {
        if(this.f && this.d != v) {
            this.d = v;
            this.a();
            return true;
        }
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        this.f = z;
    }
}

