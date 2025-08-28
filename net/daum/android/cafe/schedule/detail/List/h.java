package net.daum.android.cafe.schedule.detail.List;

import Ib.Q2;
import Qb.m;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import fc.b;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.function.Supplier;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;
import net.daum.android.cafe.util.z;

public final class h implements Supplier {
    public final Q2 a;
    public final a b;
    public ScheduleDetailViewSupplyer.Item c;

    public h(Q2 q20, a a0) {
        super();
        this.a = q20;
        this.b = a0;
    }

    public View get() {
        return this.a.getRoot();
    }

    @Override
    public Object get() {
        return this.get();
    }

    public void render(ZonedDateTime zonedDateTime0, ZonedDateTime zonedDateTime1, ScheduleData scheduleData0, boolean z, boolean z1) {
        this.c = ScheduleDetailViewSupplyer.Item.Time;
        this.setBlink(z1);
        Q2 q20 = this.a;
        if(scheduleData0.isAllday() || b.inOneDay(zonedDateTime0, zonedDateTime1, scheduleData0)) {
            q20.tvClock.setText(Z0.ScheduleDetailView_all_day_line_break);
        }
        else {
            ZonedDateTime zonedDateTime2 = ZonedDateTime.parse(scheduleData0.getStartTime()).withZoneSameInstant(ZoneId.systemDefault());
            ZonedDateTime zonedDateTime3 = ZonedDateTime.parse(scheduleData0.getEndTime()).withZoneSameInstant(ZoneId.systemDefault());
            String s = !zonedDateTime0.isAfter(zonedDateTime2) || !zonedDateTime1.isAfter(zonedDateTime3) ? b.toStringHHMM(zonedDateTime2) : q20.tvClock.getResources().getString(Z0.ScheduleDetailView_end_day) + "\n" + b.toStringHHMM(zonedDateTime3);
            q20.tvClock.setText(s);
        }
        q20.cvTypeColor.setColor(scheduleData0.getCategory().getColor());
        q20.tvTypeText.setText(scheduleData0.getCategory().getName());
        q20.tvTitle.setText(scheduleData0.getTitle());
        if(scheduleData0.isAllday()) {
            LocalDateTime localDateTime0 = b.getDisplayStartAllDayLocalDateTime(scheduleData0.getStartTime());
            LocalDateTime localDateTime1 = b.getDisplayEndAllDayLocalDateTime(scheduleData0.getEndTime());
            if(b.inOneDay(localDateTime0, localDateTime1)) {
                String s1 = b.toStringDate(localDateTime0.toLocalDate());
                q20.tvDateTimeStart.setText(s1);
                q20.tvDateTimeEnd.setText("");
            }
            else {
                q20.tvDateTimeStart.setText(b.toStringDate(localDateTime0.toLocalDate()) + "~");
                String s2 = b.toStringDate(localDateTime1.toLocalDate());
                q20.tvDateTimeEnd.setText(s2);
            }
        }
        else {
            ZonedDateTime zonedDateTime4 = ZonedDateTime.parse(scheduleData0.getStartTime()).withZoneSameInstant(ZoneId.systemDefault());
            ZonedDateTime zonedDateTime5 = ZonedDateTime.parse(scheduleData0.getEndTime()).withZoneSameInstant(ZoneId.systemDefault());
            if(b.inOneDay(zonedDateTime4, zonedDateTime5)) {
                String s3 = b.toStringDateWithDOW(zonedDateTime4);
                q20.tvDateTimeStart.setText(s3);
                q20.tvDateTimeEnd.setText(b.toStringHHMM(zonedDateTime4) + " ~ " + b.toStringHHMM(zonedDateTime5));
            }
            else {
                q20.tvDateTimeStart.setText(b.toStringDateTimeWithDOW(zonedDateTime4) + " ~ ");
                String s4 = b.toStringDateTimeWithDOW(zonedDateTime5);
                q20.tvDateTimeEnd.setText(s4);
            }
        }
        if(scheduleData0.isAllday()) {
            q20.llZoneWrapper.setVisibility(8);
        }
        else {
            ScheduleTimeZone scheduleTimeZone0 = scheduleData0.getTimeZone();
            ZoneId zoneId0 = ZoneId.of(scheduleTimeZone0.getTimezone());
            boolean z2 = zoneId0.equals(ZoneId.systemDefault());
            q20.llZoneWrapper.setVisibility((z2 ? 8 : 0));
            if(!z2) {
                this.c = ScheduleDetailViewSupplyer.Item.LocalTime;
                ZonedDateTime zonedDateTime6 = ZonedDateTime.parse(scheduleData0.getStartTime()).withZoneSameInstant(zoneId0);
                String s5 = b.toStringLocale(scheduleTimeZone0, zonedDateTime6.toInstant());
                q20.tvZoneInfo.setText(s5);
                String s6 = b.toStringDateTime(zonedDateTime6);
                q20.tvLocalDateTime.setText(q20.getRoot().getContext().getString(Z0.ScheduleDetailView_local_time) + " " + s6);
            }
        }
        this.setMemoField(scheduleData0);
        String s7 = scheduleData0.getLocation();
        boolean z3 = z.isEmpty(s7);
        q20.llLocationWrapper.setVisibility((z3 ? 8 : 0));
        if(!z3) {
            this.c = ScheduleDetailViewSupplyer.Item.Place;
            String s8 = new String(s7);
            SpannableString spannableString0 = new SpannableString(s8);
            spannableString0.setSpan(new UnderlineSpan(), 0, s8.length(), 0);
            q20.tvLocation.setText(spannableString0);
            e e0 = new e(this, s7);
            q20.tvLocation.setOnClickListener(e0);
        }
        switch(g.a[this.c.ordinal()]) {
            case 1: {
                q20.vTimeLine.setVisibility(8);
                q20.vLocalTimeLine.setVisibility(8);
                q20.vMemoLine.setVisibility(8);
                break;
            }
            case 2: {
                q20.vTimeLine.setVisibility(0);
                q20.vLocalTimeLine.setVisibility(8);
                q20.vMemoLine.setVisibility(8);
                break;
            }
            case 3: {
                q20.vTimeLine.setVisibility(0);
                q20.vLocalTimeLine.setVisibility(0);
                q20.vMemoLine.setVisibility(8);
                break;
            }
            case 4: {
                q20.vTimeLine.setVisibility(0);
                q20.vLocalTimeLine.setVisibility(0);
                q20.vMemoLine.setVisibility(0);
            }
        }
        this.setButton(z, scheduleData0);
    }

