package U2;

import android.content.Context;
import android.view.View;

public final class s implements j {
    public final r a;

    public s(r r0) {
        super();
        this.a = r0;
    }

    @Override  // U2.j
    public boolean transition(Object object0, i i0) {
        View view0 = ((T2.r)i0).getView();
        if(view0 != null) {
            view0.clearAnimation();
            Context context0 = view0.getContext();
            view0.startAnimation(this.a.build(context0));
        }
        return false;
    }
}

