package net.daum.android.cafe.v5.data.local;

import U7.l;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.extension.SuspendLazy;
import net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1;
import net.daum.android.cafe.extension.V;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.model.push.CafeRawNotiDataKt;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.setting.UserDataStoreManager;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class CafeDataStore {
    public static final int $stable = 8;
    public final a a;
    public final SuspendLazy b;

    public CafeDataStore(a a0) {
        A.checkNotNullParameter(a0, "loginRepository");
        super();
        this.a = a0;
        this.b = V.suspendLazy(new l(null) {
            int label;

            {
                CafeDataStore.this = cafeDataStore0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.data.local.CafeDataStore.awaitUserDataStoreReady.1(CafeDataStore.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.data.local.CafeDataStore.awaitUserDataStoreReady.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = ((DaumLoginRepositoryImpl)CafeDataStore.access$getLoginRepository$p(CafeDataStore.this)).getLoginStateChangedFlow();
                        this.label = 1;
                        object0 = j.first(h0, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public static String a(MainTab mainTab0) {
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$0[mainTab0.ordinal()]) {
            case 1: {
                return "tabHomeBadgeIsOn";
            }
            case 2: {
                return "tabMyCafeBadgeIsOn";
            }
            case 3: {
                return "tabOcafeBadgeIsOn";
            }
            case 4: {
                return "tabPopularBadgeIsOn";
            }
            case 5: {
                return "tabMyFeedBadgeIsOn";
            }
            case 6: {
                return "tabMyNoticeBadgeIsOn";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final SuspendLazy access$getAwaitUserDataStoreReady$p(CafeDataStore cafeDataStore0) {
        return cafeDataStore0.b;
    }

    public static final a access$getLoginRepository$p(CafeDataStore cafeDataStore0) {
        return cafeDataStore0.a;
    }

    public static final Object access$putUserDataValue(CafeDataStore cafeDataStore0, String s, Object object0, d d0) {
        return cafeDataStore0.c(s, object0, d0);
    }

    public final h b(Object object0, String s) {
        return j.transformLatest(j.flow(new CafeDataStore.getUserDataValueFlow.1(this, s, object0, null)), new CafeDataStore.getUserDataValueFlow..inlined.flatMapLatest.1(null));
    }

    public final Object c(String s, Object object0, d d0) {
        CafeDataStore.putUserDataValue.1 cafeDataStore$putUserDataValue$10;
        if(d0 instanceof CafeDataStore.putUserDataValue.1) {
            cafeDataStore$putUserDataValue$10 = (CafeDataStore.putUserDataValue.1)d0;
            int v = cafeDataStore$putUserDataValue$10.label;
            if((v & 0x80000000) == 0) {
                cafeDataStore$putUserDataValue$10 = new CafeDataStore.putUserDataValue.1(this, d0);
            }
            else {
                cafeDataStore$putUserDataValue$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeDataStore$putUserDataValue$10 = new CafeDataStore.putUserDataValue.1(this, d0);
        }
        Object object1 = cafeDataStore$putUserDataValue$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(cafeDataStore$putUserDataValue$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                cafeDataStore$putUserDataValue$10.L$0 = s;
                cafeDataStore$putUserDataValue$10.L$1 = object0;
                cafeDataStore$putUserDataValue$10.label = 1;
                if(((SuspendLazyKt.suspendLazy.1)this.b).invoke(cafeDataStore$putUserDataValue$10) == object2) {
                    return object2;
                }
                break;
            }
            case 1: {
                object0 = cafeDataStore$putUserDataValue$10.L$1;
                s = (String)cafeDataStore$putUserDataValue$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            case 2: {
                String s1 = (String)cafeDataStore$putUserDataValue$10.L$0;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        cafeDataStore$putUserDataValue$10.L$0 = null;
        cafeDataStore$putUserDataValue$10.L$1 = null;
        cafeDataStore$putUserDataValue$10.label = 2;
        return UserDataStoreManager.INSTANCE.put(s, object0, cafeDataStore$putUserDataValue$10) == object2 ? object2 : L.INSTANCE;
    }

    public final h getAppLatestVersionCode() {
        return DataStoreManager.INSTANCE.getIntFlow("appLatestVersionCode", 6050101);
    }

    public final h getCafeActionLastTime() {
        return this.b(0L, "NOTICE_CAFE_ACTION_LAST_TIME");
    }

    public final h getCafeActionReceiveTime() {
        return this.b(0L, "NOTICE_CAFE_ACTION_RECEIVE_TIME");
    }

    public final h getCafeChatLastTime() {
        return this.b(0L, "NOTICE_CAFECHAT_LAST_TIME");
    }

    public final h getCafeChatReceiveTime() {
        return this.b(0L, "NOTICE_CAFECHAT_RECEIVE_TIME");
    }

    public final h getFirstTooltipClickedTime(String s) {
        A.checkNotNullParameter(s, "name");
        return DataStoreManager.INSTANCE.getLongFlow(s, 0L);
    }

    public final h getHomeLastQuickIconType() {
        return this.b("", "homeLastQuickIconType");
    }

    public final h getInitInfo() {
        return new b(DataStoreManager.INSTANCE.getStringFlow("initInfo", ""), this);
    }

    public final h getLastRescoreUpdatedTime() {
        return this.b(0L, "lastRescoreUpdatedTime");
    }

    public final h getLastTooltipSeenTimePerDay(String s) {
        A.checkNotNullParameter(s, "name");
        return DataStoreManager.INSTANCE.getLongFlow(s, 0L);
    }

    public final h getNewCommentLastTime() {
        return this.b(0L, "NOTICE_NEW_COMMENT_LAST_TIME");
    }

    public final h getNewCommentReceiveTime() {
        return this.b(0L, "NOTICE_NEW_COMMENT_RECEIVE_TIME");
    }

    public final h getOcafeLatestFeedbackSeenTime() {
        return this.b(0L, "ocafeLatestFeedbackSeenTime");
    }

    public final h getSignatureFlow() {
        return this.b("", "signature");
    }

    public final h getUserChatLastTime() {
        return this.b(0L, "NOTICE_USERCHAT_LAST_TIME");
    }

    public final h getUserChatReceiveTime() {
        return this.b(0L, "NOTICE_USERCHAT_RECEIVE_TIME");
    }

    public final h isMainTabBadgeOnFlow(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$0[mainTab0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                String s = CafeDataStore.a(mainTab0);
                return DataStoreManager.INSTANCE.getBooleanFlow(s, false);
            }
            case 5: 
            case 6: {
                String s1 = CafeDataStore.a(mainTab0);
                return this.b(Boolean.FALSE, s1);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final h isSettingBadgeOn() {
        return DataStoreManager.INSTANCE.getBooleanFlow("tabSettingBadgeIsOn", false);
    }

    public final Object setCafeActionLastTime(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0, d d0) {
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$2[myNoticeCafeActionSubTab0.ordinal()]) {
            case 1: {
                Object object0 = this.c("NOTICE_CAFE_ACTION_LAST_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
            case 2: {
                Object object1 = this.c("NOTICE_NEW_COMMENT_LAST_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Object setCafeChatLastTime(MyNoticeChatSubTab myNoticeChatSubTab0, d d0) {
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$3[myNoticeChatSubTab0.ordinal()]) {
            case 1: {
                Object object0 = this.c("NOTICE_USERCHAT_LAST_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
            case 2: {
                Object object1 = this.c("NOTICE_CAFECHAT_LAST_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Object setFirstTooltipClickedTime(String s, long v, d d0) {
        Object object0 = DataStoreManager.INSTANCE.put(s, v, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setHomeLastQuickIconType(String s, d d0) {
        Object object0 = this.c("homeLastQuickIconType", s, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setLastRescoreUpdatedTime(long v, d d0) {
        Object object0 = this.c("lastRescoreUpdatedTime", O7.a.boxLong(v), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setLastTooltipSeenTimePerDay(String s, long v, d d0) {
        Object object0 = DataStoreManager.INSTANCE.put(s, v, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setMainTabBadgeOn(MainTab mainTab0, boolean z, d d0) {
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$0[mainTab0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                String s = CafeDataStore.a(mainTab0);
                Object object0 = DataStoreManager.INSTANCE.put(s, z, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
            case 5: 
            case 6: {
                Object object1 = this.c(CafeDataStore.a(mainTab0), O7.a.boxBoolean(z), d0);
                return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Object setNotiReceiveTime(NotiData notiData0, d d0) {
        switch(net.daum.android.cafe.v5.data.local.a.$EnumSwitchMapping$1[notiData0.type().getGroup().ordinal()]) {
            case 1: {
                Object object0 = this.c("NOTICE_CAFE_ACTION_RECEIVE_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
            case 2: {
                Object object1 = this.c("NOTICE_NEW_COMMENT_RECEIVE_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
            }
            case 3: {
                if(CafeRawNotiDataKt.isCafeChat(notiData0)) {
                    Object object2 = this.c("NOTICE_CAFECHAT_RECEIVE_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                    return object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object2 : L.INSTANCE;
                }
                Object object3 = this.c("NOTICE_USERCHAT_RECEIVE_TIME", O7.a.boxLong(System.currentTimeMillis()), d0);
                return object3 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object3 : L.INSTANCE;
            }
            default: {
                return L.INSTANCE;
            }
        }
    }

    public final Object setOcafeLatestFeedbackSeenTime(long v, d d0) {
        Object object0 = this.c("ocafeLatestFeedbackSeenTime", O7.a.boxLong(v), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setSettingBadgeOn(boolean z, d d0) {
        Object object0 = DataStoreManager.INSTANCE.put("tabSettingBadgeIsOn", z, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setSignature(String s, d d0) {
        Object object0 = this.c("signature", s, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

