package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import android.os.Bundle;
import androidx.activity.compose.f;
import androidx.compose.runtime.D0;
import androidx.core.view.i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0012\u001A\u00020\u000B2\u0006\u0010\u0013\u001A\u00020\u0014H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000E\u001A\u00020\u000FX\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u0016²\u0006\n\u0010\u0017\u001A\u00020\u000FX\u008A\u008E\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/imageviewer/ProfileImageViewerActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/imageviewer/ProfileImageViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/imageviewer/ProfileImageViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "needRequestOrientationPortrait", "", "getNeedRequestOrientationPortrait", "()Z", "download", "imageUrl", "", "Companion", "app_prodRelease", "showStatusBar"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileImageViewerActivity extends b {
    public static final int $stable = 0;
    public static final o Companion = null;
    public static final String PROFILE_IMAGE_URL = "PROFILE_IMAGE_URL";
    public final ProfileImageViewerActivity.special..inlined.cafeViewModels.default.1 x;
    public static final z[] y;

    static {
        ProfileImageViewerActivity.y = new z[]{com.google.common.base.z.t(ProfileImageViewerActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/imageviewer/ProfileImageViewModel;", 0)};
        ProfileImageViewerActivity.Companion = new o(null);
        ProfileImageViewerActivity.$stable = 8;
    }

    public ProfileImageViewerActivity() {
        super();
        this.x = new ProfileImageViewerActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
    }

    public static final boolean access$onCreate$lambda$12$lambda$1(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    @Override  // net.daum.android.cafe.activity.a
    public boolean getNeedRequestOrientationPortrait() {
        return false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        i1.setDecorFitsSystemWindows(this.getWindow(), false);
        f.setContent$default(this, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0x4EDD596F, true, new l(this)), 1, null);
    }
}

