package net.daum.android.cafe.schedule.edit;

import android.app.DatePickerDialog.OnDateSetListener;
import android.widget.DatePicker;
import android.widget.TextView;
import fc.b;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public final class d implements DatePickerDialog.OnDateSetListener {
    public final ScheduleEditActivity a;
    public final TextView b;

    public d(ScheduleEditActivity scheduleEditActivity0, TextView textView0) {
        super();
        this.a = scheduleEditActivity0;
        this.b = textView0;
    }

    @Override  // android.app.DatePickerDialog$OnDateSetListener
    public final void onDateSet(DatePicker datePicker0, int v, int v1, int v2) {
        this.a.getClass();
        LocalDate localDate0 = LocalDate.of(v, v1 + 1, v2);
        String s = b.toStringYearDateWithDOW(localDate0);
        this.b.setText(s);
        this.b.setTag(localDate0);
        this.a.h(this.b);
        q q0 = this.a.s;
        TextView textView0 = this.a.r.tvStartTime;
        LocalDate localDate1 = (LocalDate)this.a.r.tvStartDate.getTag();
        LocalTime localTime0 = (LocalTime)textView0.getTag();
        LocalDateTime localDateTime0 = localDate1 == null || localTime0 == null ? LocalDateTime.now() : LocalDateTime.of(localDate1, localTime0);
        TextView textView1 = this.a.r.tvEndTime;
        LocalDate localDate2 = (LocalDate)this.a.r.tvEndDate.getTag();
        LocalTime localTime1 = (LocalTime)textView1.getTag();
        q0.setDateTime(localDateTime0, (localDate2 == null || localTime1 == null ? LocalDateTime.now() : LocalDateTime.of(localDate2, localTime1)));
    }
}

