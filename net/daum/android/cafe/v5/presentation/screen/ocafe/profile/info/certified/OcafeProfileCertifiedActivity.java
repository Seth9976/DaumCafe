package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import android.os.Bundle;
import androidx.activity.compose.f;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0014R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/certified/OcafeProfileCertifiedActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/certified/OcafeProfileCertifiedViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/certified/OcafeProfileCertifiedViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCertifiedActivity extends b {
    public static final int $stable;
    public static final e Companion;
    public final n x;

    static {
        G.property1(new PropertyReference1Impl(OcafeProfileCertifiedActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/certified/OcafeProfileCertifiedViewModel;", 0));
        OcafeProfileCertifiedActivity.Companion = new e(null);
        OcafeProfileCertifiedActivity.$stable = 8;
    }

    public OcafeProfileCertifiedActivity() {
        super();
        new OcafeProfileCertifiedActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.x = new n(Section.table, Page.my_verify, null, true, false, 20, null);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final n g() {
        return this.x;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        f.setContent$default(this, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0xFA76224D, true, new c(this, 0)), 1, null);
    }
}

