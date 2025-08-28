package net.daum.android.cafe.v5.domain.feature;

import U7.a;
import U7.q;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.internal.CombineKt;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class MainTabFeature.isBadgesOnFlow..inlined.combine.1 implements h {
    public final h[] b;

    public MainTabFeature.isBadgesOnFlow..inlined.combine.1(h[] arr_h) {
        this.b = arr_h;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        net.daum.android.cafe.v5.domain.feature.MainTabFeature.isBadgesOnFlow..inlined.combine.1.2 mainTabFeature$isBadgesOnFlow$$inlined$combine$1$20 = new a() {
            final h[] $flowArray;

            {
                this.$flowArray = arr_h;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Object[] invoke() {
                return new Boolean[this.$flowArray.length];
            }
        };
        net.daum.android.cafe.v5.domain.feature.MainTabFeature.isBadgesOnFlow..inlined.combine.1.3 mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30 = new q() {
            private Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, d d0) {
                net.daum.android.cafe.v5.domain.feature.MainTabFeature.isBadgesOnFlow..inlined.combine.1.3 mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30 = new net.daum.android.cafe.v5.domain.feature.MainTabFeature.isBadgesOnFlow..inlined.combine.1.3(d0);
                mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30.L$0 = i0;
                mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30.L$1 = arr_object;
                return mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        Object[] arr_object = (Object[])this.L$1;
                        ArrayList arrayList0 = new ArrayList(((Boolean[])arr_object).length);
                        int v = 0;
                        for(int v1 = 0; v < ((Boolean[])arr_object).length; ++v1) {
                            boolean z = ((Boolean[])arr_object)[v].booleanValue();
                            arrayList0.add(new Ad.h(MainTab.Companion.get(v1), z));
                            ++v;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return i0.emit(arrayList0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        Object[] arr_object1 = (Object[])this.L$1;
                        i i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = CombineKt.combineInternal(i0, this.b, mainTabFeature$isBadgesOnFlow$$inlined$combine$1$20, mainTabFeature$isBadgesOnFlow$$inlined$combine$1$30, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

