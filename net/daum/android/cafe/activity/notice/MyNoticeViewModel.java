package net.daum.android.cafe.activity.notice;

import U7.p;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.Q;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.domain.feature.g;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000B\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010(\u001A\u00020)J\u000E\u0010*\u001A\u00020)2\u0006\u0010+\u001A\u00020\u0014J\u0016\u0010,\u001A\u00020)2\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020 J\u000E\u00100\u001A\u00020)2\u0006\u00101\u001A\u00020 J\u0016\u00102\u001A\u00020)2\u0006\u00103\u001A\u0002042\u0006\u00105\u001A\u000204J\u000E\u00106\u001A\u00020)2\u0006\u00107\u001A\u00020 J\u000E\u00108\u001A\u00020)2\u0006\u00109\u001A\u00020 J\u000E\u0010:\u001A\u00020)2\u0006\u0010;\u001A\u00020 J\u000E\u0010<\u001A\u00020)2\u0006\u00101\u001A\u00020 J\u000E\u0010=\u001A\u00020)2\u0006\u0010>\u001A\u00020&R\u0014\u0010\u0006\u001A\u00020\u0007X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u000E\u001A\u00020\u000F8F\u00A2\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00180\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0017\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u001C0\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020 0\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001ER\u0017\u0010\"\u001A\b\u0012\u0004\u0012\u00020#0\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0016R\u0017\u0010%\u001A\b\u0012\u0004\u0012\u00020&0\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u0016\u00A8\u0006?"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/extension/SavedStateHandleGetter;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "mainTabFeature", "Lnet/daum/android/cafe/v5/domain/feature/MainTabFeature;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/feature/MainTabFeature;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "startTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "getStartTab", "()Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "newNotificationEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/model/push/NotiData;", "getNewNotificationEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "tabReselectedEvent", "", "getTabReselectedEvent", "myNoticeState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/notice/MyNoticeState;", "getMyNoticeState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "pagerEnabled", "", "getPagerEnabled", "pagerMotionEvent", "Lnet/daum/android/cafe/activity/notice/ObtainMotionEvent;", "getPagerMotionEvent", "myNoticeEvent", "Lnet/daum/android/cafe/activity/notice/MyNoticeEvent;", "getMyNoticeEvent", "onTabReselected", "Lkotlinx/coroutines/Job;", "onNotificationReceived", "notiData", "setMainTabBadgeOn", "mainTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "isBadgeOn", "setPagerEnabled", "enabled", "sendMotionEvent", "x", "", "y", "setEditMode", "isEditMode", "setSelectAllSelected", "selectAllChecked", "setDeleteEnabled", "deleteEnabled", "setEditEnabled", "onMyNoticeEvent", "event", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeViewModel extends CafeStateViewModel implements Q {
    public static final int $stable = 8;
    public final r0 r;
    public final g s;
    public final r t;
    public final r u;
    public final t v;
    public final t w;
    public final r x;
    public final r y;

    public MyNoticeViewModel(r0 r00, g g0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(g0, "mainTabFeature");
        super(null, 1, null);
        this.r = r00;
        this.s = g0;
        this.t = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        B b0 = new B(false, false, false, false, 15, null);
        this.v = CafeFlow.Companion.stateFlow(b0);
        this.w = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.x = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    @Override  // net.daum.android.cafe.extension.Q
    public r0 getHandle() {
        return this.r;
    }

    public final r getMyNoticeEvent() {
        return this.y;
    }

    public final t getMyNoticeState() {
        return this.v;
    }

    public final r getNewNotificationEvent() {
        return this.t;
    }

    public final t getPagerEnabled() {
        return this.w;
    }

    public final r getPagerMotionEvent() {
        return this.x;
    }

    public final MyNoticeTab getStartTab() {
        MyNoticeTab myNoticeTab0 = (MyNoticeTab)this.getHandle().remove("NOTICE_TAB");
        if(myNoticeTab0 == null) {
            String s = SettingManager.getLastReceivedNoticeGroup();
            String s1 = SettingManager.INSTANCE.getLastReceivedNoticeType();
            return MyNoticeTab.Companion.findTabByPushGroupAndType(s, s1);
        }
        return myNoticeTab0;
    }

    public final r getTabReselectedEvent() {
        return this.u;
    }

    public final N0 onMyNoticeEvent(q q0) {
        A.checkNotNullParameter(q0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(q0, null) {
            final q $event;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$event = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.onMyNoticeEvent.1(MyNoticeViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.onMyNoticeEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getMyNoticeEvent(), this.$event, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onNotificationReceived(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "notiData");
        return CafeStateViewModel.launch$default(this, null, new p(notiData0, null) {
            final NotiData $notiData;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$notiData = notiData0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.onNotificationReceived.1(MyNoticeViewModel.this, this.$notiData, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.onNotificationReceived.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getNewNotificationEvent(), this.$notiData, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onTabReselected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.onTabReselected.1(MyNoticeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.onTabReselected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getTabReselectedEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 sendMotionEvent(float f, float f1) {
        return CafeStateViewModel.launch$default(this, null, new p(f, f1, null) {
            final float $x;
            final float $y;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$x = f;
                this.$y = f1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.sendMotionEvent.1(MyNoticeViewModel.this, this.$x, this.$y, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.sendMotionEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        g0 g00 = new g0(this.$x, this.$y);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getPagerMotionEvent(), g00, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setDeleteEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $deleteEnabled;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$deleteEnabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setDeleteEnabled.1(MyNoticeViewModel.this, this.$deleteEnabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setDeleteEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        B b0 = B.copy$default(((B)((i)MyNoticeViewModel.this.getMyNoticeState()).getValue()), false, false, this.$deleteEnabled, false, 11, null);
                        this.label = 1;
                        if(MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getMyNoticeState(), b0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(!this.$deleteEnabled) {
                    MyNoticeViewModel.this.setSelectAllSelected(false);
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 setEditEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $enabled;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setEditEnabled.1(MyNoticeViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setEditEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        B b0 = B.copy$default(((B)((i)MyNoticeViewModel.this.getMyNoticeState()).getValue()), false, false, false, this.$enabled, 7, null);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getMyNoticeState(), b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setEditMode(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $isEditMode;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$isEditMode = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setEditMode.1(MyNoticeViewModel.this, this.$isEditMode, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setEditMode.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        B b0 = B.copy$default(((B)((i)MyNoticeViewModel.this.getMyNoticeState()).getValue()), this.$isEditMode, false, false, false, 8, null);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getMyNoticeState(), b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setMainTabBadgeOn(MainTab mainTab0, boolean z) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        return CafeStateViewModel.launch$default(this, null, new p(mainTab0, z, null) {
            final boolean $isBadgeOn;
            final MainTab $mainTab;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$mainTab = mainTab0;
                this.$isBadgeOn = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setMainTabBadgeOn.1(MyNoticeViewModel.this, this.$mainTab, this.$isBadgeOn, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setMainTabBadgeOn.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyNoticeViewModel.this.s.setBadgeOn(this.$mainTab, this.$isBadgeOn, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setPagerEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $enabled;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setPagerEnabled.1(MyNoticeViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setPagerEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getPagerEnabled(), O7.a.boxBoolean(this.$enabled), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setSelectAllSelected(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $selectAllChecked;
            int label;

            {
                MyNoticeViewModel.this = myNoticeViewModel0;
                this.$selectAllChecked = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.notice.MyNoticeViewModel.setSelectAllSelected.1(MyNoticeViewModel.this, this.$selectAllChecked, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.MyNoticeViewModel.setSelectAllSelected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        B b0 = B.copy$default(((B)((i)MyNoticeViewModel.this.getMyNoticeState()).getValue()), false, this.$selectAllChecked, false, false, 13, null);
                        this.label = 1;
                        return MyNoticeViewModel.this.emit(MyNoticeViewModel.this.getMyNoticeState(), b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}

