package H1;

import android.view.View;
import android.view.WindowId;

public final class k0 {
    public final WindowId a;

    public k0(View view0) {
        super();
        this.a = view0.getWindowId();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof k0 && ((k0)object0).a.equals(this.a);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

