package net.daum.android.cafe.v5.domain.feature;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@d(c = "net.daum.android.cafe.v5.domain.feature.MainTabBarController$observeSelectedTab$1", f = "MainTabBarController.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MainTabBarController.observeSelectedTab.1 extends SuspendLambda implements p {
    int label;

    public MainTabBarController.observeSelectedTab.1(MainTabBarController mainTabBarController0, kotlin.coroutines.d d0) {
        MainTabBarController.this = mainTabBarController0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new MainTabBarController.observeSelectedTab.1(MainTabBarController.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((MainTabBarController.observeSelectedTab.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.domain.feature.MainTabBarController.observeSelectedTab.1.1 mainTabBarController$observeSelectedTab$1$10 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        MainTabBarController.this = mainTabBarController0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.domain.feature.MainTabBarController.observeSelectedTab.1.1(MainTabBarController.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((MainTab)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(MainTab mainTab0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.domain.feature.MainTabBarController.observeSelectedTab.1.1)this.create(mainTab0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        MainTab mainTab0 = (MainTab)this.L$0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(mainTab0 != MainTab.HOME && mainTab0 != MainTab.MY_FEED) {
                                    this.L$0 = null;
                                    this.label = 1;
                                    if(MainTabBarController.access$getMainTabFeature$p(MainTabBarController.this).setBadgeOn(mainTab0, false, this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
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
                };
                this.label = 1;
                return j.collectLatest(MainTabBarController.access$getSelectedTabFlow$p(MainTabBarController.this), mainTabBarController$observeSelectedTab$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

