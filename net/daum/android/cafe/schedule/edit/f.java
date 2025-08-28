package net.daum.android.cafe.schedule.edit;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.photo.m;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.uploader.UploadContentType;

public final class f implements View.OnClickListener {
    public final ScheduleEditActivity b;

    public f(ScheduleEditActivity scheduleEditActivity0) {
        super();
        this.b = scheduleEditActivity0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        t.click(Section.calendar, Page.write_page_2, Layer.img_add_btn);
        this.b.getClass();
        m.builder().needUpload(this.b.t, UploadContentType.CAFE_IMAGE, "schedule").startActivity(this.b, RequestCode.GET_PHOTO.getCode());
    }
}

