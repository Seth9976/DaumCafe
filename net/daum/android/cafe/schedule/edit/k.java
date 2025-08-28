package net.daum.android.cafe.schedule.edit;

import java.time.LocalDate;
import java.time.LocalDateTime;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleData;
import net.daum.android.cafe.model.schedule.ScheduleTimeZone;

public interface k {
    void init(String arg1, int arg2, String arg3);

    void initEditMode(ScheduleData arg1);

    void initWriteMode();

    void onBackPressed();

    void request();

    void selectCategory();

    void setAllDay(boolean arg1);

    void setCategory(ScheduleCategory arg1);

    void setDateTime(LocalDateTime arg1, LocalDateTime arg2);

    void setImage(String arg1);

    void setPushYn(boolean arg1);

    void setSelectedDate(LocalDate arg1);

    void setTimezone(ScheduleTimeZone arg1);

    void updateTextField(String arg1, String arg2, String arg3);
}

