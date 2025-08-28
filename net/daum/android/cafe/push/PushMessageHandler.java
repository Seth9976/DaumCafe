package net.daum.android.cafe.push;

import Dc.b;
import O7.i;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.Bundle;
import androidx.core.os.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.G0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.TimeoutKt;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.cafe.CafeIconResult;
import net.daum.android.cafe.model.push.AppSchemeNotiData;
import net.daum.android.cafe.model.push.CafeRawNotiData;
import net.daum.android.cafe.model.push.CafeRawNotiDataKt;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.model.push.NotiDataWrapper;
import net.daum.android.cafe.model.push.PushType;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.domain.feature.g;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import okhttp3.B0;

public final class PushMessageHandler {
    public static final int $stable;
    public static final u Companion;
    public final Context a;
    public final a b;
    public final g c;
    public final ec.a d;
    public static final l e;

    static {
        PushMessageHandler.Companion = new u(null);
        PushMessageHandler.$stable = 8;
        PushMessageHandler.e = new net.daum.android.cafe.image.g(150, 150).stillImage();
    }

    public PushMessageHandler(Context context0, a a0, g g0, b b0, ec.a a1) {
        A.checkNotNullParameter(context0, "applicationContext");
        A.checkNotNullParameter(a0, "notificationApi");
        A.checkNotNullParameter(g0, "mainTabFeature");
        A.checkNotNullParameter(b0, "notificationRepository");
        A.checkNotNullParameter(a1, "myNoticeReceiveTimeUseCase");
        super();
        this.a = context0;
        this.b = a0;
        this.c = g0;
        this.d = a1;
    }

