package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.activity.contextaware.a;
import androidx.activity.contextaware.b;
import androidx.activity.result.d;
import androidx.activity.result.m;
import androidx.activity.result.n;
import androidx.core.view.H;
import androidx.core.view.L;
import androidx.core.view.Q;
import androidx.lifecycle.F;
import androidx.lifecycle.G0;
import androidx.lifecycle.J0;
import androidx.lifecycle.J;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.n0;
import androidx.lifecycle.r;
import androidx.lifecycle.v0;
import androidx.lifecycle.x0;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.savedstate.j;
import androidx.savedstate.k;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import n1.c;
import s0.h1;
import s0.i1;
import s0.j1;
import s0.k1;
import s0.p1;
import s0.y;
import u0.p;
import u0.q;

public class ComponentActivity extends y implements C, P, a, d, n, H, P0, r, k, h1, i1, j1, k1, p, q {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final l Companion;
    private O0 _viewModelStore;
    private final m activityResultRegistry;
    private int contentLayoutId;
    private final b contextAwareHelper;
    private final kotlin.l defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final kotlin.l fullyDrawnReporter$delegate;
    private final L menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final kotlin.l onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList onConfigurationChangedListeners;
    private final CopyOnWriteArrayList onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList onNewIntentListeners;
    private final CopyOnWriteArrayList onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList onTrimMemoryListeners;
    private final CopyOnWriteArrayList onUserLeaveHintListeners;
    private final androidx.activity.n reportFullyDrawnExecutor;
    private final j savedStateRegistryController;

    static {
        ComponentActivity.Companion = new l(null);
    }

