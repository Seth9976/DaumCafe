package O1;

import android.view.View;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.h1;

public final class k implements h1 {
    @Override  // androidx.recyclerview.widget.h1
    public void onChildViewAttachedToWindow(View view0) {
        g1 g10 = (g1)view0.getLayoutParams();
        if(g10.width != -1 || g10.height != -1) {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    @Override  // androidx.recyclerview.widget.h1
    public void onChildViewDetachedFromWindow(View view0) {
    }
}

