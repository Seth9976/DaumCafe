package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import U7.l;
import kotlinx.coroutines.channels.y;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;

public final class d implements l {
    public final int b;
    public final y c;
    public final Video d;

    public d(y y0, Video uploadInfoModel$Video0, int v) {
        this.b = v;
        this.c = y0;
        this.d = uploadInfoModel$Video0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = (int)(((Integer)object0));
        return this.b == 0 ? net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetCafeUploadArticleVideoUploadFlowUseCase.invoke.1.invokeSuspend$lambda$0(this.c, this.d, v) : net.daum.android.cafe.v5.domain.usecase.upload.keditor.GetOtableUploadPostVideoFlowUseCase.invoke.1.invokeSuspend$lambda$0(this.c, this.d, v);
    }
}

