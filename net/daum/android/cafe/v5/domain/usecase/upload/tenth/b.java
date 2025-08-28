package net.daum.android.cafe.v5.domain.usecase.upload.tenth;

import U7.l;
import kotlinx.coroutines.channels.y;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;

public final class b implements l {
    public final int b;
    public final y c;
    public final UploadInfoModel d;

    public b(y y0, UploadInfoModel uploadInfoModel0, int v) {
        this.b = v;
        this.c = y0;
        this.d = uploadInfoModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = (int)(((Integer)object0));
        return this.b == 0 ? net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetCafeTenthUploadFlowUseCase.invoke.1.invokeSuspend$lambda$0(this.c, this.d, v) : net.daum.android.cafe.v5.domain.usecase.upload.tenth.GetOtableTenthUploadFlowUseCase.invoke.1.invokeSuspend$lambda$0(this.c, this.d, v);
    }
}

