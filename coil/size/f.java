package coil.size;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class f implements k {
    public final Context b;

    public f(Context context0) {
        super();
        this.b = context0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f && A.areEqual(this.b, ((f)object0).b);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // coil.size.k
    public Object size(d d0) {
        DisplayMetrics displayMetrics0 = this.b.getResources().getDisplayMetrics();
        c c0 = a.Dimension(Math.max(displayMetrics0.widthPixels, displayMetrics0.heightPixels));
        return new j(c0, c0);
    }
}