    public void setBlink(boolean z) {
        Q2 q20 = this.a;
        if(z) {
            q20.vHighlight.setVisibility(0);
            q20.vHighlight.setAlpha(0.0f);
            q20.vHighlight.animate().alpha(0.6f).setDuration(700L).setInterpolator(new AccelerateInterpolator()).setListener(new f(this));
            return;
        }
        q20.vHighlight.setVisibility(8);
        q20.vHighlight.animate().setListener(null).cancel();
    }

    public void setButton(boolean z, ScheduleData scheduleData0) {
        Q2 q20 = this.a;
        if(z) {
            q20.btnDelete.setVisibility(0);
            q20.btnEdit.setVisibility(0);
        }
        else {
            q20.btnDelete.setVisibility(8);
            q20.btnEdit.setVisibility(8);
        }
        c c0 = new c(this, scheduleData0, 0);
        q20.btnDelete.setOnClickListener(c0);
        c c1 = new c(this, scheduleData0, 1);
        q20.btnEdit.setOnClickListener(c1);
        c c2 = new c(this, scheduleData0, 2);
        q20.btnSaveCal.setOnClickListener(c2);
    }

    public void setMemoField(ScheduleData scheduleData0) {
        int v = 0;
        boolean z = z.isEmpty(scheduleData0.getDescription()) && z.isEmpty(scheduleData0.getImage());
        Q2 q20 = this.a;
        q20.llDescriptionWrapper.setVisibility((z ? 8 : 0));
        String s = scheduleData0.getDescription();
        boolean z1 = z.isEmpty(s);
        q20.tvDescription.setVisibility((z1 ? 8 : 0));
        Spanned spanned0 = U.rawContentToHtml(s);
        X.initTextWithCafeLinkify(q20.tvDescription, spanned0);
        if(!z1) {
            this.c = ScheduleDetailViewSupplyer.Item.Memo;
        }
        String s1 = scheduleData0.getImage();
        boolean z2 = z.isNotEmpty(s1);
        FrameLayout frameLayout0 = q20.flImageWrapper;
        if(!z2) {
            v = 8;
        }
        frameLayout0.setVisibility(v);
        if(z2) {
            this.c = ScheduleDetailViewSupplyer.Item.Memo;
            String s2 = net.daum.android.cafe.image.c.convertImageSize(s1, net.daum.android.cafe.image.h.INSTANCE);
            m.loadImage(q20.ivImage, s2);
            d d0 = new d(this, s1);
            q20.ivImage.setOnClickListener(d0);
        }
    }
}

