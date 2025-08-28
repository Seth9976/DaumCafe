package net.daum.android.cafe.schedule.detail.List;

import android.view.View.OnClickListener;
import android.view.View;
import gc.a;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.schedule.ScheduleData;

public final class c implements View.OnClickListener {
    public final int b;
    public final h c;
    public final ScheduleData d;

    public c(h h0, ScheduleData scheduleData0, int v) {
        this.b = v;
        this.c = h0;
        this.d = scheduleData0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                ((a)this.c.b).onRemove(this.d);
                t.click(Section.calendar, Page.article_view, Layer.delete_btn_4);
                return;
            }
            case 1: {
                ((a)this.c.b).onEdit(this.d);
                t.click(Section.calendar, Page.article_view, Layer.modify_btn);
                return;
            }
            default: {
                ((a)this.c.b).onExport(this.d);
                t.click(Section.calendar, Page.article_view, Layer.calendar_save_btn);
            }
        }
    }
}

