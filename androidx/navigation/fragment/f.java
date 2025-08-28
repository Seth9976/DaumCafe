package androidx.navigation.fragment;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.v;
import androidx.lifecycle.y;
import androidx.navigation.B0;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.V;
import androidx.navigation.s;
import androidx.navigation.x0;
import androidx.navigation.y0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;

@y0("dialog")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%\u0002B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0018\u001A\u00020\r2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\t0\u00122\b\u0010\u0015\u001A\u0004\u0018\u00010\u00142\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001B\u001A\u00020\r2\u0006\u0010\u001A\u001A\u00020\tH\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001F\u001A\u00020\r2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016¢\u0006\u0004\b\u001F\u0010 R \u0010$\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00120!8@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Landroidx/navigation/fragment/f;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/A0;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/A0;)V", "Landroidx/navigation/s;", "popUpTo", "", "savedState", "Lkotlin/L;", "popBackStack", "(Landroidx/navigation/s;Z)V", "createDestination", "()Landroidx/navigation/fragment/c;", "", "entries", "Landroidx/navigation/V;", "navOptions", "Landroidx/navigation/x0;", "navigatorExtras", "navigate", "(Ljava/util/List;Landroidx/navigation/V;Landroidx/navigation/x0;)V", "backStackEntry", "onLaunchSingleTop", "(Landroidx/navigation/s;)V", "Landroidx/navigation/B0;", "state", "onAttach", "(Landroidx/navigation/B0;)V", "Lkotlinx/coroutines/flow/e0;", "getBackStack$navigation_fragment_release", "()Lkotlinx/coroutines/flow/e0;", "backStack", "androidx/navigation/fragment/b", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class f extends Navigator {
    public final Context c;
    public final A0 d;
    public final LinkedHashSet e;
    public final e f;
    public final LinkedHashMap g;
    public static final int h;

    static {
        new b(null);
    }

    public f(Context context0, A0 a00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a00, "fragmentManager");
        super();
        this.c = context0;
        this.d = a00;
        this.e = new LinkedHashSet();
        this.f = new e(this);
        this.g = new LinkedHashMap();
    }

    public static final B0 access$getState(f f0) {
        return f0.a();
    }

    public static final void access$popWithTransition(f f0, int v, s s0, boolean z) {
        f0.c(v, s0, z);
    }

    public final v b(s s0) {
        NavDestination navDestination0 = s0.getDestination();
        A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        String s1 = ((c)navDestination0).getClassName();
        Context context0 = this.c;
        if(s1.charAt(0) == 46) {
            s1 = context0.getPackageName() + s1;
        }
        J j0 = this.d.getFragmentFactory().instantiate(context0.getClassLoader(), s1);
        A.checkNotNullExpressionValue(j0, "fragmentManager.fragment…t.classLoader, className)");
        Class class0 = j0.getClass();
        if(!v.class.isAssignableFrom(class0)) {
            throw new IllegalArgumentException(("Dialog destination " + ((c)navDestination0).getClassName() + " is not an instance of DialogFragment").toString());
        }
        ((v)j0).setArguments(s0.getArguments());
        ((v)j0).getLifecycle().addObserver(this.f);
        this.g.put(s0.getId(), ((v)j0));
        return (v)j0;
    }

    public final void c(int v, s s0, boolean z) {
        s s1 = (s)s0.getOrNull(((List)this.a().getBackStack().getValue()), v - 1);
        boolean z1 = s0.contains(((Iterable)this.a().getTransitionsInProgress().getValue()), s1);
        this.a().popWithTransition(s0, z);
        if(s1 != null && !z1) {
            this.a().markTransitionComplete(s1);
        }
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination createDestination() {
        return this.createDestination();
    }

    public c createDestination() {
        return new c(this);
    }

    public final e0 getBackStack$navigation_fragment_release() {
        return this.a().getBackStack();
    }

    @Override  // androidx.navigation.Navigator
    public void navigate(List list0, V v0, x0 x00) {
        A.checkNotNullParameter(list0, "entries");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        for(Object object0: list0) {
            this.b(((s)object0)).show(a00, ((s)object0).getId());
            s s0 = (s)s0.lastOrNull(((List)this.a().getBackStack().getValue()));
            boolean z = s0.contains(((Iterable)this.a().getTransitionsInProgress().getValue()), s0);
            this.a().pushWithTransition(((s)object0));
            if(s0 != null && !z) {
                this.a().markTransitionComplete(s0);
            }
        }
    }

    @Override  // androidx.navigation.Navigator
    public void onAttach(B0 b00) {
        A0 a00;
        A.checkNotNullParameter(b00, "state");
        super.onAttach(b00);
        Iterator iterator0 = ((List)b00.getBackStack().getValue()).iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            a00 = this.d;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            s s0 = (s)object0;
            v v0 = (v)a00.findFragmentByTag(s0.getId());
            if(v0 != null) {
                y y0 = v0.getLifecycle();
                if(y0 != null) {
                    y0.addObserver(this.f);
                    continue;
                }
            }
            this.e.add(s0.getId());
        }
        a00.addFragmentOnAttachListener(new a(this));
    }

    @Override  // androidx.navigation.Navigator
    public void onLaunchSingleTop(s s0) {
        A.checkNotNullParameter(s0, "backStackEntry");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        v v0 = (v)this.g.get(s0.getId());
        if(v0 == null) {
            J j0 = a00.findFragmentByTag(s0.getId());
            v0 = j0 instanceof v ? ((v)j0) : null;
        }
        if(v0 != null) {
            v0.getLifecycle().removeObserver(this.f);
            v0.dismiss();
        }
        this.b(s0).show(a00, s0.getId());
        this.a().onLaunchSingleTopWithTransition(s0);
    }

    @Override  // androidx.navigation.Navigator
    public void popBackStack(s s0, boolean z) {
        A.checkNotNullParameter(s0, "popUpTo");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list0 = (List)this.a().getBackStack().getValue();
        int v = list0.indexOf(s0);
        for(Object object0: s0.reversed(list0.subList(v, list0.size()))) {
            J j0 = a00.findFragmentByTag(((s)object0).getId());
            if(j0 != null) {
                ((v)j0).dismiss();
            }
        }
        this.c(v, s0, z);
    }
}

