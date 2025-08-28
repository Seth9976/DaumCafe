package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class q implements a {
    public final DrawerLayout b;
    public final FragmentContainerView contentView;
    public final DrawerLayout drawerLayout;
    public final FragmentContainerView drawerRightOcafe;

    public q(DrawerLayout drawerLayout0, FragmentContainerView fragmentContainerView0, DrawerLayout drawerLayout1, FragmentContainerView fragmentContainerView1) {
        super();
        this.b = drawerLayout0;
        this.contentView = fragmentContainerView0;
        this.drawerLayout = drawerLayout1;
        this.drawerRightOcafe = fragmentContainerView1;
    }

    public static q bind(View view0) {
        int v = T0.content_view;
        FragmentContainerView fragmentContainerView0 = (FragmentContainerView)b.findChildViewById(view0, v);
        if(fragmentContainerView0 != null) {
            int v1 = T0.drawer_right_ocafe;
            FragmentContainerView fragmentContainerView1 = (FragmentContainerView)b.findChildViewById(view0, v1);
            if(fragmentContainerView1 != null) {
                return new q(((DrawerLayout)view0), fragmentContainerView0, ((DrawerLayout)view0), fragmentContainerView1);
            }
            v = v1;
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public DrawerLayout getRoot() {
        return this.b;
    }

    public static q inflate(LayoutInflater layoutInflater0) {
        return q.inflate(layoutInflater0, null, false);
    }

    public static q inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_otable, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return q.bind(view0);
    }
}

