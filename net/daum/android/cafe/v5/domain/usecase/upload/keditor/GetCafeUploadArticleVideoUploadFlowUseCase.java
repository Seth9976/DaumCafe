package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import Dc.d;
import Dc.m;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.v5.data.repository.v;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Progress;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows;

public final class GetCafeUploadArticleVideoUploadFlowUseCase extends BaseUseCase implements UploadFileFlows {
    public static final int $stable = 8;
    public final d a;

    public GetCafeUploadArticleVideoUploadFlowUseCase(d d0) {
        A.checkNotNullParameter(d0, "repository");
        super();
        this.a = d0;
    }

    public static final h access$acquireUrlInfo(GetCafeUploadArticleVideoUploadFlowUseCase getCafeUploadArticleVideoUploadFlowUseCase0, String s) {
        return new b(((v)getCafeUploadArticleVideoUploadFlowUseCase0.a).getUploadUrlForVideo(s));
    }

    public static final h access$awaitEncodeComplete(GetCafeUploadArticleVideoUploadFlowUseCase getCafeUploadArticleVideoUploadFlowUseCase0, h h0) {
        getCafeUploadArticleVideoUploadFlowUseCase0.getClass();
        return new c(h0, getCafeUploadArticleVideoUploadFlowUseCase0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h asFileTenth2UploadResult(h h0, UploadInfoModel uploadInfoModel0) {
        return UploadFileFlows.super.asFileTenth2UploadResult(h0, uploadInfoModel0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows
    public h asFileUploadResult(h h0, Video uploadInfoModel$Video0) {
        return UploadFileFlows.super.asFileUploadResult(h0, uploadInfoModel$Video0);
    }

    public final d getRepository() {
        return this.a;
    }

    public final h invoke(String s, Video uploadInfoModel$Video0) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(uploadInfoModel$Video0, "uploadVideo");
        return j.flowOn(j.callbackFlow(new p(s, uploadInfoModel$Video0, null) {
            final String $grpCode;
            final Video $uploadVideo;
            private Object L$0;
            int label;

            {
                GetCafeUploadArticleVideoUploadFlowUseCase.this = getCafeUploadArticleVideoUploadFlowUseCase0;
                this.$grpCode = s;
                this.$uploadVideo = uploadInfoModel$Video0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.invoke.1(GetCafeUploadArticleVideoUploadFlowUseCase.this, this.$grpCode, this.$uploadVideo, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(y y0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.invoke.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0 = (y)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        h h0 = GetCafeUploadArticleVideoUploadFlowUseCase.access$acquireUrlInfo(GetCafeUploadArticleVideoUploadFlowUseCase.this, this.$grpCode);
                        net.daum.android.cafe.v5.domain.usecase.upload.keditor.d d0 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.d(y0, this.$uploadVideo, 0);
                        h h1 = GetCafeUploadArticleVideoUploadFlowUseCase.this.uploadAndRequestEncoding(h0, GetCafeUploadArticleVideoUploadFlowUseCase.this.getRepository(), this.$uploadVideo, d0);
                        h h2 = GetCafeUploadArticleVideoUploadFlowUseCase.access$awaitEncodeComplete(GetCafeUploadArticleVideoUploadFlowUseCase.this, h1);
                        h h3 = GetCafeUploadArticleVideoUploadFlowUseCase.this.asFileUploadResult(h2, this.$uploadVideo);
                        h h4 = GetCafeUploadArticleVideoUploadFlowUseCase.this.onErrorReturn(h3, this.$uploadVideo);
                        this.L$0 = y0;
                        this.label = 1;
                        if(GetCafeUploadArticleVideoUploadFlowUseCase.this.sendResult(h4, y0, this) == object1) {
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
    public Object sendResult(h h0, y y0, kotlin.coroutines.d d0) {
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

