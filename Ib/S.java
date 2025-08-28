package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingTextItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

public final class s implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clRoot;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final ScrollView scrollView;
    public final GeneralSettingCheckBoxItemView wscbivAllowCopy;
    public final GeneralSettingTextItemView wscbivAllowSearch;
    public final GeneralSettingValueItemView wsvivPhotoSize;

    public s(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, ScrollView scrollView0, GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0, GeneralSettingTextItemView generalSettingTextItemView0, GeneralSettingValueItemView generalSettingValueItemView0) {
        super();
        this.b = constraintLayout0;
        this.clRoot = constraintLayout1;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.scrollView = scrollView0;
        this.wscbivAllowCopy = generalSettingCheckBoxItemView0;
        this.wscbivAllowSearch = generalSettingTextItemView0;
        this.wsvivPhotoSize = generalSettingValueItemView0;
    }

    public static s bind(View view0) {
        int v = T0.navigation_bar;
        View view1 = b.findChildViewById(view0, v);
        if(((CafeSimpleTopNavigationBar)view1) != null) {
            v = T0.scroll_view;
            View view2 = b.findChildViewById(view0, v);
            if(((ScrollView)view2) != null) {
                v = T0.wscbiv_allow_copy;
                View view3 = b.findChildViewById(view0, v);
                if(((GeneralSettingCheckBoxItemView)view3) != null) {
                    v = T0.wscbiv_allow_search;
                    View view4 = b.findChildViewById(view0, v);
                    if(((GeneralSettingTextItemView)view4) != null) {
                        v = T0.wsviv_photo_size;
                        View view5 = b.findChildViewById(view0, v);
                        if(((GeneralSettingValueItemView)view5) != null) {
                            return new s(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((CafeSimpleTopNavigationBar)view1), ((ScrollView)view2), ((GeneralSettingCheckBoxItemView)view3), ((GeneralSettingTextItemView)view4), ((GeneralSettingValueItemView)view5));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static s inflate(LayoutInflater layoutInflater0) {
        return s.inflate(layoutInflater0, null, false);
    }

    public static s inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_otable_write_setting, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return s.bind(view0);
    }
}

