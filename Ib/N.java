package Ib;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import net.daum.android.cafe.V0;

public final class n implements a {
    public final FragmentContainerView b;
    public final FragmentContainerView contentView;

    public n(FragmentContainerView fragmentContainerView0, FragmentContainerView fragmentContainerView1) {
        super();
        this.b = fragmentContainerView0;
        this.contentView = fragmentContainerView1;
    }

    public static n bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new n(((FragmentContainerView)view0), ((FragmentContainerView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FragmentContainerView getRoot() {
        return this.b;
    }

    public static n inflate(LayoutInflater layoutInflater0) {
        return n.inflate(layoutInflater0, null, false);
    }

    public static n inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_ocafe_profile_list, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return n.bind(view0);
    }
}

