package net.daum.android.cafe.activity.write.article;

import android.os.Bundle;
import androidx.activity.result.f;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.login.LoginFacade;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014J\b\u0010\u000E\u001A\u00020\u000BH\u0002J\b\u0010\u000F\u001A\u00020\u000BH\u0002J\u0010\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u0011\u001A\u00020\u0012H\u0002J\u0010\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\u0014\u001A\u00020\u0015H\u0002J\u0018\u0010\u0019\u001A\u00020\u000B2\u0006\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001DH\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/WriteCafeSelectActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/write/article/WriteCafeSelectViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/write/article/WriteCafeSelectViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "checkLogin", "initView", "goToWriteArticleActivity", "cafe", "Lnet/daum/android/cafe/model/Cafe;", "goToOtableActivityForWritingPost", "table", "Lnet/daum/android/cafe/v5/presentation/model/FavoriteTable;", "onResultForWrite", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "replaceFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteCafeSelectActivity extends V {
    public static final int $stable;
    public final WriteCafeSelectActivity.special..inlined.cafeViewModels.default.1 x;
    public final f y;
    public static final z[] z;

    static {
        WriteCafeSelectActivity.z = new z[]{com.google.common.base.z.t(WriteCafeSelectActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/write/article/WriteCafeSelectViewModel;", 0)};
        WriteCafeSelectActivity.$stable = 8;
    }

    public WriteCafeSelectActivity() {
        super();
        this.x = new WriteCafeSelectActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.y = this.registerForActivityResult(new p(), new W(this));
    }

    @Override  // net.daum.android.cafe.activity.write.article.V
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_write_cafe_select);
        v v0 = new v(this, 4);
        j j0 = new j(this, 13);
        LoginFacade.INSTANCE.startLogin(this, v0, j0);
    }
}

