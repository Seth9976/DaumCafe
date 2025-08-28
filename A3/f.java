package a3;

import android.view.View;
import com.kakao.kphotopicker.R.animator;

public abstract class f {
    public final View a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;

    public f(View view0) {
        super();
        this.b = animator.fastscroll__default_show;
        this.c = animator.fastscroll__default_hide;
        this.d = 1000;
        this.e = 0.5f;
        this.f = 0.5f;
        this.a = view0;
    }

    public abstract h build();

    public f withHideAnimator(int v) {
        this.c = v;
        return this;
    }

    public f withHideDelay(int v) {
        this.d = v;
        return this;
    }

    public f withPivotX(float f) {
        this.e = f;
        return this;
    }

    public f withPivotY(float f) {
        this.f = f;
        return this;
    }

    public f withShowAnimator(int v) {
        this.b = v;
        return this;
    }
}

