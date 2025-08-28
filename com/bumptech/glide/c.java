package com.bumptech.glide;

import F2.p;
import F2.r;
import F2.s;
import Q2.e;
import Q2.g;
import Q2.w;
import R2.a;
import W2.t;
import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.collection.f;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.load.engine.bitmap_recycle.l;
import com.bumptech.glide.load.resource.bitmap.F;
import com.bumptech.glide.load.resource.bitmap.z;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class c implements ComponentCallbacks2 {
    public final G b;
    public final d c;
    public final r d;
    public final j e;
    public final b f;
    public final w g;
    public final e h;
    public final ArrayList i;
    public final com.bumptech.glide.b j;
    public MemoryCategory k;
    public H2.c l;
    public static volatile c m;
    public static volatile boolean n;

    public c(Context context0, G g0, r r0, d d0, b b0, w w0, e e0, int v, com.bumptech.glide.b b1, f f0, List list0, List list1, a a0, k k0) {
        super();
        this.i = new ArrayList();
        this.k = MemoryCategory.NORMAL;
        this.b = g0;
        this.c = d0;
        this.f = b0;
        this.d = r0;
        this.g = w0;
        this.h = e0;
        this.j = b1;
        this.e = new j(context0, b0, new o(this, list1, a0), new T2.j(), b1, f0, list0, g0, k0, v);
    }

    public static GeneratedAppGlideModule a(Context context0) {
        try {
            return (GeneratedAppGlideModule)GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context0.getApplicationContext());
        }
        catch(ClassNotFoundException unused_ex) {
            if(Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        }
        catch(InstantiationException instantiationException0) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", instantiationException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", illegalAccessException0);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", noSuchMethodException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", invocationTargetException0);
        }
    }

    public static w b(Context context0) {
        W2.r.checkNotNull(context0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c.get(context0).getRequestManagerRetriever();
    }

    public static void c(Context context0, i i0, GeneratedAppGlideModule generatedAppGlideModule0) {
        Context context1 = context0.getApplicationContext();
        List list0 = Collections.emptyList();
        if(generatedAppGlideModule0 == null || generatedAppGlideModule0.isManifestParsingEnabled()) {
            list0 = new R2.e(context1).parse();
        }
        if(generatedAppGlideModule0 != null && !new HashSet().isEmpty()) {
            HashSet hashSet0 = new HashSet();
            Iterator iterator0 = list0.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                R2.c c0 = (R2.c)object0;
                if(hashSet0.contains(c0.getClass())) {
                    if(Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + c0);
                    }
                    iterator0.remove();
                }
            }
        }
        if(Log.isLoggable("Glide", 3)) {
            for(Object object1: list0) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((R2.c)object1).getClass());
            }
        }
        i0.getClass();
        for(Object object2: list0) {
            ((R2.c)object2).applyOptions(context1, i0);
        }
        if(generatedAppGlideModule0 != null) {
            generatedAppGlideModule0.applyOptions(context1, i0);
        }
        if(i0.g == null) {
            i0.g = G2.j.newSourceExecutor();
        }
        if(i0.h == null) {
            i0.h = G2.j.newDiskCacheExecutor();
        }
        if(i0.n == null) {
            i0.n = G2.j.newAnimationExecutor();
        }
        if(i0.j == null) {
            i0.j = new s(context1).build();
        }
        if(i0.k == null) {
            i0.k = new g();
        }
        if(i0.d == null) {
            int v = i0.j.getBitmapPoolSize();
            i0.d = v > 0 ? new com.bumptech.glide.load.engine.bitmap_recycle.o(((long)v)) : new com.bumptech.glide.load.engine.bitmap_recycle.e();
        }
        if(i0.e == null) {
            i0.e = new l(i0.j.getArrayPoolSizeInBytes());
        }
        if(i0.f == null) {
            i0.f = new p(((long)i0.j.getMemoryCacheSize()));
        }
        if(i0.i == null) {
            i0.i = new F2.o(context1);
        }
        if(i0.c == null) {
            i0.c = new G(i0.f, i0.i, i0.h, i0.g, G2.j.newUnlimitedSourceExecutor(), i0.n, i0.o);
        }
        List list1 = i0.p;
        i0.p = list1 == null ? Collections.emptyList() : Collections.unmodifiableList(list1);
        i0.b.getClass();
        k k0 = new k(i0.b);
        w w0 = new w(null, k0);
        c c1 = new c(context1, i0.c, i0.f, i0.d, i0.e, w0, i0.k, i0.l, i0.m, i0.a, i0.p, list0, generatedAppGlideModule0, k0);
        context1.registerComponentCallbacks(c1);
        c.m = c1;
    }

    public void clearDiskCache() {
        t.assertBackgroundThread();
        this.b.clearDiskCache();
    }

    public void clearMemory() {
        t.assertMainThread();
        ((W2.o)this.d).clearMemory();
        this.c.clearMemory();
        ((l)this.f).clearMemory();
    }

    public static void enableHardwareBitmaps() {
        F.getInstance().unblockHardwareBitmaps();
    }

    public static c get(Context context0) {
        if(c.m == null) {
            GeneratedAppGlideModule generatedAppGlideModule0 = c.a(context0.getApplicationContext());
            Class class0 = c.class;
            __monitor_enter(class0);
            try {
                if(c.m == null) {
                    if(c.n) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    c.n = true;
                    try {
                        c.c(context0, new i(), generatedAppGlideModule0);
                    }
                    catch(Throwable throwable1) {
                        c.n = false;
                        throw throwable1;
                    }
                    c.n = false;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
            return c.m;
        }
        return c.m;
    }

    public b getArrayPool() {
        return this.f;
    }

    public d getBitmapPool() {
        return this.c;
    }

    public Context getContext() {
        return this.e.getBaseContext();
    }

    public static File getPhotoCacheDir(Context context0) {
        return c.getPhotoCacheDir(context0, "image_manager_disk_cache");
    }

    public static File getPhotoCacheDir(Context context0, String s) {
        File file0 = context0.getCacheDir();
        if(file0 != null) {
            File file1 = new File(file0, s);
            return file1.isDirectory() || file1.mkdirs() ? file1 : null;
        }
        if(Log.isLoggable("Glide", 6)) {
            Log.e("Glide", "default disk cache dir is null");
        }
        return null;
    }

    public n getRegistry() {
        return this.e.getRegistry();
    }

    public w getRequestManagerRetriever() {
        return this.g;
    }

    public static void init(Context context0, i i0) {
        GeneratedAppGlideModule generatedAppGlideModule0 = c.a(context0);
        Class class0 = c.class;
        __monitor_enter(class0);
        try {
            if(c.m != null) {
                c.tearDown();
            }
            c.c(context0, i0, generatedAppGlideModule0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    @Deprecated
    public static void init(c c0) {
        Class class0 = c.class;
        __monitor_enter(class0);
        try {
            if(c.m != null) {
                c.tearDown();
            }
            c.m = c0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.clearMemory();
    }

    @Override  // android.content.ComponentCallbacks2
    public void onTrimMemory(int v) {
        this.trimMemory(v);
    }

    public void preFillBitmapPool(H2.e[] arr_e) {
        __monitor_enter(this);
        try {
            if(this.l == null) {
                DecodeFormat decodeFormat0 = (DecodeFormat)this.j.build().getOptions().get(z.DECODE_FORMAT);
                this.l = new H2.c(this.d, this.c, decodeFormat0);
            }
            this.l.preFill(arr_e);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public MemoryCategory setMemoryCategory(MemoryCategory memoryCategory0) {
        t.assertMainThread();
        ((W2.o)this.d).setSizeMultiplier(memoryCategory0.getMultiplier());
        this.c.setSizeMultiplier(memoryCategory0.getMultiplier());
        MemoryCategory memoryCategory1 = this.k;
        this.k = memoryCategory0;
        return memoryCategory1;
    }

    public static void tearDown() {
        Class class0 = c.class;
        __monitor_enter(class0);
        try {
            if(c.m != null) {
                c.m.getContext().getApplicationContext().unregisterComponentCallbacks(c.m);
                c.m.b.shutdown();
            }
            c.m = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    public void trimMemory(int v) {
        t.assertMainThread();
        ArrayList arrayList0 = this.i;
        __monitor_enter(arrayList0);
        try {
            for(Object object0: this.i) {
                ((u)object0).onTrimMemory(v);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
        ((p)this.d).trimMemory(v);
        this.c.trimMemory(v);
        ((l)this.f).trimMemory(v);
    }

    @Deprecated
    public static u with(Activity activity0) {
        return c.b(activity0).get(activity0);
    }

    @Deprecated
    public static u with(Fragment fragment0) {
        return c.b(fragment0.getActivity()).get(fragment0);
    }

    public static u with(Context context0) {
        return c.b(context0).get(context0);
    }

    public static u with(View view0) {
        return c.b(view0.getContext()).get(view0);
    }

    public static u with(J j0) {
        return c.b(j0.getContext()).get(j0);
    }

    public static u with(O o0) {
        return c.b(o0).get(o0);
    }
}