    public ComponentActivity() {
        super();
        this.contextAwareHelper = new b();
        this.menuHostHelper = new L(new androidx.activity.r(this, 1));
        j j0 = j.Companion.create(this);
        this.savedStateRegistryController = j0;
        this.reportFullyDrawnExecutor = new androidx.activity.p(this);
        this.fullyDrawnReporter$delegate = kotlin.n.lazy(new U7.a() {
            {
                ComponentActivity.this = componentActivity0;
                super(0);
            }

            public final B invoke() {
                return new B(ComponentActivity.this.reportFullyDrawnExecutor, new U7.a() {
                    {
                        ComponentActivity.this = componentActivity0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ComponentActivity.this.reportFullyDrawn();
                    }
                });
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new androidx.activity.q(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList();
        this.onNewIntentListeners = new CopyOnWriteArrayList();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList();
        if(this.getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity\'s constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        this.getLifecycle().addObserver(new f(this, 0));
        this.getLifecycle().addObserver(new f(this, 1));
        this.getLifecycle().addObserver(new androidx.activity.j(this));
        j0.performAttach();
        v0.enableSavedStateHandles(this);
        this.getSavedStateRegistry().registerSavedStateProvider("android:support:activity-result", new g(this));
        this.addOnContextAvailableListener(new h(this));
        this.defaultViewModelProviderFactory$delegate = kotlin.n.lazy(new U7.a() {
            {
                ComponentActivity.this = componentActivity0;
                super(0);
            }

            public final x0 invoke() {
                Application application0 = ComponentActivity.this.getApplication();
                return ComponentActivity.this.getIntent() == null ? new x0(application0, ComponentActivity.this, null) : new x0(application0, ComponentActivity.this, ComponentActivity.this.getIntent().getExtras());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.onBackPressedDispatcher$delegate = kotlin.n.lazy(new U7.a() {
            {
                ComponentActivity.this = componentActivity0;
                super(0);
            }

            public final OnBackPressedDispatcher invoke() {
                OnBackPressedDispatcher onBackPressedDispatcher0 = new OnBackPressedDispatcher(new androidx.activity.r(ComponentActivity.this, 0));
                ComponentActivity componentActivity0 = ComponentActivity.this;
                if(Build.VERSION.SDK_INT >= 33) {
                    if(!A.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new s(componentActivity0, onBackPressedDispatcher0));
                        return onBackPressedDispatcher0;
                    }
                    ComponentActivity.access$addObserverForBackInvoker(componentActivity0, onBackPressedDispatcher0);
                }
                return onBackPressedDispatcher0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            private static final void invoke$lambda$0(ComponentActivity componentActivity0) {
                A.checkNotNullParameter(componentActivity0, "this$0");
                try {
                    componentActivity0.super.onBackPressed();
                }
                catch(IllegalStateException illegalStateException0) {
                    if(!A.areEqual(illegalStateException0.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw illegalStateException0;
                    }
                }
                catch(NullPointerException nullPointerException0) {
                    if(!A.areEqual(nullPointerException0.getMessage(), "Attempt to invoke virtual method \'android.os.Handler android.app.FragmentHostCallback.getHandler()\' on a null object reference")) {
                        throw nullPointerException0;
                    }
                }
            }

            private static final void invoke$lambda$2$lambda$1(ComponentActivity componentActivity0, OnBackPressedDispatcher onBackPressedDispatcher0) {
                A.checkNotNullParameter(componentActivity0, "this$0");
                A.checkNotNullParameter(onBackPressedDispatcher0, "$dispatcher");
                ComponentActivity.access$addObserverForBackInvoker(componentActivity0, onBackPressedDispatcher0);
            }
        });
    }

    public ComponentActivity(int v) {
        this();
        this.contentLayoutId = v;
    }

    public static void a(ComponentActivity componentActivity0, Context context0) {
        A.checkNotNullParameter(componentActivity0, "this$0");
        A.checkNotNullParameter(context0, "it");
        Bundle bundle0 = componentActivity0.getSavedStateRegistry().consumeRestoredStateForKey("android:support:activity-result");
        if(bundle0 != null) {
            componentActivity0.activityResultRegistry.onRestoreInstanceState(bundle0);
        }
    }

    public static final void access$addObserverForBackInvoker(ComponentActivity componentActivity0, OnBackPressedDispatcher onBackPressedDispatcher0) {
        componentActivity0.getLifecycle().addObserver(new i(componentActivity0, onBackPressedDispatcher0));
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity0) {
        if(componentActivity0._viewModelStore == null) {
            androidx.activity.m m0 = (androidx.activity.m)componentActivity0.getLastNonConfigurationInstance();
            if(m0 != null) {
                componentActivity0._viewModelStore = m0.getViewModelStore();
            }
            if(componentActivity0._viewModelStore == null) {
                componentActivity0._viewModelStore = new O0();
            }
        }
    }

    @Override  // android.app.Activity
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.initializeViewTreeOwners();
        View view1 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view1, "window.decorView");
        ((androidx.activity.p)this.reportFullyDrawnExecutor).viewCreated(view1);
        super.addContentView(view0, viewGroup$LayoutParams0);
    }

    @Override  // androidx.core.view.H
    public void addMenuProvider(Q q0) {
        A.checkNotNullParameter(q0, "provider");
        this.menuHostHelper.addMenuProvider(q0);
    }

    @Override  // androidx.core.view.H
    public void addMenuProvider(Q q0, F f0) {
        A.checkNotNullParameter(q0, "provider");
        A.checkNotNullParameter(f0, "owner");
        this.menuHostHelper.addMenuProvider(q0, f0);
    }

    @Override  // androidx.core.view.H
    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(Q q0, F f0, Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(q0, "provider");
        A.checkNotNullParameter(f0, "owner");
        A.checkNotNullParameter(lifecycle$State0, "state");
        this.menuHostHelper.addMenuProvider(q0, f0, lifecycle$State0);
    }

    @Override  // u0.p
    public final void addOnConfigurationChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onConfigurationChangedListeners.add(a0);
    }

    @Override  // androidx.activity.contextaware.a
    public final void addOnContextAvailableListener(androidx.activity.contextaware.d d0) {
        A.checkNotNullParameter(d0, "listener");
        this.contextAwareHelper.addOnContextAvailableListener(d0);
    }

    @Override  // s0.h1
    public final void addOnMultiWindowModeChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onMultiWindowModeChangedListeners.add(a0);
    }

    @Override  // s0.i1
    public final void addOnNewIntentListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onNewIntentListeners.add(a0);
    }

    @Override  // s0.j1
    public final void addOnPictureInPictureModeChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onPictureInPictureModeChangedListeners.add(a0);
    }

    @Override  // u0.q
    public final void addOnTrimMemoryListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onTrimMemoryListeners.add(a0);
    }

    @Override  // s0.k1
    public final void addOnUserLeaveHintListener(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "listener");
        this.onUserLeaveHintListeners.add(runnable0);
    }

    public static void b(ComponentActivity componentActivity0, F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(componentActivity0, "this$0");
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            componentActivity0.contextAwareHelper.clearAvailableContext();
            if(!componentActivity0.isChangingConfigurations()) {
                componentActivity0.getViewModelStore().clear();
            }
            ((androidx.activity.p)componentActivity0.reportFullyDrawnExecutor).activityDestroyed();
        }
    }

