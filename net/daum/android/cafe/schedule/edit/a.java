package net.daum.android.cafe.schedule.edit;

import android.app.DatePickerDialog;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Calendar;

public final class a implements View.OnClickListener {
    public final int b;
    public final ScheduleEditActivity c;
    public final TextView d;

    public a(ScheduleEditActivity scheduleEditActivity0, TextView textView0, int v) {
        this.b = v;
        this.c = scheduleEditActivity0;
        this.d = textView0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        TextView textView0 = this.d;
        if(this.b != 0) {
            ScheduleEditActivity scheduleEditActivity0 = this.c;
            scheduleEditActivity0.getClass();
            LocalTime localTime0 = (LocalTime)textView0.getTag();
            if(localTime0 == null) {
                localTime0 = LocalTime.now();
            }
            LocalTime localTime1 = LocalTime.of(localTime0.getHour(), localTime0.getMinute() / 5 * 5);
            i i0 = new i(scheduleEditActivity0, new c(scheduleEditActivity0, textView0), localTime1.getHour(), localTime1.getMinute(), false);  // 初始化器: Landroid/app/TimePickerDialog;-><init>(Landroid/content/Context;Landroid/app/TimePickerDialog$OnTimeSetListener;IIZ)V
            i0.setTitle("");
            i0.show();
            return;
        }
        ScheduleEditActivity scheduleEditActivity1 = this.c;
        scheduleEditActivity1.getClass();
        LocalDate localDate0 = (LocalDate)textView0.getTag();
        if(localDate0 == null) {
            localDate0 = LocalDate.now();
        }
        DatePickerDialog datePickerDialog0 = new DatePickerDialog(scheduleEditActivity1, new d(scheduleEditActivity1, textView0), localDate0.getYear(), localDate0.getMonthValue() - 1, localDate0.getDayOfMonth());
        Calendar calendar0 = Calendar.getInstance();
        Calendar calendar1 = Calendar.getInstance();
        calendar0.set(1, 2017);
        calendar1.add(1, 1);
        calendar0.set(2, 0);
        calendar1.set(2, 11);
        calendar0.set(5, 1);
        calendar1.set(5, 0x1F);
        long v = calendar0.getTimeInMillis();
        long v1 = calendar1.getTimeInMillis();
        datePickerDialog0.getDatePicker().setMinDate(v);
        datePickerDialog0.getDatePicker().setMaxDate(v1);
        datePickerDialog0.setTitle("");
        datePickerDialog0.show();
    }
}

