package Lc;

import Dc.k;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableProfile;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase;

public final class a extends BaseUseCase {
    public static final int $stable;
    public final k a;
    public final OtableTenthUploadUseCase b;

    public a(k k0, OtableTenthUploadUseCase otableTenthUploadUseCase0) {
        A.checkNotNullParameter(k0, "repository");
        A.checkNotNullParameter(otableTenthUploadUseCase0, "tenthUploadUseCase");
        super();
        this.a = k0;
        this.b = otableTenthUploadUseCase0;
    }

    public final k getRepository() {
        return this.a;
    }

    public final h invoke(UploadInfoModel uploadInfoModel0) {
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        return this.b.invoke(uploadInfoModel0, TableProfile.INSTANCE);
    }
}