    public static Bundle c(ComponentActivity componentActivity0) {
        A.checkNotNullParameter(componentActivity0, "this$0");
        Bundle bundle0 = new Bundle();
        componentActivity0.activityResultRegistry.onSaveInstanceState(bundle0);
        return bundle0;
    }

    @Override  // androidx.activity.result.n
    public final m getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override  // androidx.lifecycle.r
    public c getDefaultViewModelCreationExtras() {
        Bundle bundle0 = null;
        c c0 = new n1.f(null, 1, null);
        if(this.getApplication() != null) {
            Application application0 = this.getApplication();
            A.checkNotNullExpressionValue(application0, "application");
            ((n1.f)c0).set(G0.APPLICATION_KEY, application0);
        }
        ((n1.f)c0).set(v0.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        ((n1.f)c0).set(v0.VIEW_MODEL_STORE_OWNER_KEY, this);
        Intent intent0 = this.getIntent();
        if(intent0 != null) {
            bundle0 = intent0.getExtras();
        }
        if(bundle0 != null) {
            ((n1.f)c0).set(v0.DEFAULT_ARGS_KEY, bundle0);
        }
        return c0;
    }

    @Override  // androidx.lifecycle.r
    public J0 getDefaultViewModelProviderFactory() {
        return (J0)this.defaultViewModelProviderFactory$delegate.getValue();
    }

    @Override  // androidx.activity.C
    public B getFullyDrawnReporter() {
        return (B)this.fullyDrawnReporter$delegate.getValue();
    }

    @kotlin.f
    public Object getLastCustomNonConfigurationInstance() {
        androidx.activity.m m0 = (androidx.activity.m)this.getLastNonConfigurationInstance();
        return m0 == null ? null : m0.getCustom();
    }

    @Override  // s0.y, androidx.savedstate.k, androidx.activity.P
    public androidx.lifecycle.y getLifecycle() {
        return super.getLifecycle();
    }

    @Override  // androidx.activity.P
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return (OnBackPressedDispatcher)this.onBackPressedDispatcher$delegate.getValue();
    }

    public static void getOnBackPressedDispatcher$annotations() {
    }

    @Override  // androidx.savedstate.k
    public final androidx.savedstate.h getSavedStateRegistry() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    @Override  // androidx.lifecycle.P0
    public O0 getViewModelStore() {
        if(this.getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can\'t request ViewModel before onCreate call.");
        }
        if(this._viewModelStore == null) {
            androidx.activity.m m0 = (androidx.activity.m)this.getLastNonConfigurationInstance();
            if(m0 != null) {
                this._viewModelStore = m0.getViewModelStore();
            }
            if(this._viewModelStore == null) {
                this._viewModelStore = new O0();
            }
        }
        O0 o00 = this._viewModelStore;
        A.checkNotNull(o00);
        return o00;
    }

