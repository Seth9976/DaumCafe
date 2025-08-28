package lc;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g9.e;
import ic.b;
import ic.c;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import jc.a;
import kc.f;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleInfo;
import net.daum.android.cafe.model.schedule.ScheduleViewData;
import net.daum.android.cafe.schedule.list.view.calendar.CafeCalendarWidget;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.CircleView;
import net.daum.android.cafe.widget.SmoothProgressBar;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import s5.y;
import vd.g;

public final class l implements c {
    public final ComponentActivity a;
    public final a b;
    public final AppBarLayout c;
    public final CollapsingToolbarLayout d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;
    public final CircleView i;
    public final TextView j;
    public final View k;
    public final TextView l;
    public final View m;
    public final CafeCalendarWidget n;
    public final SmoothProgressBar o;
    public final ViewPager p;
    public final View q;
    public final FloatingActionButton r;
    public b s;
    public final m t;
    public boolean u;

    public l(ComponentActivity componentActivity0, a a0) {
        super();
        k k0 = new k(this);
        this.a = componentActivity0;
        this.b = a0;
        AppBarLayout appBarLayout0 = (AppBarLayout)componentActivity0.findViewById(T0.schedule_layout_appbar);
        this.c = appBarLayout0;
        appBarLayout0.addOnOffsetChangedListener(new h(this));
        this.d = (CollapsingToolbarLayout)componentActivity0.findViewById(T0.schedule_layout_collapsing_toolbar);
        View view0 = componentActivity0.findViewById(T0.schedule_navigation_close);
        this.e = view0;
        View view1 = componentActivity0.findViewById(T0.schedule_navigation_go_cafe);
        this.f = view1;
        View view2 = componentActivity0.findViewById(T0.schedule_navigation_alarm);
        this.g = view2;
        View view3 = componentActivity0.findViewById(T0.schedule_navigation_filter);
        this.h = view3;
        this.i = (CircleView)componentActivity0.findViewById(T0.schedule_navigation_filter_color);
        this.j = (TextView)componentActivity0.findViewById(T0.schedule_navigation_filter_name);
        View view4 = componentActivity0.findViewById(T0.schedule_navigation_today);
        this.k = view4;
        View view5 = componentActivity0.findViewById(T0.calendar_layout_month_controller);
        this.q = view5;
        this.l = (TextView)componentActivity0.findViewById(T0.schedule_text_current_month);
        this.m = componentActivity0.findViewById(T0.schedule_view_fold_calendar);
        CafeCalendarWidget cafeCalendarWidget0 = (CafeCalendarWidget)componentActivity0.findViewById(T0.schedule_calendar);
        this.n = cafeCalendarWidget0;
        cafeCalendarWidget0.setViewEventListener(k0);
        FloatingActionButton floatingActionButton0 = (FloatingActionButton)componentActivity0.findViewById(T0.schedule_button_write_event);
        this.r = floatingActionButton0;
        d d0 = new d(this, 0);
        view0.setOnClickListener(d0);
        view1.setOnClickListener(d0);
        view2.setOnClickListener(d0);
        view3.setOnClickListener(d0);
        view4.setOnClickListener(d0);
        view5.setOnClickListener(d0);
        floatingActionButton0.setOnClickListener(d0);
        this.o = (SmoothProgressBar)componentActivity0.findViewById(T0.schedule_list_progress);
        ViewPager viewPager0 = (ViewPager)componentActivity0.findViewById(T0.schedule_viewpager_list);
        this.p = viewPager0;
        viewPager0.setOffscreenPageLimit(3);
        m m0 = new m(a0);
        this.t = m0;
        viewPager0.setAdapter(m0);
        cafeCalendarWidget0.syncScrollWithViewPager(viewPager0);
        view0.setContentDescription(componentActivity0.getResources().getString(Z0.ScheduleListView_close_content_description));
        view1.setContentDescription(componentActivity0.getResources().getString(Z0.ScheduleListView_cafe_content_description));
        view2.setContentDescription(componentActivity0.getResources().getString(Z0.ScheduleListView_alaram_content_description));
        view3.setContentDescription(componentActivity0.getResources().getString(Z0.ScheduleListView_category_content_description));
        view4.setContentDescription(componentActivity0.getResources().getString(Z0.ScheduleListView_category_today_description));
    }

    @Override  // ic.c
    public void confirmAddAlarm() {
        new xd.m(this.a).setTitle(Z0.ScheduleListView_confirm_notification_with_favorite).setPositiveButton(Z0.AlertDialog_select_button_yes, new j(this)).setNegativeButton(Z0.AlertDialog_select_button_no, new e(10)).setCancelable(true).show();
    }

    @Override  // ic.c
    public void createCalendarPages(LocalDate localDate0, List list0, int v) {
        String s = localDate0.format(DateTimeFormatter.ofPattern("yyyy. MM.", Locale.getDefault()));
        this.l.setText(s);
        this.n.createCalendarPages(list0, v);
    }

    @Override  // ic.c
    public void createScheduleListPages(List list0, int v) {
        this.t.setPageKeyList(list0);
        this.p.setCurrentItem(v, false);
    }

