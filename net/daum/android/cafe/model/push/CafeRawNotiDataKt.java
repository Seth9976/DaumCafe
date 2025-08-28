package net.daum.android.cafe.model.push;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002\u001A\u001B\u0010\u0003\u001A\u00020\u0001*\u00020\u0004\u0082\u0002\u000E\n\f\b\u0000\u0012\u0002\u0018\u0000\u001A\u0004\u0010\u0000(\u0000\u001A\u001B\u0010\u0006\u001A\u00020\u0001*\u00020\u0004\u0082\u0002\u000E\n\f\b\u0000\u0012\u0002\u0018\u0000\u001A\u0004\u0010\u0000(\u0000\u001A\u001B\u0010\u0007\u001A\u00020\u0001*\u00020\u0004\u0082\u0002\u000E\n\f\b\u0000\u0012\u0002\u0018\u0000\u001A\u0004\u0010\u0000(\u0000\u001A\u001B\u0010\b\u001A\u00020\u0001*\u00020\u0004\u0082\u0002\u000E\n\f\b\u0000\u0012\u0002\u0018\u0000\u001A\u0004\u0010\u0000(\u0001ò\u0001\b\n\u00020\u0005\n\u00020\u0002¨\u0006\t"}, d2 = {"isOcafeType", "", "Lnet/daum/android/cafe/model/push/AppSchemeNotiData;", "isFeedNoti", "Lnet/daum/android/cafe/model/push/NotiData;", "Lnet/daum/android/cafe/model/push/CafeRawNotiData;", "isScheduleGroup", "isCafeChat", "isUseAppScheme", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class CafeRawNotiDataKt {
    public static final boolean isCafeChat(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "<this>");
        return notiData0.type() == PushType.CHAT_MESSAGE_FROM_GROUP;
    }

    public static final boolean isFeedNoti(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "<this>");
        return notiData0.type().isFeedGroup();
    }

    public static final boolean isOcafeType(AppSchemeNotiData appSchemeNotiData0) {
        A.checkNotNullParameter(appSchemeNotiData0, "<this>");
        return appSchemeNotiData0.getType() == Type.OCAFE;
    }

    public static final boolean isScheduleGroup(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "<this>");
        return notiData0.type().getGroup() == PushGroup.SCHEDULE;
    }

    public static final boolean isUseAppScheme(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "<this>");
        return notiData0.type().isUseAppScheme();
    }
}

