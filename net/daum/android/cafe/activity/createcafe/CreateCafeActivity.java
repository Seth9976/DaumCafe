package net.daum.android.cafe.activity.createcafe;

import aa.e;
import aa.f;
import aa.w;
import android.os.Bundle;
import androidx.activity.G;
import kotlin.Metadata;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0014R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001A\u00020\u0007X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/activity/createcafe/CreateCafeActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "createCafeView", "Lnet/daum/android/cafe/activity/createcafe/CreateCafeView;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreateCafeActivity extends a {
    public static final int $stable = 8;
    public w r;
    public final aa.a s;

    public CreateCafeActivity() {
        super();
        this.s = new aa.a(this);
    }

    public static final f access$getCreateCafeView$p(CreateCafeActivity createCafeActivity0) {
        return createCafeActivity0.r;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final G getOnBackPressedCallback() {
        return this.s;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        w w0 = new w(this);
        w0.setPresenter(new e(w0, new RetrofitManager(), v.getCreateCafeApi()));
        this.r = w0;
    }
}

