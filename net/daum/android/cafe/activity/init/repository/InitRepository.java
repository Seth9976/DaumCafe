package net.daum.android.cafe.activity.init.repository;

import Cc.c;
import Hb.e;
import Hb.s;
import O7.i;
import U7.p;
import android.os.Build.VERSION;
import java.util.Collection;
import kotlin.L;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.model.myfeed.NewFeedCountResult;
import net.daum.android.cafe.model.ocafe.OcafeHasNewPosts;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class InitRepository {
    public static final int $stable = 8;
    public final e a;
    public final c b;
    public final s c;
    public final CafeDataStore d;

    public InitRepository(e e0, c c0, s s0, CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(e0, "cafeApi");
        A.checkNotNullParameter(c0, "ocafeCompatApi");
        A.checkNotNullParameter(s0, "myFeedApi");
        A.checkNotNullParameter(cafeDataStore0, "cafeDataStore");
        super();
        this.a = e0;
        this.b = c0;
        this.c = s0;
        this.d = cafeDataStore0;
    }

    public static final Object access$isMainTabBadgeOn(InitRepository initRepository0, MainTab mainTab0, d d0) {
        return j.first(initRepository0.d.isMainTabBadgeOnFlow(mainTab0), d0);
    }

    public static final Object access$processEventInfo(InitRepository initRepository0, d d0) {
        int v1;
        InitInfo initInfo0;
        Object object2;
        InitRepository.processEventInfo.1 initRepository$processEventInfo$10;
        initRepository0.getClass();
        if(d0 instanceof InitRepository.processEventInfo.1) {
            initRepository$processEventInfo$10 = (InitRepository.processEventInfo.1)d0;
            int v = initRepository$processEventInfo$10.label;
            if((v & 0x80000000) == 0) {
                initRepository$processEventInfo$10 = new InitRepository.processEventInfo.1(initRepository0, d0);
            }
            else {
                initRepository$processEventInfo$10.label = v ^ 0x80000000;
            }
        }
        else {
            initRepository$processEventInfo$10 = new InitRepository.processEventInfo.1(initRepository0, d0);
        }
        Object object0 = initRepository$processEventInfo$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(initRepository$processEventInfo$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    object2 = Result.constructor-impl(((InitInfo)initRepository0.a.getEventInfo(Build.VERSION.SDK_INT, 6050101).blockingGet()));
                }
                catch(Throwable throwable0) {
                    object2 = Result.constructor-impl(r.createFailure(throwable0));
                }
                if(Result.isSuccess-impl(object2)) {
                    initInfo0 = (InitInfo)object2;
                    initRepository$processEventInfo$10.L$0 = object2;
                    initRepository$processEventInfo$10.L$1 = initInfo0;
                    initRepository$processEventInfo$10.I$0 = 0;
                    initRepository$processEventInfo$10.label = 1;
                    if(SettingManager.INSTANCE.setInitInfoObject(initInfo0, initRepository$processEventInfo$10) == object1) {
                        return object1;
                    }
                    v1 = 0;
                    goto label_34;
                }
                goto label_47;
            }
            case 1: {
                int v2 = initRepository$processEventInfo$10.I$0;
                initInfo0 = (InitInfo)initRepository$processEventInfo$10.L$1;
                Object object3 = initRepository$processEventInfo$10.L$0;
                r.throwOnFailure(object0);
                v1 = v2;
                object2 = object3;
            label_34:
                SettingManager settingManager0 = SettingManager.INSTANCE;
                String s = initInfo0.getEffectSettings().getAnimationEffect();
                if(s == null) {
                    s = "";
                }
                initRepository$processEventInfo$10.L$0 = object2;
                initRepository$processEventInfo$10.L$1 = null;
                initRepository$processEventInfo$10.I$0 = v1;
                initRepository$processEventInfo$10.label = 2;
                if(settingManager0.setHomeAnimationEffect(s, initRepository$processEventInfo$10) == object1) {
                    return object1;
                }
                goto label_47;
            }
            case 2: {
                InitInfo initInfo1 = (InitInfo)initRepository$processEventInfo$10.L$1;
                object2 = initRepository$processEventInfo$10.L$0;
                r.throwOnFailure(object0);
            label_47:
                if(Result.exceptionOrNull-impl(object2) != null) {
                    initRepository$processEventInfo$10.L$0 = object2;
                    initRepository$processEventInfo$10.L$1 = null;
                    initRepository$processEventInfo$10.I$0 = 0;
                    initRepository$processEventInfo$10.label = 3;
                    if(SettingManager.clearInitInfoObject(initRepository$processEventInfo$10) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 3: {
                Throwable throwable1 = (Throwable)initRepository$processEventInfo$10.L$1;
                object2 = initRepository$processEventInfo$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(Result.isFailure-impl(object2)) {
            object2 = null;
        }
        return ((InitInfo)object2) != null ? ((InitInfo)object2).getEvent() : null;
    }

    public static final Object access$processNewFeedCount(InitRepository initRepository0, d d0) {
        Object object3;
        InitRepository.processNewFeedCount.1 initRepository$processNewFeedCount$10;
        initRepository0.getClass();
        if(d0 instanceof InitRepository.processNewFeedCount.1) {
            initRepository$processNewFeedCount$10 = (InitRepository.processNewFeedCount.1)d0;
            int v = initRepository$processNewFeedCount$10.label;
            if((v & 0x80000000) == 0) {
                initRepository$processNewFeedCount$10 = new InitRepository.processNewFeedCount.1(initRepository0, d0);
            }
            else {
                initRepository$processNewFeedCount$10.label = v ^ 0x80000000;
            }
        }
        else {
            initRepository$processNewFeedCount$10 = new InitRepository.processNewFeedCount.1(initRepository0, d0);
        }
        Object object0 = initRepository$processNewFeedCount$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CafeDataStore cafeDataStore0 = initRepository0.d;
        boolean z = true;
        switch(initRepository$processNewFeedCount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                initRepository$processNewFeedCount$10.label = 1;
                object0 = j.first(cafeDataStore0.isMainTabBadgeOnFlow(MainTab.MY_FEED), initRepository$processNewFeedCount$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_25;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_25:
                if(!((Boolean)object0).booleanValue()) {
                    try {
                        s s0 = initRepository0.c;
                        initRepository$processNewFeedCount$10.L$0 = null;
                        initRepository$processNewFeedCount$10.L$1 = s0;
                        initRepository$processNewFeedCount$10.I$0 = 0;
                        initRepository$processNewFeedCount$10.label = 2;
                        Object object2 = SettingManager.INSTANCE.getFirstFeedId(initRepository$processNewFeedCount$10);
                        if(object2 == object1) {
                            return object1;
                        }
                        object3 = Result.constructor-impl(((NewFeedCountResult)s.getNewFeedCountObservable$default(s0, ((String)object2), null, null, 6, null).blockingGet()));
                        goto label_42;
                    }
                    catch(Throwable throwable0) {
                        goto label_41;
                    }
                }
                break;
            }
            case 2: {
                s s1 = (s)initRepository$processNewFeedCount$10.L$1;
                InitRepository initRepository1 = (InitRepository)initRepository$processNewFeedCount$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(((NewFeedCountResult)s.getNewFeedCountObservable$default(s1, ((String)object0), null, null, 6, null).blockingGet()));
                }
                catch(Throwable throwable0) {
                label_41:
                    object3 = Result.constructor-impl(r.createFailure(throwable0));
                }
            label_42:
                if(Result.isSuccess-impl(object3)) {
                    MainTab mainTab0 = MainTab.MY_FEED;
                    if(((NewFeedCountResult)object3).getNewFeedCount() <= 0) {
                        z = false;
                    }
                    initRepository$processNewFeedCount$10.L$0 = object3;
                    initRepository$processNewFeedCount$10.L$1 = i.nullOutSpilledVariable(((NewFeedCountResult)object3));
                    initRepository$processNewFeedCount$10.I$0 = 0;
                    initRepository$processNewFeedCount$10.label = 3;
                    if(cafeDataStore0.setMainTabBadgeOn(mainTab0, z, initRepository$processNewFeedCount$10) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 3: {
                NewFeedCountResult newFeedCountResult0 = (NewFeedCountResult)initRepository$processNewFeedCount$10.L$1;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$processOcafeNewFeedCount(InitRepository initRepository0, d d0) {
        Object object2;
        String s2;
        boolean z;
        boolean z1;
        Object object4;
        c c1;
        InitRepository.processOcafeNewFeedCount.1 initRepository$processOcafeNewFeedCount$10;
        initRepository0.getClass();
        if(d0 instanceof InitRepository.processOcafeNewFeedCount.1) {
            initRepository$processOcafeNewFeedCount$10 = (InitRepository.processOcafeNewFeedCount.1)d0;
            int v = initRepository$processOcafeNewFeedCount$10.label;
            if((v & 0x80000000) == 0) {
                initRepository$processOcafeNewFeedCount$10 = new InitRepository.processOcafeNewFeedCount.1(initRepository0, d0);
            }
            else {
                initRepository$processOcafeNewFeedCount$10.label = v ^ 0x80000000;
            }
        }
        else {
            initRepository$processOcafeNewFeedCount$10 = new InitRepository.processOcafeNewFeedCount.1(initRepository0, d0);
        }
        Object object0 = initRepository$processOcafeNewFeedCount$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CafeDataStore cafeDataStore0 = initRepository0.d;
        switch(initRepository$processOcafeNewFeedCount$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                initRepository$processOcafeNewFeedCount$10.label = 1;
                object0 = SettingManager.INSTANCE.firstTokenOfOcafeMainFeed(initRepository$processOcafeNewFeedCount$10);
                if(object0 != object1) {
                label_37:
                    z1 = A.areEqual(((String)object0), "9223372036854775807");
                    initRepository$processOcafeNewFeedCount$10.L$0 = (String)object0;
                    initRepository$processOcafeNewFeedCount$10.Z$0 = z1;
                    initRepository$processOcafeNewFeedCount$10.label = 2;
                    Object object3 = j.first(cafeDataStore0.isMainTabBadgeOnFlow(MainTab.OCAFE), initRepository$processOcafeNewFeedCount$10);
                    if(object3 != object1) {
                        s2 = (String)object0;
                        object0 = object3;
                    label_45:
                        if(((Boolean)object0).booleanValue() || z1) {
                            return L.INSTANCE;
                        }
                        try {
                            c1 = initRepository0.b;
                            initRepository$processOcafeNewFeedCount$10.L$0 = null;
                            initRepository$processOcafeNewFeedCount$10.L$1 = null;
                            initRepository$processOcafeNewFeedCount$10.L$2 = s2;
                            initRepository$processOcafeNewFeedCount$10.L$3 = c1;
                            initRepository$processOcafeNewFeedCount$10.Z$0 = false;
                            initRepository$processOcafeNewFeedCount$10.I$0 = 0;
                            initRepository$processOcafeNewFeedCount$10.label = 3;
                            object4 = SettingManager.INSTANCE.postsTypeOfOcafeMainFeed(initRepository$processOcafeNewFeedCount$10);
                        }
                        catch(Throwable throwable0) {
                            z = false;
                            goto label_64;
                        }
                        if(object4 != object1) {
                            try {
                                z = false;
                                object2 = Result.constructor-impl(((OcafeHasNewPosts)c1.getOcafeFeedCount(s2, ((String)object4)).blockingGet()));
                                goto label_65;
                            }
                            catch(Throwable throwable0) {
                            }
                        label_64:
                            object2 = Result.constructor-impl(r.createFailure(throwable0));
                        label_65:
                            if(!Result.isSuccess-impl(object2)) {
                                return L.INSTANCE;
                            }
                            boolean z2 = ((OcafeHasNewPosts)object2).getHasNew();
                            initRepository$processOcafeNewFeedCount$10.L$0 = null;
                            initRepository$processOcafeNewFeedCount$10.L$1 = object2;
                            initRepository$processOcafeNewFeedCount$10.L$2 = i.nullOutSpilledVariable(((OcafeHasNewPosts)object2));
                            initRepository$processOcafeNewFeedCount$10.L$3 = null;
                            initRepository$processOcafeNewFeedCount$10.Z$0 = z;
                            initRepository$processOcafeNewFeedCount$10.I$0 = 0;
                            initRepository$processOcafeNewFeedCount$10.label = 4;
                            if(cafeDataStore0.setMainTabBadgeOn(MainTab.OCAFE, z2, initRepository$processOcafeNewFeedCount$10) != object1) {
                                return L.INSTANCE;
                            }
                        }
                    }
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                goto label_37;
            }
            case 2: {
                z1 = initRepository$processOcafeNewFeedCount$10.Z$0;
                s2 = (String)initRepository$processOcafeNewFeedCount$10.L$0;
                r.throwOnFailure(object0);
                goto label_45;
            }
            case 3: {
                z = initRepository$processOcafeNewFeedCount$10.Z$0;
                c c0 = (c)initRepository$processOcafeNewFeedCount$10.L$3;
                String s1 = (String)initRepository$processOcafeNewFeedCount$10.L$2;
                InitRepository initRepository1 = (InitRepository)initRepository$processOcafeNewFeedCount$10.L$1;
                s2 = (String)initRepository$processOcafeNewFeedCount$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object2 = Result.constructor-impl(((OcafeHasNewPosts)c0.getOcafeFeedCount(s1, ((String)object0)).blockingGet()));
                    goto label_65;
                }
                catch(Throwable throwable0) {
                    goto label_64;
                }
            }
            case 4: {
                OcafeHasNewPosts ocafeHasNewPosts0 = (OcafeHasNewPosts)initRepository$processOcafeNewFeedCount$10.L$2;
                String s = (String)initRepository$processOcafeNewFeedCount$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public final Object runInit(d d0) {
        return kotlinx.coroutines.j.withContext(j0.getIO(), new p(null) {
            private Object L$0;
            Object L$1;
            int label;

            {
                InitRepository.this = initRepository0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2(InitRepository.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                b0 b02;
                V v0 = (V)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        b0 b01 = l.async$default(v0, null, null, new p(null) {
                            int label;

                            {
                                InitRepository.this = initRepository0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.resEvent.1(InitRepository.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.resEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        object0 = InitRepository.access$processEventInfo(InitRepository.this, this);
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
                        }, 3, null);
                        Collection collection0 = h0.listOf(new b0[]{l.async$default(v0, null, null, new p(null) {
                            int label;

                            {
                                InitRepository.this = initRepository0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.1(InitRepository.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return InitRepository.access$processNewFeedCount(InitRepository.this, this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null), l.async$default(v0, null, null, new p(null) {
                            int label;

                            {
                                InitRepository.this = initRepository0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.2(InitRepository.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.activity.init.repository.InitRepository.runInit.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return InitRepository.access$processOcafeNewFeedCount(InitRepository.this, this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null)});
                        this.L$0 = null;
                        this.L$1 = b01;
                        this.label = 1;
                        if(AwaitKt.awaitAll(collection0, this) == object1) {
                            return object1;
                        }
                        b02 = b01;
                        break;
                    }
                    case 1: {
                        b02 = (b0)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        b0 b00 = (b0)this.L$1;
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                object0 = b02.await(this);
                return object0 == object1 ? object1 : object0;
            }
        }, d0);
    }
}

