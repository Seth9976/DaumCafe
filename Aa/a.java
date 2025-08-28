package aa;

import androidx.activity.G;
import net.daum.android.cafe.activity.createcafe.CreateCafeActivity;

public final class a extends G {
    public final CreateCafeActivity a;

    public a(CreateCafeActivity createCafeActivity0) {
        this.a = createCafeActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        f f0 = CreateCafeActivity.access$getCreateCafeView$p(this.a);
        if(f0 != null) {
            ((w)f0).onBackPressed();
        }
    }
}

