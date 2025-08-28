package net.daum.android.cafe.activity.cafe.home.base;

import C9.g;
import D9.q;
import U7.p;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.repository.a;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;
import p9.b;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000E\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 J\u000E\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u0018J\u000E\u0010$\u001A\u00020\"2\u0006\u0010$\u001A\u00020%J\u0010\u0010&\u001A\u00020\"2\u0006\u0010\'\u001A\u00020(H\u0002J\u0006\u0010)\u001A\u00020\"J.\u0010*\u001A\u00020\"2&\u0010+\u001A\"\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010-0,j\u0010\u0012\u0004\u0012\u00020(\u0012\u0006\u0012\u0004\u0018\u00010-`.J\u000E\u0010/\u001A\u00020\u001E2\u0006\u00100\u001A\u00020(R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0017\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u001B0\u0013¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0016¨\u00061"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "visitLogRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "<init>", "(Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;)V", "getVisitLogRepository", "()Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "blockMemberRepository", "Lnet/daum/android/cafe/repository/BlockMemberRepository;", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/cafe/home/composable/CafeHomeBottomTabBarState;", "getBottomTabBarState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "viewPagerEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "getViewPagerEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "cafeHomeEvent", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeEventType;", "getCafeHomeEvent", "blockMemberEvent", "Lnet/daum/android/cafe/activity/cafe/home/base/BlockMemberEvent;", "getBlockMemberEvent", "setBottomTabBarType", "Lkotlinx/coroutines/Job;", "isGuest", "", "setEvent", "", "eventType", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "onUnblockSuccess", "userId", "", "onReselectTab", "updateBlockMap", "blockMapForUpdate", "Ljava/util/HashMap;", "Lnet/daum/android/cafe/model/block/Block;", "Lkotlin/collections/HashMap;", "visitHome", "grpid", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeHomeViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final V r;
    public final a s;
    public final t t;
    public final r u;
    public final r v;
    public final r w;

    public CafeHomeViewModel(V v0) {
        A.checkNotNullParameter(v0, "visitLogRepository");
        super(null, 1, null);
        this.r = v0;
        this.s = new a();
        b b0 = new b(false, false, false, 7, null);
        this.t = CafeFlow.Companion.stateFlow(b0);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final r getBlockMemberEvent() {
        return this.w;
    }

    public final t getBottomTabBarState() {
        return this.t;
    }

    public final r getCafeHomeEvent() {
        return this.v;
    }

    public final r getViewPagerEvent() {
        return this.u;
    }

    public final V getVisitLogRepository() {
        return this.r;
    }

    public final void onReselectTab() {
        this.tryEmit(this.u, ViewPagerEvent.TabReselected);
    }

    public final N0 setBottomTabBarType(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $isGuest;
            int label;

            {
                CafeHomeViewModel.this = cafeHomeViewModel0;
                this.$isGuest = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel.setBottomTabBarType.1(CafeHomeViewModel.this, this.$isGuest, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel.setBottomTabBarType.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        b b0 = b.copy$default(((b)((i)CafeHomeViewModel.this.getBottomTabBarState()).getValue()), false, this.$isGuest, false, 5, null);
                        this.label = 1;
                        return CafeHomeViewModel.this.emit(CafeHomeViewModel.this.getBottomTabBarState(), b0, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setEvent(CafeHomeEventType cafeHomeEventType0) {
        A.checkNotNullParameter(cafeHomeEventType0, "eventType");
        this.tryEmit(this.v, cafeHomeEventType0);
    }

    public final void unblock(Unblock unblock0) {
        A.checkNotNullParameter(unblock0, "unblock");
        q q0 = new q(16, this, unblock0);
        g g0 = new g(this, 15);
        this.s.remove(unblock0.getGrpId(), unblock0.getBlockId(), q0, g0);
    }

    public final void updateBlockMap(HashMap hashMap0) {
        A.checkNotNullParameter(hashMap0, "blockMapForUpdate");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(map$Entry0.getValue() != null) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object1: linkedHashMap0.entrySet()) {
            Object object2 = ((Map.Entry)object1).getKey();
            Object object3 = ((Map.Entry)object1).getValue();
            A.checkNotNull(object3);
            linkedHashMap1.put(object2, ((Block)object3));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for(Object object4: hashMap0.entrySet()) {
            Map.Entry map$Entry1 = (Map.Entry)object4;
            if(map$Entry1.getValue() == null) {
                linkedHashMap2.put(map$Entry1.getKey(), map$Entry1.getValue());
            }
        }
        net.daum.android.cafe.activity.cafe.home.base.b b0 = new net.daum.android.cafe.activity.cafe.home.base.b(linkedHashMap1, linkedHashMap2.keySet());
        this.tryEmit(this.w, b0);
    }

    public final N0 visitHome(String s) {
        A.checkNotNullParameter(s, "grpid");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $grpid;
            int label;

            {
                CafeHomeViewModel.this = cafeHomeViewModel0;
                this.$grpid = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel.visitHome.1(CafeHomeViewModel.this, this.$grpid, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel.visitHome.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return ((VisitLogRepositoryImpl)CafeHomeViewModel.this.getVisitLogRepository()).visitCafeHome(this.$grpid, this) == object1 ? object1 : L.INSTANCE;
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

