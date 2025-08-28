package net.daum.android.cafe;

import Ib.a;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.e;
import n9.b;
import n9.c;
import n9.d;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.di.f;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.domain.feature.g;
import net.daum.android.cafe.v5.domain.feature.o;

public final class j implements e {
    public final F a;
    public final k b;
    public final int c;

    public j(F f0, k k0, int v) {
        super();
        this.a = f0;
        this.b = k0;
        this.c = v;
    }

    @Override  // dagger.internal.e
    public Object get() {
        F f0 = this.a;
        k k0 = this.b;
        int v = this.c;
        switch(v) {
            case 0: {
                return n9.e.provideViewBinding(((CafeActivity)k0.e.get()));
            }
            case 1: {
                return b.provideCafeActivity(k0.a);
            }
            case 2: {
                return c.provideCafeProgressDialog(((CafeActivity)k0.e.get()));
            }
            case 3: {
                return d.provideCafeViewController(((CafeActivity)k0.e.get()), ((a)k0.f.get()));
            }
            case 4: {
                return net.daum.android.cafe.v5.di.c.provideAddfileDownloadHelper();
            }
            case 5: {
                LifecycleCoroutineScope lifecycleCoroutineScope0 = (LifecycleCoroutineScope)k0.j.get();
                g g0 = f0.getMainTabFeature();
                return new MainTabBarController(k0.a, lifecycleCoroutineScope0, g0);
            }
            case 6: {
                return net.daum.android.cafe.v5.di.d.provideLifecycleScope(k0.a);
            }
            case 7: {
                return jd.b.provideOcafeFavoriteEventHandler(k0.a);
            }
            case 8: {
                OcafeUserStatusController ocafeUserStatusController0 = (OcafeUserStatusController)f0.w.get();
                return net.daum.android.cafe.v5.di.e.provideOcafeUserStatusEventCollector(k0.a, ocafeUserStatusController0);
            }
            case 9: {
                LifecycleCoroutineScope lifecycleCoroutineScope1 = (LifecycleCoroutineScope)k0.j.get();
                return new CafeDownloadManager(k0.a, lifecycleCoroutineScope1);
            }
            case 10: {
                return new net.daum.android.cafe.g(this);
            }
            case 11: {
                return q7.a.provideFragmentActivity(k0.a);
            }
            case 12: {
                return net.daum.android.cafe.v5.di.g.providePhotoPicker(((PhotoEditor)k0.p.get()));
            }
            case 13: {
                return f.providePhotoEditor(((LifecycleCoroutineScope)k0.j.get()), new o(((CafeDataStore)k0.b.k.get())));
            }
            case 14: {
                return new h(this);
            }
            case 15: {
                return new i();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            default: {
                throw new AssertionError(v);
            }
        }
    }
}

