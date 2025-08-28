package net.daum.android.cafe.v5.domain.usecase.upload.tenth;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlInfoModel;

public final class GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2 implements i {
    public final i b;

    public GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.1 getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.1) {
            getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.1)d0;
            int v = getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.this = getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.this = getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                String s = ((OcafeUploadUrlInfoModel)object0).getUrl();
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$0 = null;
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$1 = null;
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$2 = null;
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$3 = null;
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.I$0 = 0;
                getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.label = 1;
                return this.b.emit(s, getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.1 getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.acquireUrlInfo..inlined.map.1.2.1)getOtableTenthUploadFlowUseCase$acquireUrlInfo$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

