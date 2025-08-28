package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import Dc.k;
import Dc.m;
import U7.l;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableAttach;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase;

public final class e extends BaseUseCase implements UploadFileFlows {
    public static final int $stable;
    public final k a;
    public final GetOtableTenthUploadFlowUseCase b;
    public final GetOtableUploadPostVideoFlowUseCase c;

    public e(k k0, GetOtableTenthUploadFlowUseCase getOtableTenthUploadFlowUseCase0, GetOtableUploadPostVideoFlowUseCase getOtableUploadPostVideoFlowUseCase0) {
        A.checkNotNullParameter(k0, "repository");
        A.checkNotNullParameter(getOtableTenthUploadFlowUseCase0, "getTenthUploadFlowUseCase");
        A.checkNotNullParameter(getOtableUploadPostVideoFlowUseCase0, "getVideoUploadFlowUseCase");
        super();
        this.a = k0;
        this.b = getOtableTenthUploadFlowUseCase0;
        this.c = getOtableUploadPostVideoFlowUseCase0;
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

    public final h invoke(long v, UploadInfoModel uploadInfoModel0) {
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        if(uploadInfoModel0 instanceof Video) {
            return this.c.invoke(((Video)uploadInfoModel0));
        }
        TableAttach ocafeUploadUrlTypeModel$TableAttach0 = new TableAttach(v);
        return this.b.invoke(uploadInfoModel0, ocafeUploadUrlTypeModel$TableAttach0);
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