    @Override  // ic.c
    public void focusToScheduleId(long v, int v1) {
        n n0 = this.t.getScheduleListView(v1);
        if(n0 != null) {
            ScheduleViewData scheduleViewData0 = n0.scrollToScheduleId(v);
            if(scheduleViewData0 != null) {
                LocalDate localDate0 = LocalDate.from(scheduleViewData0.getViewStartDateTime());
                ((f)this.s).lastSelectedDate(localDate0, v1);
                this.n.selectTargetDate(localDate0, v1);
                n0.scrollToDate(localDate0);
            }
        }
    }

    @Override  // ic.c
    public boolean needLoginForToggleAlarm() {
        if(LoginFacade.INSTANCE.isLoggedIn()) {
            return false;
        }
        new xd.m(this.a).setTitle(Z0.AlertDialog_toast_need_login).setPositiveButton(Z0.login, new lc.f(this, 0)).setNegativeButton(Z0.cancel, new e(9)).setCancelable(true).show();
        return true;
    }

    @Override  // ic.c
    public void notAllowAlarmForGuest() {
        new xd.m(this.a).setTitle(Z0.ScheduleListView_alert_guest_not_allow_notification).setPositiveButton(Z0.AlertDialog_select_button_allow_join, new lc.f(this, 1)).setNegativeButton(Z0.cancel, new e(11)).setCancelable(true).show();
    }

    @Override  // ic.c
    public void scrollToTargetDate(LocalDate localDate0, int v) {
        n n0 = this.t.getScheduleListView(v);
        if(n0 != null) {
            n0.scrollToDate(localDate0);
        }
    }

    @Override  // ic.c
    public void selectCalendarToday(LocalDate localDate0, int v) {
        this.viewpagerScrollTo(v);
        this.scrollToTargetDate(localDate0, v);
        this.n.selectTargetDate(localDate0, v);
    }

    @Override  // ic.c
    public void setPresenter(b b0) {
        this.s = b0;
    }

    @Override  // ic.c
    public void showCategoryDialog(List list0) {
        ((ScheduleCategory)list0.get(0)).setName(this.a.getString(Z0.ScheduleListView_navigation_filter_all));
        vd.b b0 = new vd.b();
        g g0 = oc.a.getBuilder();
        b0.initialize(this.a, g0);
        b0.addAll(list0);
        new xd.m(this.a).setTitle(Z0.ScheduleListView_dialog_category).setAdapter(b0, new i(this, b0)).show();
    }

    @Override  // ic.c
    public void showDetailSuggest(long v) {
        y y0 = y.make(this.c, Z0.ScheduleDetailView_current_item_show, -2).setAction("보러가기", new lc.g(this, v));
        y0.setDuration(5000);
        y0.show();
    }

    @Override  // ic.c
    public void showEmptyCalendarWithoutSchedule(int v) {
        this.n.showEmptyCalendarWithoutSchedule(v);
    }

    @Override  // ic.c
    public void showEmptyLayoutWhenApiError(int v, boolean z, int v1) {
        lc.e e0 = new lc.e(this, v1, v, z);
        this.p.post(e0);
    }

    @Override  // ic.c
    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        this.o.setVisibility(8);
        this.c.setVisibility(8);
        this.p.setVisibility(8);
        this.r.setVisibility(8);
        CoordinatorLayout coordinatorLayout0 = (CoordinatorLayout)this.a.findViewById(T0.schedule_layout_wrapper);
        d d0 = new d(this, 1);
        LinearLayout linearLayout0 = (LinearLayout)errorLayoutType0.createContent(this.a, d0);
        linearLayout0.setLayoutParams(new q0.f(-1, -1));
        linearLayout0.setGravity(17);
        linearLayout0.setBackgroundResource(Q0.bg_1_white);
        coordinatorLayout0.addView(linearLayout0);
    }

    @Override  // ic.c
    public void showLoading(boolean z) {
        this.o.setLoading(z);
    }

    @Override  // ic.c
    public void showToast(int v) {
        x0.showToast(this.a, v);
    }

    @Override  // ic.c
    public void updateCalendar(List list0, int v, int v1) {
        this.n.updateCalendarPage(list0, v, v1);
    }

    @Override  // ic.c
    public void updateScheduleInfo(ScheduleInfo scheduleInfo0) {
        int v = scheduleInfo0.isAdmin() ? 0 : 8;
        this.r.setVisibility(v);
        View view0 = this.g;
        if(scheduleInfo0.emptyFavoriteFolder()) {
            view0.setSelected(false);
            return;
        }
        view0.setSelected(scheduleInfo0.isNotiYN());
    }

    @Override  // ic.c
    public void updateScheduleList(List list0, int v, int v1) {
        boolean z = list0.isEmpty();
        AppBarLayout appBarLayout0 = this.c;
        int v2 = this.u ? 0 : appBarLayout0.getTotalScrollRange();
        n n0 = this.t.getScheduleListView(v1);
        if(n0 != null) {
            n0.setToggleScheduleList(Z0.ScheduleListView_empty_event, z, false, v2);
            if(!z) {
                n0.setBottomPadding(appBarLayout0.getTotalScrollRange());
                n0.updateScheduleData(list0, v);
            }
        }
    }

    @Override  // ic.c
    public void viewpagerScrollTo(int v) {
        this.p.setCurrentItem(v);
    }
}

