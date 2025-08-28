package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.V0;

public final class g implements a {
    public final FragmentContainerView b;
    public final FragmentContainerView fragmentContainer;

    public g(FragmentContainerView fragmentContainerView0, FragmentContainerView fragmentContainerView1) {
        super();
        this.b = fragmentContainerView0;
        this.fragmentContainer = fragmentContainerView1;
    }

    public static g bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new g(((FragmentContainerView)view0), ((FragmentContainerView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FragmentContainerView getRoot() {
        return this.b;
    }

    public static g inflate(LayoutInflater layoutInflater0) {
        return g.inflate(layoutInflater0, null, false);
    }

    public static g inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_image_viewer, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return g.bind(view0);
    }
}

