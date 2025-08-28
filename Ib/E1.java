package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class e1 implements a {
    public final LinearLayout b;
    public final ImageView fragmentSearchableSelectBoardHeaderCafeIcon;
    public final TextView fragmentSearchableSelectBoardHeaderCafeName;

    public e1(LinearLayout linearLayout0, ImageView imageView0, TextView textView0) {
        super();
        this.b = linearLayout0;
        this.fragmentSearchableSelectBoardHeaderCafeIcon = imageView0;
        this.fragmentSearchableSelectBoardHeaderCafeName = textView0;
    }

    public static e1 bind(View view0) {
        int v = T0.fragment_searchable_select_board_header_cafe_icon;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = T0.fragment_searchable_select_board_header_cafe_name;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                return new e1(((LinearLayout)view0), imageView0, textView0);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static e1 inflate(LayoutInflater layoutInflater0) {
        return e1.inflate(layoutInflater0, null, false);
    }

    public static e1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_searchable_select_header_cafe_info, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return e1.bind(view0);
    }
}

