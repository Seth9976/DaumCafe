package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class e3 implements a {
    public final RelativeLayout b;
    public final ImageView chatButton;
    public final ImageView closeButton;
    public final View guideLineBg;
    public final ImageView homeButton;
    public final ImageView manageButton;
    public final ImageView searchButton;

    public e3(RelativeLayout relativeLayout0, ImageView imageView0, ImageView imageView1, View view0, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        super();
        this.b = relativeLayout0;
        this.chatButton = imageView0;
        this.closeButton = imageView1;
        this.guideLineBg = view0;
        this.homeButton = imageView2;
        this.manageButton = imageView3;
        this.searchButton = imageView4;
    }

    public static e3 bind(View view0) {
        int v = T0.chat_button;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.close_button;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.guide_line_bg;
                View view3 = b.findChildViewById(view0, v);
                if(view3 != null) {
                    v = T0.home_button;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.manage_button;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ImageView)view5) != null) {
                            v = T0.search_button;
                            View view6 = b.findChildViewById(view0, v);
                            if(((ImageView)view6) != null) {
                                return new e3(((RelativeLayout)view0), ((ImageView)view1), ((ImageView)view2), view3, ((ImageView)view4), ((ImageView)view5), ((ImageView)view6));
                            }
                        }
                    }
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

    public static e3 inflate(LayoutInflater layoutInflater0) {
        return e3.inflate(layoutInflater0, null, false);
    }

    public static e3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_cafe_menu_titlebar, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return e3.bind(view0);
    }
}

