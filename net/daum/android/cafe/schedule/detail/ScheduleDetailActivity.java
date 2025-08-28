package net.daum.android.cafe.schedule.detail;

import Bb.c;
import Ib.v;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import gc.d;
import gc.j;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.p0;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleViewData;
import net.daum.android.cafe.schedule.detail.List.b;
import net.daum.android.cafe.schedule.edit.ScheduleEditActivity;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;

public class ScheduleDetailActivity extends a implements d {
    public v r;
    public b s;
    public j t;
    public LinearLayoutManager u;
    public static final int v;

    public ScheduleDetailActivity() {
        super();
    }

    @Override  // gc.d
    public void failureRemoveItem(ScheduleData scheduleData0, Throwable throwable0) {
        String s = String.format(this.getResources().getString(Z0.ScheduleDetailView_remove_dialog_remove_failure), scheduleData0.getTitle());
        if(throwable0 instanceof NestedCafeException) {
            s = ((NestedCafeException)throwable0).getInternalResultMessage();
        }
        else if(throwable0 instanceof Exception) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
                s = this.getResources().getString(Z0.error_toast_bad_network);
            }
        }
        x0.showToast(this, s);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        super.finish();
        this.overridePendingTransition(N0.hold, N0.slide_out_to_right);
    }

    @Override  // gc.d
    public void nodataError() {
        x0.showToast(this, Z0.ScheduleDetailView_common_error);
        this.finish();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1 && v == RequestCode.SCHEDULE_EDIT.getCode()) {
            long v2 = intent0.getLongExtra("scheduleId", -1L);
            this.t.refresh(v2);
            this.setResult(-1);
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        v v0 = v.inflate(this.getLayoutInflater());
        this.r = v0;
        this.setContentView(v0.getRoot());
        this.s = new b(new gc.a(this));
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this);
        this.u = linearLayoutManager0;
        this.r.recyclerView.setLayoutManager(linearLayoutManager0);
        this.r.recyclerView.addItemDecoration(new Md.d(0, 80));
        this.r.recyclerView.setAdapter(this.s);
        this.r.cafeLayout.setOnClickNavigationBarMenuListener(new c(this, 11));
        Intent intent0 = this.getIntent();
        if(intent0 == null || intent0.getExtras() == null) {
            this.nodataError();
        }
        intent0.getBooleanExtra("FROM_NOTIFICATION", false);
        String s = intent0.getStringExtra("grpcode");
        int v1 = intent0.getIntExtra("calendarId", -1);
        boolean z = intent0.getBooleanExtra("isAdmin", false);
        String s1 = intent0.getStringExtra("fldid");
        long v2 = intent0.getLongExtra("scheduleId", 0L);
        Serializable serializable0 = y.getSerializableExtraCompat(intent0, "selectedDate", LocalDate.class);
        j j0 = new j(this);
        this.t = j0;
        if(((LocalDate)serializable0) == null) {
            j0.initWithScheduleId(s, v1, s1, v2);
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        if(intent0.hasExtra("dataList")) {
            for(Object object0: p0.filterIsInstance(((Iterable)y.requireSerializableExtraCompat(intent0, "dataList", ArrayList.class)), ScheduleViewData.class)) {
                arrayList0.add(((ScheduleViewData)object0).getScheduleOriginal());
            }
        }
        this.t.init(s, v1, s1, arrayList0, v2, ((LocalDate)serializable0), z);
    }

    @Override  // gc.d
    public void scrollToPosition(int v) {
        this.u.scrollToPositionWithOffset(v, z0.dp2px(30));
    }

    @Override  // gc.d
    public void setHighlightItemPosition(int v) {
        this.s.setTargetItemPositon(((long)v));
    }

    @Override  // gc.d
    public void setTitle(String s) {
        this.r.cafeLayout.setNavigationBarTitle(s);
    }

    @Override  // gc.d
    public void showList(long v) {
        Intent intent0 = new Intent();
        intent0.putExtra("scheduleId", v);
        this.setResult(-1, intent0);
        this.finish();
    }

    @Override  // gc.d
    public void showLoading(boolean z) {
        this.r.smoothProgressBar.setLoading(z);
    }

    @Override  // gc.d
    public void showSuggest(long v) {
        s5.y y0 = s5.y.make(this.r.smoothProgressBar, Z0.ScheduleDetailView_current_item_show, -2).setAction("보러가기", new gc.b(this, v));
        y0.setDuration(5000);
        y0.show();
    }

    @Override  // gc.d
    public void startEditSchedule(String s, String s1, int v, ScheduleData scheduleData0) {
        Intent intent0 = new Intent(this, ScheduleEditActivity.class);
        intent0.putExtra("grpcode", s);
        intent0.putExtra("calendarId", v);
        intent0.putExtra("fldid", s1);
        intent0.putExtra("ScheduleData", scheduleData0);
        this.startActivityForResult(intent0, RequestCode.SCHEDULE_EDIT.getCode());
    }

    @Override  // gc.d
    public void succesRemoveItem(ScheduleData scheduleData0) {
        int v = this.s.removeItem(scheduleData0);
        this.setResult(-1);
        if(v == 0) {
            this.finish();
        }
        x0.showToast(this, this.getResources().getString(Z0.ScheduleDetailView_remove_dialog_removed));
    }

    @Override  // gc.d
    public void updateData(ZonedDateTime zonedDateTime0, ZonedDateTime zonedDateTime1, List list0, boolean z) {
        this.s.setData(zonedDateTime0, zonedDateTime1, list0, z);
        this.s.notifyDataSetChanged();
    }
}

