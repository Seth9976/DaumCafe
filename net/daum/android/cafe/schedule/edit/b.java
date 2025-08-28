package net.daum.android.cafe.schedule.edit;

import U7.l;
import android.widget.TextView;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class b implements l {
    public final int b;
    public final ScheduleEditActivity c;

    public b(ScheduleEditActivity scheduleEditActivity0, int v) {
        this.b = v;
        this.c = scheduleEditActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ScheduleEditActivity scheduleEditActivity0 = this.c;
        if(this.b != 0) {
            scheduleEditActivity0.getClass();
            t.click(Section.calendar, Page.write_page_2, Layer.noti_option);
            scheduleEditActivity0.s.setPushYn(((Boolean)object0).booleanValue());
            return L.INSTANCE;
        }
        scheduleEditActivity0.getClass();
        t.click(Section.calendar, Page.write_page_2, Layer.all_day_btn);
        if(((Boolean)object0).booleanValue()) {
            scheduleEditActivity0.r.llTimezoneWrapper.setVisibility(8);
            scheduleEditActivity0.r.tvStartTime.setVisibility(8);
            scheduleEditActivity0.r.tvEndTime.setVisibility(8);
        }
        else {
            scheduleEditActivity0.r.llTimezoneWrapper.setVisibility(0);
            scheduleEditActivity0.r.tvStartTime.setVisibility(0);
            scheduleEditActivity0.r.tvEndTime.setVisibility(0);
        }
        scheduleEditActivity0.s.setAllDay(((Boolean)object0).booleanValue());
        q q0 = scheduleEditActivity0.s;
        TextView textView0 = scheduleEditActivity0.r.tvStartTime;
        LocalDate localDate0 = (LocalDate)scheduleEditActivity0.r.tvStartDate.getTag();
        LocalTime localTime0 = (LocalTime)textView0.getTag();
        LocalDateTime localDateTime0 = localDate0 == null || localTime0 == null ? LocalDateTime.now() : LocalDateTime.of(localDate0, localTime0);
        TextView textView1 = scheduleEditActivity0.r.tvEndTime;
        LocalDate localDate1 = (LocalDate)scheduleEditActivity0.r.tvEndDate.getTag();
        LocalTime localTime1 = (LocalTime)textView1.getTag();
        q0.setDateTime(localDateTime0, (localDate1 == null || localTime1 == null ? LocalDateTime.now() : LocalDateTime.of(localDate1, localTime1)));
        return L.INSTANCE;
    }
}

