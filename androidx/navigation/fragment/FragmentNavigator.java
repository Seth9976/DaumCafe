package androidx.navigation.fragment;

import U7.l;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.N0;
import androidx.lifecycle.O0;
import androidx.navigation.B0;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.V;
import androidx.navigation.s;
import androidx.navigation.x0;
import androidx.navigation.y0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.t;
import kotlinx.coroutines.flow.e0;
import n1.a;
import n1.c;
import n1.e;

@y0("fragment")
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004>?\u0002@B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\'\u0010\u0016\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\f\u001A\u00020\u000BH\u0000\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u001F\u0010\u001A\u001A\u00020\r2\u0006\u0010\u0017\u001A\u00020\u00122\u0006\u0010\u0019\u001A\u00020\u0018H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ1\u0010\"\u001A\u00020\u00102\u0006\u0010\u0004\u001A\u00020\u00032\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u001F\u001A\u00020\u001E2\b\u0010!\u001A\u0004\u0018\u00010 H\u0017\u00A2\u0006\u0004\b\"\u0010#J1\u0010*\u001A\u00020\r2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00120$2\b\u0010\'\u001A\u0004\u0018\u00010&2\b\u0010)\u001A\u0004\u0018\u00010(H\u0016\u00A2\u0006\u0004\b*\u0010+J\u0017\u0010-\u001A\u00020\r2\u0006\u0010,\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b-\u0010.J\u0011\u0010/\u001A\u0004\u0018\u00010 H\u0016\u00A2\u0006\u0004\b/\u00100J\u0017\u00101\u001A\u00020\r2\u0006\u0010\u0019\u001A\u00020 H\u0016\u00A2\u0006\u0004\b1\u00102R,\u00109\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u001E\u0012\u0004\u0012\u00020\u001804038\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b5\u00106\u001A\u0004\b7\u00108R \u0010=\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120$0:8@X\u0080\u0004\u00A2\u0006\u0006\u001A\u0004\b;\u0010<\u00A8\u0006A"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/l;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/A0;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/A0;I)V", "Landroidx/navigation/B0;", "state", "Lkotlin/L;", "onAttach", "(Landroidx/navigation/B0;)V", "Landroidx/fragment/app/J;", "fragment", "Landroidx/navigation/s;", "entry", "attachClearViewModel$navigation_fragment_release", "(Landroidx/fragment/app/J;Landroidx/navigation/s;Landroidx/navigation/B0;)V", "attachClearViewModel", "popUpTo", "", "savedState", "popBackStack", "(Landroidx/navigation/s;Z)V", "createDestination", "()Landroidx/navigation/fragment/l;", "", "className", "Landroid/os/Bundle;", "args", "instantiateFragment", "(Landroid/content/Context;Landroidx/fragment/app/A0;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/fragment/app/J;", "", "entries", "Landroidx/navigation/V;", "navOptions", "Landroidx/navigation/x0;", "navigatorExtras", "navigate", "(Ljava/util/List;Landroidx/navigation/V;Landroidx/navigation/x0;)V", "backStackEntry", "onLaunchSingleTop", "(Landroidx/navigation/s;)V", "onSaveState", "()Landroid/os/Bundle;", "onRestoreState", "(Landroid/os/Bundle;)V", "", "Lkotlin/Pair;", "g", "Ljava/util/List;", "getPendingOps$navigation_fragment_release", "()Ljava/util/List;", "pendingOps", "Lkotlinx/coroutines/flow/e0;", "getBackStack$navigation_fragment_release", "()Lkotlinx/coroutines/flow/e0;", "backStack", "androidx/navigation/fragment/j", "androidx/navigation/fragment/k", "androidx/navigation/fragment/m", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public class FragmentNavigator extends Navigator {
    public final Context c;
    public final A0 d;
    public final int e;
    public final LinkedHashSet f;
    public final ArrayList g;
    public final h h;
    public final l i;
    public static final int j;

    static {
        new k(null);
    }

    public FragmentNavigator(Context context0, A0 a00, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a00, "fragmentManager");
        super();
        this.c = context0;
        this.d = a00;
        this.e = v;
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
        this.h = new h(this);
        this.i = new l() {
            {
                FragmentNavigator.this = fragmentNavigator0;
                super(1);
            }

            public final C invoke(s s0) {
                A.checkNotNullParameter(s0, "entry");
                return new n(FragmentNavigator.this, s0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((s)object0));
            }

            private static final void invoke$lambda$0(FragmentNavigator fragmentNavigator0, s s0, F f0, Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(fragmentNavigator0, "this$0");
                A.checkNotNullParameter(s0, "$entry");
                A.checkNotNullParameter(f0, "owner");
                A.checkNotNullParameter(lifecycle$Event0, "event");
                if(lifecycle$Event0 == Lifecycle.Event.ON_RESUME && ((List)FragmentNavigator.access$getState(fragmentNavigator0).getBackStack().getValue()).contains(s0)) {
                    if(FragmentNavigator.access$isLoggingEnabled(fragmentNavigator0, 2)) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + s0 + " due to fragment " + f0 + " view lifecycle reaching RESUMED");
                    }
                    FragmentNavigator.access$getState(fragmentNavigator0).markTransitionComplete(s0);
                }
                if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
                    if(FragmentNavigator.access$isLoggingEnabled(fragmentNavigator0, 2)) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + s0 + " due to fragment " + f0 + " view lifecycle reaching DESTROYED");
                    }
                    FragmentNavigator.access$getState(fragmentNavigator0).markTransitionComplete(s0);
                }
            }
        };
    }

    public static final l access$getFragmentViewObserver$p(FragmentNavigator fragmentNavigator0) {
        return fragmentNavigator0.i;
    }

    public static final B0 access$getState(FragmentNavigator fragmentNavigator0) {
        return fragmentNavigator0.a();
    }

    public static final boolean access$isLoggingEnabled(FragmentNavigator fragmentNavigator0, int v) {
        fragmentNavigator0.getClass();
        return FragmentNavigator.d(v);
    }

    public final void attachClearViewModel$navigation_fragment_release(J j0, s s0, B0 b00) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(s0, "entry");
        A.checkNotNullParameter(b00, "state");
        O0 o00 = j0.getViewModelStore();
        A.checkNotNullExpressionValue(o00, "fragment.viewModelStore");
        e e0 = new e();
        e0.addInitializer(G.getOrCreateKotlinClass(j.class), androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1.INSTANCE);
        ((j)new N0(o00, e0.build(), a.INSTANCE).get(j.class)).setCompleteTransition(new WeakReference(new U7.a(b00, this, j0) {
            final s $entry;
            final J $fragment;
            final B0 $state;

            {
                this.$entry = s0;
                this.$state = b00;
                FragmentNavigator.this = fragmentNavigator0;
                this.$fragment = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                B0 b00 = this.$state;
                FragmentNavigator fragmentNavigator0 = FragmentNavigator.this;
                J j0 = this.$fragment;
                for(Object object0: ((Iterable)b00.getTransitionsInProgress().getValue())) {
                    s s0 = (s)object0;
                    if(FragmentNavigator.access$isLoggingEnabled(fragmentNavigator0, 2)) {
                        Log.v("FragmentNavigator", "Marking transition complete for entry " + s0 + " due to fragment " + j0 + " viewmodel being cleared");
                    }
                    b00.markTransitionComplete(s0);
                }
            }
        }));

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln1/c;", "Landroidx/navigation/fragment/j;", "invoke", "(Ln1/c;)Landroidx/navigation/fragment/j;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1 extends Lambda implements l {
            public static final androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1 INSTANCE;

            static {
                androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1.INSTANCE = new androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1();
            }

            public androidx.navigation.fragment.FragmentNavigator.attachClearViewModel.viewModel.1.1() {
                super(1);
            }

            public final j invoke(c c0) {
                A.checkNotNullParameter(c0, "$this$initializer");
                return new j();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public static void b(FragmentNavigator fragmentNavigator0, String s, boolean z, int v) {
        boolean z1 = false;
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            z1 = true;
        }
        ArrayList arrayList0 = fragmentNavigator0.g;
        if(z1) {
            n0.removeAll(arrayList0, new FragmentNavigator.addPendingOps.1(s));
        }
        arrayList0.add(t.to(s, Boolean.valueOf(z)));
    }

    public final Q0 c(s s0, V v0) {
        NavDestination navDestination0 = s0.getDestination();
        A.checkNotNull(navDestination0, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundle0 = s0.getArguments();
        String s1 = ((androidx.navigation.fragment.l)navDestination0).getClassName();
        int v1 = 0;
        Context context0 = this.c;
        if(s1.charAt(0) == 46) {
            s1 = context0.getPackageName() + s1;
        }
        J j0 = this.d.getFragmentFactory().instantiate(context0.getClassLoader(), s1);
        A.checkNotNullExpressionValue(j0, "fragmentManager.fragment…t.classLoader, className)");
        j0.setArguments(bundle0);
        Q0 q00 = this.d.beginTransaction();
        A.checkNotNullExpressionValue(q00, "fragmentManager.beginTransaction()");
        int v2 = v0 == null ? -1 : v0.getEnterAnim();
        int v3 = v0 == null ? -1 : v0.getExitAnim();
        int v4 = v0 == null ? -1 : v0.getPopEnterAnim();
        int v5 = v0 == null ? -1 : v0.getPopExitAnim();
        if(v2 != -1 || v3 != -1 || v4 != -1 || v5 != -1) {
            if(v2 == -1) {
                v2 = 0;
            }
            if(v3 == -1) {
                v3 = 0;
            }
            if(v4 == -1) {
                v4 = 0;
            }
            if(v5 != -1) {
                v1 = v5;
            }
            q00.setCustomAnimations(v2, v3, v4, v1);
        }
        q00.replace(this.e, j0, s0.getId());
        q00.setPrimaryNavigationFragment(j0);
        q00.setReorderingAllowed(true);
        return q00;
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination createDestination() {
        return this.createDestination();
    }

    public androidx.navigation.fragment.l createDestination() {
        return new androidx.navigation.fragment.l(this);
    }

    // 去混淆评级： 低(20)
    public static boolean d(int v) {
        return Log.isLoggable("FragmentManager", v) || Log.isLoggable("FragmentNavigator", v);
    }

    public final e0 getBackStack$navigation_fragment_release() {
        return this.a().getBackStack();
    }

    public final List getPendingOps$navigation_fragment_release() {
        return this.g;
    }

    @f
    public J instantiateFragment(Context context0, A0 a00, String s, Bundle bundle0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a00, "fragmentManager");
        A.checkNotNullParameter(s, "className");
        J j0 = a00.getFragmentFactory().instantiate(context0.getClassLoader(), s);
        A.checkNotNullExpressionValue(j0, "fragmentManager.fragment…t.classLoader, className)");
        return j0;
    }

    @Override  // androidx.navigation.Navigator
    public void navigate(List list0, V v0, x0 x00) {
        A.checkNotNullParameter(list0, "entries");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        for(Object object0: list0) {
            s s0 = (s)object0;
            boolean z = ((List)this.a().getBackStack().getValue()).isEmpty();
            if(v0 != null && !z && v0.shouldRestoreState() && this.f.remove(s0.getId())) {
                a00.restoreBackStack(s0.getId());
            }
            else {
                Q0 q00 = this.c(s0, v0);
                if(!z) {
                    s s1 = (s)s0.lastOrNull(((List)this.a().getBackStack().getValue()));
                    if(s1 != null) {
                        FragmentNavigator.b(this, s1.getId(), false, 6);
                    }
                    FragmentNavigator.b(this, s0.getId(), false, 6);
                    q00.addToBackStack(s0.getId());
                }
                if(x00 instanceof m) {
                    for(Object object1: ((m)x00).getSharedElements().entrySet()) {
                        q00.addSharedElement(((View)((Map.Entry)object1).getKey()), ((String)((Map.Entry)object1).getValue()));
                    }
                }
                q00.commit();
                if(FragmentNavigator.d(2)) {
                    Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + s0);
                }
            }
            this.a().pushWithTransition(s0);
        }
    }

    @Override  // androidx.navigation.Navigator
    public void onAttach(B0 b00) {
        A.checkNotNullParameter(b00, "state");
        super.onAttach(b00);
        if(FragmentNavigator.d(2)) {
            Log.v("FragmentNavigator", "onAttach");
        }
        i i0 = new i(b00, this);
        this.d.addFragmentOnAttachListener(i0);
        o o0 = new o(b00, this);
        this.d.addOnBackStackChangedListener(o0);
    }

    @Override  // androidx.navigation.Navigator
    public void onLaunchSingleTop(s s0) {
        A.checkNotNullParameter(s0, "backStackEntry");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        Q0 q00 = this.c(s0, null);
        List list0 = (List)this.a().getBackStack().getValue();
        if(list0.size() > 1) {
            s s1 = (s)s0.getOrNull(list0, h0.getLastIndex(list0) - 1);
            if(s1 != null) {
                FragmentNavigator.b(this, s1.getId(), false, 6);
            }
            FragmentNavigator.b(this, s0.getId(), true, 4);
            a00.popBackStack(s0.getId(), 1);
            FragmentNavigator.b(this, s0.getId(), false, 2);
            q00.addToBackStack(s0.getId());
        }
        q00.commit();
        this.a().onLaunchSingleTop(s0);
    }

    @Override  // androidx.navigation.Navigator
    public void onRestoreState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "savedState");
        ArrayList arrayList0 = bundle0.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if(arrayList0 != null) {
            this.f.clear();
            n0.addAll(this.f, arrayList0);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.navigation.Navigator
    public Bundle onSaveState() {
        return this.f.isEmpty() ? null : androidx.core.os.f.bundleOf(new Pair[]{t.to("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.f))});
    }

    @Override  // androidx.navigation.Navigator
    public void popBackStack(s s0, boolean z) {
        A.checkNotNullParameter(s0, "popUpTo");
        A0 a00 = this.d;
        if(a00.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list0 = (List)this.a().getBackStack().getValue();
        int v = list0.indexOf(s0);
        List list1 = list0.subList(v, list0.size());
        s s1 = (s)s0.first(list0);
        s s2 = (s)s0.getOrNull(list0, v - 1);
        if(s2 != null) {
            FragmentNavigator.b(this, s2.getId(), false, 6);
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list1) {
            if(SequencesKt___SequencesKt.contains(SequencesKt___SequencesKt.map(s0.asSequence(this.g), androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1.INSTANCE), ((s)object0).getId()) || !A.areEqual(((s)object0).getId(), s1.getId())) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            FragmentNavigator.b(this, ((s)object1).getId(), true, 4);
        }
        if(z) {
            for(Object object2: s0.reversed(list1)) {
                s s3 = (s)object2;
                if(A.areEqual(s3, s1)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + s3);
                }
                else {
                    a00.saveBackStack(s3.getId());
                    this.f.add(s3.getId());
                }
            }
        }
        else {
            a00.popBackStack(s0.getId(), 1);
        }
        if(FragmentNavigator.d(2)) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + s0 + " with savedState " + z);
        }
        this.a().popWithTransition(s0, z);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1 extends Lambda implements l {
            public static final androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1 INSTANCE;

            static {
                androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1.INSTANCE = new androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1();
            }

            public androidx.navigation.fragment.FragmentNavigator.popBackStack.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Pair)object0));
            }

            public final String invoke(Pair pair0) {
                A.checkNotNullParameter(pair0, "it");
                return (String)pair0.getFirst();
            }
        }

    }
}

