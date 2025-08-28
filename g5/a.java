package G5;

import I5.g;
import I5.j;
import N4.m;
import P5.c;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import c6.b;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.internal.common.H;
import com.google.firebase.crashlytics.internal.common.P;
import com.google.firebase.crashlytics.internal.common.U;
import com.google.firebase.crashlytics.internal.common.W;
import com.google.firebase.crashlytics.internal.common.k;
import com.google.firebase.crashlytics.internal.settings.h;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import d6.f;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class a implements i {
    public final int a;
    public final Object b;

    public a(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // G5.i
    public final Object create(d d0) {
        com.google.firebase.crashlytics.internal.common.a a0;
        Class class0 = A5.i.class;
        Object object0 = this.b;
        switch(this.a) {
            case 0: {
                return object0;
            }
            case 1: {
                ((CrashlyticsRegistrar)object0).getClass();
                A5.i i0 = (A5.i)d0.get(class0);
                b b0 = d0.getDeferred(I5.a.class);
                b b1 = d0.getDeferred(C5.d.class);
                f f0 = (f)d0.get(f.class);
                b b2 = d0.getDeferred(o6.a.class);
                Context context0 = i0.getApplicationContext();
                String s = context0.getPackageName();
                g.getLogger().i("Initializing Firebase Crashlytics 18.6.2 for " + s);
                c c0 = new c(context0);
                P p0 = new P(i0);
                W w0 = new W(context0, s, f0, p0);
                I5.d d1 = new I5.d(b0);
                H5.b b3 = new H5.b(b1);
                ExecutorService executorService0 = U.buildSingleThreadExecutorService("Crashlytics Exception Handler");
                k k0 = new k(p0, c0);
                FirebaseSessionsDependencies.register(k0);
                j j0 = new j(b2);
                H h0 = new H(i0, w0, d1, p0, b3.getDeferredBreadcrumbSource(), b3.getAnalyticsEventLogger(), c0, executorService0, k0, j0);
                String s1 = i0.getOptions().getApplicationId();
                String s2 = com.google.firebase.crashlytics.internal.common.i.getMappingFileId(context0);
                List list0 = com.google.firebase.crashlytics.internal.common.i.getBuildIdInfo(context0);
                g.getLogger().d("Mapping file ID is: " + s2);
                for(Object object1: list0) {
                    String s3 = ((com.google.firebase.crashlytics.internal.common.f)object1).getLibraryName();
                    String s4 = ((com.google.firebase.crashlytics.internal.common.f)object1).getArch();
                    String s5 = ((com.google.firebase.crashlytics.internal.common.f)object1).getBuildId();
                    StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Build id for ", s3, " on ", s4, ": ");
                    stringBuilder0.append(s5);
                    g.getLogger().d(stringBuilder0.toString());
                }
                I5.f f1 = new I5.f(context0);
                try {
                    a0 = com.google.firebase.crashlytics.internal.common.a.create(context0, w0, s1, s2, list0, f1);
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    g.getLogger().e("Error retrieving app package info.", packageManager$NameNotFoundException0);
                    return null;
                }
                g.getLogger().v("Installer package name is: " + a0.installerPackageName);
                ExecutorService executorService1 = U.buildSingleThreadExecutorService("com.google.firebase.crashlytics.startup");
                h h1 = h.create(context0, s1, w0, new O5.b(), a0.versionCode, a0.versionName, c0, p0);
                h1.loadSettingsData(executorService1).continueWith(executorService1, new H5.f());  // 初始化器: Ljava/lang/Object;-><init>()V
                m.call(executorService1, new H5.g(h0.onPreExecute(a0, h1), h0, h1));
                return new H5.h(h0);
            }
            default: {
                return new a6.c(((Context)d0.get(Context.class)), ((A5.i)d0.get(class0)).getPersistenceKey(), d0.setOf(a6.d.class), d0.getProvider(n6.i.class), ((Executor)d0.get(((x)object0))));
            }
        }
    }
}

