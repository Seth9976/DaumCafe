package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.h;
import java.time.Duration;
import java.time.OffsetDateTime;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;

public final class GetShouldShowProfileGuideUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public GetShouldShowProfileGuideUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final Object invoke(d d0) {
        net.daum.android.cafe.v5.domain.usecase.home.GetShouldShowProfileGuideUseCase.invoke.1 getShouldShowProfileGuideUseCase$invoke$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.home.GetShouldShowProfileGuideUseCase.invoke.1) {
            getShouldShowProfileGuideUseCase$invoke$10 = (net.daum.android.cafe.v5.domain.usecase.home.GetShouldShowProfileGuideUseCase.invoke.1)d0;
            int v = getShouldShowProfileGuideUseCase$invoke$10.label;
            if((v & 0x80000000) == 0) {
                getShouldShowProfileGuideUseCase$invoke$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        GetShouldShowProfileGuideUseCase.this = getShouldShowProfileGuideUseCase0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetShouldShowProfileGuideUseCase.this.invoke(this);
                    }
                };
            }
            else {
                getShouldShowProfileGuideUseCase$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            getShouldShowProfileGuideUseCase$invoke$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    GetShouldShowProfileGuideUseCase.this = getShouldShowProfileGuideUseCase0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetShouldShowProfileGuideUseCase.this.invoke(this);
                }
            };
        }
        Object object0 = getShouldShowProfileGuideUseCase$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(getShouldShowProfileGuideUseCase$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                getShouldShowProfileGuideUseCase$invoke$10.label = 1;
                object0 = ((OcafeRepositoryImpl)this.a).getProfileGuidePutOffTime(getShouldShowProfileGuideUseCase$invoke$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((OffsetDateTime)object0) == null) {
            return O7.a.boxBoolean(true);
        }
        if(Duration.between(((OffsetDateTime)object0), OffsetDateTime.now()).toDays() < 1L) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }
}