    public final Object a(String s, d d0) {
        Object object2;
        PushMessageHandler.getCafeIconBitmap.1 pushMessageHandler$getCafeIconBitmap$10;
        if(d0 instanceof PushMessageHandler.getCafeIconBitmap.1) {
            pushMessageHandler$getCafeIconBitmap$10 = (PushMessageHandler.getCafeIconBitmap.1)d0;
            int v = pushMessageHandler$getCafeIconBitmap$10.label;
            if((v & 0x80000000) == 0) {
                pushMessageHandler$getCafeIconBitmap$10 = new PushMessageHandler.getCafeIconBitmap.1(this, d0);
            }
            else {
                pushMessageHandler$getCafeIconBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$getCafeIconBitmap$10 = new PushMessageHandler.getCafeIconBitmap.1(this, d0);
        }
        Object object0 = pushMessageHandler$getCafeIconBitmap$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$getCafeIconBitmap$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(s == null) {
                    return null;
                }
                try {
                    pushMessageHandler$getCafeIconBitmap$10.L$0 = null;
                    pushMessageHandler$getCafeIconBitmap$10.L$1 = null;
                    pushMessageHandler$getCafeIconBitmap$10.I$0 = 0;
                    pushMessageHandler$getCafeIconBitmap$10.label = 1;
                    object0 = this.b.getCafeIconUrl(s, pushMessageHandler$getCafeIconBitmap$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    object2 = Result.constructor-impl(((CafeIconResult)object0));
                    goto label_36;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                PushMessageHandler pushMessageHandler0 = (PushMessageHandler)pushMessageHandler$getCafeIconBitmap$10.L$1;
                s = (String)pushMessageHandler$getCafeIconBitmap$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object2 = Result.constructor-impl(((CafeIconResult)object0));
                    goto label_36;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            case 2: {
                String s1 = (String)pushMessageHandler$getCafeIconBitmap$10.L$4;
                String s2 = (String)pushMessageHandler$getCafeIconBitmap$10.L$3;
                CafeIconResult cafeIconResult0 = (CafeIconResult)pushMessageHandler$getCafeIconBitmap$10.L$2;
                String s3 = (String)pushMessageHandler$getCafeIconBitmap$10.L$0;
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object2 = Result.constructor-impl(r.createFailure(throwable0));
    label_36:
        Object object3 = Result.isFailure-impl(object2) ? null : object2;
        if(((CafeIconResult)object3) == null) {
            return null;
        }
        if(((CafeIconResult)object3).isResultOk()) {
            String s4 = ((CafeIconResult)object3).getIconImage();
            if(s4 != null && !T.isBlank(s4)) {
                String s5 = ((CafeIconResult)object3).getIconImage();
                A.checkNotNullExpressionValue(s5, "getIconImage(...)");
                PushMessageHandler.getCafeIconBitmap.2 pushMessageHandler$getCafeIconBitmap$20 = new PushMessageHandler.getCafeIconBitmap.2(this, c.INSTANCE.requireConvertImageSize(s5, PushMessageHandler.e), null);
                pushMessageHandler$getCafeIconBitmap$10.L$0 = null;
                pushMessageHandler$getCafeIconBitmap$10.L$1 = null;
                pushMessageHandler$getCafeIconBitmap$10.L$2 = i.nullOutSpilledVariable(((CafeIconResult)object3));
                pushMessageHandler$getCafeIconBitmap$10.L$3 = null;
                pushMessageHandler$getCafeIconBitmap$10.L$4 = null;
                pushMessageHandler$getCafeIconBitmap$10.label = 2;
                object0 = TimeoutKt.withTimeoutOrNull(3000L, pushMessageHandler$getCafeIconBitmap$20, pushMessageHandler$getCafeIconBitmap$10);
                return object0 == object1 ? object1 : object0;
            }
        }
        return null;
    }

    public static final Context access$getApplicationContext$p(PushMessageHandler pushMessageHandler0) {
        return pushMessageHandler0.a;
    }

    public static final Object access$getCafeIconBitmap(PushMessageHandler pushMessageHandler0, String s, d d0) {
        return pushMessageHandler0.a(s, d0);
    }

    public static final Object access$notify(PushMessageHandler pushMessageHandler0, String s, d d0) {
        return pushMessageHandler0.b(s, d0);
    }

    public static final Object access$notifyToActivity(PushMessageHandler pushMessageHandler0, NotiData notiData0, d d0) {
        return pushMessageHandler0.c(notiData0, d0);
    }

    public static final Object access$notifyToNotificationManager(PushMessageHandler pushMessageHandler0, NotiData notiData0, d d0) {
        return pushMessageHandler0.d(notiData0, d0);
    }

    public static final Object access$sendLog(PushMessageHandler pushMessageHandler0, Bundle bundle0, long v, String s, d d0) {
        return pushMessageHandler0.e(bundle0, v, s, d0);
    }

    public final Object b(String s, d d0) {
        String s4;
        NotiData notiData1;
        String s2;
        NotiData notiData0;
        PushMessageHandler.notify.1 pushMessageHandler$notify$10;
        if(d0 instanceof PushMessageHandler.notify.1) {
            pushMessageHandler$notify$10 = (PushMessageHandler.notify.1)d0;
            int v = pushMessageHandler$notify$10.label;
            if((v & 0x80000000) == 0) {
                pushMessageHandler$notify$10 = new PushMessageHandler.notify.1(this, d0);
            }
            else {
                pushMessageHandler$notify$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$notify$10 = new PushMessageHandler.notify.1(this, d0);
        }
        Object object0 = pushMessageHandler$notify$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$notify$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    notiData0 = ((NotiDataWrapper)new com.google.gson.d().fromJson(s, NotiDataWrapper.class)).createNotiData();
                    s s1 = t.INSTANCE.check(notiData0);
                    if(s1.isNotOK()) {
                        throw new Exception(s1.cause());
                    }
                    pushMessageHandler$notify$10.L$0 = s;
                    pushMessageHandler$notify$10.L$1 = notiData0;
                    pushMessageHandler$notify$10.L$2 = null;
                    pushMessageHandler$notify$10.label = 1;
                    if(this.d(notiData0, pushMessageHandler$notify$10) == object1) {
                        return object1;
                    }
                }
                catch(Exception exception0) {
                    return f.bundleOf(new Pair[]{kotlin.t.to("EXCEPTION_CAUSE", exception0.getClass().getSimpleName() + "(" + exception0.getMessage() + ")"), kotlin.t.to("PUSH_MSG", s)});
                }
                s2 = s;
                notiData1 = notiData0;
                goto label_34;
            }
            case 1: {
                s s3 = (s)pushMessageHandler$notify$10.L$2;
                NotiData notiData2 = (NotiData)pushMessageHandler$notify$10.L$1;
                s2 = (String)pushMessageHandler$notify$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    notiData1 = notiData2;
                label_34:
                    pushMessageHandler$notify$10.L$0 = s2;
                    pushMessageHandler$notify$10.L$1 = notiData1;
                    pushMessageHandler$notify$10.L$2 = null;
                    pushMessageHandler$notify$10.label = 2;
                    if(this.c(notiData1, pushMessageHandler$notify$10) == object1) {
                        return object1;
                    }
                }
                catch(Exception exception1) {
                    return f.bundleOf(new Pair[]{kotlin.t.to("EXCEPTION_CAUSE", exception1.getClass().getSimpleName() + "(" + exception1.getMessage() + ")"), kotlin.t.to("PUSH_MSG", s2)});
                }
                s4 = s2;
                goto label_48;
            }
            case 2: {
                s s5 = (s)pushMessageHandler$notify$10.L$2;
                notiData1 = (NotiData)pushMessageHandler$notify$10.L$1;
                s4 = (String)pushMessageHandler$notify$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_48:
                    String s6 = null;
                    CafeRawNotiData cafeRawNotiData0 = notiData1 instanceof CafeRawNotiData ? ((CafeRawNotiData)notiData1) : null;
                    if(cafeRawNotiData0 != null) {
                        s6 = cafeRawNotiData0.dataKey();
                    }
                    return f.bundleOf(new Pair[]{kotlin.t.to("DATA_KEY", s6), kotlin.t.to("NOTIFICATION_TYPE", notiData1.rawType())});
                }
                catch(Exception exception1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return f.bundleOf(new Pair[]{kotlin.t.to("EXCEPTION_CAUSE", exception1.getClass().getSimpleName() + "(" + exception1.getMessage() + ")"), kotlin.t.to("PUSH_MSG", s4)});
    }

    public final Object c(NotiData notiData0, d d0) {
        PushType pushType2;
        PushMessageHandler.notifyToActivity.1 pushMessageHandler$notifyToActivity$10;
        if(d0 instanceof PushMessageHandler.notifyToActivity.1) {
            pushMessageHandler$notifyToActivity$10 = (PushMessageHandler.notifyToActivity.1)d0;
            int v = pushMessageHandler$notifyToActivity$10.label;
            if((v & 0x80000000) == 0) {
                pushMessageHandler$notifyToActivity$10 = new PushMessageHandler.notifyToActivity.1(this, d0);
            }
            else {
                pushMessageHandler$notifyToActivity$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$notifyToActivity$10 = new PushMessageHandler.notifyToActivity.1(this, d0);
        }
        Object object0 = pushMessageHandler$notifyToActivity$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$notifyToActivity$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pushType2 = notiData0.type();
                g g0 = this.c;
                if(pushType2.isFeedGroup()) {
                    pushMessageHandler$notifyToActivity$10.L$0 = notiData0;
                    pushMessageHandler$notifyToActivity$10.L$1 = pushType2;
                    pushMessageHandler$notifyToActivity$10.label = 1;
                    if(g0.setBadgeOn(MainTab.MY_FEED, true, pushMessageHandler$notifyToActivity$10) == object1) {
                        return object1;
                    }
                    yd.c.INSTANCE.notifyReceived(notiData0);
                    return L.INSTANCE;
                }
                if(pushType2.isTableNewPostGroup()) {
                    pushMessageHandler$notifyToActivity$10.L$0 = notiData0;
                    pushMessageHandler$notifyToActivity$10.L$1 = pushType2;
                    pushMessageHandler$notifyToActivity$10.label = 2;
                    if(g0.setBadgeOn(MainTab.OCAFE, true, pushMessageHandler$notifyToActivity$10) == object1) {
                        return object1;
                    }
                    yd.c.INSTANCE.notifyReceived(notiData0);
                    return L.INSTANCE;
                }
                if(notiData0.isMyNoticeGroup()) {
                    pushMessageHandler$notifyToActivity$10.L$0 = notiData0;
                    pushMessageHandler$notifyToActivity$10.L$1 = pushType2;
                    pushMessageHandler$notifyToActivity$10.label = 3;
                    if(g0.setBadgeOn(MainTab.MY_NOTICE, true, pushMessageHandler$notifyToActivity$10) == object1) {
                        return object1;
                    }
                label_56:
                    pushMessageHandler$notifyToActivity$10.L$0 = notiData0;
                    pushMessageHandler$notifyToActivity$10.L$1 = pushType2;
                    pushMessageHandler$notifyToActivity$10.label = 4;
                    if(this.d.invoke(notiData0, pushMessageHandler$notifyToActivity$10) == object1) {
                        return object1;
                    }
                label_61:
                    SettingManager.setLastReceivedNoticeGroup(notiData0.type().getGroup().name());
                    String s = notiData0.type().name();
                    SettingManager.INSTANCE.setLastReceivedNoticeType(s);
                    yd.c.INSTANCE.notifyReceived(notiData0);
                    return L.INSTANCE;
                }
                if(CafeRawNotiDataKt.isCafeChat(notiData0)) {
                    L9.c.getInstance().notifyReceiveNewMessageIfRoomEquals(((CafeRawNotiData)notiData0).chatInfo());
                    return L.INSTANCE;
                }
                if(CafeRawNotiDataKt.isUseAppScheme(notiData0)) {
                    CafeRawNotiDataKt.isOcafeType(((AppSchemeNotiData)notiData0));
                    return L.INSTANCE;
                }
                if(notiData0.type().isSelfTest()) {
                    eb.c.getInstance().notifyReceiveNewMessage();
                }
                return L.INSTANCE;
            }
            case 1: {
                PushType pushType4 = (PushType)pushMessageHandler$notifyToActivity$10.L$1;
                notiData0 = (NotiData)pushMessageHandler$notifyToActivity$10.L$0;
                r.throwOnFailure(object0);
                yd.c.INSTANCE.notifyReceived(notiData0);
                return L.INSTANCE;
            }
            case 2: {
                PushType pushType3 = (PushType)pushMessageHandler$notifyToActivity$10.L$1;
                notiData0 = (NotiData)pushMessageHandler$notifyToActivity$10.L$0;
                r.throwOnFailure(object0);
                yd.c.INSTANCE.notifyReceived(notiData0);
                return L.INSTANCE;
            }
            case 3: {
                PushType pushType1 = (PushType)pushMessageHandler$notifyToActivity$10.L$1;
                NotiData notiData1 = (NotiData)pushMessageHandler$notifyToActivity$10.L$0;
                r.throwOnFailure(object0);
                pushType2 = pushType1;
                notiData0 = notiData1;
                goto label_56;
            }
            case 4: {
                PushType pushType0 = (PushType)pushMessageHandler$notifyToActivity$10.L$1;
                notiData0 = (NotiData)pushMessageHandler$notifyToActivity$10.L$0;
                r.throwOnFailure(object0);
                goto label_61;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object d(NotiData notiData0, d d0) {
        Bitmap bitmap1;
        PushMessageHandler.notifyToNotificationManager.1 pushMessageHandler$notifyToNotificationManager$10;
        if(d0 instanceof PushMessageHandler.notifyToNotificationManager.1) {
            pushMessageHandler$notifyToNotificationManager$10 = (PushMessageHandler.notifyToNotificationManager.1)d0;
            int v = pushMessageHandler$notifyToNotificationManager$10.label;
            if((v & 0x80000000) == 0) {
                pushMessageHandler$notifyToNotificationManager$10 = new PushMessageHandler.notifyToNotificationManager.1(this, d0);
            }
            else {
                pushMessageHandler$notifyToNotificationManager$10.label = v ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$notifyToNotificationManager$10 = new PushMessageHandler.notifyToNotificationManager.1(this, d0);
        }
        Object object0 = pushMessageHandler$notifyToNotificationManager$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$notifyToNotificationManager$10.label) {
            case 0: {
                bitmap1 = null;
                r.throwOnFailure(object0);
                if(!notiData0.type().isNotificationType()) {
                    return L.INSTANCE;
                }
                Boolean boolean0 = (notiData0 instanceof CafeRawNotiData ? ((CafeRawNotiData)notiData0) : null) == null ? null : Boolean.valueOf(L9.c.getInstance().isSkipNotification(((CafeRawNotiData)notiData0).chatInfo()));
                if(boolean0 == null) {
                    boolean0 = Boolean.FALSE;
                }
                if(boolean0.booleanValue()) {
                    return L.INSTANCE;
                }
                else if((notiData0 instanceof CafeRawNotiData ? ((CafeRawNotiData)notiData0) : null) != null) {
                    String s = ((CafeRawNotiData)notiData0).grpId();
                    pushMessageHandler$notifyToNotificationManager$10.L$0 = notiData0;
                    pushMessageHandler$notifyToNotificationManager$10.L$1 = null;
                    pushMessageHandler$notifyToNotificationManager$10.I$0 = 0;
                    pushMessageHandler$notifyToNotificationManager$10.label = 1;
                    object0 = this.a(s, pushMessageHandler$notifyToNotificationManager$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    bitmap1 = (Bitmap)object0;
                    break;
                }
                break;
            }
            case 1: {
                CafeRawNotiData cafeRawNotiData0 = (CafeRawNotiData)pushMessageHandler$notifyToNotificationManager$10.L$1;
                notiData0 = (NotiData)pushMessageHandler$notifyToNotificationManager$10.L$0;
                r.throwOnFailure(object0);
                bitmap1 = (Bitmap)object0;
                break;
            }
            case 2: {
                Bitmap bitmap0 = (Bitmap)pushMessageHandler$notifyToNotificationManager$10.L$1;
                NotiData notiData1 = (NotiData)pushMessageHandler$notifyToNotificationManager$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        pushMessageHandler$notifyToNotificationManager$10.L$0 = null;
        pushMessageHandler$notifyToNotificationManager$10.L$1 = null;
        pushMessageHandler$notifyToNotificationManager$10.label = 2;
        return NotificationController.INSTANCE.show(notiData0, bitmap1, pushMessageHandler$notifyToNotificationManager$10) == object1 ? object1 : L.INSTANCE;
    }

    public final Object doWork(String s, long v, d d0) {
        Bundle bundle0;
        long v2;
        String s1;
        net.daum.android.cafe.push.PushMessageHandler.doWork.1 pushMessageHandler$doWork$10;
        if(d0 instanceof net.daum.android.cafe.push.PushMessageHandler.doWork.1) {
            pushMessageHandler$doWork$10 = (net.daum.android.cafe.push.PushMessageHandler.doWork.1)d0;
            int v1 = pushMessageHandler$doWork$10.label;
            if((v1 & 0x80000000) == 0) {
                pushMessageHandler$doWork$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        PushMessageHandler.this = pushMessageHandler0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PushMessageHandler.this.doWork(null, 0L, this);
                    }
                };
            }
            else {
                pushMessageHandler$doWork$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$doWork$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    PushMessageHandler.this = pushMessageHandler0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PushMessageHandler.this.doWork(null, 0L, this);
                }
            };
        }
        Object object0 = pushMessageHandler$doWork$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$doWork$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                bc.a.e("PushRawMessage ======> %s", new Object[]{s});
                pushMessageHandler$doWork$10.L$0 = s;
                pushMessageHandler$doWork$10.J$0 = v;
                pushMessageHandler$doWork$10.label = 1;
                if(LoginFacade.INSTANCE.awaitLoginResult(pushMessageHandler$doWork$10) == object1) {
                    return object1;
                }
                goto label_23;
            }
            case 1: {
                v = pushMessageHandler$doWork$10.J$0;
                s = (String)pushMessageHandler$doWork$10.L$0;
                r.throwOnFailure(object0);
            label_23:
                pushMessageHandler$doWork$10.L$0 = s;
                pushMessageHandler$doWork$10.J$0 = v;
                pushMessageHandler$doWork$10.label = 2;
                object0 = this.b(s, pushMessageHandler$doWork$10);
                if(object0 == object1) {
                    return object1;
                }
                s1 = s;
                v2 = v;
                goto label_36;
            }
            case 2: {
                v2 = pushMessageHandler$doWork$10.J$0;
                String s2 = (String)pushMessageHandler$doWork$10.L$0;
                r.throwOnFailure(object0);
                s1 = s2;
            label_36:
                pushMessageHandler$doWork$10.L$0 = null;
                pushMessageHandler$doWork$10.L$1 = (Bundle)object0;
                pushMessageHandler$doWork$10.J$0 = v2;
                pushMessageHandler$doWork$10.label = 3;
                if(this.e(((Bundle)object0), System.currentTimeMillis() - v2, s1, pushMessageHandler$doWork$10) == object1) {
                    return object1;
                }
                bundle0 = (Bundle)object0;
                break;
            }
            case 3: {
                bundle0 = (Bundle)pushMessageHandler$doWork$10.L$1;
                String s3 = (String)pushMessageHandler$doWork$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        bc.a.e("PushRawMessage ======> %s", new Object[]{bundle0});
        return L.INSTANCE;
    }

    public static Object doWork$default(PushMessageHandler pushMessageHandler0, String s, long v, d d0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = System.currentTimeMillis();
        }
        return pushMessageHandler0.doWork(s, v, d0);
    }

    public final Object e(Bundle bundle0, long v, String s, d d0) {
        PushMessageHandler.sendLog.1 pushMessageHandler$sendLog$10;
        if(d0 instanceof PushMessageHandler.sendLog.1) {
            pushMessageHandler$sendLog$10 = (PushMessageHandler.sendLog.1)d0;
            int v1 = pushMessageHandler$sendLog$10.label;
            if((v1 & 0x80000000) == 0) {
                pushMessageHandler$sendLog$10 = new PushMessageHandler.sendLog.1(this, d0);
            }
            else {
                pushMessageHandler$sendLog$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            pushMessageHandler$sendLog$10 = new PushMessageHandler.sendLog.1(this, d0);
        }
        Object object0 = pushMessageHandler$sendLog$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pushMessageHandler$sendLog$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s1 = bundle0.getString("EXCEPTION_CAUSE");
                if(s1 == null) {
                    s1 = "ok";
                }
                String s2 = bundle0.getString("DATA_KEY");
                String s3 = "NULL";
                if(s2 == null) {
                    s2 = "NULL";
                }
                String s4 = bundle0.getString("NOTIFICATION_TYPE");
                if(s4 != null) {
                    s3 = s4;
                }
                HashMap hashMap0 = G0.hashMapOf(new Pair[]{kotlin.t.to("deviceId", net.daum.android.cafe.util.L.INSTANCE.getUUID()), kotlin.t.to("associatedDaumId", LoginFacade.INSTANCE.getUserId()), kotlin.t.to("status", s1), kotlin.t.to("appVersion", "6.5.1"), kotlin.t.to("deviceInfo", Build.MODEL + "(" + Build.VERSION.RELEASE + ")"), kotlin.t.to("dataKey", s2), kotlin.t.to("type", s3), kotlin.t.to("loginAccountInfo", LoginFacade.INSTANCE.getSimpleAccountInfo()), kotlin.t.to("os", "Android"), kotlin.t.to("measuredTime", String.valueOf(v)), kotlin.t.to("notifications", NotificationController.INSTANCE.getStateLog())});
                if(!A.areEqual(s1, "ok")) {
                    hashMap0.put("raw", s);
                }
                String s5 = new com.google.gson.d().toJsonTree(hashMap0).toString();
                A.checkNotNullExpressionValue(s5, "toString(...)");
                B0 b00 = B0.Companion.create(s5, v.INSTANCE.getAPPLICATION_JSON());
                try {
                    pushMessageHandler$sendLog$10.L$0 = null;
                    pushMessageHandler$sendLog$10.L$1 = null;
                    pushMessageHandler$sendLog$10.L$2 = null;
                    pushMessageHandler$sendLog$10.L$3 = null;
                    pushMessageHandler$sendLog$10.L$4 = null;
                    pushMessageHandler$sendLog$10.L$5 = null;
                    pushMessageHandler$sendLog$10.L$6 = null;
                    pushMessageHandler$sendLog$10.L$7 = null;
                    pushMessageHandler$sendLog$10.J$0 = v;
                    pushMessageHandler$sendLog$10.I$0 = 0;
                    pushMessageHandler$sendLog$10.label = 1;
                    object0 = this.b.sendPushLog(b00, pushMessageHandler$sendLog$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_53;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                PushMessageHandler pushMessageHandler0 = (PushMessageHandler)pushMessageHandler$sendLog$10.L$7;
                B0 b01 = (B0)pushMessageHandler$sendLog$10.L$6;
                Map map0 = (Map)pushMessageHandler$sendLog$10.L$5;
                String s6 = (String)pushMessageHandler$sendLog$10.L$4;
                String s7 = (String)pushMessageHandler$sendLog$10.L$3;
                String s8 = (String)pushMessageHandler$sendLog$10.L$2;
                String s9 = (String)pushMessageHandler$sendLog$10.L$1;
                Bundle bundle1 = (Bundle)pushMessageHandler$sendLog$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_53:
                    RequestResult requestResult0 = (RequestResult)object0;
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        r.createFailure(throwable0);
        return L.INSTANCE;
    }
}

