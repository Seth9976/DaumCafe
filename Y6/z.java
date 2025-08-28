package y6;

import android.view.View;

public abstract class z {
    public static z create(View view0, int v, int v1, int v2, int v3) {
        return new d(view0, v, v1, v2, v3);
    }

    public abstract int oldScrollX();

    public abstract int oldScrollY();

    public abstract int scrollX();

    public abstract int scrollY();

    public abstract View view();
}

