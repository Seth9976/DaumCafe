package net.daum.android.cafe;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.L;
import androidx.work.V;
import androidx.work.b;
import androidx.work.d;
import androidx.work.e;
import coil.ImageLoader.Builder;
import coil.i;
import coil.j;
import ia.k;
import j1.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.appwidget.trend.TrendWorker;
import net.daum.android.cafe.startup.LoginStateInitializer;
import net.daum.android.cafe.startup.NotificationInitializer;
import net.daum.android.cafe.util.coil.OcafeImageInterceptor;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001B\u001A\u00020\u001CH\u0016J\u0006\u0010\u001D\u001A\u00020\tJ\b\u0010\u001E\u001A\u00020\u001FH\u0016R\u0010\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\b\u0010\nR\u001E\u0010\u000B\u001A\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001A\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0019\u0010\u001A¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/MainApplication;", "Landroid/app/Application;", "Lcoil/ImageLoaderFactory;", "Landroidx/work/Configuration$Provider;", "<init>", "()V", "foregroundStateCallback", "Lnet/daum/android/cafe/CafeAppForegroundStateCallback;", "isReturnedToForeground", "", "()Z", "workerFactory", "Landroidx/hilt/work/HiltWorkerFactory;", "getWorkerFactory", "()Landroidx/hilt/work/HiltWorkerFactory;", "setWorkerFactory", "(Landroidx/hilt/work/HiltWorkerFactory;)V", "workManager", "Landroidx/work/WorkManager;", "getWorkManager", "()Landroidx/work/WorkManager;", "setWorkManager", "(Landroidx/work/WorkManager;)V", "workManagerConfiguration", "Landroidx/work/Configuration;", "getWorkManagerConfiguration", "()Landroidx/work/Configuration;", "onCreate", "", "isFirstInstall", "newImageLoader", "Lcoil/ImageLoader;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MainApplication extends o0 implements d, j {
    public static final int $stable;
    public static final q0 Companion;
    public r0 d;
    public static volatile MainApplication e;
    public V workManager;
    public a workerFactory;

    static {
        MainApplication.Companion = new q0(null);
        MainApplication.$stable = 8;
    }

    public MainApplication() {
        super();
    }

    public static final MainApplication getInstance() {
        return MainApplication.Companion.getInstance();
    }

    public final V getWorkManager() {
        V v0 = this.workManager;
        if(v0 != null) {
            return v0;
        }
        A.throwUninitializedPropertyAccessException("workManager");
        return null;
    }

    @Override  // androidx.work.d
    public e getWorkManagerConfiguration() {
        return new b().setWorkerFactory(this.getWorkerFactory()).build();
    }

    public final a getWorkerFactory() {
        a a0 = this.workerFactory;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("workerFactory");
        return null;
    }

    public final boolean isFirstInstall() {
        try {
            PackageInfo packageInfo0 = this.getPackageManager().getPackageInfo(this.getPackageName(), 0);
            if(packageInfo0.firstInstallTime != packageInfo0.lastUpdateTime) {
                return false;
            }
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            bc.a.e(androidx.compose.ui.contentcapture.a.D("Package not found: ", this.getPackageName()), new Object[]{packageManager$NameNotFoundException0});
        }
        return true;
    }

    public final boolean isReturnedToForeground() {
        return this.d != null && this.d.isReturnedToForeground();
    }

    @Override  // coil.j
    public i newImageLoader() {
        ImageLoader.Builder imageLoader$Builder0 = new ImageLoader.Builder(this);
        coil.b b0 = new coil.b();
        b0.add(new OcafeImageInterceptor());
        return imageLoader$Builder0.components(b0.build()).build();
    }

    @Override  // net.daum.android.cafe.o0
    public void onCreate() {
        MainApplication.e = this;
        super.onCreate();
        r0 r00 = new r0(this);
        this.d = r00;
        this.registerActivityLifecycleCallbacks(r00);
        k.INSTANCE.init(this);
        p0 p00 = new p0(this);
        c.INSTANCE.init(this, p00);
        V v0 = this.getWorkManager();
        String s = TrendWorker.Companion.getTAG();
        L l0 = TrendWorker.Companion.createPeriodicRequest();
        v0.enqueueUniquePeriodicWork(s, ExistingPeriodicWorkPolicy.KEEP, l0);
        F1.a.getInstance(this).initializeComponent(LoginStateInitializer.class);
        F1.a.getInstance(this).initializeComponent(NotificationInitializer.class);
    }

    public final void setWorkManager(V v0) {
        A.checkNotNullParameter(v0, "<set-?>");
        this.workManager = v0;
    }

    public final void setWorkerFactory(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.workerFactory = a0;
    }
}

