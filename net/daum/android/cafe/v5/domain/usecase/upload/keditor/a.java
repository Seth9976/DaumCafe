package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import Dc.d;
import Dc.m;
import U7.l;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetCafeTenthUploadFlowUseCase;

public final class a extends BaseUseCase implements UploadFileFlows {
    public static final int $stable;
    public final d a;
    public final GetCafeTenthUploadFlowUseCase b;
    public final GetCafeUploadArticleVideoUploadFlowUseCase c;

    public a(d d0, GetCafeTenthUploadFlowUseCase getCafeTenthUploadFlowUseCase0, GetCafeUploadArticleVideoUploadFlowUseCase getCafeUploadArticleVideoUploadFlowUseCase0) {
        A.checkNotNullParameter(d0, "repository");
        A.checkNotNullParameter(getCafeTenthUploadFlowUseCase0, "getTenthUploadFlowUseCase");
        A.checkNotNullParameter(getCafeUploadArticleVideoUploadFlowUseCase0, "getVideoUploadFlowUseCase");
        super();
        this.a = d0;
        this.b = getCafeTenthUploadFlowUseCase0;
        this.c = getCafeUploadArticleVideoUploadFlowUseCase0;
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

    public final h invoke(String s, UploadInfoModel uploadInfoModel0) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        return uploadInfoModel0 instanceof Video ? this.c.invoke(s, ((Video)uploadInfoModel0)) : this.b.invoke(s, uploadInfoModel0);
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

