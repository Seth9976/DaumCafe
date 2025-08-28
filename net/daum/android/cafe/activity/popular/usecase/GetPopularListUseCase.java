package net.daum.android.cafe.activity.popular.usecase;

import Ia.a;
import U7.p;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;
import v7.N;

public final class GetPopularListUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final a b;

    public GetPopularListUseCase(CafeApiCoroutineConverter cafeApiCoroutineConverter0, a a0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(a0, "popularApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = a0;
    }

    public final h invoke(String s, String s1, int v) {
        N n0;
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        if(s1.length() == 0) {
            return j.flow(new p() {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.activity.popular.usecase.GetPopularListUseCase.invoke.1(d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((i)object0), ((d)object1));
                }

                public final Object invoke(i i0, d d0) {
                    return ((net.daum.android.cafe.activity.popular.usecase.GetPopularListUseCase.invoke.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    throw new IllegalStateException("categoryId is empty");
                }
            });
        }
        int v1 = c.$EnumSwitchMapping$0[PopularCategoryType.Companion.byType(s).ordinal()];
        a a0 = this.b;
        switch(v1) {
            case 1: {
                n0 = a0.loadDailyList(s1, v);
                break;
            }
            case 2: {
                n0 = a0.loadWeeklyList(s1, v);
                break;
            }
            case 3: {
                n0 = a0.loadMonthlyList(s1, v);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Gc.i i0 = new Gc.i(n0, 3);
        return BaseUseCase.toAsyncState$default(this, this.a.invoke(i0), false, 1, null);
    }
}

