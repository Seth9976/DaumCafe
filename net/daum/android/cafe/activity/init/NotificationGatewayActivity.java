package net.daum.android.cafe.activity.init;

import G9.h;
import U7.a;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import l.w;
import n1.c;
import net.daum.android.cafe.activity.homemain.D;
import net.daum.android.cafe.activity.homemain.F;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.A0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0014R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000B8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/activity/init/NotificationGatewayActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/homemain/NotificationIntentViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/homemain/NotificationIntentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "wasLaunchedFromRecents", "", "getWasLaunchedFromRecents", "()Z", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "IntentBuilder", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotificationGatewayActivity extends w {
    public static final int $stable = 8;
    public final ViewModelLazy m;

    public NotificationGatewayActivity() {
        super();
        net.daum.android.cafe.activity.init.NotificationGatewayActivity.special..inlined.viewModels.default.1 notificationGatewayActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.m = new ViewModelLazy(G.getOrCreateKotlinClass(F.class), new a() {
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
        }, notificationGatewayActivity$special$$inlined$viewModels$default$10, new a(this) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        ViewModelLazy viewModelLazy0 = this.m;
        int v = ((F)viewModelLazy0.getValue()).getNotificationId();
        NotificationController.INSTANCE.cancel(v);
        int v1 = A0.INSTANCE.getActivityCounts();
        ComponentName componentName0 = A0.INSTANCE.getBaseActivity();
        boolean z = v1 == 2 && A.areEqual((componentName0 == null ? null : componentName0.getClassName()), HomeMainActivity.class.getName());
        if(v1 <= 1) {
            int v2 = this.getIntent().getFlags();
            Class class0 = InitActivity.class;
            if((v2 & 0x100000) == 0) {
                A.checkNotNull(this.getIntent().setClass(this, class0));
            }
            else {
                this.setIntent(new Intent(this, class0));
            }
            this.getIntent().setFlags(0x20000000);
            this.startActivity(this.getIntent());
        }
        else {
            new D().invoke(this, ((F)viewModelLazy0.getValue()), new h(this, z, 2));
        }
        this.finish();
    }
}

