package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class l1 implements a {
    public final RelativeLayout b;
    public final TextView itemMyCafeButtonEdit;
    public final RelativeLayout itemMyCafeLayoutSection;
    public final TextView itemMyCafeTextSectionTitle;

    public l1(RelativeLayout relativeLayout0, TextView textView0, RelativeLayout relativeLayout1, TextView textView1) {
        super();
        this.b = relativeLayout0;
        this.itemMyCafeButtonEdit = textView0;
        this.itemMyCafeLayoutSection = relativeLayout1;
        this.itemMyCafeTextSectionTitle = textView1;
    }

    public static l1 bind(View view0) {
        int v = T0.item_my_cafe_button_edit;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 != null) {
            int v1 = T0.item_my_cafe_text_section_title;
            TextView textView1 = (TextView)b.findChildViewById(view0, v1);
            if(textView1 != null) {
                return new l1(((RelativeLayout)view0), textView0, ((RelativeLayout)view0), textView1);
            }
            v = v1;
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

    public static l1 inflate(LayoutInflater layoutInflater0) {
        return l1.inflate(layoutInflater0, null, false);
    }

    public static l1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_cafe_header, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return l1.bind(view0);
    }
}

