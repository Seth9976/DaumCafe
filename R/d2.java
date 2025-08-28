package r;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.Window.Callback;
import q.a;

public final class d2 implements View.OnClickListener {
    public final a b;
    public final f2 c;

    public d2(f2 f20) {
        super();
        this.c = f20;
        this.b = new a(f20.a.getContext(), 0, 0x102002C, 0, 0, f20.j);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        Window.Callback window$Callback0 = this.c.m;
        if(window$Callback0 != null && this.c.n) {
            window$Callback0.onMenuItemSelected(0, this.b);
        }
    }
}

