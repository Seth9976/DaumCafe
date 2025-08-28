package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OtableRestrictedHomeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "restrictedType", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "getRestrictedType", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class k extends CafeStateViewModel {
    public static final int $stable = 8;
    public final TableRestrictedType r;

    public k(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        Object object0 = r00.get("TABLE_RESTRICTED_TYPE");
        A.checkNotNull(object0);
        this.r = (TableRestrictedType)object0;
    }

    public final TableRestrictedType getRestrictedType() {
        return this.r;
    }
}

