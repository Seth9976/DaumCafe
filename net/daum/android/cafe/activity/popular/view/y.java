package net.daum.android.cafe.activity.popular.view;

import Ga.b;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;

public final class y implements View.OnClickListener {
    public final int b;
    public final CafeNewBaseFragment c;

    public y(CafeNewBaseFragment cafeNewBaseFragment0, int v) {
        this.b = v;
        this.c = cafeNewBaseFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        J j0;
        CafeNewBaseFragment cafeNewBaseFragment0 = this.c;
        switch(this.b) {
            case 0: {
                int v = ((PopularMainFragment)cafeNewBaseFragment0).n().fragmentPopularViewpager.getCurrentItem();
                ((PopularMainFragment)cafeNewBaseFragment0).n().fragmentPopularViewpager.setCurrentItem(v - 1, true);
                return;
            }
            case 1: {
                int v1 = ((PopularMainFragment)cafeNewBaseFragment0).n().fragmentPopularViewpager.getCurrentItem();
                ((PopularMainFragment)cafeNewBaseFragment0).n().fragmentPopularViewpager.setCurrentItem(v1 + 1, true);
                return;
            }
            case 2: {
                O o0 = ((PopularMainFragment)cafeNewBaseFragment0).getActivity();
                PopularPageSelectFragment popularPageSelectFragment0 = null;
                if(o0 == null) {
                    j0 = null;
                }
                else {
                    A0 a00 = o0.getSupportFragmentManager();
                    j0 = a00 == null ? null : a00.findFragmentByTag(PopularPageSelectFragment.TAG);
                }
                if(j0 instanceof PopularPageSelectFragment) {
                    popularPageSelectFragment0 = (PopularPageSelectFragment)j0;
                }
                if(popularPageSelectFragment0 != null) {
                    popularPageSelectFragment0.setMovePageListener(new p(((PopularMainFragment)cafeNewBaseFragment0), 2));
                }
                ((PopularMainFragment)cafeNewBaseFragment0).o().event(b.INSTANCE);
                t.click$default(Section.top, Page.hot_article, Layer.category_option_btn, null, null, null, 56, null);
                return;
            }
            default: {
                ((PopularListFragment)cafeNewBaseFragment0).m();
            }
        }
    }
}

