package com.kakao.emoticon.controller;

import S6.g;
import U7.p;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.net.EmoticonApiLauncher;
import com.kakao.emoticon.net.e;
import com.kakao.emoticon.net.f;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.net.response.EmoticonConfig;
import com.kakao.emoticon.net.response.EmoticonResourceAuth;
import com.kakao.emoticon.net.response.Keyboard;
import com.kakao.emoticon.net.response.MyItems;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;

public final class EmoticonManager {
    public static final EmoticonManager INSTANCE;
    public static boolean a;
    public static boolean b;
    public static g c;
    public static final ConcurrentLinkedQueue d;
    public static final ConcurrentLinkedQueue e;
    public static EmoticonConfig f;
    public static String g;

    static {
        EmoticonManager.INSTANCE = new EmoticonManager();  // 初始化器: Ljava/lang/Object;-><init>()V
        EmoticonManager.d = new ConcurrentLinkedQueue();
        EmoticonManager.e = new ConcurrentLinkedQueue();
        if(KakaoEmoticon.getApplication() == null) {
            throw new RuntimeException("KakaoEmoticon Can\'t be init!");
        }
    }

    public final Object a(ContinuationImpl continuationImpl0) {
        EmoticonManager.removeExpiredItems.1 emoticonManager$removeExpiredItems$10;
        if(continuationImpl0 instanceof EmoticonManager.removeExpiredItems.1) {
            emoticonManager$removeExpiredItems$10 = (EmoticonManager.removeExpiredItems.1)continuationImpl0;
            int v = emoticonManager$removeExpiredItems$10.label;
            if((v & 0x80000000) == 0) {
                emoticonManager$removeExpiredItems$10 = new EmoticonManager.removeExpiredItems.1(this, continuationImpl0);
            }
            else {
                emoticonManager$removeExpiredItems$10.label = v ^ 0x80000000;
            }
        }
        else {
            emoticonManager$removeExpiredItems$10 = new EmoticonManager.removeExpiredItems.1(this, continuationImpl0);
        }
        Object object0 = emoticonManager$removeExpiredItems$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(emoticonManager$removeExpiredItems$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(KakaoEmoticon.isConnectedAccount()) {
                    EmoticonManager.removeExpiredItems.2 emoticonManager$removeExpiredItems$20 = new EmoticonManager.removeExpiredItems.2(null);
                    emoticonManager$removeExpiredItems$10.L$0 = this;
                    emoticonManager$removeExpiredItems$10.label = 1;
                    if(j.withContext(j0.getIO(), emoticonManager$removeExpiredItems$20, emoticonManager$removeExpiredItems$10) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                EmoticonManager emoticonManager0 = (EmoticonManager)emoticonManager$removeExpiredItems$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final void access$emoticonClearAndAddAll(EmoticonManager emoticonManager0, List list0) {
        emoticonManager0.getClass();
        EmoticonManager.d.clear();
        EmoticonManager.d.addAll(list0);
        EmoticonManager.e.clear();
        EmoticonManager.e.addAll(list0);
    }

    public static final ConcurrentLinkedQueue access$getEmoticons$p(EmoticonManager emoticonManager0) {
        return EmoticonManager.d;
    }

    public static final void access$saveLastUpdatedAt(EmoticonManager emoticonManager0, long v) {
        emoticonManager0.getClass();
        c c0 = c.getInstance();
        A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
        c0.setLastUpdatedAt(v);
    }

    public final List getAllEmoticonList() {
        return s0.toMutableList(EmoticonManager.d);
    }

    public final EmoticonConfig getEmoticonConfig() {
        return EmoticonManager.f;
    }

    public final List getEmoticonList(boolean z) {
        stringBuilder0.toString();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: EmoticonManager.d) {
            if(((Emoticon)object0).isShow() == z) {
                arrayList0.add(object0);
            }
        }
        return s0.toMutableList(arrayList0);
    }

    public final String getSettingBannerImageUrl() {
        return EmoticonManager.g;
    }

    public final void init(b b0) {
        A.checkNotNullParameter(b0, "callback");
        if(!EmoticonManager.b && !EmoticonManager.d.isEmpty()) {
            c c0 = c.getInstance();
            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
            if(System.currentTimeMillis() - c0.getLastUpdatedAt() <= 900000L && (KakaoEmoticon.isConnectedAccount() || !EmoticonManager.e.isEmpty())) {
                l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(null) {
                    final b $callback;
                    Object L$0;
                    int label;
                    private V p$;

                    {
                        this.$callback = b0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        A.checkNotNullParameter(d0, "completion");
                        d d1 = new com.kakao.emoticon.controller.EmoticonManager.init.1(this.$callback, d0);
                        d1.p$ = (V)object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public final Object invoke(Object object0, Object object1) {
                        return ((com.kakao.emoticon.controller.EmoticonManager.init.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.L$0 = this.p$;
                                this.label = 1;
                                if(EmoticonManager.INSTANCE.reloadLocalEmoticons(this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                V v0 = (V)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.$callback.onSuccess();
                        return L.INSTANCE;
                    }
                }, 3, null);
                return;
            }
        }
        EmoticonManager.b = false;
        EmoticonManager.a = false;
        EmoticonManager.requestSyncEmoticons$default(this, b0, null, 2, null);
    }

    public final boolean isNeedRefreshKeyboard() {
        return EmoticonManager.a;
    }

    public final boolean isNeedSyncKeyboard() {
        return EmoticonManager.b;
    }

    public final boolean isValidEmoticonConfig() {
        EmoticonConfig emoticonConfig0 = EmoticonManager.f;
        if(emoticonConfig0 != null) {
            EmoticonResourceAuth emoticonResourceAuth0 = emoticonConfig0.getResourceAuth();
            return emoticonResourceAuth0 == null ? 0L > System.currentTimeMillis() / 1000L + 180L : emoticonResourceAuth0.getExpires() > System.currentTimeMillis() / 1000L + 180L;
        }
        return 0L > System.currentTimeMillis() / 1000L + 180L;
    }

    public final Object reloadLocalEmoticons(d d0) {
        Object object1;
        Object object0;
        com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.1 emoticonManager$reloadLocalEmoticons$10;
        __monitor_enter(this);
        try {
            if(d0 instanceof com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.1) {
                emoticonManager$reloadLocalEmoticons$10 = (com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.1)d0;
                int v = emoticonManager$reloadLocalEmoticons$10.label;
                if((v & 0x80000000) == 0) {
                    emoticonManager$reloadLocalEmoticons$10 = new ContinuationImpl(d0) {
                        Object L$0;
                        int label;
                        Object result;

                        {
                            EmoticonManager.this = emoticonManager0;
                            super(d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            this.result = object0;
                            this.label |= 0x80000000;
                            return EmoticonManager.this.reloadLocalEmoticons(this);
                        }
                    };
                }
                else {
                    emoticonManager$reloadLocalEmoticons$10.label = v ^ 0x80000000;
                }
            }
            else {
                emoticonManager$reloadLocalEmoticons$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        EmoticonManager.this = emoticonManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return EmoticonManager.this.reloadLocalEmoticons(this);
                    }
                };
            }
            object0 = emoticonManager$reloadLocalEmoticons$10.result;
            object1 = a.getCOROUTINE_SUSPENDED();
            switch(emoticonManager$reloadLocalEmoticons$10.label) {
                case 0: {
                    r.throwOnFailure(object0);
                    ConcurrentLinkedQueue concurrentLinkedQueue0 = EmoticonManager.d;
                    concurrentLinkedQueue0.clear();
                    if(KakaoEmoticon.isConnectedAccount()) {
                        com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.2 emoticonManager$reloadLocalEmoticons$20 = new p() {
                            int label;
                            private V p$;

                            {
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                A.checkNotNullParameter(d0, "completion");
                                d d1 = new com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.2(d0);
                                d1.p$ = (V)object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public final Object invoke(Object object0, Object object1) {
                                return ((com.kakao.emoticon.controller.EmoticonManager.reloadLocalEmoticons.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                Q6.a a0 = Q6.a.instance();
                                A.checkNotNullExpressionValue(a0, "EmoticonDAO.instance()");
                                return O7.a.boxBoolean(EmoticonManager.access$getEmoticons$p(EmoticonManager.INSTANCE).addAll(a0.getAll()));
                            }
                        };
                        emoticonManager$reloadLocalEmoticons$10.L$0 = this;
                        emoticonManager$reloadLocalEmoticons$10.label = 1;
                        if(j.withContext(j0.getIO(), emoticonManager$reloadLocalEmoticons$20, emoticonManager$reloadLocalEmoticons$10) == object1) {
                            break;
                        }
                    }
                    else {
                        concurrentLinkedQueue0.addAll(s0.toMutableList(EmoticonManager.e));
                    }
                    goto label_28;
                }
                case 1: {
                    goto label_26;
                }
                default: {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object1;
        try {
        label_26:
            EmoticonManager emoticonManager0 = (EmoticonManager)emoticonManager$reloadLocalEmoticons$10.L$0;
            r.throwOnFailure(object0);
        label_28:
            stringBuilder0.toString();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return L.INSTANCE;
    }

    public final void removeSessionListener() {
        EmoticonManager.c = null;
    }

    public final void requestSyncEmoticons(b b0, String s) {
        A.checkNotNullParameter(b0, "callback");
        A.checkNotNullParameter(s, "option");
        stringBuilder0.toString();
        com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.1 emoticonManager$requestSyncEmoticons$10 = new U7.l(null) {
            final String $option;
            int label;

            {
                this.$option = s;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                A.checkNotNullParameter(d0, "completion");
                return new com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.1(this.$option, d0);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return ((com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.1)this.create(((d)object0))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        e e0 = f.INSTANCE.getApiClass();
                        this.label = 1;
                        object0 = e0.getMyItem(this.$option, this);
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
        };
        com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2 emoticonManager$requestSyncEmoticons$20 = new p(b0, null) {
            final b $callback;
            final String $option;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            private MyItems p$0;

            {
                this.$option = s;
                this.$callback = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2(this.$option, this.$callback, d0);
                d1.p$0 = (MyItems)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MyItems myItems0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        myItems0 = this.p$0;
                        if(KakaoEmoticon.isConnectedAccount()) {
                            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                            c c0 = c.getInstance();
                            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
                            ref$ObjectRef0.element = c0.getUID();
                            Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                            ref$ObjectRef1.element = myItems0.getUid();
                            stringBuilder0.toString();
                            String s = (String)ref$ObjectRef0.element;
                            if(s != null && s.length() != 0 && !A.areEqual(((String)ref$ObjectRef0.element), ((String)ref$ObjectRef1.element)) && A.areEqual(this.$option, "normal")) {
                                EmoticonManager.INSTANCE.requestSyncEmoticons(this.$callback, "keyboard");
                                return L.INSTANCE;
                            }
                            com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2.1 emoticonManager$requestSyncEmoticons$2$10 = new p(ref$ObjectRef1, myItems0, null) {
                                final MyItems $response;
                                final Ref.ObjectRef $responseUid;
                                final Ref.ObjectRef $savedUid;
                                Object L$0;
                                int label;
                                private V p$;

                                {
                                    this.$savedUid = ref$ObjectRef0;
                                    this.$responseUid = ref$ObjectRef1;
                                    this.$response = myItems0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    A.checkNotNullParameter(d0, "completion");
                                    d d1 = new com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2.1(this.$savedUid, this.$responseUid, this.$response, d0);
                                    d1.p$ = (V)object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public final Object invoke(Object object0, Object object1) {
                                    return ((com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.2.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            V v0 = this.p$;
                                            String s = (String)this.$savedUid.element;
                                            int v1 = 0;
                                            if(s == null || s.length() == 0 || !A.areEqual(((String)this.$savedUid.element), ((String)this.$responseUid.element))) {
                                                c.getInstance().resetTabIndex();
                                                Q6.a a2 = Q6.a.instance();
                                                A.checkNotNullExpressionValue(a2, "EmoticonDAO.instance()");
                                                List list2 = a2.getAll();
                                                A.checkNotNullExpressionValue(list2, "EmoticonDAO.instance().all");
                                                for(Object object9: list2) {
                                                    Q6.a.instance().remove(((Emoticon)object9).getId());
                                                }
                                                Keyboard keyboard0 = this.$response.getKeyboard();
                                                if(keyboard0 != null) {
                                                    Set set0 = keyboard0.getTabItemIds();
                                                    if(set0 != null) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        for(Object object10: this.$response.getItems()) {
                                                            if(O7.a.boxBoolean(set0.contains(((Emoticon)object10).getId())).booleanValue()) {
                                                                arrayList3.add(object10);
                                                            }
                                                        }
                                                        int v3 = 0;
                                                        for(Object object11: arrayList3) {
                                                            if(v3 < 0) {
                                                                h0.throwIndexOverflow();
                                                            }
                                                            ((Emoticon)object11).setOrderIndex(O7.a.boxInt(v3).intValue());
                                                            ((Emoticon)object11).setShow(true);
                                                            ++v3;
                                                        }
                                                        ArrayList arrayList4 = new ArrayList();
                                                        for(Object object12: this.$response.getItems()) {
                                                            if(!O7.a.boxBoolean(set0.contains(((Emoticon)object12).getId())).booleanValue()) {
                                                                arrayList4.add(object12);
                                                            }
                                                        }
                                                        int v4 = 0;
                                                        for(Object object13: arrayList4) {
                                                            if(v4 < 0) {
                                                                h0.throwIndexOverflow();
                                                            }
                                                            ((Emoticon)object13).setOrderIndex(O7.a.boxInt(v4).intValue());
                                                            ((Emoticon)object13).setShow(false);
                                                            ++v4;
                                                        }
                                                    }
                                                }
                                            }
                                            else {
                                                Q6.a a0 = Q6.a.instance();
                                                A.checkNotNullExpressionValue(a0, "EmoticonDAO.instance()");
                                                List list0 = a0.getAll();
                                                A.checkNotNullExpressionValue(list0, "EmoticonDAO.instance().all");
                                                ArrayList arrayList0 = new ArrayList();
                                                for(Object object2: list0) {
                                                    if(!O7.a.boxBoolean(this.$response.getItems().contains(((Emoticon)object2))).booleanValue()) {
                                                        arrayList0.add(object2);
                                                    }
                                                }
                                                for(Object object3: arrayList0) {
                                                    Q6.a.instance().remove(((Emoticon)object3).getId());
                                                }
                                                Q6.a a1 = Q6.a.instance();
                                                A.checkNotNullExpressionValue(a1, "EmoticonDAO.instance()");
                                                List list1 = a1.getAll();
                                                int v2 = this.$response.getItems().size() <= list1.size() ? 0 : this.$response.getItems().size() - list1.size();
                                                ArrayList arrayList1 = new ArrayList();
                                                for(Object object4: this.$response.getItems()) {
                                                    if(!O7.a.boxBoolean(list1.contains(((Emoticon)object4))).booleanValue()) {
                                                        arrayList1.add(object4);
                                                    }
                                                }
                                                for(Object object5: arrayList1) {
                                                    if(v1 < 0) {
                                                        h0.throwIndexOverflow();
                                                    }
                                                    ((Emoticon)object5).setShow(true);
                                                    ((Emoticon)object5).setOrderIndex(O7.a.boxInt(v1).intValue());
                                                    ++v1;
                                                }
                                                ArrayList arrayList2 = new ArrayList();
                                                for(Object object6: this.$response.getItems()) {
                                                    if(O7.a.boxBoolean(list1.contains(((Emoticon)object6))).booleanValue()) {
                                                        arrayList2.add(object6);
                                                    }
                                                }
                                                for(Object object7: arrayList2) {
                                                    Emoticon emoticon0 = (Emoticon)object7;
                                                    A.checkNotNullExpressionValue(list1, "localEmoticons");
                                                    for(Object object8: list1) {
                                                        if(!O7.a.boxBoolean(A.areEqual(((Emoticon)object8).getId(), emoticon0.getId())).booleanValue()) {
                                                            continue;
                                                        }
                                                        goto label_62;
                                                    }
                                                    object8 = null;
                                                label_62:
                                                    if(((Emoticon)object8) != null) {
                                                        emoticon0.setShow(((Emoticon)object8).isShow());
                                                        emoticon0.setOrderIndex(((Emoticon)object8).getOrderIndex() + v2);
                                                    }
                                                }
                                            }
                                            Q6.a.instance().insertOrUpdate(this.$response.getItems());
                                            c c0 = c.getInstance();
                                            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
                                            c0.setUID(((String)this.$responseUid.element));
                                            this.L$0 = v0;
                                            this.label = 1;
                                            return EmoticonManager.INSTANCE.reloadLocalEmoticons(this) == object1 ? object1 : L.INSTANCE;
                                        }
                                        case 1: {
                                            V v5 = (V)this.L$0;
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            this.L$0 = myItems0;
                            this.L$1 = ref$ObjectRef0;
                            this.L$2 = ref$ObjectRef1;
                            this.label = 1;
                            if(j.withContext(j0.getIO(), emoticonManager$requestSyncEmoticons$2$10, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            for(Object object2: myItems0.getItems()) {
                                ((Emoticon)object2).setShow(true);
                            }
                            EmoticonManager.access$emoticonClearAndAddAll(EmoticonManager.INSTANCE, myItems0.getItems());
                        }
                        break;
                    }
                    case 1: {
                        Ref.ObjectRef ref$ObjectRef2 = (Ref.ObjectRef)this.L$2;
                        Ref.ObjectRef ref$ObjectRef3 = (Ref.ObjectRef)this.L$1;
                        MyItems myItems1 = (MyItems)this.L$0;
                        r.throwOnFailure(object0);
                        myItems0 = myItems1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                EmoticonManager.INSTANCE.setSettingBannerImageUrl(myItems0.getSettingBannerUrl());
                EmoticonManager.access$saveLastUpdatedAt(EmoticonManager.INSTANCE, System.currentTimeMillis());
                this.$callback.onSuccess();
                return L.INSTANCE;
            }
        };
        com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.3 emoticonManager$requestSyncEmoticons$30 = new p(null) {
            final b $callback;
            Object L$0;
            int label;
            private com.kakao.emoticon.net.b p$0;

            {
                this.$callback = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.3(this.$callback, d0);
                d1.p$0 = (com.kakao.emoticon.net.b)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.controller.EmoticonManager.requestSyncEmoticons.3)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                com.kakao.emoticon.net.b b1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        com.kakao.emoticon.net.b b0 = this.p$0;
                        b0.getMessage();
                        this.L$0 = b0;
                        this.label = 1;
                        if(EmoticonManager.INSTANCE.a(this) == object1) {
                            return object1;
                        }
                        b1 = b0;
                        break;
                    }
                    case 1: {
                        b1 = (com.kakao.emoticon.net.b)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                EmoticonManager.access$getEmoticons$p(EmoticonManager.INSTANCE).clear();
                EmoticonManager.access$saveLastUpdatedAt(EmoticonManager.INSTANCE, 0L);
                this.$callback.onFailure(b1);
                S6.a a0 = KakaoEmoticon.getAuthListener();
                if(a0 != null) {
                    ((Pb.a)a0).onFail(b1);
                }
                return L.INSTANCE;
            }
        };
        EmoticonApiLauncher.launchMain$default(EmoticonApiLauncher.INSTANCE, emoticonManager$requestSyncEmoticons$10, emoticonManager$requestSyncEmoticons$20, emoticonManager$requestSyncEmoticons$30, null, 8, null);
    }

    public static void requestSyncEmoticons$default(EmoticonManager emoticonManager0, b b0, String s, int v, Object object0) {
        if((v & 2) != 0) {
            if(KakaoEmoticon.isConnectedAccount()) {
                c c0 = c.getInstance();
                A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
                String s1 = c0.getUID();
                s = s1 != null && !T.isBlank(s1) ? "normal" : "keyboard";
            }
            else {
                s = "normal";
            }
        }
        emoticonManager0.requestSyncEmoticons(b0, s);
    }

    public final void setEmoticonConfig(EmoticonConfig emoticonConfig0) {
        EmoticonManager.f = emoticonConfig0;
    }

    public final void setEmoticonUpdateListener(g g0) {
        EmoticonManager.c = g0;
    }

    public final void setNeedRefreshKeyboard(boolean z) {
        EmoticonManager.a = z;
    }

    public final void setNeedSyncKeyboard(boolean z) {
        EmoticonManager.b = z;
    }

    public final void setSettingBannerImageUrl(String s) {
        EmoticonManager.g = s;
    }

    public final void updateEmoticonTab(List list0) {
        A.checkNotNullParameter(list0, "tabItems");
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(null) {
            final List $tabItems;
            Object L$0;
            Object L$1;
            int label;
            private V p$;

            {
                this.$tabItems = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                A.checkNotNullParameter(d0, "completion");
                d d1 = new com.kakao.emoticon.controller.EmoticonManager.updateEmoticonTab.1(this.$tabItems, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.controller.EmoticonManager.updateEmoticonTab.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = this.p$;
                        List list0 = EmoticonManager.INSTANCE.getAllEmoticonList();
                        for(Object object2: list0) {
                            Emoticon emoticon0 = (Emoticon)object2;
                            int v1 = this.$tabItems.size();
                            boolean z = false;
                            for(int v2 = 0; v2 < v1; ++v2) {
                                if(A.areEqual(emoticon0.getId(), ((V6.f)this.$tabItems.get(v2)).getItemId())) {
                                    emoticon0.setOrderIndex(v2);
                                    z = true;
                                    break;
                                }
                            }
                            emoticon0.setShow(z);
                        }
                        Q6.a.instance().insertOrUpdate(list0);
                        this.L$0 = v0;
                        this.L$1 = list0;
                        this.label = 1;
                        return EmoticonManager.INSTANCE.reloadLocalEmoticons(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        List list1 = (List)this.L$1;
                        V v3 = (V)this.L$0;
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

    public final void updateSessionState() {
        if(EmoticonManager.c != null) {
            g g0 = EmoticonManager.c;
            A.checkNotNull(g0);
            ((h)g0).onSessionUpdated();
            return;
        }
        EmoticonManager.b = true;
    }
}

