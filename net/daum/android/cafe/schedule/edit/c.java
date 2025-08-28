package net.daum.android.cafe.schedule.edit;

import android.app.TimePickerDialog.OnTimeSetListener;
import android.widget.TextView;
import android.widget.TimePicker;
import fc.b;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public final class c implements TimePickerDialog.OnTimeSetListener {
    public final ScheduleEditActivity a;
    public final TextView b;

    public c(ScheduleEditActivity scheduleEditActivity0, TextView textView0) {
        super();
        this.a = scheduleEditActivity0;
        this.b = textView0;
    }

    @Override  // android.app.TimePickerDialog$OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker0, int v, int v1) {
        this.a.getClass();
        LocalTime localTime0 = LocalTime.of(v, v1);
        String s = b.toStringHHMM(localTime0);
        this.b.setText(s);
        this.b.setTag(localTime0);
        this.a.h(this.b);
        q q0 = this.a.s;
        TextView textView0 = this.a.r.tvStartTime;
        LocalDate localDate0 = (LocalDate)this.a.r.tvStartDate.getTag();
        LocalTime localTime1 = (LocalTime)textView0.getTag();
        LocalDateTime localDateTime0 = localDate0 == null || localTime1 == null ? LocalDateTime.now() : LocalDateTime.of(localDate0, localTime1);
        TextView textView1 = this.a.r.tvEndTime;
        LocalDate localDate1 = (LocalDate)this.a.r.tvEndDate.getTag();
        LocalTime localTime2 = (LocalTime)textView1.getTag();
        q0.setDateTime(localDateTime0, (localDate1 == null || localTime2 == null ? LocalDateTime.now() : LocalDateTime.of(localDate1, localTime2)));
    }
}

