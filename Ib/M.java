package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class m implements a {
    public final FrameLayout b;
    public final FragmentContainerView contentView;
    public final FrameLayout flRoot;

    public m(FrameLayout frameLayout0, FragmentContainerView fragmentContainerView0, FrameLayout frameLayout1) {
        super();
        this.b = frameLayout0;
        this.contentView = fragmentContainerView0;
        this.flRoot = frameLayout1;
    }

    public static m bind(View view0) {
        int v = T0.content_view;
        FragmentContainerView fragmentContainerView0 = (FragmentContainerView)b.findChildViewById(view0, v);
        if(fragmentContainerView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new m(((FrameLayout)view0), fragmentContainerView0, ((FrameLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.b;
    }

    public static m inflate(LayoutInflater layoutInflater0) {
        return m.inflate(layoutInflater0, null, false);
    }

    public static m inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_ocafe_profile_info, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return m.bind(view0);
    }
}

