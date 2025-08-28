package net.daum.android.cafe.activity.popular.view.popularpageselect;

import Ga.d;
import Ga.e;
import Ha.b;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\u0010\u001A\u00020\u00152\u0006\u0010\u0010\u001A\u00020\u0012R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "eventFeature", "Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;", "stateHolder", "Lnet/daum/android/cafe/activity/popular/repository/PopularStateHolder;", "<init>", "(Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;Lnet/daum/android/cafe/activity/popular/repository/PopularStateHolder;)V", "pages", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelect;", "getPages", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "event", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/activity/popular/event/PopularEvent;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/Job;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularPageSelectViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final e r;
    public final t s;
    public final f t;

    public PopularPageSelectViewModel(e e0, b b0) {
        A.checkNotNullParameter(e0, "eventFeature");
        A.checkNotNullParameter(b0, "stateHolder");
        super(null, 1, null);
        this.r = e0;
        this.s = b0.getPages();
        this.t = new f(e0.getEventBus().getEvents());
    }

    public final N0 event(d d0) {
        A.checkNotNullParameter(d0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(d0, null) {
            final d $event;
            int label;

            {
                PopularPageSelectViewModel.this = popularPageSelectViewModel0;
                this.$event = d0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectViewModel.event.1(PopularPageSelectViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectViewModel.event.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return PopularPageSelectViewModel.this.r.produceEvent(this.$event, this) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }

    public final h getEvent() {
        return this.t;
    }

    public final t getPages() {
        return this.s;
    }
}

