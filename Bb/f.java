package Bb;

import androidx.activity.G;

public final class f extends G {
    public final g a;

    public f(g g0) {
        this.a = g0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.getParentFragmentManager().popBackStack();
    }
}

