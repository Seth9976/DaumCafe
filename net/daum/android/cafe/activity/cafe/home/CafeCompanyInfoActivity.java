package net.daum.android.cafe.activity.cafe.home;

import E9.f;
import Ib.b;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.model.CafeBizInfo;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001A\u00020\u0012H\u0002J\b\u0010\u0016\u001A\u00020\u0012H\u0016R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001D\u0010\f\u001A\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityCafeCompanyInfoBinding;", "cafeCompanyInfoViewModel", "Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoViewModel;", "getCafeCompanyInfoViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/CafeCompanyInfoViewModel;", "cafeCompanyInfoViewModel$delegate", "Lkotlin/Lazy;", "cafeBizInfo", "Lnet/daum/android/cafe/model/CafeBizInfo;", "getCafeBizInfo", "()Lnet/daum/android/cafe/model/CafeBizInfo;", "cafeBizInfo$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "finish", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeCompanyInfoActivity extends a {
    public static final int $stable = 8;
    public final ViewModelLazy r;
    public final l s;

    public CafeCompanyInfoActivity() {
        super();
        net.daum.android.cafe.activity.cafe.home.CafeCompanyInfoActivity.special..inlined.viewModels.default.1 cafeCompanyInfoActivity$special$$inlined$viewModels$default$10 = new U7.a() {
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
        this.r = new ViewModelLazy(G.getOrCreateKotlinClass(c.class), new U7.a() {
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
        }, cafeCompanyInfoActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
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

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.s = n.lazy(new f(this, 27));
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        super.finish();
        this.overridePendingTransition(N0.hold, N0.slide_out_to_right);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        b b0 = b.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(b0, "inflate(...)");
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b0 = null;
        }
        this.setContentView(b0.getRoot());
        CafeBizInfo cafeBizInfo0 = (CafeBizInfo)this.s.getValue();
        if(cafeBizInfo0 != null) {
            ((c)this.r.getValue()).setBizInfo(cafeBizInfo0);
        }
    }
}

