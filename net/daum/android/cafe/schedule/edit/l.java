package net.daum.android.cafe.schedule.edit;

import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;

public interface l {
    void changeCloseToBackBtn();

    void finish();

    void showCategory(ScheduleCategory arg1);

    void showCategoryIsNotSelected();

    void showDescLengthOver();

    void showEditPushGuide();

    void showExitDialog(boolean arg1);

    void showImage(String arg1);

    void showIsOver31Days();

    void showNetworkError();

    void showPlaceLengthOver();

    void showShowError(String arg1);

    void showTimeZone(ScheduleTimeZone arg1);

    void showTitleInput();

    void showTitleLengthOver();

    void startSelectCategoryActivity(String arg1, String arg2, ScheduleCategory arg3);

    void update(ScheduleData arg1);

    void updateList(long arg1);
}

