package A5;

import G5.h;
import G5.l;
import G5.m;
import G5.r;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.f;
import androidx.core.os.w;
import c6.c;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import com.google.firebase.sessions.n;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import q6.a;
import q6.b;
import u4.s;

public final class i {
    public static final String DEFAULT_APP_NAME = "[DEFAULT]";
    public final Context a;
    public final String b;
    public final p c;
    public final m d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final r g;
    public final c h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;
    public static final Object k;
    public static final f l;

    static {
        i.k = new Object();
        i.l = new f();
    }

    public i(Context context0, p p0, String s) {
        super();
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean();
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.a = (Context)s.checkNotNull(context0);
        this.b = s.checkNotEmpty(s);
        this.c = (p)s.checkNotNull(p0);
        q q0 = FirebaseInitProvider.getStartupTime();
        b.pushTrace("Firebase");
        b.pushTrace("ComponentDiscovery");
        List list0 = h.forContext(context0, ComponentDiscoveryService.class).discoverLazy();
        b.popTrace();
        b.pushTrace("Runtime");
        l l0 = m.builder(UiExecutor.INSTANCE).addLazyComponentRegistrars(list0).addComponentRegistrar(new FirebaseCommonRegistrar()).addComponentRegistrar(new ExecutorsRegistrar()).addComponent(G5.c.of(context0, Context.class, new Class[0])).addComponent(G5.c.of(this, i.class, new Class[0])).addComponent(G5.c.of(p0, p.class, new Class[0])).setProcessor(new a());
        if(w.isUserUnlocked(context0) && FirebaseInitProvider.isCurrentlyInitializing()) {
            l0.addComponent(G5.c.of(q0, q.class, new Class[0]));
        }
        m m0 = l0.build();
        this.d = m0;
        b.popTrace();
        this.g = new r(new d(0, this, context0));
        this.h = m0.getProvider(a6.c.class);
        this.addBackgroundStateChangeListener(new e(this));
        b.popTrace();
    }

    public final void a() {
        s.checkState(!this.f.get(), "FirebaseApp was deleted");
    }

    public void addBackgroundStateChangeListener(A5.f f0) {
        this.a();
        if(this.e.get() && t4.d.getInstance().isInBackground()) {
            ((e)f0).onBackgroundStateChanged(true);
        }
        this.i.add(f0);
    }

    public void addLifecycleEventListener(j j0) {
        this.a();
        s.checkNotNull(j0);
        this.j.add(j0);
    }

    public static ArrayList b() {
        ArrayList arrayList0 = new ArrayList();
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            for(Object object1: i.l.values()) {
                arrayList0.add(((i)object1).getName());
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        Collections.sort(arrayList0);
        return arrayList0;
    }

    public final void c() {
        Context context0 = this.a;
        if(w.isUserUnlocked(context0)) {
            Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + this.getName());
            boolean z = this.isDefaultApp();
            this.d.initializeEagerComponents(z);
            ((a6.c)this.h.get()).registerHeartBeat();
        }
        else {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + this.getName());
            AtomicReference atomicReference0 = A5.h.b;
            if(atomicReference0.get() == null) {
                A5.h h0 = new A5.h(context0);
                do {
                    if(atomicReference0.compareAndSet(null, h0)) {
                        context0.registerReceiver(h0, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                        return;
                    }
                }
                while(atomicReference0.get() == null);
            }
        }
    }

    public static void clearInstancesForTest() {
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            i.l.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void d(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        for(Object object0: this.i) {
            ((e)(((A5.f)object0))).onBackgroundStateChanged(z);
        }
    }

    public void delete() {
        if(!this.f.compareAndSet(false, true)) {
            return;
        }
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            i.l.remove(this.b);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        for(Object object1: this.j) {
            ((n)(((j)object1))).onDeleted(this.b, this.c);
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof i)) {
            return false;
        }
        String s = ((i)object0).getName();
        return this.b.equals(s);
    }

    public Object get(Class class0) {
        this.a();
        return this.d.get(class0);
    }

    public Context getApplicationContext() {
        this.a();
        return this.a;
    }

    public static List getApps(Context context0) {
        __monitor_enter(i.k);
        __monitor_exit(i.k);
        return new ArrayList(i.l.values());
    }

