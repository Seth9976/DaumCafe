package net.daum.android.cafe.schedule.edit;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class h implements View.OnClickListener {
    public final ScheduleEditActivity b;

    public h(ScheduleEditActivity scheduleEditActivity0) {
        super();
        this.b = scheduleEditActivity0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.b.r.etTitle.clearFocus();
        this.b.r.etDescription.clearFocus();
        this.b.r.etPlace.clearFocus();
        t.click(Section.calendar, Page.write_page_2, Layer.subject_option_2);
        this.b.s.selectCategory();
    }
}

