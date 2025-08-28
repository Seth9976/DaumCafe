package androidx.navigation.fragment;

import U7.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.A0;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.J;
import androidx.lifecycle.O0;
import androidx.navigation.E0;
import androidx.navigation.NavController;
import androidx.navigation.P;
import androidx.navigation.Q;
import androidx.navigation.w0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.t;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001A\u00020\u00072\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001A\u0004\u0018\u00010\u00122\u0006\u0010\u000F\u001A\u00020\u000E2\b\u0010\u0011\u001A\u0004\u0018\u00010\u00102\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001A\u00020\u00072\u0006\u0010\u0015\u001A\u00020\u00122\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001A\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0019\u001A\u00020\u00182\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001D\u001A\u00020\u00072\u0006\u0010\u001C\u001A\u00020\nH\u0017¢\u0006\u0004\b\u001D\u0010\rJ\u000F\u0010\u001E\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\u001E\u0010\u0004R\u001B\u0010$\u001A\u00020\u001F8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#R\u0011\u0010(\u001A\u00020%8F¢\u0006\u0006\u001A\u0004\b&\u0010\'¨\u0006+"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/J;", "Landroidx/navigation/P;", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/L;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/util/AttributeSet;", "attrs", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "Landroidx/navigation/Q;", "b", "Lkotlin/l;", "getNavHostController$navigation_fragment_release", "()Landroidx/navigation/Q;", "navHostController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "navController", "Companion", "androidx/navigation/fragment/q", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public class NavHostFragment extends J implements P {
    public static final q Companion = null;
    public static final String KEY_GRAPH_ID = "android-support-nav:fragment:graphId";
    public static final String KEY_START_DESTINATION_ARGS = "android-support-nav:fragment:startDestinationArgs";
    public final l b;
    public View c;
    public int d;
    public boolean e;

    static {
        NavHostFragment.Companion = new q(null);
    }

    public NavHostFragment() {
        super();
        this.b = n.lazy(new a() {
            {
                NavHostFragment.this = navHostFragment0;
                super(0);
            }

            public final Q invoke() {
                Context context0 = NavHostFragment.this.getContext();
                if(context0 == null) {
                    throw new IllegalStateException("NavController cannot be created before the fragment is attached");
                }
                A.checkNotNullExpressionValue(context0, "checkNotNull(context) {\n…s attached\"\n            }");
                Q q0 = new Q(context0);
                NavHostFragment navHostFragment0 = NavHostFragment.this;
                q0.setLifecycleOwner(navHostFragment0);
                O0 o00 = navHostFragment0.getViewModelStore();
                A.checkNotNullExpressionValue(o00, "viewModelStore");
                q0.setViewModelStore(o00);
                A.checkNotNullParameter(q0, "navHostController");
                A.checkNotNullParameter(q0, "navController");
                Context context1 = navHostFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext()");
                A0 a00 = navHostFragment0.getChildFragmentManager();
                A.checkNotNullExpressionValue(a00, "childFragmentManager");
                q0.getNavigatorProvider().addNavigator(new f(context1, a00));
                Context context2 = navHostFragment0.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext()");
                A0 a01 = navHostFragment0.getChildFragmentManager();
                A.checkNotNullExpressionValue(a01, "childFragmentManager");
                int v = navHostFragment0.getId();
                q0.getNavigatorProvider().addNavigator(new FragmentNavigator(context2, a01, (v != -1 && v != 0 ? navHostFragment0.getId() : s.nav_host_fragment_container)));
                Bundle bundle0 = navHostFragment0.getSavedStateRegistry().consumeRestoredStateForKey("android-support-nav:fragment:navControllerState");
                if(bundle0 != null) {
                    q0.restoreState(bundle0);
                }
                navHostFragment0.getSavedStateRegistry().registerSavedStateProvider("android-support-nav:fragment:navControllerState", new r(q0, 0));
                Bundle bundle1 = navHostFragment0.getSavedStateRegistry().consumeRestoredStateForKey("android-support-nav:fragment:graphId");
                if(bundle1 != null) {
                    NavHostFragment.access$setGraphId$p(navHostFragment0, bundle1.getInt("android-support-nav:fragment:graphId"));
                }
                navHostFragment0.getSavedStateRegistry().registerSavedStateProvider("android-support-nav:fragment:graphId", new r(navHostFragment0, 1));
                if(NavHostFragment.access$getGraphId$p(navHostFragment0) != 0) {
                    q0.setGraph(NavHostFragment.access$getGraphId$p(navHostFragment0));
                    return q0;
                }
                Bundle bundle2 = navHostFragment0.getArguments();
                int v1 = bundle2 == null ? 0 : bundle2.getInt("android-support-nav:fragment:graphId");
                Bundle bundle3 = bundle2 == null ? null : bundle2.getBundle("android-support-nav:fragment:startDestinationArgs");
                if(v1 != 0) {
                    q0.setGraph(v1, bundle3);
                }
                return q0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            private static final Bundle invoke$lambda$5$lambda$2(Q q0) {
                A.checkNotNullParameter(q0, "$this_apply");
                Bundle bundle0 = q0.saveState();
                if(bundle0 == null) {
                    bundle0 = Bundle.EMPTY;
                    A.checkNotNullExpressionValue(bundle0, "EMPTY");
                }
                return bundle0;
            }

            private static final Bundle invoke$lambda$5$lambda$4(NavHostFragment navHostFragment0) {
                A.checkNotNullParameter(navHostFragment0, "this$0");
                if(NavHostFragment.access$getGraphId$p(navHostFragment0) != 0) {
                    return androidx.core.os.f.bundleOf(new Pair[]{t.to("android-support-nav:fragment:graphId", NavHostFragment.access$getGraphId$p(navHostFragment0))});
                }
                Bundle bundle0 = Bundle.EMPTY;
                A.checkNotNullExpressionValue(bundle0, "{\n                    Bu…e.EMPTY\n                }");
                return bundle0;
            }
        });
    }

    public static final int access$getGraphId$p(NavHostFragment navHostFragment0) {
        return navHostFragment0.d;
    }

    public static final void access$setGraphId$p(NavHostFragment navHostFragment0, int v) {
        navHostFragment0.d = v;
    }

    public static final NavHostFragment create(int v) {
        return NavHostFragment.Companion.create(v);
    }

    public static final NavHostFragment create(int v, Bundle bundle0) {
        return NavHostFragment.Companion.create(v, bundle0);
    }

    public static final NavController findNavController(J j0) {
        return NavHostFragment.Companion.findNavController(j0);
    }

    @Override  // androidx.navigation.P
    public final NavController getNavController() {
        return this.getNavHostController$navigation_fragment_release();
    }

    public final Q getNavHostController$navigation_fragment_release() {
        return (Q)this.b.getValue();
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        if(this.e) {
            this.getParentFragmentManager().beginTransaction().setPrimaryNavigationFragment(this).commit();
        }
    }

    @Override  // androidx.fragment.app.J
    public void onCreate(Bundle bundle0) {
        this.getNavHostController$navigation_fragment_release();
        if(bundle0 != null && bundle0.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.e = true;
            this.getParentFragmentManager().beginTransaction().setPrimaryNavigationFragment(this).commit();
        }
        super.onCreate(bundle0);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        Context context0 = layoutInflater0.getContext();
        A.checkNotNullExpressionValue(context0, "inflater.context");
        View view0 = new FragmentContainerView(context0);
        int v = this.getId();
        view0.setId((v != -1 && v != 0 ? this.getId() : s.nav_host_fragment_container));
        return view0;
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        super.onDestroyView();
        View view0 = this.c;
        if(view0 != null && w0.findNavController(view0) == this.getNavHostController$navigation_fragment_release()) {
            w0.setViewNavController(view0, null);
        }
        this.c = null;
    }

    @Override  // androidx.fragment.app.J
    public void onInflate(Context context0, AttributeSet attributeSet0, Bundle bundle0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super.onInflate(context0, attributeSet0, bundle0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, E0.NavHost);
        A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…tion.R.styleable.NavHost)");
        int v = typedArray0.getResourceId(E0.NavHost_navGraph, 0);
        if(v != 0) {
            this.d = v;
        }
        typedArray0.recycle();
        TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, androidx.navigation.fragment.t.NavHostFragment);
        A.checkNotNullExpressionValue(typedArray1, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if(typedArray1.getBoolean(androidx.navigation.fragment.t.NavHostFragment_defaultNavHost, false)) {
            this.e = true;
        }
        typedArray1.recycle();
    }

    @Override  // androidx.fragment.app.J
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        if(this.e) {
            bundle0.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        if(!(view0 instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view0 + " is not a ViewGroup").toString());
        }
        w0.setViewNavController(view0, this.getNavHostController$navigation_fragment_release());
        if(view0.getParent() != null) {
            ViewParent viewParent0 = view0.getParent();
            A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.View");
            this.c = (View)viewParent0;
            A.checkNotNull(((View)viewParent0));
            if(((View)viewParent0).getId() == this.getId()) {
                View view1 = this.c;
                A.checkNotNull(view1);
                w0.setViewNavController(view1, this.getNavHostController$navigation_fragment_release());
            }
        }
    }
}

