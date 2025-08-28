package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class d3 implements a {
    public final RelativeLayout b;
    public final ImageView editButton;
    public final Button joinButton;
    public final RelativeLayout joinLayout;
    public final ImageView profileImage;
    public final RelativeLayout profileLayout;
    public final TextView roleNameText;
    public final TextView userNameText;

    public d3(RelativeLayout relativeLayout0, ImageView imageView0, Button button0, RelativeLayout relativeLayout1, ImageView imageView1, RelativeLayout relativeLayout2, TextView textView0, TextView textView1) {
        super();
        this.b = relativeLayout0;
        this.editButton = imageView0;
        this.joinButton = button0;
        this.joinLayout = relativeLayout1;
        this.profileImage = imageView1;
        this.profileLayout = relativeLayout2;
        this.roleNameText = textView0;
        this.userNameText = textView1;
    }

    public static d3 bind(View view0) {
        int v = T0.edit_button;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.join_button;
            View view2 = b.findChildViewById(view0, v);
            if(((Button)view2) != null) {
                v = T0.join_layout;
                View view3 = b.findChildViewById(view0, v);
                if(((RelativeLayout)view3) != null) {
                    v = T0.profile_image;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.profile_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((RelativeLayout)view5) != null) {
                            v = T0.role_name_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                v = T0.user_name_text;
                                View view7 = b.findChildViewById(view0, v);
                                if(((TextView)view7) != null) {
                                    return new d3(((RelativeLayout)view0), ((ImageView)view1), ((Button)view2), ((RelativeLayout)view3), ((ImageView)view4), ((RelativeLayout)view5), ((TextView)view6), ((TextView)view7));
                                }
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

    public static d3 inflate(LayoutInflater layoutInflater0) {
        return d3.inflate(layoutInflater0, null, false);
    }

    public static d3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.view_cafe_menu_profile, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return d3.bind(view0);
    }
}

