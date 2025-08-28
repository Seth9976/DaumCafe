package lc;

import android.view.View.OnClickListener;
import android.view.View;
import g9.e;
import ic.a;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import xd.m;

public final class d implements View.OnClickListener {
    public final int b;
    public final l c;

    public d(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((a)this.c.b).requestActivityClose();
            return;
        }
        l l0 = this.c;
        l0.getClass();
        int v = view0.getId();
        jc.a a0 = l0.b;
        if(v == T0.schedule_navigation_close) {
            ((a)a0).requestActivityClose();
            return;
        }
        if(v == T0.schedule_navigation_go_cafe) {
            t.click(Section.calendar, Page.article_list, Layer.home_btn_2);
            new m(l0.a).setTitle(Z0.ScheduleListView_dialog_go_to_current_cafe).setPositiveButton(Z0.ok, new f(l0, 2)).setNegativeButton(Z0.cancel, new e(8)).setCancelable(true).show();
            return;
        }
        if(v == T0.schedule_navigation_alarm) {
            t.click(Section.calendar, Page.article_list, Layer.board_noti_btn_2);
            ((kc.f)l0.s).checkToggleAlarm();
            return;
        }
        if(v == T0.schedule_navigation_filter) {
            t.click(Section.calendar, Page.article_list, Layer.subject_option_2);
            ((kc.f)l0.s).showCategoryFilter();
            return;
        }
        if(v == T0.schedule_navigation_today) {
            t.click(Section.calendar, Page.article_list, Layer.today_btn);
            ((kc.f)l0.s).changeViewToToday();
            return;
        }
        if(v == T0.calendar_layout_month_controller) {
            t.click(Section.calendar, Page.article_list, Layer.calendar_fold_btn);
            l0.c.setExpanded(l0.u);
            return;
        }
        if(v == T0.schedule_button_write_event) {
            ((a)a0).sendToWrite(l0.p.getCurrentItem());
        }
    }
}

