package net.daum.android.cafe.schedule.edit;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.schedule.ScheduleTimeZoneList;
import net.daum.android.cafe.util.x0;

public final class w implements g {
    public final int b;
    public final ScheduleEditSelectTimeZoneActivity c;

    public w(ScheduleEditSelectTimeZoneActivity scheduleEditSelectTimeZoneActivity0, int v) {
        this.b = v;
        this.c = scheduleEditSelectTimeZoneActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ScheduleEditSelectTimeZoneActivity scheduleEditSelectTimeZoneActivity0 = this.c;
        if(this.b != 0) {
            String s = scheduleEditSelectTimeZoneActivity0.getResources().getString(Z0.ScheduleEditView_internal_error);
            if(((Throwable)object0) instanceof NestedCafeException) {
                s = ((NestedCafeException)(((Throwable)object0))).getInternalResultMessage();
            }
            else if(((Throwable)object0) instanceof Exception) {
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
                    s = scheduleEditSelectTimeZoneActivity0.getResources().getString(Z0.error_toast_bad_network);
                }
            }
            x0.showToast(scheduleEditSelectTimeZoneActivity0, s);
            scheduleEditSelectTimeZoneActivity0.finish();
            return;
        }
        scheduleEditSelectTimeZoneActivity0.getClass();
        scheduleEditSelectTimeZoneActivity0.s.setDatas(((ScheduleTimeZoneList)object0).getTimezones());
    }
}

