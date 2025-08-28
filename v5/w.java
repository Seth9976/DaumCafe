package v5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.core.view.G0;
import d5.b;
import y0.c;

public final class w extends ArrayAdapter {
    public ColorStateList b;
    public ColorStateList c;
    public final x d;

    public w(x x0, Context context0, int v, String[] arr_s) {
        this.d = x0;
        super(context0, v, arr_s);
        this.a();
    }

    public final void a() {
        ColorStateList colorStateList2;
        x x0 = this.d;
        ColorStateList colorStateList0 = x0.m;
        ColorStateList colorStateList1 = null;
        if(colorStateList0 == null) {
            colorStateList2 = null;
        }
        else {
            int[] arr_v = {0x10100A7};
            int[] arr_v1 = {colorStateList0.getColorForState(arr_v, 0), 0};
            colorStateList2 = new ColorStateList(new int[][]{arr_v, new int[0]}, arr_v1);
        }
        this.c = colorStateList2;
        if(x0.l != 0 && x0.m != null) {
            int[] arr_v2 = {0x1010367, 0xFEFEFF59};
            int[] arr_v3 = {0x10100A1, 0xFEFEFF59};
            int v = x0.m.getColorForState(arr_v3, 0);
            int v1 = x0.m.getColorForState(arr_v2, 0);
            int[] arr_v4 = {b.layer(x0.l, v), b.layer(x0.l, v1), x0.l};
            colorStateList1 = new ColorStateList(new int[][]{arr_v3, arr_v2, new int[0]}, arr_v4);
        }
        this.b = colorStateList1;
    }

    @Override  // android.widget.ArrayAdapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        View view1 = super.getView(v, view0, viewGroup0);
        if(view1 instanceof TextView) {
            x x0 = this.d;
            Drawable drawable0 = null;
            if(x0.getText().toString().contentEquals(((TextView)view1).getText()) && x0.l != 0) {
                ColorDrawable colorDrawable0 = new ColorDrawable(x0.l);
                if(this.c == null) {
                    drawable0 = colorDrawable0;
                }
                else {
                    c.setTintList(colorDrawable0, this.b);
                    drawable0 = new RippleDrawable(this.c, colorDrawable0, null);
                }
            }
            G0.setBackground(((TextView)view1), drawable0);
        }
        return view1;
    }
}

