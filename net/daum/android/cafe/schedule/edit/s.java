package net.daum.android.cafe.schedule.edit;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.util.x0;

public final class s implements g {
    public final ScheduleEditSelectCategoryActivity b;

    public s(ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0) {
        super();
        this.b = scheduleEditSelectCategoryActivity0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0 = this.b;
        String s = scheduleEditSelectCategoryActivity0.getResources().getString(Z0.ScheduleEditView_internal_error);
        if(throwable0 instanceof NestedCafeException) {
            s = ((NestedCafeException)throwable0).getInternalResultMessage();
        }
        else if(throwable0 instanceof Exception) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(exceptionCode0)) {
                s = scheduleEditSelectCategoryActivity0.getResources().getString(Z0.error_toast_bad_network);
            }
        }
        x0.showToast(scheduleEditSelectCategoryActivity0, s);
        scheduleEditSelectCategoryActivity0.finish();
    }
}