    public void initializeViewTreeOwners() {
        View view0 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "window.decorView");
        ViewTreeLifecycleOwner.set(view0, this);
        View view1 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view1, "window.decorView");
        ViewTreeViewModelStoreOwner.set(view1, this);
        View view2 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view2, "window.decorView");
        ViewTreeSavedStateRegistryOwner.set(view2, this);
        View view3 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view3, "window.decorView");
        ViewTreeOnBackPressedDispatcherOwner.set(view3, this);
        View view4 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view4, "window.decorView");
        ViewTreeFullyDrawnReporterOwner.set(view4, this);
    }

    @Override  // androidx.core.view.H
    public void invalidateMenu() {
        this.invalidateOptionsMenu();
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void onActivityResult(int v, int v1, Intent intent0) {
        if(!this.activityResultRegistry.dispatchResult(v, v1, intent0)) {
            super.onActivityResult(v, v1, intent0);
        }
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void onBackPressed() {
        this.getOnBackPressedDispatcher().onBackPressed();
    }

    @Override  // android.app.Activity
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        for(Object object0: this.onConfigurationChangedListeners) {
            ((androidx.core.util.a)object0).accept(configuration0);
        }
    }

    @Override  // s0.y
    public void onCreate(Bundle bundle0) {
        this.savedStateRegistryController.performRestore(bundle0);
        this.contextAwareHelper.dispatchOnContextAvailable(this);
        super.onCreate(bundle0);
        n0.Companion.injectIfNeededIn(this);
        int v = this.contentLayoutId;
        if(v != 0) {
            this.setContentView(v);
        }
    }

    @Override  // android.app.Activity
    public boolean onCreatePanelMenu(int v, Menu menu0) {
        A.checkNotNullParameter(menu0, "menu");
        if(v == 0) {
            super.onCreatePanelMenu(0, menu0);
            MenuInflater menuInflater0 = this.getMenuInflater();
            this.menuHostHelper.onCreateMenu(menu0, menuInflater0);
        }
        return true;
    }

    @Override  // android.app.Activity
    public boolean onMenuItemSelected(int v, MenuItem menuItem0) {
        A.checkNotNullParameter(menuItem0, "item");
        if(super.onMenuItemSelected(v, menuItem0)) {
            return true;
        }
        return v == 0 ? this.menuHostHelper.onMenuItemSelected(menuItem0) : false;
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void onMultiWindowModeChanged(boolean z) {
        if(this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        for(Object object0: this.onMultiWindowModeChangedListeners) {
            ((androidx.core.util.a)object0).accept(new s0.C(z));
        }
    }

    @Override  // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration0);
        }
        catch(Throwable throwable0) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw throwable0;
        }
        this.dispatchingOnMultiWindowModeChanged = false;
        for(Object object0: this.onMultiWindowModeChangedListeners) {
            ((androidx.core.util.a)object0).accept(new s0.C(z, configuration0));
        }
    }

    @Override  // android.app.Activity
    public void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        for(Object object0: this.onNewIntentListeners) {
            ((androidx.core.util.a)object0).accept(intent0);
        }
    }

    @Override  // android.app.Activity
    public void onPanelClosed(int v, Menu menu0) {
        A.checkNotNullParameter(menu0, "menu");
        this.menuHostHelper.onMenuClosed(menu0);
        super.onPanelClosed(v, menu0);
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void onPictureInPictureModeChanged(boolean z) {
        if(this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        for(Object object0: this.onPictureInPictureModeChangedListeners) {
            ((androidx.core.util.a)object0).accept(new p1(z));
        }
    }

    @Override  // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration0);
        }
        catch(Throwable throwable0) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw throwable0;
        }
        this.dispatchingOnPictureInPictureModeChanged = false;
        for(Object object0: this.onPictureInPictureModeChangedListeners) {
            ((androidx.core.util.a)object0).accept(new p1(z, configuration0));
        }
    }

    @Override  // android.app.Activity
    public boolean onPreparePanel(int v, View view0, Menu menu0) {
        A.checkNotNullParameter(menu0, "menu");
        if(v == 0) {
            super.onPreparePanel(0, view0, menu0);
            this.menuHostHelper.onPrepareMenu(menu0);
        }
        return true;
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        Intent intent0 = new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", arr_s).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", arr_v);
        if(!this.activityResultRegistry.dispatchResult(v, -1, intent0)) {
            super.onRequestPermissionsResult(v, arr_s, arr_v);
        }
    }

    @kotlin.f
    public Object onRetainCustomNonConfigurationInstance() [...] // Inlined contents

    @Override  // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        O0 o00 = this._viewModelStore;
        if(o00 == null) {
            androidx.activity.m m0 = (androidx.activity.m)this.getLastNonConfigurationInstance();
            if(m0 != null) {
                o00 = m0.getViewModelStore();
            }
        }
        if(o00 == null) {
            return null;
        }
        Object object0 = new androidx.activity.m();
        ((androidx.activity.m)object0).setCustom(null);
        ((androidx.activity.m)object0).setViewModelStore(o00);
        return object0;
    }

    @Override  // s0.y
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        if(this.getLifecycle() instanceof J) {
            androidx.lifecycle.y y0 = this.getLifecycle();
            A.checkNotNull(y0, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((J)y0).setCurrentState(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle0);
        this.savedStateRegistryController.performSave(bundle0);
    }

    @Override  // android.app.Activity
    public void onTrimMemory(int v) {
        super.onTrimMemory(v);
        for(Object object0: this.onTrimMemoryListeners) {
            ((androidx.core.util.a)object0).accept(v);
        }
    }

    @Override  // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        for(Object object0: this.onUserLeaveHintListeners) {
            ((Runnable)object0).run();
        }
    }

    @Override  // androidx.activity.contextaware.a
    public Context peekAvailableContext() {
        return this.contextAwareHelper.peekAvailableContext();
    }

    @Override  // androidx.activity.result.d
    public final androidx.activity.result.f registerForActivityResult(j.b b0, androidx.activity.result.c c0) {
        A.checkNotNullParameter(b0, "contract");
        A.checkNotNullParameter(c0, "callback");
        return this.registerForActivityResult(b0, this.activityResultRegistry, c0);
    }

    @Override  // androidx.activity.result.d
    public final androidx.activity.result.f registerForActivityResult(j.b b0, m m0, androidx.activity.result.c c0) {
        A.checkNotNullParameter(b0, "contract");
        A.checkNotNullParameter(m0, "registry");
        A.checkNotNullParameter(c0, "callback");
        return m0.register("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, b0, c0);
    }

    @Override  // androidx.core.view.H
    public void removeMenuProvider(Q q0) {
        A.checkNotNullParameter(q0, "provider");
        this.menuHostHelper.removeMenuProvider(q0);
    }

    @Override  // u0.p
    public final void removeOnConfigurationChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onConfigurationChangedListeners.remove(a0);
    }

    @Override  // androidx.activity.contextaware.a
    public final void removeOnContextAvailableListener(androidx.activity.contextaware.d d0) {
        A.checkNotNullParameter(d0, "listener");
        this.contextAwareHelper.removeOnContextAvailableListener(d0);
    }

    @Override  // s0.h1
    public final void removeOnMultiWindowModeChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onMultiWindowModeChangedListeners.remove(a0);
    }

    @Override  // s0.i1
    public final void removeOnNewIntentListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onNewIntentListeners.remove(a0);
    }

    @Override  // s0.j1
    public final void removeOnPictureInPictureModeChangedListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onPictureInPictureModeChangedListeners.remove(a0);
    }

    @Override  // u0.q
    public final void removeOnTrimMemoryListener(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "listener");
        this.onTrimMemoryListeners.remove(a0);
    }

    @Override  // s0.k1
    public final void removeOnUserLeaveHintListener(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "listener");
        this.onUserLeaveHintListeners.remove(runnable0);
    }

    @Override  // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if(androidx.tracing.a.isEnabled()) {
                androidx.tracing.a.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.getFullyDrawnReporter().fullyDrawnReported();
        }
        catch(Throwable throwable0) {
            androidx.tracing.a.endSection();
            throw throwable0;
        }
        androidx.tracing.a.endSection();
    }

    @Override  // android.app.Activity
    public void setContentView(int v) {
        this.initializeViewTreeOwners();
        View view0 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "window.decorView");
        ((androidx.activity.p)this.reportFullyDrawnExecutor).viewCreated(view0);
        super.setContentView(v);
    }

    @Override  // android.app.Activity
    public void setContentView(View view0) {
        this.initializeViewTreeOwners();
        View view1 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view1, "window.decorView");
        ((androidx.activity.p)this.reportFullyDrawnExecutor).viewCreated(view1);
        super.setContentView(view0);
    }

    @Override  // android.app.Activity
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.initializeViewTreeOwners();
        View view1 = this.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view1, "window.decorView");
        ((androidx.activity.p)this.reportFullyDrawnExecutor).viewCreated(view1);
        super.setContentView(view0, viewGroup$LayoutParams0);
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void startActivityForResult(Intent intent0, int v) {
        A.checkNotNullParameter(intent0, "intent");
        super.startActivityForResult(intent0, v);
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void startActivityForResult(Intent intent0, int v, Bundle bundle0) {
        A.checkNotNullParameter(intent0, "intent");
        super.startActivityForResult(intent0, v, bundle0);
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void startIntentSenderForResult(IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3) {
        A.checkNotNullParameter(intentSender0, "intent");
        super.startIntentSenderForResult(intentSender0, v, intent0, v1, v2, v3);
    }

    @Override  // android.app.Activity
    @kotlin.f
    public void startIntentSenderForResult(IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) {
        A.checkNotNullParameter(intentSender0, "intent");
        super.startIntentSenderForResult(intentSender0, v, intent0, v1, v2, v3, bundle0);
    }
}

