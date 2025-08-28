package r;

import android.view.View.OnFocusChangeListener;
import android.view.View;
import androidx.appcompat.widget.f;

public final class z1 implements View.OnFocusChangeListener {
    public final f b;

    public z1(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
        f f0 = this.b;
        View.OnFocusChangeListener view$OnFocusChangeListener0 = f0.L;
        if(view$OnFocusChangeListener0 != null) {
            view$OnFocusChangeListener0.onFocusChange(f0, z);
        }
    }
}

