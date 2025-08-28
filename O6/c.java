package O6;

import B6.e;
import B6.f;
import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

public final class c implements a {
    public final RelativeLayout b;
    public final RelativeLayout rlBack;
    public final RelativeLayout rlGoStore;
    public final TextView tvTitle;

    public c(RelativeLayout relativeLayout0, RelativeLayout relativeLayout1, RelativeLayout relativeLayout2, TextView textView0) {
        super();
        this.b = relativeLayout0;
        this.rlBack = relativeLayout1;
        this.rlGoStore = relativeLayout2;
        this.tvTitle = textView0;
    }

    public static c bind(View view0) {
        int v = e.rl_back;
        RelativeLayout relativeLayout0 = (RelativeLayout)view0.findViewById(v);
        if(relativeLayout0 != null) {
            v = e.rl_go_store;
            RelativeLayout relativeLayout1 = (RelativeLayout)view0.findViewById(v);
            if(relativeLayout1 != null) {
                v = e.tv_title;
                TextView textView0 = (TextView)view0.findViewById(v);
                if(textView0 != null) {
                    return new c(((RelativeLayout)view0), relativeLayout0, relativeLayout1, textView0);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static c inflate(LayoutInflater layoutInflater0) {
        return c.inflate(layoutInflater0, null, false);
    }

    public static c inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(f.layout_custom_bar, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return c.bind(view0);
    }
}

