package g9;

import androidx.activity.G;
import net.daum.android.cafe.activity.cafe.apply.ApplyWriteActivity;

public final class x extends G {
    public final ApplyWriteActivity a;

    public x(ApplyWriteActivity applyWriteActivity0) {
        this.a = applyWriteActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.y.checkisModified();
    }
}

