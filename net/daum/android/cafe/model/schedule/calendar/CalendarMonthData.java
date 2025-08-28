package net.daum.android.cafe.model.schedule.calendar;

import bc.a;
import fc.b;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CalendarMonthData {
    private List dateViewStateList;
    private boolean isInited;
    private final LocalDate localDate;
    private int thisMonthDays;
    private int weekLines;
    private int weekOffset;

    public CalendarMonthData(LocalDate localDate0) {
        super();
        this.dateViewStateList = new ArrayList();
        this.weekLines = 5;
        this.localDate = localDate0;
    }

    public int getCount() {
        return this.dateViewStateList.size();
    }

    public LocalDate getDate() {
        return this.localDate;
    }

    public DateViewState getDateViewState(int v) {
        return (DateViewState)this.dateViewStateList.get(v);
    }

    public List getDateViewStateList() {
        return this.dateViewStateList;
    }

    public int getThisMonthDays() {
        return this.thisMonthDays;
    }

    public int getWeekLines() {
        if(!this.isInited) {
            this.setDateViewStateList(b.createEmptyDateViewStateList(this.localDate));
        }
        return this.weekLines;
    }

    public int getWeekOffset() {
        return this.weekOffset;
    }

    private void init() {
        int v = this.localDate.getDayOfWeek().getValue();
        this.weekOffset = v % 7;
        this.weekLines = (int)Math.ceil(((double)(v % 7 + this.thisMonthDays)) / 7.0);
        this.isInited = true;
        a.e("LocalDate : %s", new Object[]{this.localDate.toString()});
        a.e("week_offset : %d", new Object[]{this.weekOffset});
        a.e("this_month_days : %d", new Object[]{this.thisMonthDays});
        a.e("lines : %d", new Object[]{this.weekLines});
    }

    public boolean isSameMonth(LocalDate localDate0) {
        return this.localDate.getMonthValue() == localDate0.getMonthValue() && this.localDate.getYear() == localDate0.getYear();
    }

    public void setDateViewStateList(List list0) {
        this.thisMonthDays = list0.size();
        this.init();
        this.dateViewStateList = list0;
    }

    public void setSelect(int v) {
        int v1 = this.dateViewStateList.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            ((DateViewState)this.dateViewStateList.get(v2)).setSelected(v2 == v);
        }
    }
}

