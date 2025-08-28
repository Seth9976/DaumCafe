package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u001B\u0010\u000B\u001A\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000E¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/imageviewer/ProfileImageViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "image$delegate", "Lkotlin/Lazy;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class d extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r0 r;
    public final l s;

    public d(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        this.r = r00;
        this.s = n.lazy(new c(this, 0));
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final OcafeImage getImage() {
        return (OcafeImage)this.s.getValue();
    }
}

