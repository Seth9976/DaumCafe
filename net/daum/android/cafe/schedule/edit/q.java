package net.daum.android.cafe.schedule.edit;

import Hb.y;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.n;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleRequestBody;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;
import v7.N;

public final class q implements k {
    public static final String ASIA_SEOUL = "Asia/Seoul";
    public final l a;
    public ScheduleData b;
    public String c;
    public int d;
    public String e;
    public ScheduleData f;
    public Mode g;
    public final RetrofitManager h;
    public final y i;
    public LocalDate j;
    public String k;

    public q(l l0) {
        super();
        this.k = "N";
        this.a = l0;
        this.h = new RetrofitManager();
        this.i = v.getScheduleApi();
    }

    public final String a(LocalDateTime localDateTime0) {
        if(this.f.getTimeZone() == null) {
            this.f.setTimeZone(ScheduleTimeZone.getDefaultTimezone());
        }
        return localDateTime0.atZone(ZoneId.of(this.f.getTimeZone().getTimezone())).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    public ScheduleTimeZone findAisaSeoul(List list0) {
        for(Object object0: list0) {
            ScheduleTimeZone scheduleTimeZone0 = (ScheduleTimeZone)object0;
            if(scheduleTimeZone0.getTimezone().equals("Asia/Seoul")) {
                return scheduleTimeZone0;
            }
            if(false) {
                break;
            }
        }
        return ScheduleTimeZone.getDefaultTimezone();
    }

    public LocalDate getSelectedDate() {
        if(this.j == null) {
            this.j = LocalDate.now();
        }
        return this.j;
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void init(String s, int v, String s1) {
        this.c = s;
        this.d = v;
        this.e = s1;
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void initEditMode(ScheduleData scheduleData0) {
        try {
            this.g = Mode.Edit;
            this.b = (ScheduleData)scheduleData0.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            this.b = scheduleData0;
        }
        N n0 = this.i.getCategoryList(this.c, this.e);
        D9.q q0 = new D9.q(24, this, scheduleData0);
        n n1 = new n(this, 3);
        this.h.subscribe(n0, q0, n1);
        this.a.changeCloseToBackBtn();
        this.a.showEditPushGuide();
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void initWriteMode() {
        this.g = Mode.Write;
        N n0 = this.i.getTimezones();
        m m0 = new m(this);
        net.daum.android.cafe.schedule.edit.n n1 = new net.daum.android.cafe.schedule.edit.n(this);
        this.h.subscribe(n0, m0, n1);
    }

    public boolean isOver31Days(String s, String s1, boolean z) {
        if(z) {
            LocalDate localDate0 = LocalDate.parse(s);
            return LocalDate.parse(s1).minusDays(0x1FL).isAfter(localDate0);
        }
        ZonedDateTime zonedDateTime0 = ZonedDateTime.parse(s);
        return ZonedDateTime.parse(s1).minusDays(0x1FL).isAfter(zonedDateTime0);
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void onBackPressed() {
        int v = 0;
        ScheduleData scheduleData0 = this.f;
        l l0 = this.a;
        if(scheduleData0 != null) {
            if(!scheduleData0.getDescription().equals(this.b.getDescription()) || !this.f.getTitle().equals(this.b.getTitle()) || !this.f.getLocation().equals(this.b.getLocation()) || !this.f.getStartTime().equals(this.b.getStartTime()) || !this.f.getEndTime().equals(this.b.getEndTime()) || !this.f.getImage().equals(this.b.getImage()) || (this.f.getCategory() == null ? 0 : this.f.getCategory().getCategoryId()) != (this.b.getCategory() == null ? 0 : this.b.getCategory().getCategoryId())) {
                l0.showExitDialog(this.g.equals(Mode.Edit));
                return;
            }
            int v1 = this.f.getTimeZone() == null ? 0 : this.f.getTimeZone().getTimezoneId();
            if(this.b.getTimeZone() != null) {
                v = this.b.getTimeZone().getTimezoneId();
            }
            if(v1 != v) {
                l0.showExitDialog(this.g.equals(Mode.Edit));
                return;
            }
        }
        l0.finish();
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void request() {
        N n0;
        String s = this.f.getTitle();
        String s1 = this.f.getDescription();
        String s2 = this.f.getLocation();
        String s3 = this.f.getStartTime();
        String s4 = this.f.getEndTime();
        boolean z = this.f.isAllday();
        l l0 = this.a;
        if(!s.isEmpty() && !s.trim().isEmpty()) {
            if(s.length() > 75) {
                l0.showTitleLengthOver();
                return;
            }
            if(this.f.getCategory() == null) {
                l0.showCategoryIsNotSelected();
                return;
            }
            if(this.isOver31Days(s3, s4, z)) {
                l0.showIsOver31Days();
                return;
            }
            if(s1.length() > 300) {
                l0.showDescLengthOver();
                return;
            }
            if(s2.length() > 75) {
                l0.showPlaceLengthOver();
                return;
            }
            int v = z ? 0 : this.f.getTimeZone().getTimezoneId();
            if(z) {
                LocalDate localDate0 = LocalDate.parse(s3);
                DateTimeFormatter dateTimeFormatter0 = DateTimeFormatter.ISO_LOCAL_DATE;
                s3 = localDate0.format(dateTimeFormatter0);
                s4 = LocalDate.parse(s4).plusDays(1L).format(dateTimeFormatter0);
            }
            ScheduleRequestBody scheduleRequestBody0 = ScheduleRequestBody.newInstance(this.d, this.f.getCategory().getCategoryId(), s, s3, s4, z, v, s1, this.f.getImage(), s2, this.k);
            y y0 = this.i;
            if(this.g == Mode.Edit) {
                scheduleRequestBody0.setScheduleId(this.f.getScheduleId());
                n0 = y0.updateSchedule(this.c, scheduleRequestBody0);
            }
            else {
                n0 = y0.postSchedule(this.c, scheduleRequestBody0);
            }
            o o0 = new o(this);
            p p0 = new p(this);
            this.h.subscribe(n0, o0, p0);
            return;
        }
        l0.showTitleInput();
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void selectCategory() {
        this.a.startSelectCategoryActivity(this.c, this.e, this.f.getCategory());
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setAllDay(boolean z) {
        this.f.setAllday(z);
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setCategory(ScheduleCategory scheduleCategory0) {
        this.f.setCategory(scheduleCategory0);
        this.a.showCategory(scheduleCategory0);
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setDateTime(LocalDateTime localDateTime0, LocalDateTime localDateTime1) {
        if(this.f.isAllday()) {
            DateTimeFormatter dateTimeFormatter0 = DateTimeFormatter.ISO_LOCAL_DATE;
            this.f.setStartTime(localDateTime0.format(dateTimeFormatter0));
            this.f.setEndTime(localDateTime1.format(dateTimeFormatter0));
            return;
        }
        this.f.setStartTime(this.a(localDateTime0));
        this.f.setEndTime(this.a(localDateTime1));
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setImage(String s) {
        this.f.setImage(s);
        this.a.showImage(s);
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setPushYn(boolean z) {
        this.k = z ? "Y" : "N";
    }

    public void setScheduleData(ScheduleData scheduleData0) {
        this.f = scheduleData0;
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setSelectedDate(LocalDate localDate0) {
        this.j = localDate0;
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void setTimezone(ScheduleTimeZone scheduleTimeZone0) {
        this.f.setTimeZone(scheduleTimeZone0);
        if(this.f.isAllday()) {
            this.setDateTime(LocalDateTime.parse(this.f.getStartTime()), LocalDateTime.parse(this.f.getEndTime()));
        }
        else {
            this.setDateTime(ZonedDateTime.parse(this.f.getStartTime()).toLocalDateTime(), ZonedDateTime.parse(this.f.getEndTime()).toLocalDateTime());
        }
        this.a.showTimeZone(scheduleTimeZone0);
    }

    @Override  // net.daum.android.cafe.schedule.edit.k
    public void updateTextField(String s, String s1, String s2) {
        ScheduleData scheduleData0 = this.f;
        if(scheduleData0 == null) {
            return;
        }
        scheduleData0.setTitle(s);
        this.f.setDescription(s1);
        this.f.setLocation(s2);
    }
}

