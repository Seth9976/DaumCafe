package net.daum.android.cafe.activity.homemain;

import Ga.e;
import U7.p;
import androidx.lifecycle.E0;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.android.cafe.activity.myfeed.m;
import net.daum.android.cafe.activity.myfeed.n;
import net.daum.android.cafe.activity.myfeed.o;
import net.daum.android.cafe.extension.Q;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B!\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u000E\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020\u0015J\u000E\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020\u001AJ\u000E\u0010.\u001A\u00020)2\u0006\u0010+\u001A\u00020/R\u0014\u0010\u0006\u001A\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001A\u00020\u00158F¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u001A0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001A0\u001C¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0017\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0017\u0010$\u001A\b\u0012\u0004\u0012\u00020\u00150%¢\u0006\b\n\u0000\u001A\u0004\b&\u0010\'¨\u00060"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/extension/SavedStateHandleGetter;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "popularEventFeature", "Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;", "myFeedEventFeature", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "startType", "Lnet/daum/android/cafe/activity/homemain/HomeMainStartType;", "getStartType", "()Lnet/daum/android/cafe/activity/homemain/HomeMainStartType;", "startTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "getStartTab", "()Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "_eventFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lnet/daum/android/cafe/activity/homemain/AppHomeAction;", "eventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "popularEvent", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/activity/popular/event/PopularEvent;", "getPopularEvent", "()Lkotlinx/coroutines/flow/Flow;", "reselectMainTabEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "getReselectMainTabEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "onReselectMainTab", "Lkotlinx/coroutines/Job;", "tab", "event", "", "action", "myFeedEvent", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEvent;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMainActivityViewModel extends CafeStateViewModel implements Q {
    public static final int $stable = 8;
    public final r0 r;
    public final o s;
    public final O t;
    public final U u;
    public final s v;
    public final r w;

    public HomeMainActivityViewModel(r0 r00, e e0, o o0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(e0, "popularEventFeature");
        A.checkNotNullParameter(o0, "myFeedEventFeature");
        super(null, 1, null);
        this.r = r00;
        this.s = o0;
        O o1 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this.t = o1;
        this.u = j.asSharedFlow(o1);
        this.v = new s(e0.getEventBus().getEvents());
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final void event(f f0) {
        A.checkNotNullParameter(f0, "action");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(f0, null) {
            final f $action;
            int label;

            {
                HomeMainActivityViewModel.this = homeMainActivityViewModel0;
                this.$action = f0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.event.1(HomeMainActivityViewModel.this, this.$action, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.event.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return HomeMainActivityViewModel.this.t.emit(this.$action, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    public final U getEventFlow() {
        return this.u;
    }

    @Override  // net.daum.android.cafe.extension.Q
    public r0 getHandle() {
        return this.r;
    }

    public final h getPopularEvent() {
        return this.v;
    }

    public final r getReselectMainTabEvent() {
        return this.w;
    }

    public final MainTab getStartTab() {
        return SettingManager.INSTANCE.getMainStartTab();
    }

    public final B getStartType() {
        return (B)this.getHandle().remove("START_TYPE");
    }

    public final N0 myFeedEvent(n n0) {
        A.checkNotNullParameter(n0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(n0, null) {
            final n $event;
            int label;

            {
                HomeMainActivityViewModel.this = homeMainActivityViewModel0;
                this.$event = n0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.myFeedEvent.1(HomeMainActivityViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.myFeedEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return HomeMainActivityViewModel.this.s.produceEvent(this.$event, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onReselectMainTab(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        return CafeStateViewModel.launch$default(this, null, new p(this, null) {
            final MainTab $tab;
            int label;

            {
                this.$tab = mainTab0;
                HomeMainActivityViewModel.this = homeMainActivityViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.onReselectMainTab.1(this.$tab, HomeMainActivityViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel.onReselectMainTab.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(this.$tab == MainTab.MY_FEED) {
                            this.label = 1;
                            if(HomeMainActivityViewModel.this.s.produceEvent(m.INSTANCE, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.label = 2;
                            if(HomeMainActivityViewModel.this.emit(HomeMainActivityViewModel.this.getReselectMainTabEvent(), this.$tab, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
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

