package net.daum.android.cafe.v5.presentation.screen.home.create;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import net.daum.android.cafe.V0;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/home/create/HomeCreateActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCreateActivity extends s {
    public static final int $stable;
    public static final t Companion;

    static {
        HomeCreateActivity.Companion = new t(null);
        HomeCreateActivity.$stable = 8;
    }

    public HomeCreateActivity() {
        super();
    }

    public static final Intent newIntent(Context context0) {
        return HomeCreateActivity.Companion.newIntent(context0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.home.create.s
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_home_create);
    }
}

