package net.daum.android.cafe.activity.init;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.homemain.entity.NotificationType;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.schedule.entity.ScheduleType;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class h {
    public static final int $stable = 8;
    public final Intent a;

    public h(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        Intent intent0 = new Intent(context0, NotificationGatewayActivity.class);
        intent0.putExtra("FROM_NOTIFICATION", true);
        intent0.setFlags(0x40000000);
        intent0.setData(Uri.parse(("CAFE_NOTIFICATION_ACTION/" + System.currentTimeMillis())));
        this.a = intent0;
    }

    public final h appScheme(Uri uri0) {
        A.checkNotNullParameter(uri0, "schem");
        this.a.putExtra("APP_SCHEME", uri0);
        return this;
    }

    public final Intent build() {
        return this.a;
    }

    public final h cafeArticleViewInfo(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "fldtype");
        A.checkNotNullParameter(s3, "dataid");
        this.a.putExtra("GRPCODE", s);
        this.a.putExtra("FLDID", s1);
        this.a.putExtra("FLDTYPE", s2);
        this.a.putExtra("DATAID", s3);
        return this;
    }

    public final h mainStartTab(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        this.a.putExtra("MAIN_START_TAB", mainTab0);
        return this;
    }

    public final h noticeTab(MyNoticeTab myNoticeTab0) {
        A.checkNotNullParameter(myNoticeTab0, "tab");
        this.a.putExtra("NOTICE_TAB", myNoticeTab0);
        return this;
    }

    public final h scheduleInfo(ScheduleType scheduleType0, String s, String s1, long v) {
        A.checkNotNullParameter(scheduleType0, "type");
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        this.a.putExtra("SCHEDULE_TYPE", scheduleType0);
        this.a.putExtra("grpcode", s);
        this.a.putExtra("fldid", s1);
        this.a.putExtra("scheduleId", v);
        return this;
    }

    public final h setNotificationId(int v) {
        this.a.putExtra("NOTIFICATION_ID", v);
        return this;
    }

    public final h type(NotificationType notificationType0) {
        A.checkNotNullParameter(notificationType0, "type");
        this.a.putExtra("NOTIFICATION_TYPE", notificationType0.toString());
        return this;
    }
}

