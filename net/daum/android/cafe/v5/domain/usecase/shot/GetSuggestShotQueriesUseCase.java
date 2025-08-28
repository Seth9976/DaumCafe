package net.daum.android.cafe.v5.domain.usecase.shot;

import Dc.j;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class GetSuggestShotQueriesUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final j a;

    public GetSuggestShotQueriesUseCase(j j0) {
        A.checkNotNullParameter(j0, "repository");
        super();
        this.a = j0;
    }

    public final j getRepository() {
        return this.a;
    }

    public final Object invoke(String s, d d0) {
        net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase.invoke.1 getSuggestShotQueriesUseCase$invoke$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase.invoke.1) {
            getSuggestShotQueriesUseCase$invoke$10 = (net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase.invoke.1)d0;
            int v = getSuggestShotQueriesUseCase$invoke$10.label;
            if((v & 0x80000000) == 0) {
                getSuggestShotQueriesUseCase$invoke$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        GetSuggestShotQueriesUseCase.this = getSuggestShotQueriesUseCase0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetSuggestShotQueriesUseCase.this.invoke(null, this);
                    }
                };
            }
            else {
                getSuggestShotQueriesUseCase$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            getSuggestShotQueriesUseCase$invoke$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    GetSuggestShotQueriesUseCase.this = getSuggestShotQueriesUseCase0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetSuggestShotQueriesUseCase.this.invoke(null, this);
                }
            };
        }
        Object object0 = getSuggestShotQueriesUseCase$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(getSuggestShotQueriesUseCase$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                getSuggestShotQueriesUseCase$invoke$10.L$0 = null;
                getSuggestShotQueriesUseCase$invoke$10.L$1 = this;
                getSuggestShotQueriesUseCase$invoke$10.label = 1;
                object0 = ((OcafeSearchShotRepositoryImpl)this.a).getShotSuggestResult(s, getSuggestShotQueriesUseCase$invoke$10);
                return object0 == object1 ? object1 : BaseUseCase.toAsyncState$default(this, ((h)object0), false, 1, null);
            }
            case 1: {
                BaseUseCase baseUseCase0 = (BaseUseCase)getSuggestShotQueriesUseCase$invoke$10.L$1;
                String s1 = (String)getSuggestShotQueriesUseCase$invoke$10.L$0;
                r.throwOnFailure(object0);
                return BaseUseCase.toAsyncState$default(baseUseCase0, ((h)object0), false, 1, null);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

