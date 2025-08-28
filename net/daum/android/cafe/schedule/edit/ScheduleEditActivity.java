package net.daum.android.cafe.schedule.edit;

import Bb.c;
import Ib.T2;
import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.G;
import androidx.core.widget.n;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import fc.b;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Map;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import xd.m;

public class ScheduleEditActivity extends a implements l {
    public T2 r;
    public q s;
    public String t;
    public String u;
    public final e v;
    public static final int w;

    public ScheduleEditActivity() {
        super();
        this.v = new e(this);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void changeCloseToBackBtn() {
        ImageView imageView0 = (ImageView)this.r.cafeLayout.findNavigationButtonByType_Java(NavigationButtonType.BACK);
        if(imageView0 != null) {
            imageView0.setImageResource(S0.ic_nav_44_arrow_left);
            n.setImageTintList(imageView0, this.getResources().getColorStateList(Q0.selector_tint_ic_1, null));
        }
    }

    @Override  // net.daum.android.cafe.activity.a, net.daum.android.cafe.schedule.edit.l
    public void finish() {
        super.finish();
        this.overridePendingTransition(N0.no_anim, N0.slide_down);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final G getOnBackPressedCallback() {
        return this.v;
    }

    public final void h(TextView textView0) {
        int v = textView0.getId();
        TextView textView1 = this.r.tvStartTime;
        LocalDate localDate0 = (LocalDate)this.r.tvStartDate.getTag();
        LocalTime localTime0 = (LocalTime)textView1.getTag();
        LocalDateTime localDateTime0 = localDate0 == null || localTime0 == null ? LocalDateTime.now() : LocalDateTime.of(localDate0, localTime0);
        TextView textView2 = this.r.tvEndTime;
        LocalDate localDate1 = (LocalDate)this.r.tvEndDate.getTag();
        LocalTime localTime1 = (LocalTime)textView2.getTag();
        LocalDateTime localDateTime1 = localDate1 == null || localTime1 == null ? LocalDateTime.now() : LocalDateTime.of(localDate1, localTime1);
        if(localDateTime0.isAfter(localDateTime1) && !localDateTime0.equals(localDateTime1)) {
            if(v == this.r.tvStartDate.getId() || v == this.r.tvStartTime.getId()) {
                LocalDateTime localDateTime3 = localDateTime0.plusHours(1L);
                LocalDate localDate3 = localDateTime3.toLocalDate();
                TextView textView5 = this.r.tvEndDate;
                textView5.setText(b.toStringYearDateWithDOW(localDate3));
                textView5.setTag(localDate3);
                LocalTime localTime3 = localDateTime3.toLocalTime();
                TextView textView6 = this.r.tvEndTime;
                textView6.setText(b.toStringHHMM(localTime3));
                textView6.setTag(localTime3);
            }
            else {
                LocalDateTime localDateTime2 = localDateTime1.minusHours(1L);
                LocalDate localDate2 = localDateTime2.toLocalDate();
                TextView textView3 = this.r.tvStartDate;
                textView3.setText(b.toStringYearDateWithDOW(localDate2));
                textView3.setTag(localDate2);
                LocalTime localTime2 = localDateTime2.toLocalTime();
                TextView textView4 = this.r.tvStartTime;
                textView4.setText(b.toStringHHMM(localTime2));
                textView4.setTag(localTime2);
            }
            this.i(this.r.tvEndDate);
            this.i(this.r.tvEndTime);
            this.i(this.r.tvStartDate);
            this.i(this.r.tvStartTime);
        }
    }

    public final void i(TextView textView0) {
        textView0.clearAnimation();
        Animation animation0 = AnimationUtils.loadAnimation(this, N0.pop_overshoot);
        animation0.setRepeatCount(2);
        textView0.startAnimation(animation0);
    }

    public final void j() {
        String s = this.r.etTitle.getText().toString().replace("\n", " ");
        String s1 = this.r.etDescription.getText().toString();
        String s2 = this.r.etPlace.getText().toString().replace("\n", " ");
        this.s.updateTextField(s, s1, s2);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 != -1) {
            return;
        }
        if(v == RequestCode.SELECT_LOCATION.getCode()) {
            if(intent0.hasExtra("timezone")) {
                ScheduleTimeZone scheduleTimeZone0 = (ScheduleTimeZone)y.getSerializableExtraCompat(intent0, "timezone", ScheduleTimeZone.class);
                this.s.setTimezone(scheduleTimeZone0);
            }
        }
        else if(v == RequestCode.SELECT_CATEGORY.getCode()) {
            if(intent0.hasExtra("category")) {
                ScheduleCategory scheduleCategory0 = (ScheduleCategory)y.getSerializableExtraCompat(intent0, "category", ScheduleCategory.class);
                this.s.setCategory(scheduleCategory0);
            }
        }
        else if(v == RequestCode.GET_PHOTO.getCode() && intent0.hasExtra("RESULT")) {
            ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
            if(arrayList0 != null && z.isNotEmpty(((CharSequence)arrayList0.get(0)))) {
                this.s.setImage(((String)arrayList0.get(0)));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        T2 t20 = T2.inflate(this.getLayoutInflater());
        this.r = t20;
        this.setContentView(t20.getRoot());
        Intent intent0 = this.getIntent();
        this.t = intent0.getStringExtra("grpcode");
        this.u = intent0.getStringExtra("fldid");
        int v = intent0.getIntExtra("calendarId", 0);
        LocalDate localDate0 = (LocalDate)y.getSerializableExtraCompat(intent0, "selectedDate", LocalDate.class);
        ScheduleData scheduleData0 = (ScheduleData)y.getSerializableExtraCompat(intent0, "ScheduleData", ScheduleData.class);
        if(scheduleData0 != null && !scheduleData0.isAllday()) {
            ZoneId zoneId0 = ZoneId.of((scheduleData0.getTimeZone() == null ? ScheduleTimeZone.getDefaultTimezone() : scheduleData0.getTimeZone()).getTimezone());
            ZonedDateTime zonedDateTime0 = ZonedDateTime.parse(scheduleData0.getStartTime()).withZoneSameInstant(zoneId0);
            ZonedDateTime zonedDateTime1 = ZonedDateTime.parse(scheduleData0.getEndTime()).withZoneSameInstant(zoneId0);
            DateTimeFormatter dateTimeFormatter0 = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
            scheduleData0.setStartTime(zonedDateTime0.format(dateTimeFormatter0));
            scheduleData0.setEndTime(zonedDateTime1.format(dateTimeFormatter0));
        }
        q q0 = new q(this);
        this.s = q0;
        q0.init(this.t, v, this.u);
        this.s.setSelectedDate(localDate0);
        if(scheduleData0 == null) {
            this.s.initWriteMode();
        }
        else {
            this.s.initEditMode(scheduleData0);
        }
        this.r.cbOneday.setListener(new net.daum.android.cafe.schedule.edit.b(this, 0));
        TextView textView0 = this.r.tvStartDate;
        textView0.setOnClickListener(new net.daum.android.cafe.schedule.edit.a(this, textView0, 0));
        TextView textView1 = this.r.tvEndDate;
        textView1.setOnClickListener(new net.daum.android.cafe.schedule.edit.a(this, textView1, 0));
        TextView textView2 = this.r.tvStartTime;
        textView2.setOnClickListener(new net.daum.android.cafe.schedule.edit.a(this, textView2, 1));
        TextView textView3 = this.r.tvEndTime;
        textView3.setOnClickListener(new net.daum.android.cafe.schedule.edit.a(this, textView3, 1));
        this.r.llTypeSelect.setOnClickListener(new h(this));
        this.r.ivImageDelete.setOnClickListener(new g(this));
        this.r.btnAddImage.setOnClickListener(new f(this));
        this.r.cbPushOnoff.setListener(new net.daum.android.cafe.schedule.edit.b(this, 1));
        this.r.cafeLayout.setOnClickNavigationBarMenuListener(new c(this, 21));
        z.setLimitEditTextByLength(this.r.etDescription, 300);
        z.setLimitEditTextByLength(this.r.etTitle, 75);
        z.setLimitEditTextByLength(this.r.etPlace, 75);
        this.r.etTitle.requestFocus();
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showCategory(ScheduleCategory scheduleCategory0) {
        if(scheduleCategory0 == null) {
            this.r.tvTypeName.setText(Z0.ScheduleEditView_category_select);
            return;
        }
        this.r.cvTypeColor.setColor(scheduleCategory0.getColor());
        this.r.tvTypeName.setText(scheduleCategory0.getName());
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showCategoryIsNotSelected() {
        x0.showToast(this, this.getString(Z0.ScheduleDetailView_edit_select_category));
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showDescLengthOver() {
        x0.showToast(this, Z0.ScheduleDetailView_edit_over_length_description);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showEditPushGuide() {
        this.r.tvPushGuide.setText(Z0.ScheduleEditView_edit_push_guide);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showExitDialog(boolean z) {
        int v = z ? Z0.ScheduleDetailView_edit_dialog_exit_edit_confirm_title : Z0.ScheduleDetailView_edit_dialog_exit_write_confirm_title;
        int v1 = z ? Z0.ScheduleDetailView_edit_dialog_exit_edit_confirm_msg : Z0.ScheduleDetailView_edit_dialog_exit_write_confirm_msg;
        int v2 = z ? Z0.ScheduleDetailView_edit_dialog_edit_exit : Z0.ScheduleDetailView_edit_dialog_write_exit;
        new m(this).setTitle(v).setMessage(v1).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(21)).setPositiveButton(v2, new Ab.b(this, 27)).show();
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showImage(String s) {
        boolean z = z.isEmpty(s);
        int v = 8;
        this.r.flBtnAddImageWrapper.setVisibility((z ? 0 : 8));
        FrameLayout frameLayout0 = this.r.flImageWrapper;
        if(!z) {
            v = 0;
        }
        frameLayout0.setVisibility(v);
        Qb.m.loadImage(this.r.ivImage, net.daum.android.cafe.image.c.convertImageSize(s, net.daum.android.cafe.image.h.INSTANCE));
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showIsOver31Days() {
        x0.showToast(this, Z0.ScheduleDetailView_edit_over_range);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showNetworkError() {
        x0.showToast(this, Z0.ScheduleDetailView_edit_network_error);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showPlaceLengthOver() {
        x0.showToast(this, Z0.ScheduleDetailView_edit_over_length_place);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showShowError(String s) {
        x0.showToast(this, s);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showTimeZone(ScheduleTimeZone scheduleTimeZone0) {
        if(scheduleTimeZone0 == null) {
            scheduleTimeZone0 = ScheduleTimeZone.getDefaultTimezone();
        }
        this.r.tvTimezoneSelectedName.setText(b.toStringLocale(scheduleTimeZone0));
        this.r.llTimezoneWrapper.setOnClickListener(new j(2, this, scheduleTimeZone0.getTimezone()));
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showTitleInput() {
        x0.showToast(this, this.getString(Z0.ScheduleDetailView_edit_input_title));
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void showTitleLengthOver() {
        x0.showToast(this, Z0.ScheduleDetailView_edit_over_length_title);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void startSelectCategoryActivity(String s, String s1, ScheduleCategory scheduleCategory0) {
        Intent intent0 = new Intent(this, ScheduleEditSelectCategoryActivity.class);
        intent0.putExtra("fldid", s1);
        intent0.putExtra("grpcode", s);
        intent0.putExtra("category", scheduleCategory0);
        intent0.setFlags(0x24000000);
        this.startActivityForResult(intent0, RequestCode.SELECT_CATEGORY.getCode());
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void update(ScheduleData scheduleData0) {
        LocalDateTime localDateTime1;
        LocalDateTime localDateTime0;
        String s = scheduleData0.getStartTime();
        String s1 = scheduleData0.getEndTime();
        if(scheduleData0.isAllday()) {
            localDateTime0 = LocalDateTime.of(LocalDate.parse(s), b.getNextHour());
            localDateTime1 = LocalDateTime.of(LocalDate.parse(s1).minusDays(1L), b.getNextHour().plusHours(1L));
        }
        else {
            localDateTime0 = ZonedDateTime.parse(s).toLocalDateTime();
            localDateTime1 = ZonedDateTime.parse(s1).toLocalDateTime();
        }
        LocalDate localDate0 = localDateTime0.toLocalDate();
        TextView textView0 = this.r.tvStartDate;
        textView0.setText(b.toStringYearDateWithDOW(localDate0));
        textView0.setTag(localDate0);
        LocalTime localTime0 = localDateTime0.toLocalTime();
        TextView textView1 = this.r.tvStartTime;
        textView1.setText(b.toStringHHMM(localTime0));
        textView1.setTag(localTime0);
        LocalDate localDate1 = localDateTime1.toLocalDate();
        TextView textView2 = this.r.tvEndDate;
        textView2.setText(b.toStringYearDateWithDOW(localDate1));
        textView2.setTag(localDate1);
        LocalTime localTime1 = localDateTime1.toLocalTime();
        TextView textView3 = this.r.tvEndTime;
        textView3.setText(b.toStringHHMM(localTime1));
        textView3.setTag(localTime1);
        this.showTimeZone(scheduleData0.getTimeZone());
        boolean z = scheduleData0.isAllday();
        int v = 8;
        this.r.tvStartTime.setVisibility((z ? 8 : 0));
        this.r.tvEndTime.setVisibility((z ? 8 : 0));
        this.r.cbOneday.setChecked(z);
        LinearLayout linearLayout0 = this.r.llTimezoneWrapper;
        if(!z) {
            v = 0;
        }
        linearLayout0.setVisibility(v);
        this.r.etDescription.setText(scheduleData0.getDescription());
        this.r.etTitle.setText(scheduleData0.getTitle().replace("\n", " "));
        this.showCategory(scheduleData0.getCategory());
        this.r.etPlace.setText(scheduleData0.getLocation().replace("\n", " "));
        this.showImage(scheduleData0.getImage());
        this.r.cbPushOnoff.setChecked(false);
    }

    @Override  // net.daum.android.cafe.schedule.edit.l
    public void updateList(long v) {
        String s = this.t;
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = this.u;
        if(s2 != null) {
            s1 = s2;
        }
        String s3 = String.valueOf(v);
        Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(s).fldId(s1).scheduleId(s3).build();
        Meta meta0 = new Builder().id(s + "_" + s1 + "_" + s3).build();
        t.pageViewWithQuery(Section.calendar, Page.write_page_2, map0, meta0);
        Intent intent0 = new Intent();
        intent0.putExtra("scheduleId", v);
        this.setResult(-1, intent0);
        this.finish();
    }
}

