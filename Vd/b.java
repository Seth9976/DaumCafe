package vd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

public class b extends a {
    public Context e;
    public g f;

    public b() {
        super();
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        Context context0 = this.e;
        if(context0 != null) {
            g g0 = this.f;
            if(g0 != null) {
                if(view0 == null) {
                    view0 = (View)g0.build(context0);
                }
                else if(!(view0 instanceof f)) {
                    view0 = (View)g0.build(context0);
                }
                view0.setId(v + 10000);
                if(this.isEnabled(v)) {
                    Object object0 = this.getItem(v);
                    if(object0 != null) {
                        ((f)view0).bind(this, object0, v);
                    }
                }
                return view0;
            }
        }
        return null;
    }

    public void initialize(Context context0, g g0) {
        this.e = context0;
        this.f = g0;
    }
}

