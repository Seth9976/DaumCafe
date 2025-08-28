package net.daum.android.cafe.v5.domain.feature;

import U7.p;
import U7.r;
import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.notice.MyNoticeActivity;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class MainTabBarController implements CafeFlow {
    public static final int $stable = 8;
    public final LifecycleCoroutineScope a;
    public final g b;
    public final t c;
    public final t d;
    public final e0 e;

    public MainTabBarController(Activity activity0, LifecycleCoroutineScope lifecycleCoroutineScope0, g g0) {
        A.checkNotNullParameter(activity0, "activity");
        MainTab mainTab0;
        A.checkNotNullParameter(lifecycleCoroutineScope0, "lifecycleScope");
        A.checkNotNullParameter(g0, "mainTabFeature");
        super();
        this.a = lifecycleCoroutineScope0;
        this.b = g0;
        CafeFlow.Companion cafeFlow$Companion0 = CafeFlow.Companion;
        t t0 = cafeFlow$Companion0.stateFlow(Boolean.valueOf(activity0 instanceof HomeMainActivity || activity0 instanceof MyFeedActivity || activity0 instanceof MyNoticeActivity));
        this.c = t0;
        h h0 = g0.isBadgesOnFlow();
        if(activity0 instanceof CafeActivity || activity0 instanceof CommentsActivity) {
            mainTab0 = MainTab.MY_CAFE;
        }
        else if(activity0 instanceof OtableActivity) {
            mainTab0 = MainTab.OCAFE;
        }
        else if(activity0 instanceof MyFeedActivity) {
            mainTab0 = MainTab.MY_FEED;
        }
        else if(activity0 instanceof MyNoticeActivity) {
            mainTab0 = MainTab.MY_NOTICE;
        }
        else {
            mainTab0 = MainTab.HOME;
        }
        t t1 = cafeFlow$Companion0.stateFlow(mainTab0);
        this.d = t1;
        h h1 = j.combine(t0, h0, t1, new r() {
            Object L$0;
            Object L$1;
            boolean Z$0;
            int label;

            {
                super(4, d0);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((Boolean)object0).booleanValue(), ((List)object1), ((MainTab)object2), ((d)object3));
            }

            public final Object invoke(boolean z, List list0, MainTab mainTab0, d d0) {
                net.daum.android.cafe.v5.domain.feature.MainTabBarController.stateFlow.1 mainTabBarController$stateFlow$10 = new net.daum.android.cafe.v5.domain.feature.MainTabBarController.stateFlow.1(d0);
                mainTabBarController$stateFlow$10.Z$0 = z;
                mainTabBarController$stateFlow$10.L$0 = list0;
                mainTabBarController$stateFlow$10.L$1 = mainTab0;
                return mainTabBarController$stateFlow$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                List list0 = (List)this.L$0;
                MainTab mainTab0 = (MainTab)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return new net.daum.android.cafe.v5.domain.feature.d(z, list0, mainTab0);
            }
        });
        net.daum.android.cafe.v5.domain.feature.d d0 = new net.daum.android.cafe.v5.domain.feature.d(false, null, null, 7, null);
        this.e = j.stateIn(h1, lifecycleCoroutineScope0, c0.Companion.getLazily(), d0);
        l.launch$default(lifecycleCoroutineScope0, null, null, new MainTabBarController.observeSelectedTab.1(this, null), 3, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final e0 getStateFlow() {
        return this.e;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public final N0 setBadgeOn(MainTab mainTab0, boolean z) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        net.daum.android.cafe.v5.domain.feature.MainTabBarController.setBadgeOn.1 mainTabBarController$setBadgeOn$10 = new p(mainTab0, z, null) {
            final boolean $isBadgeOn;
            final MainTab $mainTab;
            int label;

            {
                MainTabBarController.this = mainTabBarController0;
                this.$mainTab = mainTab0;
                this.$isBadgeOn = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.MainTabBarController.setBadgeOn.1(MainTabBarController.this, this.$mainTab, this.$isBadgeOn, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.MainTabBarController.setBadgeOn.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MainTabBarController.this.b.setBadgeOn(this.$mainTab, this.$isBadgeOn, this) == object1 ? object1 : L.INSTANCE;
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
        };
        return l.launch$default(this.a, null, null, mainTabBarController$setBadgeOn$10, 3, null);
    }

    public final N0 setTabBarVisible(boolean z) {
        net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabBarVisible.1 mainTabBarController$setTabBarVisible$10 = new p(z, null) {
            final boolean $isVisible;
            int label;

            {
                MainTabBarController.this = mainTabBarController0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabBarVisible.1(MainTabBarController.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return MainTabBarController.this.emit(MainTabBarController.this.c, O7.a.boxBoolean(this.$isVisible), this) == object1 ? object1 : L.INSTANCE;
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
        };
        return l.launch$default(this.a, null, null, mainTabBarController$setTabBarVisible$10, 3, null);
    }

    public final N0 setTabSelected(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabSelected.1 mainTabBarController$setTabSelected$10 = new p(mainTab0, null) {
            final MainTab $tab;
            int label;

            {
                MainTabBarController.this = mainTabBarController0;
                this.$tab = mainTab0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabSelected.1(MainTabBarController.this, this.$tab, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.MainTabBarController.setTabSelected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(MainTabBarController.this.emit(MainTabBarController.this.d, this.$tab, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.label = 2;
                return MainTabBarController.this.emit(MainTabBarController.this.c, O7.a.boxBoolean(true), this) == object1 ? object1 : L.INSTANCE;
            }
        };
        return l.launch$default(this.a, null, null, mainTabBarController$setTabSelected$10, 3, null);
    }

    public final N0 toggleOrGone(boolean z) {
        net.daum.android.cafe.v5.domain.feature.MainTabBarController.toggleOrGone.1 mainTabBarController$toggleOrGone$10 = new p(z, null) {
            final boolean $toggle;
            int label;

            {
                MainTabBarController.this = mainTabBarController0;
                this.$toggle = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.domain.feature.MainTabBarController.toggleOrGone.1(MainTabBarController.this, this.$toggle, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.domain.feature.MainTabBarController.toggleOrGone.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        boolean z = this.$toggle && !((Boolean)((i)MainTabBarController.this.c).getValue()).booleanValue();
                        this.label = 1;
                        return MainTabBarController.this.emit(MainTabBarController.this.c, O7.a.boxBoolean(z), this) == object1 ? object1 : L.INSTANCE;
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
        };
        return l.launch$default(this.a, null, null, mainTabBarController$toggleOrGone$10, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

