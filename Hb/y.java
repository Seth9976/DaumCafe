package Hb;

import net.daum.android.cafe.model.schedule.ScheduleRequestBody;
import re.a;
import re.b;
import re.f;
import re.k;
import re.o;
import re.p;
import re.s;
import re.t;
import v7.N;

public interface y {
    @b("v1/schedule/{grpcode}")
    N deleteSchedule(@s("grpcode") String arg1, @t("scheduleId") long arg2, @t("calendarId") int arg3, @t("pushyn") String arg4);

    @f("v1/schedule/{grpcode}/{fldid}/categories")
    N getCategoryList(@s("grpcode") String arg1, @s("fldid") String arg2);

    @f("v1/schedule/{grpcode}/{fldid}/support")
    N getScheduleInfo(@s("grpcode") String arg1, @s("fldid") String arg2);

    @f("v1/schedule/{grpcode}/{fldid}/{scheduleId}")
    N getScheduleList(@s("grpcode") String arg1, @s("fldid") String arg2, @s("scheduleId") long arg3, @t("timezone") String arg4);

    @f("v1/schedule/{grpcode}/{fldid}")
    N getScheduleList(@s("grpcode") String arg1, @s("fldid") String arg2, @t("startTime") String arg3, @t("endTime") String arg4, @t("timezone") String arg5);

    @f("v1/schedule/timezones")
    N getTimezones();

    @o("v1/favorite/folder/insert/{grpcode}/{fldid}")
    N insertNotification(@s("grpcode") String arg1, @s("fldid") String arg2, @t("notiyn") String arg3);

    @o("v1/favorite/folder/modify/{grpcode}/{fldid}")
    N modifyNotification(@s("grpcode") String arg1, @s("fldid") String arg2, @t("notiyn") String arg3);

    @k({"Content-Type: application/json"})
    @o("v1/schedule/{grpcode}")
    N postSchedule(@s("grpcode") String arg1, @a ScheduleRequestBody arg2);

    @k({"Content-Type: application/json"})
    @p("v1/schedule/{grpcode}")
    N updateSchedule(@s("grpcode") String arg1, @a ScheduleRequestBody arg2);
}

