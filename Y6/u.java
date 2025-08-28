package y6;

import android.view.View;

public abstract class u {
    public abstract int bottom();

    public static u create(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        return new c(view0, v, v1, v2, v3, v4, v5, v6, v7);
    }

    public abstract int left();

    public abstract int oldBottom();

    public abstract int oldLeft();

    public abstract int oldRight();

    public abstract int oldTop();

    public abstract int right();

    public abstract int top();

    public abstract View view();
}

