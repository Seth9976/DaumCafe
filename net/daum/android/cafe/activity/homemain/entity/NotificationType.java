package net.daum.android.cafe.activity.homemain.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/entity/NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "SHOW_RECENT_NOTICE", "SHOW_UPDATE_ALERT", "OPEN_SCHEDULE", "OPEN_CAFE_ARTICLE_VIEW", "APP_SCHEME", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotificationType extends Enum {
    private static final a $ENTRIES;
    private static final NotificationType[] $VALUES;
    public static final enum NotificationType APP_SCHEME;
    public static final ca.a Companion;
    public static final enum NotificationType DEFAULT;
    public static final enum NotificationType OPEN_CAFE_ARTICLE_VIEW;
    public static final enum NotificationType OPEN_SCHEDULE;
    public static final enum NotificationType SHOW_RECENT_NOTICE;
    public static final enum NotificationType SHOW_UPDATE_ALERT;

    private static final NotificationType[] $values() [...] // Inlined contents

    static {
        NotificationType.DEFAULT = new NotificationType("DEFAULT", 0);
        NotificationType.SHOW_RECENT_NOTICE = new NotificationType("SHOW_RECENT_NOTICE", 1);
        NotificationType.SHOW_UPDATE_ALERT = new NotificationType("SHOW_UPDATE_ALERT", 2);
        NotificationType.OPEN_SCHEDULE = new NotificationType("OPEN_SCHEDULE", 3);
        NotificationType.OPEN_CAFE_ARTICLE_VIEW = new NotificationType("OPEN_CAFE_ARTICLE_VIEW", 4);
        NotificationType.APP_SCHEME = new NotificationType("APP_SCHEME", 5);
        NotificationType[] arr_notificationType = {NotificationType.DEFAULT, NotificationType.SHOW_RECENT_NOTICE, NotificationType.SHOW_UPDATE_ALERT, NotificationType.OPEN_SCHEDULE, NotificationType.OPEN_CAFE_ARTICLE_VIEW, NotificationType.APP_SCHEME};
        NotificationType.$VALUES = arr_notificationType;
        A.checkNotNullParameter(arr_notificationType, "entries");
        NotificationType.$ENTRIES = new EnumEntriesList(arr_notificationType);
        NotificationType.Companion = new ca.a(null);
    }

    private NotificationType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return NotificationType.$ENTRIES;
    }

    public static NotificationType valueOf(String s) {
        return (NotificationType)Enum.valueOf(NotificationType.class, s);
    }

    public static NotificationType[] values() {
        return (NotificationType[])NotificationType.$VALUES.clone();
    }
}

