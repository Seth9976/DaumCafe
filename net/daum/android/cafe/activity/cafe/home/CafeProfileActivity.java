package net.daum.android.cafe.activity.cafe.home;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.c;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.activity.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0014J\b\u0010\u0010\u001A\u00020\rH\u0016R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/CafeProfileActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityCafeProfileBinding;", "cafeProfileViewModel", "Lnet/daum/android/cafe/activity/cafe/home/CafeProfileViewModel;", "getCafeProfileViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/CafeProfileViewModel;", "cafeProfileViewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeProfileActivity extends a {
    public static final int $stable = 8;
    public final ViewModelLazy r;

    public CafeProfileActivity() {
        super();
        net.daum.android.cafe.activity.cafe.home.CafeProfileActivity.special..inlined.viewModels.default.1 cafeProfileActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.r = new ViewModelLazy(G.getOrCreateKotlinClass(t.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, cafeProfileActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        Intent intent0 = new Intent();
        intent0.putExtra("CAFEINFOMODEL", ((Serializable)((t)this.r.getValue()).getCafeDataModel().getValue()));
        this.setResult(-1, intent0);
        super.finish();
        this.overridePendingTransition(N0.hold, N0.slide_out_to_right);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Ib.c c0 = Ib.c.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(c0, "inflate(...)");
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c0 = null;
        }
        this.setContentView(c0.getRoot());
    }
}

