package net.daum.android.cafe.activity.write.memo;

import Dc.e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/write/memo/WriteMemoViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "writeArticleRepository", "Lnet/daum/android/cafe/v5/domain/repository/CafeWriteArticleRepository;", "<init>", "(Lnet/daum/android/cafe/v5/domain/repository/CafeWriteArticleRepository;)V", "getWriteArticleRepository", "()Lnet/daum/android/cafe/v5/domain/repository/CafeWriteArticleRepository;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class n extends CafeStateViewModel {
    public static final int $stable = 8;
    public final e r;

    public n(e e0) {
        A.checkNotNullParameter(e0, "writeArticleRepository");
        super(null, 1, null);
        this.r = e0;
    }

    public final e getWriteArticleRepository() {
        return this.r;
    }
}

