package net.daum.android.cafe.push;

import U7.p;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import android.webkit.MimeTypeMap;
import androidx.room.support.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.F;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.homemain.entity.NotificationType;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeFragment;
import net.daum.android.cafe.activity.notice.MyNoticeTab.CafeAction;
import net.daum.android.cafe.activity.notice.MyNoticeTab.Chat;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.download.g;
import net.daum.android.cafe.download.n;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.push.CafeRawNotiData;
import net.daum.android.cafe.model.push.CafeRawNotiDataKt;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.model.push.PushGroup;
import net.daum.android.cafe.model.push.PushType;
import net.daum.android.cafe.schedule.entity.ScheduleType;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import s0.g1;
import s0.q0;
import u0.h;

public final class NotificationController {
    public static final int $stable;
    public static final NotificationController INSTANCE;
    public static final long[] a;
    public static final int b;

    static {
        int v = 4;
        NotificationController.INSTANCE = new NotificationController();  // 初始化器: Ljava/lang/Object;-><init>()V
        NotificationController.a = new long[]{400L, 0xFAL, 400L, 500L};
        if(NotificationController.r()) {
            v = 3;
        }
        NotificationController.b = v;
        NotificationController.$stable = 8;
    }

    public static void a(PushGroup pushGroup0) {
        for(Object object0: NotificationController.o().getNotificationIdsGroupIs(pushGroup0)) {
            NotificationController.INSTANCE.getClass();
            NotificationController.m().cancel(((Number)object0).intValue());
        }
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new NotificationController.cancel.4(pushGroup0, null), 3, null).invokeOnCompletion(new o(15));
    }

    public static final m access$getRepository(NotificationController notificationController0) {
        notificationController0.getClass();
        return NotificationController.o();
    }

    public static PendingIntent b(int v) {
        PendingIntent pendingIntent0 = PendingIntent.getBroadcast(NotificationController.g(), ((int)System.currentTimeMillis()), new net.daum.android.cafe.push.o(NotificationController.g()).setActionCancel().setNotificationId(v).build(), 0xC000000);
        A.checkNotNullExpressionValue(pendingIntent0, "getBroadcast(...)");
        return pendingIntent0;
    }

    public static void c(int v) {
        q0 q00 = NotificationController.j().setSmallIcon(0x1080082).setContentText(NotificationController.p(Z0.downloading_failed)).setAutoCancel(true).setProgress(0, 0, false);
        A.checkNotNullExpressionValue(q00, "setProgress(...)");
        NotificationController.s(v, q00);
    }

    public final void cancel(int v) {
        NotificationController.m().cancel(v);
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(null) {
            final int $id;
            int label;

            {
                this.$id = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.push.NotificationController.cancel.1(this.$id, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.push.NotificationController.cancel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$id == 0x457) {
                            m m0 = NotificationController.access$getRepository(NotificationController.INSTANCE);
                            this.label = 1;
                            if(m0.removeAll(this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            m m1 = NotificationController.access$getRepository(NotificationController.INSTANCE);
                            this.label = 2;
                            if(m1.remove(this.$id, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null).invokeOnCompletion(new c(v, 6));
    }

    public final void cancelFeedTab() {
        NotificationController.a(PushGroup.FEED);
    }

    public final void cancelMyNoticeTab() {
        NotificationController.a(PushGroup.CAFE);
        NotificationController.a(PushGroup.CHAT);
    }

    public final void cancelSummary() {
        this.cancel(0x457);
    }

    public final void clear() {
        this.cancel(0x457);
        for(Object object0: m.getAllNotificationId$default(NotificationController.o(), 0, 1, null)) {
            NotificationController.INSTANCE.cancel(((Number)object0).intValue());
        }
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.push.NotificationController.clear.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.push.NotificationController.clear.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        m m0 = NotificationController.access$getRepository(NotificationController.INSTANCE);
                        this.label = 1;
                        return m0.removeAll(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public static void d(int v, int v1, String s) {
        q0 q00 = NotificationController.j().setContentTitle(s).setContentText(NotificationController.p(Z0.ImageViewerActivity_file_download_in_progress) + "(" + v1 + "%)").setProgress(100, v1, false);
        A.checkNotNullExpressionValue(q00, "setProgress(...)");
        NotificationController.s(v, q00);
    }

    public final void e(int v, String s, PendingIntent pendingIntent0) {
        this.cancel(v);
        q0 q00 = new q0(NotificationController.g(), "download").setSmallIcon(0x1080082).setTicker(s).setWhen(System.currentTimeMillis()).setContentTitle(s).setContentText(NotificationController.p(Z0.downloading_complete)).setContentIntent(pendingIntent0).setAutoCancel(true);
        A.checkNotNullExpressionValue(q00, "setAutoCancel(...)");
        NotificationController.s(((int)System.currentTimeMillis()), q00);
    }

    public static void f() {
        Iterable iterable0 = s0.sortedWith(NotificationController.i(), new net.daum.android.cafe.push.d());
        ArrayList arrayList0 = new ArrayList();
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            StatusBarNotification statusBarNotification0 = (StatusBarNotification)object0;
            if(v >= 19) {
                arrayList0.add(object0);
            }
            ++v;
        }
        for(Object object1: arrayList0) {
            NotificationController.INSTANCE.getClass();
            NotificationController.m().cancel(((StatusBarNotification)object1).getId());
        }
    }

    public static Context g() {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        return context0;
    }

    public final int getChildNotificationCount() {
        return NotificationController.i().size();
    }

    public final String getStateLog() {
        int v = this.getChildNotificationCount();
        long v1 = 0L;
        for(Object object0: NotificationController.i()) {
            v1 += ((StatusBarNotification)object0).getPostTime();
        }
        String s = e.toOX(this.isNotificationEnabled());
        String s1 = e.toOX(!this.isGeneralChannelBlocked());
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(v);
        stringBuilder0.append("(");
        stringBuilder0.append(v1);
        stringBuilder0.append("/");
        return androidx.compose.ui.contentcapture.a.t(stringBuilder0, s, "/", s1, ")");
    }

    public static q0 h() {
        q0 q00 = new q0(NotificationController.g(), "general").setGroup("net.daum.android.cafe.push.group").setSmallIcon(S0.cafe_small_ico).setColor(h.getColor(NotificationController.g(), Q0.ic_red));
        A.checkNotNullExpressionValue(q00, "setColor(...)");
        return q00;
    }

    public static List i() {
        Object object0;
        try {
            StatusBarNotification[] arr_statusBarNotification = NotificationController.m().getActiveNotifications();
            A.checkNotNullExpressionValue(arr_statusBarNotification, "getActiveNotifications(...)");
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_statusBarNotification.length; ++v) {
                StatusBarNotification statusBarNotification0 = arr_statusBarNotification[v];
                if(statusBarNotification0.getId() != 0x457) {
                    arrayList0.add(statusBarNotification0);
                }
            }
            object0 = arrayList0;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return ((List)object0) == null ? h0.emptyList() : ((List)object0);
    }

    public final boolean isGeneralChannelBlocked() {
        NotificationChannel notificationChannel0 = NotificationController.m().getNotificationChannel("general");
        return notificationChannel0 != null && notificationChannel0.getImportance() == 0;
    }

    public final boolean isNotificationEnabled() {
        return g1.from(NotificationController.g()).areNotificationsEnabled();
    }

    public static q0 j() {
        q0 q00 = new q0(NotificationController.g(), "download").setSmallIcon(0x1080081).setWhen(System.currentTimeMillis()).setAutoCancel(false).setProgress(100, 0, true);
        A.checkNotNullExpressionValue(q00, "setProgress(...)");
        return q00;
    }

    public static Intent k(String s) {
        Intent intent0 = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
        intent0.putExtra("android.provider.extra.CHANNEL_ID", s);
        intent0.putExtra("android.provider.extra.APP_PACKAGE", NotificationController.g().getPackageName());
        intent0.setFlags(0x10000000);
        return intent0;
    }

    public static q0 l(NotiData notiData0, Bitmap bitmap0, int v) {
        Intent intent0;
        int v1 = 2;
        q0 q00 = NotificationController.h().setAutoCancel(true).setGroupAlertBehavior(2);
        String s = notiData0.getTitle();
        String s1 = T.isBlank(s) || !SettingManager.isNotiPreviewSetting() ? NotificationController.p(Z0.notification_new_title) : U.fromHtml$default(s, null, 1, null);
        q0 q01 = q00.setContentTitle(s1);
        String s2 = notiData0.getContent();
        String s3 = T.isBlank(s2) || !SettingManager.isNotiPreviewSetting() ? NotificationController.p(Z0.notification_new_content) : U.fromHtml$default(s2, null, 1, null);
        q0 q02 = q01.setContentText(s3);
        if(notiData0.isAppNotice()) {
            int v2 = notiData0.getNotificationId();
            intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(v2).type(NotificationType.SHOW_RECENT_NOTICE).build();
        }
        else if(notiData0.isAppUpdate()) {
            int v3 = notiData0.getNotificationId();
            intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(v3).type(NotificationType.SHOW_UPDATE_ALERT).build();
        }
        else if(CafeRawNotiDataKt.isScheduleGroup(notiData0)) {
            net.daum.android.cafe.activity.init.h h0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(((CafeRawNotiData)notiData0).getNotificationId()).type(NotificationType.OPEN_SCHEDULE);
            PushType pushType0 = ((CafeRawNotiData)notiData0).type();
            intent0 = h0.scheduleInfo(ScheduleType.Companion.from(pushType0), ((CafeRawNotiData)notiData0).grpCode(), ((CafeRawNotiData)notiData0).fldId(), ((CafeRawNotiData)notiData0).scheduleId()).build();
        }
        else if(CafeRawNotiDataKt.isFeedNoti(notiData0)) {
            intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(((CafeRawNotiData)notiData0).getNotificationId()).type(NotificationType.OPEN_CAFE_ARTICLE_VIEW).mainStartTab(MainTab.MY_FEED).cafeArticleViewInfo(((CafeRawNotiData)notiData0).grpCode(), ((CafeRawNotiData)notiData0).fldId(), ((CafeRawNotiData)notiData0).fldType(), ((CafeRawNotiData)notiData0).dataId()).build();
        }
        else if(notiData0.isMyNoticeGroup()) {
            net.daum.android.cafe.activity.init.h h1 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(notiData0.getNotificationId()).type(NotificationType.DEFAULT).mainStartTab(MainTab.MY_NOTICE);
            PushType pushType1 = notiData0.type();
            intent0 = h1.noticeTab(MyNoticeFragment.Companion.getSelectedTab(pushType1)).build();
        }
        else if(CafeRawNotiDataKt.isUseAppScheme(notiData0)) {
            net.daum.android.cafe.activity.init.h h2 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(notiData0.getNotificationId());
            Uri uri0 = Uri.parse(notiData0.getAppURL());
            A.checkNotNullExpressionValue(uri0, "parse(...)");
            net.daum.android.cafe.activity.init.h h3 = h2.appScheme(uri0).type(NotificationType.APP_SCHEME);
            MainTab mainTab0 = notiData0.startTab();
            if(mainTab0 == null) {
                mainTab0 = MainTab.MY_NOTICE;
            }
            intent0 = h3.mainStartTab(mainTab0).build();
        }
        else {
            int v4 = notiData0.getNotificationId();
            intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(v4).type(NotificationType.DEFAULT).build();
        }
        q0 q03 = q02.setContentIntent(NotificationController.n(intent0)).setDeleteIntent(NotificationController.b(notiData0.getNotificationId()));
        String s4 = notiData0.getContent();
        String s5 = T.isBlank(s4) || !SettingManager.isNotiPreviewSetting() ? NotificationController.p(Z0.notification_new_content) : U.fromHtml$default(s4, null, 1, null);
        q0 q04 = q03.setTicker(s5).setNumber(NotificationController.o().getCount(v));
        if(bitmap0 == null) {
            Drawable drawable0 = h.getDrawable(NotificationController.g(), S0.icon_cafe);
            bitmap0 = drawable0 == null ? null : y0.d.toBitmap$default(drawable0, 0, 0, null, 7, null);
        }
        q0 q05 = q04.setLargeIcon(bitmap0);
        A.checkNotNullExpressionValue(q05, "setLargeIcon(...)");
        if(NotificationController.r()) {
            v1 = 0;
        }
        q05.setPriority(v1);
        return q05;
    }

    public static NotificationManager m() {
        Object object0 = NotificationController.g().getSystemService("notification");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager)object0;
    }

    public final void moveToSystemNotificationGeneralSetting() {
        NotificationController.g().startActivity(NotificationController.k("general"));
    }

    public final void moveToSystemNotificationSetting(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent();
        intent0.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent0.putExtra("android.provider.extra.APP_PACKAGE", context0.getPackageName());
        context0.startActivity(intent0);
    }

    public static PendingIntent n(Intent intent0) {
        PendingIntent pendingIntent0 = PendingIntent.getActivity(NotificationController.g(), ((int)System.currentTimeMillis()), intent0, 0xC000000);
        A.checkNotNullExpressionValue(pendingIntent0, "getActivity(...)");
        return pendingIntent0;
    }

    public static m o() {
        return ((F)(((b)i7.a.get(NotificationController.g(), b.class)))).getNotificationDataRepository();
    }

    public static String p(int v) {
        String s = NotificationController.g().getResources().getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public static q0 q() {
        Intent intent0;
        CafeAction myNoticeTab$CafeAction0;
        q0 q00 = NotificationController.h().setAutoCancel(false).setGroupSummary(true).setGroupAlertBehavior(2).setDeleteIntent(NotificationController.b(0x457));
        A.checkNotNullExpressionValue(q00, "setDeleteIntent(...)");
        f f0 = NotificationController.o().getLastItem();
        if(f0 != null) {
            PushGroup pushGroup0 = f0.getPushGroup();
            if(pushGroup0 != null) {
                NotificationController.INSTANCE.getClass();
                int[] arr_v = net.daum.android.cafe.push.c.$EnumSwitchMapping$1;
                switch(arr_v[pushGroup0.ordinal()]) {
                    case 1: {
                        intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(0x457).type(NotificationType.DEFAULT).mainStartTab(MainTab.MY_FEED).build();
                        break;
                    }
                    case 2: 
                    case 3: 
                    case 4: {
                        net.daum.android.cafe.activity.init.h h0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(0x457).type(NotificationType.DEFAULT).mainStartTab(MainTab.MY_NOTICE);
                        switch(arr_v[pushGroup0.ordinal()]) {
                            case 2: {
                                myNoticeTab$CafeAction0 = new CafeAction(MyNoticeCafeActionSubTab.Action);
                                break;
                            }
                            case 3: {
                                myNoticeTab$CafeAction0 = new Chat(MyNoticeChatSubTab.Chat);
                                break;
                            }
                            case 4: {
                                myNoticeTab$CafeAction0 = new Chat(MyNoticeChatSubTab.CafeChat);
                                break;
                            }
                            case 7: {
                                myNoticeTab$CafeAction0 = new CafeAction(MyNoticeCafeActionSubTab.NewComment);
                                break;
                            }
                            default: {
                                myNoticeTab$CafeAction0 = new CafeAction(MyNoticeCafeActionSubTab.Action);
                            }
                        }
                        intent0 = h0.noticeTab(myNoticeTab$CafeAction0).build();
                        break;
                    }
                    case 5: 
                    case 6: {
                        intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(0x457).type(NotificationType.DEFAULT).mainStartTab(MainTab.OCAFE).build();
                        break;
                    }
                    default: {
                        intent0 = new net.daum.android.cafe.activity.init.h(NotificationController.g()).setNotificationId(0x457).type(NotificationType.DEFAULT).build();
                    }
                }
                q00.setContentIntent(NotificationController.n(intent0));
            }
        }
        return q00;
    }

    public static boolean r() {
        String s = Build.MODEL;
        A.checkNotNullExpressionValue(s, "MODEL");
        if(!N.startsWith$default(s, "LG-F600", false, 2, null)) {
            A.checkNotNullExpressionValue(s, "MODEL");
            return N.startsWith$default(s, "LG-F800", false, 2, null);
        }
        return true;
    }

    public static void s(int v, q0 q00) {
        Notification notification0 = q00.build();
        A.checkNotNullExpressionValue(notification0, "build(...)");
        try {
            NotificationController.m().notify(v, notification0);
        }
        catch(SecurityException securityException0) {
            String s = notification0.getChannelId();
            A.checkNotNullExpressionValue(s, "getChannelId(...)");
            if(!A.areEqual(s, "problem")) {
                NotificationManager notificationManager0 = NotificationController.m();
                NotificationChannel notificationChannel0 = new NotificationChannel("problem", NotificationController.p(Z0.SystemNotification_title_problem), NotificationController.b);
                notificationChannel0.setSound(null, null);
                notificationChannel0.enableLights(true);
                notificationChannel0.setLightColor(0xFFFF0000);
                notificationChannel0.setVibrationPattern(NotificationController.a);
                notificationManager0.createNotificationChannel(notificationChannel0);
                NotificationManager notificationManager1 = NotificationController.m();
                int v1 = Z0.problem_notification_title_cause_notify_setting;
                int v2 = Z0.problem_notification_content_cause_notify_setting;
                Intent intent0 = NotificationController.k(s);
                Notification notification1 = new q0(NotificationController.g(), "problem").setSmallIcon(S0.cafe_small_ico).setColor(h.getColor(NotificationController.g(), Q0.ic_red)).setAutoCancel(true).setContentTitle(NotificationController.g().getString(v1)).setContentText(NotificationController.g().getString(v2)).setContentIntent(NotificationController.n(intent0)).build();
                A.checkNotNullExpressionValue(notification1, "build(...)");
                notificationManager1.notify(0x8AE, notification1);
                return;
            }
            AppStateSender.sendLog("NOTI_EXCEPTION", "e:" + securityException0 + ",msg:causeChannelId == CHANNEL_PROBLEM");
        }
    }

    public final void setChannels() {
        NotificationManager notificationManager0 = NotificationController.m();
        notificationManager0.deleteNotificationChannel("cafe_noti");
        notificationManager0.deleteNotificationChannel("extra");
        NotificationChannel notificationChannel0 = new NotificationChannel("general", NotificationController.p(Z0.SystemNotification_title_general), NotificationController.b);
        notificationChannel0.enableLights(true);
        notificationChannel0.setLightColor(0xFFFF0000);
        notificationChannel0.setVibrationPattern(NotificationController.a);
        notificationManager0.createNotificationChannel(notificationChannel0);
        NotificationChannel notificationChannel1 = new NotificationChannel("download", NotificationController.p(Z0.SystemNotification_title_download), 2);
        int v = Z0.SystemNotification_description_download;
        NotificationController.INSTANCE.getClass();
        notificationChannel1.setDescription(NotificationController.p(v));
        notificationChannel1.setShowBadge(false);
        notificationManager0.createNotificationChannel(notificationChannel1);
        NotificationChannel notificationChannel2 = new NotificationChannel("other", NotificationController.p(Z0.SystemNotification_title_other), 3);
        notificationChannel2.setDescription(NotificationController.p(Z0.SystemNotification_description_other));
        notificationManager0.createNotificationChannel(notificationChannel2);
    }

    public final Object show(NotiData notiData0, Bitmap bitmap0, d d0) {
        int v3;
        NotiData notiData1;
        net.daum.android.cafe.push.NotificationController.show.1 notificationController$show$10;
        if(d0 instanceof net.daum.android.cafe.push.NotificationController.show.1) {
            notificationController$show$10 = (net.daum.android.cafe.push.NotificationController.show.1)d0;
            int v = notificationController$show$10.label;
            if((v & 0x80000000) == 0) {
                notificationController$show$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        NotificationController.this = notificationController0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return NotificationController.this.show(null, null, this);
                    }
                };
            }
            else {
                notificationController$show$10.label = v ^ 0x80000000;
            }
        }
        else {
            notificationController$show$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    NotificationController.this = notificationController0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return NotificationController.this.show(null, null, this);
                }
            };
        }
        Object object0 = notificationController$show$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(notificationController$show$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.isNotificationEnabled() && !this.isGeneralChannelBlocked()) {
                    int v1 = SettingManager.isNotiWakeLockSetting() ? 10 : 1;
                    Object object2 = NotificationController.g().getSystemService("power");
                    A.checkNotNull(object2, "null cannot be cast to non-null type android.os.PowerManager");
                    ((PowerManager)object2).newWakeLock(v1 | 0x10000000, ":pushWakeup").acquire(10000L);
                }
                try {
                    int v2 = notiData0.getNotificationId();
                    if(NotificationController.o().getAllCount() > 40) {
                        this.cancel(0x457);
                    }
                    m m0 = NotificationController.o();
                    f f0 = new f(v2, notiData0);
                    notificationController$show$10.L$0 = notiData0;
                    notificationController$show$10.L$1 = bitmap0;
                    notificationController$show$10.I$0 = v2;
                    notificationController$show$10.label = 1;
                    if(m0.insert(f0, notificationController$show$10) == object1) {
                        return object1;
                    }
                    notiData1 = notiData0;
                    v3 = v2;
                    goto label_37;
                }
                catch(RuntimeException runtimeException0) {
                    break;
                }
            }
            case 1: {
                v3 = notificationController$show$10.I$0;
                bitmap0 = (Bitmap)notificationController$show$10.L$1;
                notiData1 = (NotiData)notificationController$show$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_37:
                    NotificationController.o().removeOlderThan(20);
                    NotificationController.f();
                    NotificationController.s(0x457, NotificationController.q());
                    NotificationController.s(v3, NotificationController.l(notiData1, bitmap0, v3));
                    return L.INSTANCE;
                }
                catch(RuntimeException runtimeException0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        AppStateSender.sendLog("NOTI_EXCEPTION", "e:" + runtimeException0 + ",msg:");
        return L.INSTANCE;
    }

    public final void show(g g0, DownloadState downloadState0) {
        A.checkNotNullParameter(downloadState0, "state");
        if(g0 == null) {
            return;
        }
        switch(net.daum.android.cafe.push.c.$EnumSwitchMapping$0[downloadState0.ordinal()]) {
            case 1: {
                q0 q00 = NotificationController.j().setContentTitle(g0.getSourceFileName()).setContentText(NotificationController.p(Z0.ImageViewerActivity_file_download_in_progress));
                A.checkNotNullExpressionValue(q00, "setContentText(...)");
                NotificationController.s(g0.getNotificationId(), q00);
                break;
            }
            case 2: {
                NotificationController.d(g0.getNotificationId(), g0.getProgressPercent(), g0.getSourceFileName());
                return;
            }
            case 3: {
                String s = g0.getSourceFileName();
                String s1 = s.substring(T.lastIndexOf$default(s, ".", 0, false, 6, null) + 1);
                A.checkNotNullExpressionValue(s1, "substring(...)");
                Locale locale0 = Locale.getDefault();
                A.checkNotNullExpressionValue(locale0, "getDefault(...)");
                String s2 = s1.toLowerCase(locale0);
                A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
                String s3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(s2);
                Intent intent0 = new Intent("android.intent.action.VIEW").setFlags(0x10000000).setDataAndType(g0.getDestFileUri(), s3).addFlags(1);
                A.checkNotNullExpressionValue(intent0, "addFlags(...)");
                PendingIntent pendingIntent0 = PendingIntent.getActivity(NotificationController.g(), 0, intent0, 0xC000000);
                A.checkNotNullExpressionValue(pendingIntent0, "getActivity(...)");
                this.e(g0.getNotificationId(), g0.getSourceFileName(), pendingIntent0);
                return;
            }
            case 4: {
                NotificationController.c(g0.getNotificationId());
                return;
            }
            case 5: 
            case 6: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void show(n n0, DownloadState downloadState0) {
        A.checkNotNullParameter(n0, "info");
        A.checkNotNullParameter(downloadState0, "state");
        switch(net.daum.android.cafe.push.c.$EnumSwitchMapping$0[downloadState0.ordinal()]) {
            case 1: {
                q0 q00 = NotificationController.j().setContentTitle(n0.getMessage()).setContentText(NotificationController.p(Z0.ImageViewerActivity_file_download_in_progress));
                A.checkNotNullExpressionValue(q00, "setContentText(...)");
                NotificationController.s(n0.getNotificationId(), q00);
                break;
            }
            case 2: {
                NotificationController.d(n0.getNotificationId(), n0.getProgressPercent(), n0.getMessage());
                return;
            }
            case 3: {
                PendingIntent pendingIntent0 = PendingIntent.getBroadcast(NotificationController.g(), 0, new Intent(), 0xC000000);
                A.checkNotNullExpressionValue(pendingIntent0, "getBroadcast(...)");
                this.e(n0.getNotificationId(), n0.getMessage(), pendingIntent0);
                return;
            }
            case 4: {
                NotificationController.c(n0.getNotificationId());
                return;
            }
            case 5: 
            case 6: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void show(Article article0) {
        A.checkNotNullParameter(article0, "article");
        Intent intent0 = new Intent("android.intent.action.VIEW");
        intent0.addCategory("android.intent.category.DEFAULT");
        intent0.addCategory("android.intent.category.BROWSABLE");
        intent0.setData(yc.f.getArticleSchemeUrl(article0));
        int v = Z0.notification_cafe_title;
        String s = article0.getCafeInfo().getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        String s1 = NotificationController.g().getResources().getString(v, new Object[]{s});
        A.checkNotNullExpressionValue(s1, "getString(...)");
        int v1 = Z0.notification_write_content;
        String s2 = NotificationController.g().getResources().getString(v1, new Object[]{article0.getPlainTextOfName()});
        A.checkNotNullExpressionValue(s2, "getString(...)");
        PendingIntent pendingIntent0 = PendingIntent.getActivity(NotificationController.g(), ((int)System.currentTimeMillis()), intent0, 0x4000000);
        q0 q00 = new q0(NotificationController.g(), "other").setSmallIcon(S0.cafe_small_ico).setContentTitle(s1).setContentText(s2).setTicker(s2).setContentIntent(pendingIntent0).setAutoCancel(true).setDefaults(1).setLights(0xFFFF0000, 500, 2000);
        A.checkNotNullExpressionValue(q00, "setLights(...)");
        NotificationController.s(((int)System.currentTimeMillis()), q00);
    }

    public static Object show$default(NotificationController notificationController0, NotiData notiData0, Bitmap bitmap0, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            bitmap0 = null;
        }
        return notificationController0.show(notiData0, bitmap0, d0);
    }
}

