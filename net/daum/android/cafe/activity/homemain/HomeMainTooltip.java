package net.daum.android.cafe.activity.homemain;

import U7.p;
import androidx.fragment.app.O;
import androidx.lifecycle.G;
import java.time.Instant;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.setting.DataStoreManager;

public final class HomeMainTooltip {
    public static final int $stable = 8;
    public final O a;

    public HomeMainTooltip(O o0) {
        A.checkNotNullParameter(o0, "activity");
        super();
        this.a = o0;
    }

    public final N0 enteredSearchMain() {
        return l.launch$default(G.getLifecycleScope(this.a), null, null, new p() {
            long J$0;
            long J$1;
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.homemain.HomeMainTooltip.enteredSearchMain.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.homemain.HomeMainTooltip.enteredSearchMain.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Instant instant1;
                long v;
                long v1;
                Object object3;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        instant1 = Instant.now();
                        this.L$0 = instant1;
                        this.label = 1;
                        object3 = DataStoreManager.INSTANCE.getLong("FIRST_SEARCH_TOOLTIP_CLICKED_TIME", 0L, this);
                        if(object3 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        instant1 = (Instant)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = object0;
                        break;
                    }
                    case 2: {
                        v1 = this.J$0;
                        instant1 = (Instant)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_37;
                    }
                    case 3: {
                        v = this.J$0;
                        instant1 = (Instant)this.L$0;
                        r.throwOnFailure(object0);
                        object2 = object0;
                        goto label_44;
                    }
                    case 4: {
                        Instant instant0 = (Instant)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                long v2 = ((Number)object3).longValue();
                if(v2 == 0L) {
                    long v3 = instant1.getEpochSecond();
                    this.L$0 = instant1;
                    this.J$0 = 0L;
                    this.label = 2;
                    if(DataStoreManager.INSTANCE.put("FIRST_SEARCH_TOOLTIP_CLICKED_TIME", v3, this) == object1) {
                        return object1;
                    }
                }
                else if(instant1.getEpochSecond() - v2 > ((long)K.ONE_WEEK_SECONDS)) {
                    return L.INSTANCE;
                }
                v1 = v2;
            label_37:
                this.L$0 = instant1;
                this.J$0 = v1;
                this.label = 3;
                object2 = DataStoreManager.INSTANCE.getLong("LAST_SEARCH_TOOLTIP_SEEN_TIME_PER_DAY", 0L, this);
                if(object2 == object1) {
                    return object1;
                }
                v = v1;
            label_44:
                long v4 = ((Number)object2).longValue();
                if(instant1.getEpochSecond() - v4 > ((long)K.ONE_DAY_SECONDS)) {
                    long v5 = instant1.getEpochSecond();
                    this.L$0 = null;
                    this.J$0 = v;
                    this.J$1 = v4;
                    this.label = 4;
                    if(DataStoreManager.INSTANCE.put("LAST_SEARCH_TOOLTIP_SEEN_TIME_PER_DAY", v5, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final O getActivity() {
        return this.a;
    }

    public final N0 showEmphasizedSearchIconIfNeeded(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "showUi");
        return l.launch$default(G.getLifecycleScope(this.a), null, null, new p(null) {
            final Runnable $showUi;
            long J$0;
            Object L$0;
            int label;

            {
                this.$showUi = runnable0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.homemain.HomeMainTooltip.showEmphasizedSearchIconIfNeeded.1(this.$showUi, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.homemain.HomeMainTooltip.showEmphasizedSearchIconIfNeeded.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Instant instant1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = DataStoreManager.INSTANCE.getLong("FIRST_SEARCH_TOOLTIP_CLICKED_TIME", 0L, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_9;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_9:
                        long v = ((Number)object0).longValue();
                        Instant instant0 = Instant.now();
                        if(v == 0L) {
                            this.$showUi.run();
                        }
                        else if(instant0.getEpochSecond() - v > ((long)K.ONE_WEEK_SECONDS)) {
                            return L.INSTANCE;
                        }
                        this.L$0 = instant0;
                        this.J$0 = v;
                        this.label = 2;
                        Object object2 = DataStoreManager.INSTANCE.getLong("LAST_SEARCH_TOOLTIP_SEEN_TIME_PER_DAY", 0L, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        instant1 = instant0;
                        object0 = object2;
                        break;
                    }
                    case 2: {
                        instant1 = (Instant)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(instant1.getEpochSecond() - ((Number)object0).longValue() > ((long)K.ONE_DAY_SECONDS)) {
                    this.$showUi.run();
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

