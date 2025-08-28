package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.data.repository.N;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.MovieInfoExtractNotComplete;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

public final class GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2 implements i {
    public final i b;
    public final GetOtableUploadPostVideoFlowUseCase c;

    public GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2(i i0, GetOtableUploadPostVideoFlowUseCase getOtableUploadPostVideoFlowUseCase0) {
        this.b = i0;
        this.c = getOtableUploadPostVideoFlowUseCase0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        CafeAsyncState cafeAsyncState4;
        CafeAsyncState cafeAsyncState3;
        i i6;
        int v7;
        i i5;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16;
        OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel2;
        Object object6;
        Object object5;
        int v4;
        int v3;
        Object object4;
        OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0;
        Object object3;
        int v2;
        int v1;
        CafeAsyncState cafeAsyncState0;
        i i2;
        i i1;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1) {
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)d0;
            int v = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    int I$2;
                    int I$3;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    int label;
                    Object result;

                    {
                        GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                int label;
                Object result;

                {
                    GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
                i1 = this.b;
                i2 = i1;
                cafeAsyncState0 = null;
                v1 = 0;
                v2 = 0;
                object3 = object0;
                ocafeVideoUploadUrlInfoModel0 = (OcafeVideoUploadUrlInfoModel)object0;
                object4 = object3;
                v3 = 0;
                break;
            }
            case 1: {
                v4 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2;
                int v5 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1;
                int v6 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$14 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$9;
                h h0 = (h)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8;
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7;
                OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel1 = (OcafeVideoUploadUrlInfoModel)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6;
                d d1 = (d)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5;
                i i3 = (i)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4;
                i i4 = (i)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                object5 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$15 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                object6 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0;
                r.throwOnFailure(object1);
                ocafeVideoUploadUrlInfoModel2 = ocafeVideoUploadUrlInfoModel1;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$15;
                v1 = v6;
                i5 = i4;
                v7 = v5;
                i6 = i3;
                goto label_107;
            }
            case 2: {
                int v8 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2;
                int v9 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1;
                int v10 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0;
                OcafeErrorCode ocafeErrorCode0 = (OcafeErrorCode)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8;
                CafeAsyncState cafeAsyncState2 = (CafeAsyncState)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7;
                OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel3 = (OcafeVideoUploadUrlInfoModel)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6;
                d d2 = (d)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5;
                i i7 = (i)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4;
                i i8 = (i)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                Object object7 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$17 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                Object object8 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0;
                r.throwOnFailure(object1);
                object4 = object8;
                i1 = i8;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$17;
                v3 = v8;
                ocafeVideoUploadUrlInfoModel0 = ocafeVideoUploadUrlInfoModel3;
                v2 = v9;
                i2 = i7;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                object3 = object7;
                v1 = v10;
                cafeAsyncState0 = cafeAsyncState2;
                break;
            }
            case 3: {
                i i0 = (i)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(v3 < 60) {
            h h1 = ((N)this.c.getRepository()).getMovieInfo(ocafeVideoUploadUrlInfoModel0.getVid());
            h h2 = BaseUseCase.toAsyncState$default(this.c, h1, false, 1, null);
            GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete.lambda.1..inlined.firstState.1 getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$lambda$1$$inlined$firstState$10 = new GetOtableUploadPostVideoFlowUseCase.awaitEncodeComplete.lambda.1..inlined.firstState.1(null);
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$0 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$1 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$2 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$3 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$4 = i2;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$5 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$6 = ocafeVideoUploadUrlInfoModel0;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$7 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$8 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$9 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$0 = v1;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$1 = v2;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$2 = v3;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$3 = 0;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.label = 1;
            Object object9 = j.first(h2, getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$lambda$1$$inlined$firstState$10, getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12);
            if(object9 == object2) {
                return object2;
            }
            object5 = object3;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
            i6 = i2;
            v7 = v2;
            object6 = object4;
            object1 = object9;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13;
            i5 = i1;
            ocafeVideoUploadUrlInfoModel2 = ocafeVideoUploadUrlInfoModel0;
            v4 = v3;
        label_107:
            if(((CafeAsyncState)object1) == null) {
                A.throwUninitializedPropertyAccessException("result");
                cafeAsyncState3 = null;
            }
            else {
                cafeAsyncState3 = (CafeAsyncState)object1;
            }
            if(CafeAsyncStateKt.isSuccess(cafeAsyncState3)) {
                i2 = i6;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                cafeAsyncState0 = (CafeAsyncState)object1;
                break;
            }
            OcafeError ocafeError0 = ((Error)(((CafeAsyncState)object1))).getError();
            Api ocafeError$Api0 = ocafeError0 instanceof Api ? ((Api)ocafeError0) : null;
            if(!((ocafeError$Api0 == null ? null : ocafeError$Api0.getErrorCode()) instanceof MovieInfoExtractNotComplete)) {
                i2 = i6;
                getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                cafeAsyncState0 = (CafeAsyncState)object1;
                break;
            }
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4 = i6;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6 = ocafeVideoUploadUrlInfoModel2;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7 = (CafeAsyncState)object1;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$9 = null;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0 = v1;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1 = v7;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2 = v4 + 1;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label = 2;
            if(DelayKt.delay(1000L, getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10) == object2) {
                return object2;
            }
            v3 = v4 + 1;
            ocafeVideoUploadUrlInfoModel0 = ocafeVideoUploadUrlInfoModel2;
            i1 = i5;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16;
            cafeAsyncState0 = (CafeAsyncState)object1;
            object4 = object6;
            v2 = v7;
            i2 = i6;
            getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
            object3 = object5;
        }
        if(cafeAsyncState0 == null) {
            A.throwUninitializedPropertyAccessException("result");
            cafeAsyncState4 = null;
        }
        else {
            cafeAsyncState4 = cafeAsyncState0;
        }
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$0 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$1 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$2 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$3 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$4 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$5 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$6 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$7 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$8 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$9 = null;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$0 = v1;
        getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.label = 3;
        return i2.emit(cafeAsyncState4, getOtableUploadPostVideoFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12) == object2 ? object2 : L.INSTANCE;
    }
}

