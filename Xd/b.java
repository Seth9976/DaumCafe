package xd;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import w0.t;

public final class b {
    public final ArrayList a;

    public b() {
        super();
        this.a = new ArrayList();
    }

    public b addDivider() {
        this.a.add(null);
        return this;
    }

    public b addItem(int v, int v1, Runnable runnable0) {
        return this.addItem(v, v1, false, runnable0);
    }

    public b addItem(int v, int v1, boolean z, Runnable runnable0) {
        a a0 = new a(v, v1, z, runnable0);
        this.a.add(a0);
        return this;
    }

    public View build(Context context0) {
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        View view0 = layoutInflater0.inflate(V0.cafe_linear_menu, null);
        ArrayList arrayList0 = this.a;
        if(arrayList0.isEmpty()) {
            return view0;
        }
        Resources resources0 = context0.getResources();
        Resources.Theme resources$Theme0 = context0.getTheme();
        ViewGroup viewGroup0 = (ViewGroup)view0.findViewById(T0.cafe_linear_menu);
        for(Object object0: arrayList0) {
            a a0 = (a)object0;
            if(a0 == null) {
                layoutInflater0.inflate(V0.cafe_linear_menu_divider, viewGroup0, true);
            }
            else {
                View view1 = layoutInflater0.inflate(V0.cafe_linear_menu_item, viewGroup0, false);
                boolean z = a0.c;
                if(z) {
                    view1.setBackgroundResource(S0.ripple_item_alertpress_solid_white);
                }
                int v = a0.a;
                if(v != 0) {
                    ((ImageView)view1.findViewById(T0.cafe_linear_menu_item_icon)).setImageResource(v);
                }
                int v1 = a0.b;
                if(v1 != 0 || z) {
                    TextView textView0 = (TextView)view1.findViewById(T0.cafe_linear_menu_item_title);
                    if(v1 != 0) {
                        textView0.setText(v1);
                    }
                    if(z) {
                        textView0.setTextColor(t.getColor(resources0, Q0.type_red, resources$Theme0));
                    }
                }
                if(a0.d != null) {
                    view1.setOnClickListener(new v5.a(a0, 5));
                }
                viewGroup0.addView(view1);
            }
        }
        return view0;
    }
}

