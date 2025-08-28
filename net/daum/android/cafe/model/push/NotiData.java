package net.daum.android.cafe.model.push;

import kotlin.Metadata;
import kotlin.collections.h0;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001A\u00020\u000BH&J\n\u0010\f\u001A\u0004\u0018\u00010\u0003H&J\b\u0010\r\u001A\u00020\u000EH&J\b\u0010\u000F\u001A\u00020\u0010H\u0016J\n\u0010\u0011\u001A\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001A\u00020\u0014H\u0016J\b\u0010\u0015\u001A\u00020\u0014H\u0016J\b\u0010\u0016\u001A\u00020\u0014H\u0016R\u0012\u0010\u0002\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001A\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\u0005¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/model/push/NotiData;", "", "title", "", "getTitle", "()Ljava/lang/String;", "content", "getContent", "appURL", "getAppURL", "type", "Lnet/daum/android/cafe/model/push/PushType;", "rawType", "getNotificationId", "", "onCompleted", "", "startTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "isAppNotice", "", "isAppUpdate", "isMyNoticeGroup", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface NotiData {
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isAppNotice(NotiData notiData0) {
            return notiData0.super.isAppNotice();
        }

        @Deprecated
        public static boolean isAppUpdate(NotiData notiData0) {
            return notiData0.super.isAppUpdate();
        }

        @Deprecated
        public static boolean isMyNoticeGroup(NotiData notiData0) {
            return notiData0.super.isMyNoticeGroup();
        }

        @Deprecated
        public static void onCompleted(NotiData notiData0) {
            notiData0.super.onCompleted();
        }

        @Deprecated
        public static MainTab startTab(NotiData notiData0) {
            return notiData0.super.startTab();
        }
    }

    String getAppURL();

    String getContent();

    int getNotificationId();

    String getTitle();

    default boolean isAppNotice() {
        return this.type() == PushType.NOTICE;
    }

    default boolean isAppUpdate() {
        return this.type() == PushType.UPDATE;
    }

    default boolean isMyNoticeGroup() {
        return h0.listOf(new PushGroup[]{PushGroup.CAFE, PushGroup.NEW_COMMENT, PushGroup.CHAT}).contains(this.type().getGroup());
    }

    default void onCompleted() {
    }

    String rawType();

    default MainTab startTab() {
        return null;
    }

    PushType type();
}

