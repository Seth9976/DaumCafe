package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class u0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clRoot;
    public final OcafeInputTextLayout inputText;
    public final CafeSimpleTopNavigationBar navigationBar;

    public u0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, OcafeInputTextLayout ocafeInputTextLayout0, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0) {
        super();
        this.b = constraintLayout0;
        this.clRoot = constraintLayout1;
        this.inputText = ocafeInputTextLayout0;
        this.navigationBar = cafeSimpleTopNavigationBar0;
    }

    public static u0 bind(View view0) {
        int v = T0.input_text;
        OcafeInputTextLayout ocafeInputTextLayout0 = (OcafeInputTextLayout)b.findChildViewById(view0, v);
        if(ocafeInputTextLayout0 != null) {
            v = T0.navigation_bar;
            CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0 = (CafeSimpleTopNavigationBar)b.findChildViewById(view0, v);
            if(cafeSimpleTopNavigationBar0 != null) {
                return new u0(((ConstraintLayout)view0), ((ConstraintLayout)view0), ocafeInputTextLayout0, cafeSimpleTopNavigationBar0);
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

    public static u0 inflate(LayoutInflater layoutInflater0) {
        return u0.inflate(layoutInflater0, null, false);
    }

    public static u0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_create_otable_edit_description, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return u0.bind(view0);
    }
}

