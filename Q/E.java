package q;

import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import java.util.ArrayList;

public final class e implements ViewTreeObserver.OnGlobalLayoutListener {
    public final j b;

    public e(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        j j0 = this.b;
        if(j0.isShowing()) {
            ArrayList arrayList0 = j0.j;
            if(arrayList0.size() > 0 && !((i)arrayList0.get(0)).window.isModal()) {
                if(j0.q != null && j0.q.isShown()) {
                    for(Object object0: arrayList0) {
                        ((i)object0).window.show();
                    }
                    return;
                }
                j0.dismiss();
            }
        }
    }
}

