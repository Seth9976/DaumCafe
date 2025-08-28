package net.daum.android.cafe.activity.cafe.home;

import U7.l;
import android.view.LayoutInflater;
import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;

public interface d {
    boolean isCollapsed();

    View onCreateView(LayoutInflater arg1);

    void onViewCreated(View arg1);

    void refresh();

    void refreshBannerAd();

    void setExpand(boolean arg1);

    void setExpand(boolean arg1, boolean arg2);

    void setNavigationBarTitle(String arg1);

    void setOnClickNavigationBarMenuListener(e arg1);

    void setOnClickNavigationBarTitleListener(g arg1);

    void setOnClickTabBarButtonListener(l arg1);
}

