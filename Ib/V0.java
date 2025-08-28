package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class v0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clRoot;
    public final OcafeInputTextLayout inputText;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final RecyclerView rcvRecommendTables;

    public v0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, OcafeInputTextLayout ocafeInputTextLayout0, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, RecyclerView recyclerView0) {
        super();
        this.b = constraintLayout0;
        this.clRoot = constraintLayout1;
        this.inputText = ocafeInputTextLayout0;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.rcvRecommendTables = recyclerView0;
    }

    public static v0 bind(View view0) {
        int v = T0.input_text;
        View view1 = b.findChildViewById(view0, v);
        if(((OcafeInputTextLayout)view1) != null) {
            v = T0.navigation_bar;
            View view2 = b.findChildViewById(view0, v);
            if(((CafeSimpleTopNavigationBar)view2) != null) {
                v = T0.rcv_recommend_tables;
                View view3 = b.findChildViewById(view0, v);
                if(((RecyclerView)view3) != null) {
                    return new v0(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((OcafeInputTextLayout)view1), ((CafeSimpleTopNavigationBar)view2), ((RecyclerView)view3));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static v0 inflate(LayoutInflater layoutInflater0) {
        return v0.inflate(layoutInflater0, null, false);
    }

    public static v0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_create_otable_edit_name, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return v0.bind(view0);
    }
}

