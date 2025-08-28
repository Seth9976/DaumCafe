package net.daum.android.cafe.activity.popular.table;

import Ib.t;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/popular/table/PopularTableActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularTableActivity extends d {
    public static final int $stable;
    public static final f Companion;

    static {
        PopularTableActivity.Companion = new f(null);
        PopularTableActivity.$stable = 8;
    }

    public PopularTableActivity() {
        super();
    }

    @Override  // net.daum.android.cafe.activity.popular.table.d
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        t t0 = t.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(t0, "inflate(...)");
        this.setContentView(t0.getRoot());
    }
}

