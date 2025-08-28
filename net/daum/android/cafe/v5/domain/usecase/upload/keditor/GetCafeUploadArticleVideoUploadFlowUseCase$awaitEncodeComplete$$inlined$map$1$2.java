package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.M;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.data.repository.v;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.OldCafeError;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;

public final class GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2 implements i {
    public final i b;
    public final GetCafeUploadArticleVideoUploadFlowUseCase c;

    public GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2(i i0, GetCafeUploadArticleVideoUploadFlowUseCase getCafeUploadArticleVideoUploadFlowUseCase0) {
        this.b = i0;
        this.c = getCafeUploadArticleVideoUploadFlowUseCase0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        CafeAsyncState cafeAsyncState4;
        CafeAsyncState cafeAsyncState3;
        OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel2;
        i i6;
        int v7;
        i i5;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16;
        Object object7;
        Object object6;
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
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1) {
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)d0;
            int v = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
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
                        GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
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
                    GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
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
                v4 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2;
                int v5 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1;
                int v6 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$14 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$9;
                h h0 = (h)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8;
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7;
                OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel1 = (OcafeVideoUploadUrlInfoModel)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6;
                d d1 = (d)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5;
                i i3 = (i)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4;
                i i4 = (i)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                Object object5 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$15 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                object6 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0;
                r.throwOnFailure(object1);
                object7 = object5;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$15;
                v1 = v6;
                i5 = i4;
                v7 = v5;
                i6 = i3;
                ocafeVideoUploadUrlInfoModel2 = ocafeVideoUploadUrlInfoModel1;
                goto label_108;
            }
            case 2: {
                int v8 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2;
                int v9 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1;
                int v10 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0;
                OcafeErrorCode ocafeErrorCode0 = (OcafeErrorCode)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8;
                CafeAsyncState cafeAsyncState2 = (CafeAsyncState)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7;
                OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel3 = (OcafeVideoUploadUrlInfoModel)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6;
                d d2 = (d)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5;
                i i7 = (i)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4;
                i i8 = (i)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                Object object8 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$17 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                Object object9 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0;
                r.throwOnFailure(object1);
                object4 = object9;
                i1 = i8;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$17;
                v3 = v8;
                ocafeVideoUploadUrlInfoModel0 = ocafeVideoUploadUrlInfoModel3;
                v2 = v9;
                i2 = i7;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                object3 = object8;
                v1 = v10;
                cafeAsyncState0 = cafeAsyncState2;
                break;
            }
            case 3: {
                i i0 = (i)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete..inlined.map.1.2.1)getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(v3 < 60) {
            h h1 = ((v)this.c.getRepository()).getMovieInfo(ocafeVideoUploadUrlInfoModel0.getVid());
            h h2 = BaseUseCase.toAsyncState$default(this.c, h1, false, 1, null);
            GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete.lambda.1..inlined.firstState.1 getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$lambda$1$$inlined$firstState$10 = new GetCafeUploadArticleVideoUploadFlowUseCase.awaitEncodeComplete.lambda.1..inlined.firstState.1(null);
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$0 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$1 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$2 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$3 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$4 = i2;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$5 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$6 = ocafeVideoUploadUrlInfoModel0;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$7 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$8 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$9 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$0 = v1;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$1 = v2;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$2 = v3;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$3 = 0;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.label = 1;
            Object object10 = j.first(h2, getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$lambda$1$$inlined$firstState$10, getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12);
            if(object10 == object2) {
                return object2;
            }
            object1 = object10;
            object7 = object3;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12;
            i6 = i2;
            v7 = v2;
            object6 = object4;
            ocafeVideoUploadUrlInfoModel2 = ocafeVideoUploadUrlInfoModel0;
            v4 = v3;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13;
            i5 = i1;
        label_108:
            if(((CafeAsyncState)object1) == null) {
                A.throwUninitializedPropertyAccessException("result");
                cafeAsyncState3 = null;
            }
            else {
                cafeAsyncState3 = (CafeAsyncState)object1;
            }
            if(CafeAsyncStateKt.isSuccess(cafeAsyncState3)) {
                cafeAsyncState0 = (CafeAsyncState)object1;
                i2 = i6;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                break;
            }
            OcafeError ocafeError0 = ((Error)(((CafeAsyncState)object1))).getError();
            Api ocafeError$Api0 = ocafeError0 instanceof Api ? ((Api)ocafeError0) : null;
            OcafeErrorCode ocafeErrorCode1 = ocafeError$Api0 == null ? null : ocafeError$Api0.getErrorCode();
            if(!(ocafeErrorCode1 instanceof OldCafeError)) {
                cafeAsyncState0 = (CafeAsyncState)object1;
                i2 = i6;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                break;
            }
            Throwable throwable0 = ((OldCafeError)ocafeErrorCode1).getCause();
            if(!(throwable0 instanceof NestedCafeException)) {
                cafeAsyncState0 = (CafeAsyncState)object1;
                i2 = i6;
                getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
                break;
            }
            String s = ((NestedCafeException)throwable0).getInternalResultCode();
            A.checkNotNullExpressionValue(s, "getInternalResultCode(...)");
            Integer integer0 = M.toIntOrNull(s);
            if((integer0 == null ? 0 : ((int)integer0)) == 60091) {
                ++v4;
            }
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$0 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$1 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$2 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$3 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$4 = i6;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$5 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$6 = ocafeVideoUploadUrlInfoModel2;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$7 = (CafeAsyncState)object1;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$8 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.L$9 = null;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$0 = v1;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$1 = v7;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.I$2 = v4;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10.label = 2;
            if(DelayKt.delay(1000L, getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10) == object2) {
                return object2;
            }
            v3 = v4;
            i1 = i5;
            ocafeVideoUploadUrlInfoModel0 = ocafeVideoUploadUrlInfoModel2;
            cafeAsyncState0 = (CafeAsyncState)object1;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$13 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$16;
            object4 = object6;
            v2 = v7;
            i2 = i6;
            getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12 = getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$10;
            object3 = object7;
        }
        if(cafeAsyncState0 == null) {
            A.throwUninitializedPropertyAccessException("result");
            cafeAsyncState4 = null;
        }
        else {
            cafeAsyncState4 = cafeAsyncState0;
        }
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$0 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$1 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$2 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$3 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$4 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$5 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$6 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$7 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$8 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.L$9 = null;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.I$0 = v1;
        getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12.label = 3;
        return i2.emit(cafeAsyncState4, getCafeUploadArticleVideoUploadFlowUseCase$awaitEncodeComplete$$inlined$map$1$2$12) == object2 ? object2 : L.INSTANCE;
    }
}

