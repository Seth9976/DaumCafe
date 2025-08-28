package ib;

import Fb.a;
import Gd.c;
import Gd.h;
import android.view.View;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.List;
import jb.b;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.interest.InterestArticle;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.P;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.list.MoreListView;
import net.daum.android.cafe.widget.list.PullDownRefreshWrapper;
import xd.m;

public final class e extends a implements c, h, b {
    public CafeLayout d;
    public final kb.c e;
    public final hb.a f;
    public PullDownRefreshWrapper g;
    public MoreListView h;
    public ErrorLayout i;
    public final ib.b j;
    public boolean k;
    public boolean l;

    public e(O o0, View view0, jb.a a0) {
        super(o0, view0);
        this.k = false;
        this.l = false;
        Bb.c c0 = new Bb.c(this, 12);
        this.d.setOnClickNavigationBarMenuListener(c0);
        kb.c c1 = new kb.c(this.b.getContext());
        this.e = c1;
        c1.setViewActionListener(this);
        this.h.addHeaderView(this.e);
        this.g.setPullDownRefreshListListener(this);
        this.h.setMoreListListener(this);
        hb.a a1 = new hb.a(this.b.getContext(), this);
        this.f = a1;
        this.h.setAdapter(a1);
        this.j = new ib.b(this.b.getContext(), a0);
    }

    @Override  // Fb.a
    public final void a() {
        this.d = (CafeLayout)this.b.findViewById(T0.cafe_layout);
        this.g = (PullDownRefreshWrapper)this.b.findViewById(T0.fragment_interest_article_refresh_list);
        this.h = (MoreListView)this.b.findViewById(T0.fragment_interest_article_list);
    }

    public final void b(List list0) {
        ArrayList arrayList0 = new ArrayList();
        Cafe cafe0 = new Cafe();
        cafe0.setGrpname(this.b.getContext().getString(Z0.InterestArticleSettingFragment_all_cafe));
        arrayList0.add(cafe0);
        arrayList0.addAll(list0);
        ib.c c0 = new ib.c(this, arrayList0);
        this.e.showCafeListDialog(arrayList0, c0);
    }

    public final void c(ErrorLayoutType errorLayoutType0) {
        ErrorLayout errorLayout0 = ErrorLayout.newInstance(this.b.getContext(), Q0.transparent, z0.getDeviceHeightWithoutStatusBar() - this.e.getSelectAreaHeight() - z0.getPxFromRes(R0.navigation_bar_height) - z0.getPxFromRes(R0.tab_bar_height_default) - this.h.getPaddingBottom(), errorLayoutType0, new d(this));
        this.i = errorLayout0;
        this.h.addFooterView(errorLayout0, null, false);
    }

    @Override  // Gd.c
    public String getMoreDefaultMessage() {
        return "";
    }

    @Override  // Gd.c
    public boolean hasMoreList(int v) {
        return this.l;
    }

    public void loadInterestArticleList() {
        Cafe cafe0 = this.e.getSelectedCafe();
        this.j.loadInterestArticleList((cafe0 == null ? null : cafe0.getGrpid()));
    }

    public void loadRecentInterestArticleList() {
        Cafe cafe0 = this.e.getSelectedCafe();
        this.j.loadRecentInterestArticleList((cafe0 == null ? null : cafe0.getGrpid()));
    }

    @Override  // Gd.c
    public void more() {
        this.onRequestLoadMoreInterestArticle(this.f.getLastPivotId());
    }

    public void onDeleteInterestArticle(String s, String s1, String s2) {
        __monitor_enter(this);
        try {
            int v = this.f.deleteInterestArticle(s, s1, s2);
            if(this.f.getCount() == 0) {
                this.e.clear();
                this.e.showHeaderView(false);
                this.h.removeFooterView(this.i);
                this.h.hideFooterView();
                this.c(ExceptionCode.INTEREST_FEED_LIST_NOT_EXIST.getErrorLayoutType());
            }
            else {
                this.e.showHeaderView(true);
                this.e.updateArticleCount(v);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onFailed(ErrorLayoutType errorLayoutType0) {
        this.g.endLoading();
        this.h.endLoading();
        this.k = false;
        this.e.showHeaderView(false);
        if(errorLayoutType0 != null) {
            this.e.clear();
            this.f.clear();
            this.h.removeFooterView(this.i);
            this.h.hideFooterView();
            this.c(errorLayoutType0);
        }
    }

    public void onGetCafeList(List list0) {
        __monitor_enter(this);
        try {
            if(list0.isEmpty()) {
                P.showCafeAlertDialog(this.b.getContext(), Z0.InterestArticleSettingFragment_cafe_list_not_exist);
            }
            else {
                this.b(list0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onGetInterestArticleList(InterestArticleList interestArticleList0) {
        __monitor_enter(this);
        try {
            this.h.removeFooterView(this.i);
            this.e.updateArticleCount(interestArticleList0);
            this.l = interestArticleList0.hasMore();
            List list0 = interestArticleList0.getInterestArticleList();
            this.f.updateInterestArticle(list0);
            this.g.endLoading();
            this.h.endLoading();
            this.k = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void onGetMoreInterestArticleList(InterestArticleList interestArticleList0) {
        __monitor_enter(this);
        try {
            this.l = interestArticleList0.hasMore();
            List list0 = interestArticleList0.getInterestArticleList();
            this.f.updateInterestArticle(list0);
            this.g.endLoading();
            this.h.endLoading();
            this.k = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // jb.b
    public void onRequestDeleteInterestArticle(InterestArticle interestArticle0) {
        if(!C0.isEnableToShowDialog(this.b.getContext())) {
            return;
        }
        new m(this.c).setTitle(Z0.InterestArticleSettingFragment_off_interest_article_message).setPositiveButton(Z0.InterestArticleSettingFragment_button_off_interest_article, new Bb.m(9, this, interestArticle0)).setNegativeButton(Z0.cancel, new g9.e(7)).show();
    }

    @Override  // jb.b
    public void onRequestGetCafeList() {
        this.j.loadCafeList();
    }

    @Override  // jb.b
    public void onRequestGoInterestArticle(InterestArticle interestArticle0) {
        CafeActivity.intent(this.b.getContext()).startFragment(interestArticle0.getCafeFragmentType()).grpCode(interestArticle0.getGrpcode()).fldId(interestArticle0.getFldid()).dataId(interestArticle0.getDataid()).start();
    }

    @Override  // jb.b
    public void onRequestLoadMoreInterestArticle(long v) {
        if(this.l && !this.k && v != -1L) {
            this.k = true;
            Cafe cafe0 = this.e.getSelectedCafe();
            this.j.loadMoreInterestArticleList((cafe0 == null ? null : cafe0.getGrpid()), v);
        }
    }

    @Override  // Gd.h
    public void refresh() {
        this.loadInterestArticleList();
    }
}

