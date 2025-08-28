package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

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
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Progress;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows;

public final class GetOtableUploadPostVideoFlowUseCase extends BaseUseCase implements UploadFileFlows {
    public static final int $stable = 8;
    public final k a;

    public GetOtableUploadPostVideoFlowUseCase(k k0) {
        A.checkNotNullParameter(k0, "repository");
        super();
        this.a = k0;
    }

    public static final h access$acquireUrlInfo(GetOtableUploadPostVideoFlowUseCase getOtableUploadPostVideoFlowUseCase0) {
        return new f(k.getUploadUrlForVideo$default(getOtableUploadPostVideoFlowUseCase0.a, 0, 1, null));
    }

    public static final h access$awaitEncodeComplete(GetOtableUploadPostVideoFlowUseCase getOtableUploadPostVideoFlowUseCase0, h h0) {
        getOtableUploadPostVideoFlowUseCase0.getClass();
        return new g(h0, getOtableUploadPostVideoFlowUseCase0);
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

    public final h invoke(Video uploadInfoModel$Video0) {
        A.checkNotNullParameter(uploadInfoModel$Video0, "uploadVideo");
        return j.flowOn(j.callbackFlow(new p(uploadInfoModel$Video0, null) {
            final Video $uploadVideo;
            private Object L$0;
            int label;

            {
                GetOtableUploadPostVideoFlowUseCase.this = getOtableUploadPostVideoFlowUseCase0;
                this.$uploadVideo = uploadInfoModel$Video0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.invoke.1(GetOtableUploadPostVideoFlowUseCase.this, this.$uploadVideo, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.invoke.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0 = (y)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = GetOtableUploadPostVideoFlowUseCase.access$acquireUrlInfo(GetOtableUploadPostVideoFlowUseCase.this);
                        net.daum.android.cafe.v5.domain.usecase.upload.keditor.d d0 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.d(y0, this.$uploadVideo, 1);
                        h h1 = GetOtableUploadPostVideoFlowUseCase.this.uploadAndRequestEncoding(h0, GetOtableUploadPostVideoFlowUseCase.this.getRepository(), this.$uploadVideo, d0);
                        h h2 = GetOtableUploadPostVideoFlowUseCase.access$awaitEncodeComplete(GetOtableUploadPostVideoFlowUseCase.this, h1);
                        h h3 = GetOtableUploadPostVideoFlowUseCase.this.asFileUploadResult(h2, this.$uploadVideo);
                        h h4 = GetOtableUploadPostVideoFlowUseCase.this.onErrorReturn(h3, this.$uploadVideo);
                        this.L$0 = y0;
                        this.label = 1;
                        if(GetOtableUploadPostVideoFlowUseCase.this.sendResult(h4, y0, this) == object1) {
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

            private static final L invokeSuspend$lambda$0(y y0, Video uploadInfoModel$Video0, int v) {
                y0.trySend-JP2dKIU(new Progress(uploadInfoModel$Video0.getItemIndex(), v));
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

