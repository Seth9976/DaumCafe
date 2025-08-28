package Q2;

import D0.c;
import W2.r;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.collection.f;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.fragment.app.Q0;
import androidx.lifecycle.y;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.F;
import com.bumptech.glide.u;
import java.util.HashMap;
import java.util.List;

public final class w implements Handler.Callback {
    public volatile u b;
    public final HashMap c;
    public final HashMap d;
    public final Handler e;
    public final v f;
    public final f g;
    public final f h;
    public final l i;
    public final c j;
    public static final Q2.u k;

    static {
        w.k = new Q2.u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public w(v v0, k k0) {
        super();
        h h0;
        this.c = new HashMap();
        this.d = new HashMap();
        this.g = new f();
        this.h = new f();
        new Bundle();
        if(v0 == null) {
            v0 = w.k;
        }
        this.f = v0;
        this.e = new Handler(Looper.getMainLooper(), this);
        c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = new HashMap();
        c0.b = v0;
        this.j = c0;
        if(!F.HARDWARE_BITMAPS_SUPPORTED || !F.BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED) {
            h0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else if(k0.isEnabled(com.bumptech.glide.h.class)) {
            h0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else {
            h0 = new Q2.k();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        this.i = h0;
    }

    public static Activity a(Context context0) {
        if(context0 instanceof Activity) {
            return (Activity)context0;
        }
        return context0 instanceof ContextWrapper ? w.a(((ContextWrapper)context0).getBaseContext()) : null;
    }

    public static void b(FragmentManager fragmentManager0, f f0) {
        for(Object object0: fragmentManager0.getFragments()) {
            Fragment fragment0 = (Fragment)object0;
            if(fragment0.getView() != null) {
                f0.put(fragment0.getView(), fragment0);
                w.b(fragment0.getChildFragmentManager(), f0);
            }
        }
    }

    public static void c(List list0, f f0) {
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            J j0 = (J)object0;
            if(j0 != null && j0.getView() != null) {
                f0.put(j0.getView(), j0);
                w.c(j0.getChildFragmentManager().getFragments(), f0);
            }
        }
    }

    public final u d(Activity activity0, FragmentManager fragmentManager0, Fragment fragment0, boolean z) {
        t t0 = this.e(fragmentManager0, fragment0);
        u u0 = t0.getRequestManager();
        if(u0 == null) {
            com.bumptech.glide.c c0 = com.bumptech.glide.c.get(activity0);
            u0 = ((Q2.u)this.f).build(c0, t0.b, t0.getRequestManagerTreeNode(), activity0);
            if(z) {
                u0.onStart();
            }
            t0.setRequestManager(u0);
        }
        return u0;
    }

    public final t e(FragmentManager fragmentManager0, Fragment fragment0) {
        HashMap hashMap0 = this.c;
        t t0 = (t)hashMap0.get(fragmentManager0);
        if(t0 == null) {
            t t1 = (t)fragmentManager0.findFragmentByTag("com.bumptech.glide.manager");
            if(t1 == null) {
                t1 = new t();
                t1.g = fragment0;
                if(fragment0 != null && fragment0.getActivity() != null) {
                    t1.b(fragment0.getActivity());
                }
                hashMap0.put(fragmentManager0, t1);
                fragmentManager0.beginTransaction().add(t1, "com.bumptech.glide.manager").commitAllowingStateLoss();
                this.e.obtainMessage(1, fragmentManager0).sendToTarget();
            }
            return t1;
        }
        return t0;
    }

    @Deprecated
    public u get(Activity activity0) {
        if(W2.t.isOnBackgroundThread()) {
            return this.get(activity0.getApplicationContext());
        }
        if(activity0 instanceof O) {
            return this.get(((O)activity0));
        }
        if(activity0.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.i.registerSelf(activity0);
        FragmentManager fragmentManager0 = activity0.getFragmentManager();
        Activity activity1 = w.a(activity0);
        return activity1 == null || !activity1.isFinishing() ? this.d(activity0, fragmentManager0, null, true) : this.d(activity0, fragmentManager0, null, false);
    }

    @TargetApi(17)
    @Deprecated
    public u get(Fragment fragment0) {
        if(fragment0.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if(!W2.t.isOnBackgroundThread()) {
            if(fragment0.getActivity() != null) {
                Activity activity0 = fragment0.getActivity();
                this.i.registerSelf(activity0);
            }
            FragmentManager fragmentManager0 = fragment0.getChildFragmentManager();
            return this.d(fragment0.getActivity(), fragmentManager0, fragment0, fragment0.isVisible());
        }
        return this.get(fragment0.getActivity().getApplicationContext());
    }

    public u get(Context context0) {
        if(context0 == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if(W2.t.isOnMainThread() && !(context0 instanceof Application)) {
            if(context0 instanceof O) {
                return this.get(((O)context0));
            }
            if(context0 instanceof Activity) {
                return this.get(((Activity)context0));
            }
            if(context0 instanceof ContextWrapper && ((ContextWrapper)context0).getBaseContext().getApplicationContext() != null) {
                return this.get(((ContextWrapper)context0).getBaseContext());
            }
        }
        if(this.b == null) {
            __monitor_enter(this);
            try {
                if(this.b == null) {
                    com.bumptech.glide.c c0 = com.bumptech.glide.c.get(context0.getApplicationContext());
                    b b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
                    i i0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
                    Context context1 = context0.getApplicationContext();
                    this.b = ((Q2.u)this.f).build(c0, b0, i0, context1);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.b;
    }

    public u get(View view0) {
        if(W2.t.isOnBackgroundThread()) {
            return this.get(view0.getContext().getApplicationContext());
        }
        J j0 = null;
        r.checkNotNull(view0);
        r.checkNotNull(view0.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activity0 = w.a(view0.getContext());
        if(activity0 == null) {
            return this.get(view0.getContext().getApplicationContext());
        }
        if(activity0 instanceof O) {
            f f0 = this.g;
            f0.clear();
            w.c(((O)activity0).getSupportFragmentManager().getFragments(), f0);
            View view1 = ((O)activity0).findViewById(0x1020002);
            while(!view0.equals(view1)) {
                j0 = (J)f0.get(view0);
                if(j0 != null || !(view0.getParent() instanceof View)) {
                    break;
                }
                view0 = (View)view0.getParent();
            }
            f0.clear();
            return j0 == null ? this.get(((O)activity0)) : this.get(j0);
        }
        f f1 = this.h;
        f1.clear();
        w.b(activity0.getFragmentManager(), f1);
        View view2 = activity0.findViewById(0x1020002);
        while(!view0.equals(view2)) {
            j0 = (Fragment)f1.get(view0);
            if(j0 != null || !(view0.getParent() instanceof View)) {
                break;
            }
            view0 = (View)view0.getParent();
        }
        f1.clear();
        return j0 == null ? this.get(activity0) : this.get(((Fragment)j0));
    }

    public u get(J j0) {
        r.checkNotNull(j0.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if(W2.t.isOnBackgroundThread()) {
            return this.get(j0.getContext().getApplicationContext());
        }
        if(j0.getActivity() != null) {
            O o0 = j0.getActivity();
            this.i.registerSelf(o0);
        }
        A0 a00 = j0.getChildFragmentManager();
        Context context0 = j0.getContext();
        com.bumptech.glide.c c0 = com.bumptech.glide.c.get(context0.getApplicationContext());
        boolean z = j0.isVisible();
        return this.j.c(context0, c0, j0.getLifecycle(), a00, z);
    }

    public u get(O o0) {
        if(W2.t.isOnBackgroundThread()) {
            return this.get(o0.getApplicationContext());
        }
        if(o0.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.i.registerSelf(o0);
        Activity activity0 = w.a(o0);
        boolean z = activity0 == null || !activity0.isFinishing();
        com.bumptech.glide.c c0 = com.bumptech.glide.c.get(o0.getApplicationContext());
        y y0 = o0.getLifecycle();
        A0 a00 = o0.getSupportFragmentManager();
        return this.j.c(o0, c0, y0, a00, z);
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        Object object0;
        FragmentManager fragmentManager0;
        boolean z = true;
        boolean z1 = false;
        boolean z2 = message0.arg1 == 1;
        Handler handler0 = this.e;
        switch(message0.what) {
            case 1: {
                fragmentManager0 = (FragmentManager)message0.obj;
                HashMap hashMap0 = this.c;
                t t0 = (t)hashMap0.get(fragmentManager0);
                t t1 = (t)fragmentManager0.findFragmentByTag("com.bumptech.glide.manager");
                if(t1 == t0) {
                    object0 = hashMap0.remove(fragmentManager0);
                    z1 = true;
                }
                else {
                    if(t1 != null && t1.getRequestManager() != null) {
                        throw new IllegalStateException("We\'ve added two fragments with requests! Old: " + t1 + " New: " + t0);
                    }
                    if(z2 || fragmentManager0.isDestroyed()) {
                        if(Log.isLoggable("RMRetriever", 5)) {
                            if(fragmentManager0.isDestroyed()) {
                                Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                            }
                            else {
                                Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                            }
                        }
                        t0.b.a();
                        object0 = hashMap0.remove(fragmentManager0);
                        z1 = true;
                    }
                    else {
                        FragmentTransaction fragmentTransaction0 = fragmentManager0.beginTransaction().add(t0, "com.bumptech.glide.manager");
                        if(t1 != null) {
                            fragmentTransaction0.remove(t1);
                        }
                        fragmentTransaction0.commitAllowingStateLoss();
                        handler0.obtainMessage(1, 1, 0, fragmentManager0).sendToTarget();
                        if(Log.isLoggable("RMRetriever", 3)) {
                            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                        }
                        goto label_52;
                    }
                }
                break;
            }
            case 2: {
                fragmentManager0 = (A0)message0.obj;
                HashMap hashMap1 = this.d;
                Object object1 = hashMap1.get(fragmentManager0);
                J j0 = ((A0)fragmentManager0).findFragmentByTag("com.bumptech.glide.manager");
                if(((H)j0) == ((H)object1)) {
                    object0 = hashMap1.remove(fragmentManager0);
                    z1 = true;
                }
                else {
                    if(((H)j0) != null && ((H)j0).getRequestManager() != null) {
                        throw new IllegalStateException("We\'ve added two fragments with requests! Old: " + ((H)j0) + " New: " + ((H)object1));
                    }
                    if(z2 || ((A0)fragmentManager0).isDestroyed()) {
                        if(!((A0)fragmentManager0).isDestroyed()) {
                            if(Log.isLoggable("RMRetriever", 6)) {
                                Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you\'re starting loads in a unit test with an Activity that you haven\'t created and never create. If you\'re using Robolectric, create the Activity as part of your test setup");
                            }
                        }
                        else if(Log.isLoggable("RMRetriever", 5)) {
                            Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                        }
                        ((H)object1).b.a();
                        object0 = hashMap1.remove(fragmentManager0);
                        z1 = true;
                    }
                    else {
                        Q0 q00 = ((A0)fragmentManager0).beginTransaction().add(((H)object1), "com.bumptech.glide.manager");
                        if(((H)j0) != null) {
                            q00.remove(((H)j0));
                        }
                        q00.commitNowAllowingStateLoss();
                        handler0.obtainMessage(2, 1, 0, fragmentManager0).sendToTarget();
                        if(Log.isLoggable("RMRetriever", 3)) {
                            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
                        }
                    label_52:
                        fragmentManager0 = null;
                        object0 = null;
                        z1 = true;
                        z = false;
                    }
                }
                break;
            }
            default: {
                z = false;
                fragmentManager0 = null;
                object0 = null;
            }
        }
        if(Log.isLoggable("RMRetriever", 5) && z && object0 == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager0);
        }
        return z1;
    }
}