    public static i getInstance() {
        i i0;
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            i0 = (i)i.l.get("[DEFAULT]");
            if(i0 == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + y4.n.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((a6.c)i0.h.get()).registerHeartBeat();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return i0;
    }

    public static i getInstance(String s) {
        i i0;
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            i0 = (i)i.l.get(s.trim());
            if(i0 == null) {
                ArrayList arrayList0 = i.b();
                throw new IllegalStateException("FirebaseApp with name " + s + " doesn\'t exist. " + (arrayList0.isEmpty() ? "" : "Available app names: " + TextUtils.join(", ", arrayList0)));
            }
            ((a6.c)i0.h.get()).registerHeartBeat();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return i0;
    }

    public String getName() {
        this.a();
        return this.b;
    }

    public p getOptions() {
        this.a();
        return this.c;
    }

    public static String getPersistenceKey(String s, p p0) {
        return y4.c.encodeUrlSafeNoPadding(s.getBytes(Charset.defaultCharset())) + "+" + y4.c.encodeUrlSafeNoPadding(p0.getApplicationId().getBytes(Charset.defaultCharset()));
    }

    public String getPersistenceKey() {
        return y4.c.encodeUrlSafeNoPadding(this.getName().getBytes(Charset.defaultCharset())) + "+" + y4.c.encodeUrlSafeNoPadding(this.getOptions().getApplicationId().getBytes(Charset.defaultCharset()));
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    public static i initializeApp(Context context0) {
        p p0;
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            if(!i.l.containsKey("[DEFAULT]")) {
                p0 = p.fromResource(context0);
                if(p0 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    goto label_10;
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(object0);
        return null;
    label_12:
        __monitor_exit(object0);
        return i.initializeApp(context0, p0);
    label_14:
        __monitor_exit(object0);
        return i.getInstance();
    }

    public static i initializeApp(Context context0, p p0) {
        return i.initializeApp(context0, p0, "[DEFAULT]");
    }

    public static i initializeApp(Context context0, p p0, String s) {
        i i0;
        if(context0.getApplicationContext() instanceof Application) {
            Application application0 = (Application)context0.getApplicationContext();
            AtomicReference atomicReference0 = g.a;
            if(atomicReference0.get() == null) {
                g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
                while(true) {
                    if(atomicReference0.compareAndSet(null, g0)) {
                        t4.d.initialize(application0);
                        t4.d.getInstance().addListener(g0);
                        break;
                    }
                    if(atomicReference0.get() != null) {
                        break;
                    }
                }
            }
        }
        String s1 = s.trim();
        if(context0.getApplicationContext() != null) {
            context0 = context0.getApplicationContext();
        }
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            s.checkState(!i.l.containsKey(s1), "FirebaseApp name " + s1 + " already exists!");
            s.checkNotNull(context0, "Application context cannot be null.");
            i0 = new i(context0, p0, s1);
            i.l.put(s1, i0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        i0.c();
        return i0;
    }

    public boolean isDataCollectionDefaultEnabled() {
        this.a();
        return ((i6.a)this.g.get()).isEnabled();
    }

    public boolean isDefaultApp() {
        return "[DEFAULT]".equals(this.getName());
    }

    public void removeBackgroundStateChangeListener(A5.f f0) {
        this.a();
        this.i.remove(f0);
    }

    public void removeLifecycleEventListener(j j0) {
        this.a();
        s.checkNotNull(j0);
        this.j.remove(j0);
    }

    public void setAutomaticResourceManagementEnabled(boolean z) {
        this.a();
        if(this.e.compareAndSet(!z, z)) {
            boolean z1 = t4.d.getInstance().isInBackground();
            if(z && z1) {
                this.d(true);
                return;
            }
            if(!z && z1) {
                this.d(false);
            }
        }
    }

    public void setDataCollectionDefaultEnabled(Boolean boolean0) {
        this.a();
        ((i6.a)this.g.get()).setEnabled(boolean0);
    }

    @Deprecated
    public void setDataCollectionDefaultEnabled(boolean z) {
        this.setDataCollectionDefaultEnabled(Boolean.valueOf(z));
    }

    @Override
    public String toString() {
        return u4.r.toStringHelper(this).add("name", this.b).add("options", this.c).toString();
    }
}

