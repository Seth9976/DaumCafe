package net.daum.android.cafe.v5.domain.usecase.upload.tenth;

import Dc.k;
import Dc.m;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.v5.data.repository.N;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Progress;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableAttach;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows;

public final class GetOtableTenthUploadFlowUseCase extends BaseUseCase implements UploadFileFlows {
    public static final int $stable = 8;
    public final k a;

    public GetOtableTenthUploadFlowUseCase(k k0) {
        A.checkNotNullParameter(k0, "repository");
        super();
        this.a = k0;
    }

    public static final h access$acquireUrlInfo(GetOtableTenthUploadFlowUseCase getOtableTenthUploadFlowUseCase0, TableAttach ocafeUploadUrlTypeModel$TableAttach0) {
        getOtableTenthUploadFlowUseCase0.getClass();
        long v = ocafeUploadUrlTypeModel$TableAttach0.getTableId();
        return new c(((N)getOtableTenthUploadFlowUseCase0.a).getUploadUrlForTableAttach(v));
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h asFileTenth2UploadResult(h h0, UploadInfoModel uploadInfoModel0) {
        return UploadFileFlows.super.asFileTenth2UploadResult(h0, uploadInfoModel0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h asFileUploadResult(h h0, Video uploadInfoModel$Video0) {
        return UploadFileFlows.super.asFileUploadResult(h0, uploadInfoModel$Video0);
    }

    public final k getRepository() {
        return this.a;
    }

    public final h invoke(UploadInfoModel uploadInfoModel0, TableAttach ocafeUploadUrlTypeModel$TableAttach0) {
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        A.checkNotNullParameter(ocafeUploadUrlTypeModel$TableAttach0, "uploadUrlType");
        return j.flowOn(j.callbackFlow(new p(ocafeUploadUrlTypeModel$TableAttach0, uploadInfoModel0, null) {
            final UploadInfoModel $uploadFile;
            final TableAttach $uploadUrlType;
            private Object L$0;
            int label;

            {
                GetOtableTenthUploadFlowUseCase.this = getOtableTenthUploadFlowUseCase0;
                this.$uploadUrlType = ocafeUploadUrlTypeModel$TableAttach0;
                this.$uploadFile = uploadInfoModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.invoke.1(GetOtableTenthUploadFlowUseCase.this, this.$uploadUrlType, this.$uploadFile, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.invoke.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0 = (y)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = GetOtableTenthUploadFlowUseCase.access$acquireUrlInfo(GetOtableTenthUploadFlowUseCase.this, this.$uploadUrlType);
                        b b0 = new b(y0, this.$uploadFile, 1);
                        h h1 = GetOtableTenthUploadFlowUseCase.this.uploadImage(h0, GetOtableTenthUploadFlowUseCase.this.getRepository(), this.$uploadFile, b0);
                        h h2 = GetOtableTenthUploadFlowUseCase.this.asFileTenth2UploadResult(h1, this.$uploadFile);
                        h h3 = GetOtableTenthUploadFlowUseCase.this.onErrorReturn(h2, this.$uploadFile);
                        this.L$0 = y0;
                        this.label = 1;
                        if(GetOtableTenthUploadFlowUseCase.this.sendResult(h3, y0, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return ProduceKt.awaitClose$default(y0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(y y0, UploadInfoModel uploadInfoModel0, int v) {
                y0.trySend-JP2dKIU(new Progress(uploadInfoModel0.getItemIndex(), v));
                return L.INSTANCE;
            }
        }), j0.getIO());
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h onErrorReturn(h h0, UploadInfoModel uploadInfoModel0) {
        return UploadFileFlows.super.onErrorReturn(h0, uploadInfoModel0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public Object sendResult(h h0, y y0, d d0) {
        return UploadFileFlows.super.sendResult(h0, y0, d0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h uploadAndRequestEncoding(h h0, m m0, Video uploadInfoModel$Video0, l l0) {
        return UploadFileFlows.super.uploadAndRequestEncoding(h0, m0, uploadInfoModel$Video0, l0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h uploadImage(h h0, Dc.l l0, UploadInfoModel uploadInfoModel0, l l1) {
        return UploadFileFlows.super.uploadImage(h0, l0, uploadInfoModel0, l1);
    }
}

