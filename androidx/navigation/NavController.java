package androidx.navigation;

import B.e;
import U7.a;
import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.os.f;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.navigation.serialization.RouteSerializerKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.o0;
import kotlin.collections.s0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.n;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.widget.errorlayout.d;
import s0.B1;

public class NavController {
    public l A;
    public final LinkedHashMap B;
    public int C;
    public static final w Companion = null;
    public final ArrayList D;
    public final kotlin.l E;
    public final O F;
    public final U G;
    public static boolean H = false;
    public static final String KEY_DEEP_LINK_ARGS = "android-support-nav:controller:deepLinkArgs";
    public static final String KEY_DEEP_LINK_EXTRAS = "android-support-nav:controller:deepLinkExtras";
    public static final String KEY_DEEP_LINK_HANDLED = "android-support-nav:controller:deepLinkHandled";
    public static final String KEY_DEEP_LINK_IDS = "android-support-nav:controller:deepLinkIds";
    public static final String KEY_DEEP_LINK_INTENT = "android-support-nav:controller:deepLinkIntent";
    public final Context a;
    public final Activity b;
    public NavGraph c;
    public Bundle d;
    public Parcelable[] e;
    public boolean f;
    public final v g;
    public final P h;
    public final e0 i;
    public final P j;
    public final e0 k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public final LinkedHashMap o;
    public F p;
    public OnBackPressedDispatcher q;
    public B r;
    public final CopyOnWriteArrayList s;
    public Lifecycle.State t;
    public final androidx.navigation.v u;
    public final y v;
    public boolean w;
    public A0 x;
    public final LinkedHashMap y;
    public Lambda z;

    static {
        NavController.Companion = new w(null);
        NavController.H = true;
    }

    public NavController(Context context0) {
        Object object0 = null;
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        for(Object object1: SequencesKt__SequencesKt.generateSequence(context0, androidx.navigation.NavController.activity.1.INSTANCE)) {
            if(((Context)object1) instanceof Activity) {
                object0 = object1;
                break;
            }
        }
        this.b = (Activity)object0;
        this.g = new v();
        P p0 = f0.MutableStateFlow(h0.emptyList());
        this.h = p0;
        this.i = j.asStateFlow(p0);
        P p1 = f0.MutableStateFlow(h0.emptyList());
        this.j = p1;
        this.k = j.asStateFlow(p1);
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
        this.s = new CopyOnWriteArrayList();
        this.t = Lifecycle.State.INITIALIZED;
        this.u = new androidx.navigation.v(this, 0);
        this.v = new y(this);
        this.w = true;
        this.x = new A0();
        this.y = new LinkedHashMap();
        this.B = new LinkedHashMap();
        this.x.addNavigator(new androidx.navigation.O(this.x));
        this.x.addNavigator(new ActivityNavigator(this.a));
        this.D = new ArrayList();
        this.E = n.lazy(new a() {
            {
                NavController.this = navController0;
                super(0);
            }

            public final T invoke() {
                T t0 = NavController.access$getInflater$p(NavController.this);
                return t0 == null ? new T(NavController.this.getContext(), NavController.access$get_navigatorProvider$p(NavController.this)) : t0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        O o0 = Y.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.F = o0;
        this.G = j.asSharedFlow(o0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/Context;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavController.activity.1 extends Lambda implements l {
            public static final androidx.navigation.NavController.activity.1 INSTANCE;

            static {
                androidx.navigation.NavController.activity.1.INSTANCE = new androidx.navigation.NavController.activity.1();
            }

            public androidx.navigation.NavController.activity.1() {
                super(1);
            }

            public final Context invoke(Context context0) {
                A.checkNotNullParameter(context0, "it");
                return context0 instanceof ContextWrapper ? ((ContextWrapper)context0).getBaseContext() : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }
        }

    }

    public final void a(NavDestination navDestination0, Bundle bundle0, s s0, List list0) {
        Object object2;
        NavGraph navGraph2;
        v v2;
        NavGraph navGraph1;
        Object object1;
        NavDestination navDestination1 = s0.getDestination();
        v v0 = this.g;
        if(!(navDestination1 instanceof g)) {
            while(!v0.isEmpty() && ((s)v0.last()).getDestination() instanceof g && this.m(((s)v0.last()).getDestination().getId(), true, false)) {
            }
        }
        v v1 = new v();
        Object object0 = null;
        if(navDestination0 instanceof NavGraph) {
            NavDestination navDestination2 = navDestination1;
            while(true) {
                A.checkNotNull(navDestination2);
                NavGraph navGraph0 = navDestination2.getParent();
                if(navGraph0 == null) {
                    navGraph2 = null;
                    v2 = v1;
                }
                else {
                    ListIterator listIterator0 = list0.listIterator(list0.size());
                    while(listIterator0.hasPrevious()) {
                        object1 = listIterator0.previous();
                        if(!A.areEqual(((s)object1).getDestination(), navGraph0)) {
                            continue;
                        }
                        goto label_18;
                    }
                    object1 = null;
                label_18:
                    s s1 = (s)object1;
                    if(s1 == null) {
                        Lifecycle.State lifecycle$State0 = this.getHostLifecycleState$navigation_runtime_release();
                        navGraph1 = navGraph0;
                        s1 = p.create$default(s.Companion, this.a, navGraph0, bundle0, lifecycle$State0, this.r, null, null, 0x60, null);
                    }
                    else {
                        navGraph1 = navGraph0;
                    }
                    v2 = v1;
                    v2.addFirst(s1);
                    if(v0.isEmpty()) {
                        navGraph2 = navGraph1;
                    }
                    else {
                        navGraph2 = navGraph1;
                        if(((s)v0.last()).getDestination() == navGraph2) {
                            NavController.p(this, ((s)v0.last()));
                        }
                    }
                }
                if(navGraph2 == null || navGraph2 == navDestination0) {
                    break;
                }
                v1 = v2;
                navDestination2 = navGraph2;
            }
        }
        else {
            v2 = v1;
        }
        NavDestination navDestination3 = v2.isEmpty() ? navDestination1 : ((s)v2.first()).getDestination();
        while(navDestination3 != null && this.findDestination(navDestination3.getId(), navDestination3) != navDestination3) {
            navDestination3 = navDestination3.getParent();
            if(navDestination3 != null) {
                Bundle bundle1 = bundle0 == null || !bundle0.isEmpty() ? bundle0 : null;
                ListIterator listIterator1 = list0.listIterator(list0.size());
                while(listIterator1.hasPrevious()) {
                    object2 = listIterator1.previous();
                    if(!A.areEqual(((s)object2).getDestination(), navDestination3)) {
                        continue;
                    }
                    goto label_53;
                }
                object2 = null;
            label_53:
                s s2 = (s)object2;
                if(s2 == null) {
                    Bundle bundle2 = navDestination3.addInDefaultArgs(bundle1);
                    Lifecycle.State lifecycle$State1 = this.getHostLifecycleState$navigation_runtime_release();
                    s2 = p.create$default(s.Companion, this.a, navDestination3, bundle2, lifecycle$State1, this.r, null, null, 0x60, null);
                }
                v2.addFirst(s2);
            }
        }
        NavDestination navDestination4 = v2.isEmpty() ? navDestination1 : ((s)v2.first()).getDestination();
        while(!v0.isEmpty() && ((s)v0.last()).getDestination() instanceof NavGraph) {
            NavDestination navDestination5 = ((s)v0.last()).getDestination();
            A.checkNotNull(navDestination5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if(((NavGraph)navDestination5).getNodes().get(navDestination4.getId()) != null) {
                break;
            }
            NavController.p(this, ((s)v0.last()));
        }
        s s3 = (s)v0.firstOrNull();
        if(s3 == null) {
            s3 = (s)v2.firstOrNull();
        }
        if(!A.areEqual((s3 == null ? null : s3.getDestination()), this.c)) {
            ListIterator listIterator2 = list0.listIterator(list0.size());
            while(listIterator2.hasPrevious()) {
                Object object3 = listIterator2.previous();
                NavGraph navGraph3 = this.c;
                A.checkNotNull(navGraph3);
                if(A.areEqual(((s)object3).getDestination(), navGraph3)) {
                    object0 = object3;
                    break;
                }
                if(false) {
                    break;
                }
            }
            s s4 = (s)object0;
            if(s4 == null) {
                NavGraph navGraph4 = this.c;
                A.checkNotNull(navGraph4);
                NavGraph navGraph5 = this.c;
                A.checkNotNull(navGraph5);
                Bundle bundle3 = navGraph5.addInDefaultArgs(bundle0);
                Lifecycle.State lifecycle$State2 = this.getHostLifecycleState$navigation_runtime_release();
                s4 = p.create$default(s.Companion, this.a, navGraph4, bundle3, lifecycle$State2, this.r, null, null, 0x60, null);
            }
            v2.addFirst(s4);
        }
        for(Object object4: v2) {
            Navigator navigator0 = this.x.getNavigator(((s)object4).getDestination().getNavigatorName());
            Object object5 = this.y.get(navigator0);
            if(object5 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + navDestination0.getNavigatorName() + " should already be created").toString());
            }
            ((NavController.NavControllerNavigatorState)object5).addInternal(((s)object4));
        }
        v0.addAll(v2);
        v0.add(s0);
        for(Object object6: s0.plus(v2, s0)) {
            s s5 = (s)object6;
            NavGraph navGraph6 = s5.getDestination().getParent();
            if(navGraph6 != null) {
                this.k(s5, this.getBackStackEntry(navGraph6.getId()));
            }
        }
    }

    public static final void access$addEntryToBackStack(NavController navController0, NavDestination navDestination0, Bundle bundle0, s s0, List list0) {
        navController0.a(navDestination0, bundle0, s0, list0);
    }

    public static final l access$getAddToBackStackHandler$p(NavController navController0) {
        return navController0.z;
    }

    public static final v access$getBackQueue$p(NavController navController0) {
        return navController0.g;
    }

    public static final Map access$getBackStackMap$p(NavController navController0) {
        return navController0.n;
    }

    public static final Map access$getEntrySavedState$p(NavController navController0) {
        return navController0.B;
    }

    public static final T access$getInflater$p(NavController navController0) {
        navController0.getClass();
        return null;
    }

    public static final Map access$getNavigatorState$p(NavController navController0) {
        return navController0.y;
    }

    public static final l access$getPopFromBackStackHandler$p(NavController navController0) {
        return navController0.A;
    }

    public static final B access$getViewModel$p(NavController navController0) {
        return navController0.r;
    }

    public static final P access$get_currentBackStack$p(NavController navController0) {
        return navController0.h;
    }

    public static final A0 access$get_navigatorProvider$p(NavController navController0) {
        return navController0.x;
    }

    public static final P access$get_visibleEntries$p(NavController navController0) {
        return navController0.j;
    }

    public static final void access$popEntryFromBackStack(NavController navController0, s s0, boolean z, v v0) {
        navController0.o(s0, z, v0);
    }

    public void addOnDestinationChangedListener(x x0) {
        A.checkNotNullParameter(x0, "listener");
        this.s.add(x0);
        v v0 = this.g;
        if(!v0.isEmpty()) {
            s s0 = (s)v0.last();
            x0.onDestinationChanged(this, s0.getDestination(), s0.getArguments());
        }
    }

    public final boolean b(int v) {
        LinkedHashMap linkedHashMap0 = this.y;
        for(Object object0: linkedHashMap0.values()) {
            ((NavController.NavControllerNavigatorState)object0).setNavigating(true);
        }
        boolean z = this.q(v, null, W.navOptions(NavController.clearBackStackInternal.restored.1.INSTANCE), null);
        for(Object object1: linkedHashMap0.values()) {
            ((NavController.NavControllerNavigatorState)object1).setNavigating(false);
        }
        return z && this.m(v, true, false);
    }

    public final boolean c(String s) {
        Bundle bundle0;
        boolean z;
        LinkedHashMap linkedHashMap0 = this.y;
        for(Object object0: linkedHashMap0.values()) {
            ((NavController.NavControllerNavigatorState)object0).setNavigating(true);
        }
        int v = NavDestination.Companion.createRoute(s).hashCode();
        LinkedHashMap linkedHashMap1 = this.n;
        if(linkedHashMap1.containsKey(v)) {
            z = this.q(v, null, null, null);
            goto label_27;
        }
        NavDestination navDestination0 = this.findDestination(s);
        if(navDestination0 != null) {
            String s1 = (String)linkedHashMap1.get(navDestination0.getId());
            n0.removeAll(linkedHashMap1.values(), new NavController.restoreStateInternal.3(s1));
            v v1 = (v)M.asMutableMap(this.o).remove(s1);
            L l0 = navDestination0.matchRoute(s);
            A.checkNotNull(l0);
            if(v1 == null) {
                bundle0 = null;
            }
            else {
                NavBackStackEntryState navBackStackEntryState0 = (NavBackStackEntryState)v1.firstOrNull();
                bundle0 = navBackStackEntryState0 == null ? null : navBackStackEntryState0.getArgs();
            }
            z = l0.hasMatchingArgs(bundle0) ? this.f(this.j(v1), null, null, null) : false;
        label_27:
            for(Object object1: linkedHashMap0.values()) {
                ((NavController.NavControllerNavigatorState)object1).setNavigating(false);
            }
            return z && this.n(s, true, false);
        }
        StringBuilder stringBuilder0 = e.y("Restore State failed: route ", s, " cannot be found from the current destination ");
        stringBuilder0.append(this.getCurrentDestination());
        throw new IllegalStateException(stringBuilder0.toString().toString());
    }

    public final boolean clearBackStack() {
        A.reifiedOperationMarker(6, "T");
        return this.clearBackStack(RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(null)));
    }

    // 去混淆评级： 低(20)
    public final boolean clearBackStack(int v) {
        return this.b(v) && this.d();
    }

    public final boolean clearBackStack(Object object0) {
        A.checkNotNullParameter(object0, "route");
        return this.c(this.g(object0)) && this.d();
    }

    public final boolean clearBackStack(String s) {
        A.checkNotNullParameter(s, "route");
        return this.c(s) && this.d();
    }

    public NavDeepLinkBuilder createDeepLink() {
        return new NavDeepLinkBuilder(this);
    }

    public final boolean d() {
        v v0;
        while(true) {
            v0 = this.g;
            if(v0.isEmpty() || !(((s)v0.last()).getDestination() instanceof NavGraph)) {
                break;
            }
            NavController.p(this, ((s)v0.last()));
        }
        s s0 = (s)v0.lastOrNull();
        ArrayList arrayList0 = this.D;
        if(s0 != null) {
            arrayList0.add(s0);
        }
        ++this.C;
        this.updateBackStackLifecycle$navigation_runtime_release();
        int v1 = this.C - 1;
        this.C = v1;
        if(v1 == 0) {
            List list0 = s0.toMutableList(arrayList0);
            arrayList0.clear();
            for(Object object0: list0) {
                s s1 = (s)object0;
                for(Object object1: this.s) {
                    ((x)object1).onDestinationChanged(this, s1.getDestination(), s1.getArguments());
                }
                this.F.tryEmit(s1);
            }
            List list1 = s0.toMutableList(v0);
            ((StateFlowImpl)this.h).tryEmit(list1);
            List list2 = this.populateVisibleEntries$navigation_runtime_release();
            ((StateFlowImpl)this.j).tryEmit(list2);
        }
        return s0 != null;
    }

    public final boolean e(ArrayList arrayList0, NavDestination navDestination0, boolean z, boolean z1) {
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        v v0 = new v();
        for(Object object0: arrayList0) {
            Ref.BooleanRef ref$BooleanRef1 = new Ref.BooleanRef();
            Object object1 = this.g.last();
            this.A = new NavController.executePopOperations.1(ref$BooleanRef1, ref$BooleanRef0, this, z1, v0);
            ((Navigator)object0).popBackStack(((s)object1), z1);
            this.A = null;
            if(!ref$BooleanRef1.element) {
                break;
            }
        }
        if(z1) {
            LinkedHashMap linkedHashMap0 = this.n;
            if(!z) {
                for(Object object2: SequencesKt___SequencesKt.takeWhile(SequencesKt__SequencesKt.generateSequence(navDestination0, NavController.executePopOperations.2.INSTANCE), new NavController.executePopOperations.3(this))) {
                    NavBackStackEntryState navBackStackEntryState0 = (NavBackStackEntryState)v0.firstOrNull();
                    linkedHashMap0.put(((NavDestination)object2).getId(), (navBackStackEntryState0 == null ? null : navBackStackEntryState0.getId()));
                }
            }
            if(!v0.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState1 = (NavBackStackEntryState)v0.first();
                for(Object object3: SequencesKt___SequencesKt.takeWhile(SequencesKt__SequencesKt.generateSequence(NavController.findDestination$default(this, navBackStackEntryState1.getDestinationId(), null, 2, null), NavController.executePopOperations.5.INSTANCE), new NavController.executePopOperations.6(this))) {
                    linkedHashMap0.put(((NavDestination)object3).getId(), navBackStackEntryState1.getId());
                }
                if(linkedHashMap0.values().contains(navBackStackEntryState1.getId())) {
                    this.o.put(navBackStackEntryState1.getId(), v0);
                }
            }
        }
        this.r();
        return ref$BooleanRef0.element;
    }

    public static final void enableDeepLinkSaveState(boolean z) {
        NavController.Companion.enableDeepLinkSaveState(z);
    }

    public void enableOnBackPressed(boolean z) {
        this.w = z;
        this.r();
    }

    public final boolean f(ArrayList arrayList0, Bundle bundle0, V v0, x0 x00) {
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for(Object object0: arrayList0) {
            if(!(((s)object0).getDestination() instanceof NavGraph)) {
                arrayList2.add(object0);
            }
        }
        Iterator iterator1 = arrayList2.iterator();
        while(true) {
            Object object1 = null;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object2 = iterator1.next();
            s s0 = (s)object2;
            List list0 = (List)s0.lastOrNull(arrayList1);
            if(list0 != null) {
                s s1 = (s)s0.last(list0);
                if(s1 != null) {
                    NavDestination navDestination0 = s1.getDestination();
                    if(navDestination0 != null) {
                        object1 = navDestination0.getNavigatorName();
                    }
                }
            }
            if(A.areEqual(object1, s0.getDestination().getNavigatorName())) {
                list0.add(s0);
            }
            else {
                arrayList1.add(h0.mutableListOf(new s[]{s0}));
            }
        }
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        for(Object object3: arrayList1) {
            Navigator navigator0 = this.x.getNavigator(((s)s0.first(((List)object3))).getDestination().getNavigatorName());
            this.z = new NavController.executeRestoreState.3(ref$BooleanRef0, arrayList0, new Ref.IntRef(), this, bundle0);
            navigator0.navigate(((List)object3), v0, x00);
            this.z = null;
        }
        return ref$BooleanRef0.element;
    }

    public final NavDestination findDestination(int v, NavDestination navDestination0) {
        NavDestination navDestination1;
        NavGraph navGraph0 = this.c;
        if(navGraph0 == null) {
            return null;
        }
        A.checkNotNull(navGraph0);
        if(navGraph0.getId() == v && (navDestination0 == null || A.areEqual(this.c, navDestination0) && navDestination0.getParent() == null)) {
            return this.c;
        }
        s s0 = (s)this.g.lastOrNull();
        if(s0 == null) {
            navDestination1 = this.c;
            A.checkNotNull(navDestination1);
        }
        else {
            navDestination1 = s0.getDestination();
            if(navDestination1 == null) {
                navDestination1 = this.c;
                A.checkNotNull(navDestination1);
                return this.findDestinationComprehensive(navDestination1, v, false, navDestination0);
            }
        }
        return this.findDestinationComprehensive(navDestination1, v, false, navDestination0);
    }

    public final NavDestination findDestination(String s) {
        A.checkNotNullParameter(s, "route");
        NavGraph navGraph0 = this.c;
        if(navGraph0 == null) {
            return null;
        }
        A.checkNotNull(navGraph0);
        if(!A.areEqual(navGraph0.getRoute(), s)) {
            NavGraph navGraph1 = this.c;
            A.checkNotNull(navGraph1);
            if(navGraph1.matchRoute(s) == null) {
                return this.i(this.g).findNode(s);
            }
        }
        return this.c;
    }

    public static NavDestination findDestination$default(NavController navController0, int v, NavDestination navDestination0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if((v1 & 2) != 0) {
            navDestination0 = null;
        }
        return navController0.findDestination(v, navDestination0);
    }

    public final NavDestination findDestinationComprehensive(NavDestination navDestination0, int v, boolean z, NavDestination navDestination1) {
        A.checkNotNullParameter(navDestination0, "<this>");
        if(navDestination0.getId() == v && (navDestination1 == null || A.areEqual(navDestination0, navDestination1) && A.areEqual(navDestination0.getParent(), navDestination1.getParent()))) {
            return navDestination0;
        }
        if(navDestination0 instanceof NavGraph) {
            return ((NavGraph)navDestination0).findNodeComprehensive(v, ((NavGraph)navDestination0), z, navDestination1);
        }
        NavGraph navGraph0 = navDestination0.getParent();
        A.checkNotNull(navGraph0);
        return navGraph0.findNodeComprehensive(v, navGraph0, z, navDestination1);
    }

    public static NavDestination findDestinationComprehensive$default(NavController navController0, NavDestination navDestination0, int v, boolean z, NavDestination navDestination1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if((v1 & 4) != 0) {
            navDestination1 = null;
        }
        return navController0.findDestinationComprehensive(navDestination0, v, z, navDestination1);
    }

    public final String g(Object object0) {
        int v = RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(G.getOrCreateKotlinClass(object0.getClass())));
        NavDestination navDestination0 = NavController.findDestinationComprehensive$default(this, this.getGraph(), v, true, null, 4, null);
        if(navDestination0 == null) {
            throw new IllegalArgumentException(("Destination with route " + G.getOrCreateKotlinClass(object0.getClass()).getSimpleName() + " cannot be found in navigation graph " + this.c).toString());
        }
        Map map0 = navDestination0.getArguments();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
        for(Object object1: map0.entrySet()) {
            linkedHashMap0.put(((Map.Entry)object1).getKey(), ((m)((Map.Entry)object1).getValue()).getType());
        }
        return RouteSerializerKt.generateRouteWithArgs(object0, linkedHashMap0);
    }

    public final s getBackStackEntry() {
        A.reifiedOperationMarker(6, "T");
        Object object0 = null;
        int v = RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(null));
        NavDestination navDestination0 = NavController.findDestinationComprehensive$default(this, this.getGraph(), v, true, null, 4, null);
        Class class0 = Object.class;
        if(navDestination0 != null) {
            List list0 = (List)this.getCurrentBackStack().getValue();
            ListIterator listIterator0 = list0.listIterator(list0.size());
            while(listIterator0.hasPrevious()) {
                Object object1 = listIterator0.previous();
                if(((s)object1).getDestination().getId() == v) {
                    object0 = object1;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(((s)object0) != null) {
                return (s)object0;
            }
            A.reifiedOperationMarker(4, "T");
            throw new IllegalArgumentException(("No destination with route " + G.getOrCreateKotlinClass(class0).getSimpleName() + " is on the NavController\'s back stack. The current destination is " + this.getCurrentDestination()).toString());
        }
        A.reifiedOperationMarker(4, "T");
        throw new IllegalArgumentException(("Destination with route " + G.getOrCreateKotlinClass(class0).getSimpleName() + " cannot be found in navigation graph " + this.getGraph()).toString());
    }

    public s getBackStackEntry(int v) {
        Object object0 = null;
        ListIterator listIterator0 = this.g.listIterator(this.g.size());
        while(listIterator0.hasPrevious()) {
            Object object1 = listIterator0.previous();
            if(((s)object1).getDestination().getId() == v) {
                object0 = object1;
                break;
            }
        }
        if(((s)object0) != null) {
            return (s)object0;
        }
        StringBuilder stringBuilder0 = d.f(v, "No destination with ID ", " is on the NavController\'s back stack. The current destination is ");
        stringBuilder0.append(this.getCurrentDestination());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final s getBackStackEntry(Object object0) {
        A.checkNotNullParameter(object0, "route");
        return this.getBackStackEntry(this.g(object0));
    }

    public final s getBackStackEntry(String s) {
        Object object0 = null;
        A.checkNotNullParameter(s, "route");
        ListIterator listIterator0 = this.g.listIterator(this.g.size());
        while(listIterator0.hasPrevious()) {
            Object object1 = listIterator0.previous();
            if(((s)object1).getDestination().hasRoute(s, ((s)object1).getArguments())) {
                object0 = object1;
                break;
            }
        }
        if(((s)object0) != null) {
            return (s)object0;
        }
        StringBuilder stringBuilder0 = e.y("No destination with route ", s, " is on the NavController\'s back stack. The current destination is ");
        stringBuilder0.append(this.getCurrentDestination());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public final Context getContext() {
        return this.a;
    }

    public final e0 getCurrentBackStack() {
        return this.i;
    }

    public s getCurrentBackStackEntry() {
        return (s)this.g.lastOrNull();
    }

    public final h getCurrentBackStackEntryFlow() {
        return this.G;
    }

    public NavDestination getCurrentDestination() {
        s s0 = this.getCurrentBackStackEntry();
        return s0 == null ? null : s0.getDestination();
    }

    public NavGraph getGraph() {
        NavGraph navGraph0 = this.c;
        if(navGraph0 == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        A.checkNotNull(navGraph0, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return navGraph0;
    }

    public final Lifecycle.State getHostLifecycleState$navigation_runtime_release() {
        return this.p == null ? Lifecycle.State.CREATED : this.t;
    }

    public T getNavInflater() {
        return (T)this.E.getValue();
    }

    public A0 getNavigatorProvider() {
        return this.x;
    }

    public s getPreviousBackStackEntry() {
        Iterator iterator0 = s0.reversed(this.g).iterator();
        if(iterator0.hasNext()) {
            iterator0.next();
        }
        for(Object object0: SequencesKt__SequencesKt.asSequence(iterator0)) {
            if(!(((s)object0).getDestination() instanceof NavGraph)) {
                return (s)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public P0 getViewModelStoreOwner(int v) {
        if(this.r == null) {
            throw new IllegalStateException("You must call setViewModelStore() before calling getViewModelStoreOwner().");
        }
        P0 p00 = this.getBackStackEntry(v);
        if(!(((s)p00).getDestination() instanceof NavGraph)) {
            throw new IllegalArgumentException(("No NavGraph with ID " + v + " is on the NavController\'s back stack").toString());
        }
        return p00;
    }

    public final e0 getVisibleEntries() {
        return this.k;
    }

    public final int h() {
        int v = 0;
        v v1 = this.g;
        if(v1 == null || !v1.isEmpty()) {
            for(Object object0: v1) {
                if(!(((s)object0).getDestination() instanceof NavGraph)) {
                    ++v;
                    if(v < 0) {
                        h0.throwCountOverflow();
                    }
                }
            }
        }
        return v;
    }

    public boolean handleDeepLink(Intent intent0) {
        NavDestination navDestination3;
        NavDestination navDestination1;
        Context context0;
        String s;
        int[] arr_v;
        int v = 0;
        if(intent0 == null) {
            return false;
        }
        Bundle bundle0 = intent0.getExtras();
        if(bundle0 == null) {
            arr_v = null;
        }
        else {
            try {
                arr_v = bundle0.getIntArray("android-support-nav:controller:deepLinkIds");
            }
            catch(Exception exception0) {
                Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent0, exception0);
                arr_v = null;
            }
        }
        ArrayList arrayList0 = bundle0 == null ? null : bundle0.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        Bundle bundle1 = new Bundle();
        Bundle bundle2 = bundle0 == null ? null : bundle0.getBundle("android-support-nav:controller:deepLinkExtras");
        if(bundle2 != null) {
            bundle1.putAll(bundle2);
        }
        v v1 = this.g;
        if(arr_v == null || arr_v.length == 0) {
            NavGraph navGraph0 = this.i(v1);
            L l0 = navGraph0.matchDeepLinkComprehensive(new K(intent0), true, true, navGraph0);
            if(l0 != null) {
                NavDestination navDestination0 = l0.getDestination();
                int[] arr_v1 = NavDestination.buildDeepLinkIds$default(navDestination0, null, 1, null);
                Bundle bundle3 = navDestination0.addInDefaultArgs(l0.getMatchingArgs());
                if(bundle3 != null) {
                    bundle1.putAll(bundle3);
                }
                arr_v = arr_v1;
                arrayList0 = null;
            }
        }
        if(arr_v != null && arr_v.length != 0) {
            NavGraph navGraph1 = this.c;
            for(int v2 = 0; true; ++v2) {
                s = null;
                context0 = this.a;
                if(v2 >= arr_v.length) {
                    break;
                }
                int v3 = arr_v[v2];
                if(v2 == 0) {
                    NavGraph navGraph2 = this.c;
                    A.checkNotNull(navGraph2);
                    navDestination1 = navGraph2.getId() == v3 ? this.c : null;
                }
                else {
                    A.checkNotNull(navGraph1);
                    navDestination1 = navGraph1.findNode(v3);
                }
                if(navDestination1 == null) {
                    s = NavDestination.Companion.getDisplayName(context0, v3);
                    break;
                }
                if(v2 != arr_v.length - 1 && navDestination1 instanceof NavGraph) {
                    NavGraph navGraph3;
                    for(navGraph3 = (NavGraph)navDestination1; true; navGraph3 = (NavGraph)navGraph3.findNode(navGraph3.getStartDestinationId())) {
                        A.checkNotNull(navGraph3);
                        if(!(navGraph3.findNode(navGraph3.getStartDestinationId()) instanceof NavGraph)) {
                            break;
                        }
                    }
                    navGraph1 = navGraph3;
                }
            }
            if(s != null) {
                Log.i("NavController", "Could not find destination " + s + " in the navigation graph, ignoring the deep link from " + intent0);
                return false;
            }
            bundle1.putParcelable("android-support-nav:controller:deepLinkIntent", intent0);
            Bundle[] arr_bundle = new Bundle[arr_v.length];
            for(int v4 = 0; v4 < arr_v.length; ++v4) {
                Bundle bundle4 = new Bundle();
                bundle4.putAll(bundle1);
                if(arrayList0 != null) {
                    Bundle bundle5 = (Bundle)arrayList0.get(v4);
                    if(bundle5 != null) {
                        bundle4.putAll(bundle5);
                    }
                }
                arr_bundle[v4] = bundle4;
            }
            int v5 = intent0.getFlags();
            if((0x10000000 & v5) != 0 && (v5 & 0x8000) == 0) {
                intent0.addFlags(0x8000);
                B1 b10 = B1.create(context0).addNextIntentWithParentStack(intent0);
                A.checkNotNullExpressionValue(b10, "create(context).addNextI…ntWithParentStack(intent)");
                b10.startActivities();
                Activity activity0 = this.b;
                if(activity0 != null) {
                    activity0.finish();
                    activity0.overridePendingTransition(0, 0);
                }
                return true;
            }
            if((0x10000000 & v5) != 0) {
                if(!v1.isEmpty()) {
                    NavGraph navGraph4 = this.c;
                    A.checkNotNull(navGraph4);
                    this.m(navGraph4.getId(), true, false);
                }
                while(v < arr_v.length) {
                    int v6 = arr_v[v];
                    Bundle bundle6 = arr_bundle[v];
                    NavDestination navDestination2 = NavController.findDestination$default(this, v6, null, 2, null);
                    if(navDestination2 != null) {
                        this.l(navDestination2, bundle6, W.navOptions(new l(this) {
                            final NavDestination $node;

                            {
                                this.$node = navDestination0;
                                NavController.this = navController0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((NavOptionsBuilder)object0));
                                return kotlin.L.INSTANCE;
                            }

                            public final void invoke(NavOptionsBuilder navOptionsBuilder0) {
                                A.checkNotNullParameter(navOptionsBuilder0, "$this$navOptions");
                                navOptionsBuilder0.anim(androidx.navigation.NavController.handleDeepLink.2.1.INSTANCE);
                                NavDestination navDestination0 = this.$node;
                                if(navDestination0 instanceof NavGraph) {
                                    t t0 = NavDestination.Companion.getHierarchy(navDestination0);
                                    NavController navController0 = NavController.this;
                                    for(Object object0: t0) {
                                        NavDestination navDestination1 = navController0.getCurrentDestination();
                                        if(A.areEqual(((NavDestination)object0), (navDestination1 == null ? null : navDestination1.getParent()))) {
                                            return;
                                        }
                                        if(false) {
                                            break;
                                        }
                                    }
                                    if(NavController.H) {
                                        NavGraph navGraph0 = NavController.this.getGraph();
                                        navOptionsBuilder0.popUpTo(NavGraph.Companion.findStartDestination(navGraph0).getId(), androidx.navigation.NavController.handleDeepLink.2.2.INSTANCE);
                                    }
                                }

                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/e;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/e;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                final class androidx.navigation.NavController.handleDeepLink.2.1 extends Lambda implements l {
                                    public static final androidx.navigation.NavController.handleDeepLink.2.1 INSTANCE;

                                    static {
                                        androidx.navigation.NavController.handleDeepLink.2.1.INSTANCE = new androidx.navigation.NavController.handleDeepLink.2.1();
                                    }

                                    public androidx.navigation.NavController.handleDeepLink.2.1() {
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.navigation.e)object0));
                                        return kotlin.L.INSTANCE;
                                    }

                                    public final void invoke(androidx.navigation.e e0) {
                                        A.checkNotNullParameter(e0, "$this$anim");
                                        e0.setEnter(0);
                                        e0.setExit(0);
                                    }
                                }


                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/C0;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/C0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                final class androidx.navigation.NavController.handleDeepLink.2.2 extends Lambda implements l {
                                    public static final androidx.navigation.NavController.handleDeepLink.2.2 INSTANCE;

                                    static {
                                        androidx.navigation.NavController.handleDeepLink.2.2.INSTANCE = new androidx.navigation.NavController.handleDeepLink.2.2();
                                    }

                                    public androidx.navigation.NavController.handleDeepLink.2.2() {
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((C0)object0));
                                        return kotlin.L.INSTANCE;
                                    }

                                    public final void invoke(C0 c00) {
                                        A.checkNotNullParameter(c00, "$this$popUpTo");
                                        c00.setSaveState(true);
                                    }
                                }

                            }
                        }), null);
                        ++v;
                        continue;
                    }
                    StringBuilder stringBuilder0 = e.y("Deep Linking failed: destination ", NavDestination.Companion.getDisplayName(context0, v6), " cannot be found from the current destination ");
                    stringBuilder0.append(this.getCurrentDestination());
                    throw new IllegalStateException(stringBuilder0.toString());
                }
                this.f = true;
                return true;
            }
            NavGraph navGraph5 = this.c;
            for(int v7 = 0; v7 < arr_v.length; ++v7) {
                int v8 = arr_v[v7];
                Bundle bundle7 = arr_bundle[v7];
                if(v7 == 0) {
                    navDestination3 = this.c;
                }
                else {
                    A.checkNotNull(navGraph5);
                    navDestination3 = navGraph5.findNode(v8);
                }
                if(navDestination3 == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.Companion.getDisplayName(context0, v8) + " cannot be found in graph " + navGraph5);
                }
                if(v7 == arr_v.length - 1) {
                    androidx.navigation.U u0 = new androidx.navigation.U();
                    NavGraph navGraph7 = this.c;
                    A.checkNotNull(navGraph7);
                    this.l(navDestination3, bundle7, androidx.navigation.U.setPopUpTo$default(u0, navGraph7.getId(), true, false, 4, null).setEnterAnim(0).setExitAnim(0).build(), null);
                }
                else if(navDestination3 instanceof NavGraph) {
                    NavGraph navGraph6;
                    for(navGraph6 = (NavGraph)navDestination3; true; navGraph6 = (NavGraph)navGraph6.findNode(navGraph6.getStartDestinationId())) {
                        A.checkNotNull(navGraph6);
                        if(!(navGraph6.findNode(navGraph6.getStartDestinationId()) instanceof NavGraph)) {
                            break;
                        }
                    }
                    navGraph5 = navGraph6;
                }
            }
            this.f = true;
            return true;
        }
        return false;
    }

    public final NavGraph i(v v0) {
        NavDestination navDestination0;
        s s0 = (s)v0.lastOrNull();
        if(s0 == null) {
            navDestination0 = this.c;
            A.checkNotNull(navDestination0);
        }
        else {
            navDestination0 = s0.getDestination();
            if(navDestination0 == null) {
                navDestination0 = this.c;
                A.checkNotNull(navDestination0);
            }
        }
        if(navDestination0 instanceof NavGraph) {
            return (NavGraph)navDestination0;
        }
        NavGraph navGraph0 = navDestination0.getParent();
        A.checkNotNull(navGraph0);
        return navGraph0;
    }

    public final ArrayList j(v v0) {
        NavDestination navDestination0;
        ArrayList arrayList0 = new ArrayList();
        s s0 = (s)this.g.lastOrNull();
        if(s0 == null) {
            navDestination0 = this.getGraph();
        }
        else {
            navDestination0 = s0.getDestination();
            if(navDestination0 == null) {
                navDestination0 = this.getGraph();
            }
        }
        if(v0 != null) {
            for(Object object0: v0) {
                NavBackStackEntryState navBackStackEntryState0 = (NavBackStackEntryState)object0;
                NavDestination navDestination1 = NavController.findDestinationComprehensive$default(this, navDestination0, navBackStackEntryState0.getDestinationId(), true, null, 4, null);
                Context context0 = this.a;
                if(navDestination1 == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + NavDestination.Companion.getDisplayName(context0, navBackStackEntryState0.getDestinationId()) + " cannot be found from the current destination " + navDestination0).toString());
                }
                arrayList0.add(navBackStackEntryState0.instantiate(context0, navDestination1, this.getHostLifecycleState$navigation_runtime_release(), this.r));
                navDestination0 = navDestination1;
            }
        }
        return arrayList0;
    }

    public final void k(s s0, s s1) {
        this.l.put(s0, s1);
        LinkedHashMap linkedHashMap0 = this.m;
        if(linkedHashMap0.get(s1) == null) {
            linkedHashMap0.put(s1, new AtomicInteger(0));
        }
        Object object0 = linkedHashMap0.get(s1);
        A.checkNotNull(object0);
        ((AtomicInteger)object0).incrementAndGet();
    }

    public final void l(NavDestination navDestination0, Bundle bundle0, V v0, x0 x00) {
        int v5;
        v v4;
        boolean z;
        LinkedHashMap linkedHashMap0 = this.y;
        for(Object object0: linkedHashMap0.values()) {
            ((NavController.NavControllerNavigatorState)object0).setNavigating(true);
        }
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        int v1 = 0;
        if(v0 == null) {
            z = false;
        }
        else if(v0.getPopUpToRoute() != null) {
            String s = v0.getPopUpToRoute();
            A.checkNotNull(s);
            z = this.n(s, v0.isPopUpToInclusive(), v0.shouldPopUpToSaveState());
        }
        else if(v0.getPopUpToRouteClass() != null) {
            kotlin.reflect.d d0 = v0.getPopUpToRouteClass();
            A.checkNotNull(d0);
            z = this.m(RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(d0)), v0.isPopUpToInclusive(), v0.shouldPopUpToSaveState());
        }
        else if(v0.getPopUpToRouteObject() != null) {
            Object object1 = v0.getPopUpToRouteObject();
            A.checkNotNull(object1);
            z = this.n(this.g(object1), v0.isPopUpToInclusive(), v0.shouldPopUpToSaveState());
        }
        else if(v0.getPopUpToId() == -1) {
            z = false;
        }
        else {
            z = this.m(v0.getPopUpToId(), v0.isPopUpToInclusive(), v0.shouldPopUpToSaveState());
        }
        Bundle bundle1 = navDestination0.addInDefaultArgs(bundle0);
        if(v0 == null || !v0.shouldRestoreState() || !this.n.containsKey(navDestination0.getId())) {
            if(v0 == null || !v0.shouldLaunchSingleTop()) {
                v5 = 0;
            }
            else {
                int v2 = -1;
                s s1 = this.getCurrentBackStackEntry();
                v v3 = this.g;
                ListIterator listIterator0 = v3.listIterator(v3.size());
                while(listIterator0.hasPrevious()) {
                    if(((s)listIterator0.previous()).getDestination() == navDestination0) {
                        v2 = listIterator0.nextIndex();
                        break;
                    }
                }
                if(v2 == -1) {
                    v5 = 0;
                }
                else if(navDestination0 instanceof NavGraph) {
                    List list0 = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(NavGraph.Companion.childHierarchy(((NavGraph)navDestination0)), NavController.launchSingleTopInternal.childHierarchyId.1.INSTANCE));
                    if(v3.size() - v2 == list0.size()) {
                        Iterable iterable0 = v3.subList(v2, v3.size());
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                        for(Object object2: iterable0) {
                            arrayList0.add(((s)object2).getDestination().getId());
                        }
                        if(A.areEqual(arrayList0, list0)) {
                            v4 = new v();
                            goto label_64;
                        }
                        else {
                            v5 = 0;
                        }
                    }
                    else {
                        v5 = 0;
                    }
                }
                else if(s1 == null) {
                    v5 = 0;
                }
                else {
                    NavDestination navDestination1 = s1.getDestination();
                    if(navDestination1 == null || navDestination0.getId() != navDestination1.getId()) {
                        v5 = 0;
                    }
                    else {
                        v4 = new v();
                    label_64:
                        while(h0.getLastIndex(v3) >= v2) {
                            s s2 = (s)n0.removeLast(v3);
                            this.unlinkChildFromParent$navigation_runtime_release(s2);
                            v4.addFirst(new s(s2, s2.getDestination().addInDefaultArgs(bundle0)));
                        }
                        for(Object object3: v4) {
                            s s3 = (s)object3;
                            NavGraph navGraph0 = s3.getDestination().getParent();
                            if(navGraph0 != null) {
                                this.k(s3, this.getBackStackEntry(navGraph0.getId()));
                            }
                            v3.add(s3);
                        }
                        for(Object object4: v4) {
                            this.x.getNavigator(((s)object4).getDestination().getNavigatorName()).onLaunchSingleTop(((s)object4));
                        }
                        v5 = 1;
                    }
                }
            }
            if(v5 == 0) {
                Lifecycle.State lifecycle$State0 = this.getHostLifecycleState$navigation_runtime_release();
                s s4 = p.create$default(s.Companion, this.a, navDestination0, bundle1, lifecycle$State0, this.r, null, null, 0x60, null);
                Navigator navigator0 = this.x.getNavigator(navDestination0.getNavigatorName());
                List list1 = kotlin.collections.f0.listOf(s4);
                this.z = new NavController.navigate.5(ref$BooleanRef0, this, navDestination0, bundle1);
                navigator0.navigate(list1, v0, x00);
                this.z = null;
            }
            v1 = v5;
        }
        else {
            ref$BooleanRef0.element = this.q(navDestination0.getId(), bundle1, v0, x00);
        }
        this.r();
        for(Object object5: linkedHashMap0.values()) {
            ((NavController.NavControllerNavigatorState)object5).setNavigating(false);
        }
        if(!z && !ref$BooleanRef0.element && v1 == 0) {
            this.updateBackStackLifecycle$navigation_runtime_release();
            return;
        }
        this.d();
    }

    public final boolean m(int v, boolean z, boolean z1) {
        NavDestination navDestination0;
        v v1 = this.g;
        if(v1.isEmpty()) {
            return false;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: s0.reversed(v1)) {
            navDestination0 = ((s)object0).getDestination();
            Navigator navigator0 = this.x.getNavigator(navDestination0.getNavigatorName());
            if(z || navDestination0.getId() != v) {
                arrayList0.add(navigator0);
            }
            if(navDestination0.getId() != v) {
                continue;
            }
            goto label_14;
        }
        navDestination0 = null;
    label_14:
        if(navDestination0 == null) {
            Log.i("NavController", "Ignoring popBackStack to destination " + NavDestination.Companion.getDisplayName(this.a, v) + " as it was not found on the current back stack");
            return false;
        }
        return this.e(arrayList0, navDestination0, z, z1);
    }

    public final boolean n(String s, boolean z, boolean z1) {
        Object object0;
        NavDestination navDestination0;
        v v0 = this.g;
        if(v0.isEmpty()) {
            return false;
        }
        ArrayList arrayList0 = new ArrayList();
        ListIterator listIterator0 = v0.listIterator(v0.size());
        do {
            navDestination0 = null;
            if(!listIterator0.hasPrevious()) {
                goto label_14;
            }
            object0 = listIterator0.previous();
            s s1 = (s)object0;
            boolean z2 = s1.getDestination().hasRoute(s, s1.getArguments());
            if(z || !z2) {
                arrayList0.add(this.x.getNavigator(s1.getDestination().getNavigatorName()));
            }
        }
        while(!z2);
        goto label_15;
    label_14:
        object0 = null;
    label_15:
        if(((s)object0) != null) {
            navDestination0 = ((s)object0).getDestination();
        }
        if(navDestination0 == null) {
            Log.i("NavController", "Ignoring popBackStack to route " + s + " as it was not found on the current back stack");
            return false;
        }
        return this.e(arrayList0, navDestination0, z, z1);
    }

    public void navigate(int v) {
        this.navigate(v, null);
    }

    public void navigate(int v, Bundle bundle0) {
        this.navigate(v, bundle0, null);
    }

    public void navigate(int v, Bundle bundle0, V v1) {
        this.navigate(v, bundle0, v1, null);
    }

    public void navigate(int v, Bundle bundle0, V v1, x0 x00) {
        Bundle bundle2;
        int v3;
        v v2 = this.g;
        NavDestination navDestination0 = v2.isEmpty() ? this.c : ((s)v2.last()).getDestination();
        if(navDestination0 == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        androidx.navigation.j j0 = navDestination0.getAction(v);
        if(j0 == null) {
            v3 = v;
            bundle2 = null;
        }
        else {
            if(v1 == null) {
                v1 = j0.getNavOptions();
            }
            v3 = j0.getDestinationId();
            Bundle bundle1 = j0.getDefaultArguments();
            if(bundle1 == null) {
                bundle2 = null;
            }
            else {
                bundle2 = new Bundle();
                bundle2.putAll(bundle1);
            }
        }
        if(bundle0 != null) {
            if(bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putAll(bundle0);
        }
        if(v3 == 0 && v1 != null && (v1.getPopUpToId() != -1 || v1.getPopUpToRoute() != null || v1.getPopUpToRouteClass() != null)) {
            if(v1.getPopUpToRoute() != null) {
                String s = v1.getPopUpToRoute();
                A.checkNotNull(s);
                NavController.popBackStack$default(this, s, v1.isPopUpToInclusive(), false, 4, null);
                return;
            }
            if(v1.getPopUpToRouteClass() != null) {
                kotlin.reflect.d d0 = v1.getPopUpToRouteClass();
                A.checkNotNull(d0);
                this.popBackStack(RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(d0)), v1.isPopUpToInclusive());
                return;
            }
            if(v1.getPopUpToId() != -1) {
                this.popBackStack(v1.getPopUpToId(), v1.isPopUpToInclusive());
            }
            return;
        }
        if(v3 == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        NavDestination navDestination1 = NavController.findDestination$default(this, v3, null, 2, null);
        if(navDestination1 == null) {
            NavDestination.Companion navDestination$Companion0 = NavDestination.Companion;
            Context context0 = this.a;
            String s1 = navDestination$Companion0.getDisplayName(context0, v3);
            if(j0 == null) {
                throw new IllegalArgumentException("Navigation action/destination " + s1 + " cannot be found from the current destination " + navDestination0);
            }
            StringBuilder stringBuilder0 = e.y("Navigation destination ", s1, " referenced from action ");
            stringBuilder0.append(navDestination$Companion0.getDisplayName(context0, v));
            stringBuilder0.append(" cannot be found from the current destination ");
            stringBuilder0.append(navDestination0);
            throw new IllegalArgumentException(stringBuilder0.toString().toString());
        }
        this.l(navDestination1, bundle2, v1, x00);
    }

    public void navigate(Uri uri0) {
        A.checkNotNullParameter(uri0, "deepLink");
        this.navigate(new K(uri0, null, null));
    }

    public void navigate(Uri uri0, V v0) {
        A.checkNotNullParameter(uri0, "deepLink");
        this.navigate(new K(uri0, null, null), v0, null);
    }

    public void navigate(Uri uri0, V v0, x0 x00) {
        A.checkNotNullParameter(uri0, "deepLink");
        this.navigate(new K(uri0, null, null), v0, x00);
    }

    public void navigate(K k0) {
        A.checkNotNullParameter(k0, "request");
        this.navigate(k0, null);
    }

    public void navigate(K k0, V v0) {
        A.checkNotNullParameter(k0, "request");
        this.navigate(k0, v0, null);
    }

    public void navigate(K k0, V v0, x0 x00) {
        A.checkNotNullParameter(k0, "request");
        if(this.c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + k0 + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        NavGraph navGraph0 = this.i(this.g);
        L l0 = navGraph0.matchDeepLinkComprehensive(k0, true, true, navGraph0);
        if(l0 == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + k0 + " cannot be found in the navigation graph " + this.c);
        }
        Bundle bundle0 = l0.getDestination().addInDefaultArgs(l0.getMatchingArgs());
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        Intent intent0 = new Intent();
        intent0.setDataAndType(k0.getUri(), k0.getMimeType());
        intent0.setAction(k0.getAction());
        bundle0.putParcelable("android-support-nav:controller:deepLinkIntent", intent0);
        this.l(l0.getDestination(), bundle0, v0, x00);
    }

    public void navigate(androidx.navigation.M m0) {
        A.checkNotNullParameter(m0, "directions");
        this.navigate(m0.getActionId(), m0.getArguments(), null);
    }

    public void navigate(androidx.navigation.M m0, V v0) {
        A.checkNotNullParameter(m0, "directions");
        this.navigate(m0.getActionId(), m0.getArguments(), v0);
    }

    public void navigate(androidx.navigation.M m0, x0 x00) {
        A.checkNotNullParameter(m0, "directions");
        A.checkNotNullParameter(x00, "navigatorExtras");
        this.navigate(m0.getActionId(), m0.getArguments(), null, x00);
    }

    public final void navigate(Object object0) {
        A.checkNotNullParameter(object0, "route");
        NavController.navigate$default(this, object0, null, null, 6, null);
    }

    public final void navigate(Object object0, l l0) {
        A.checkNotNullParameter(object0, "route");
        A.checkNotNullParameter(l0, "builder");
        NavController.navigate$default(this, object0, W.navOptions(l0), null, 4, null);
    }

    public final void navigate(Object object0, V v0) {
        A.checkNotNullParameter(object0, "route");
        NavController.navigate$default(this, object0, v0, null, 4, null);
    }

    public final void navigate(Object object0, V v0, x0 x00) {
        A.checkNotNullParameter(object0, "route");
        this.navigate(this.g(object0), v0, x00);
    }

    public final void navigate(String s) {
        A.checkNotNullParameter(s, "route");
        NavController.navigate$default(this, s, null, null, 6, null);
    }

    public final void navigate(String s, l l0) {
        A.checkNotNullParameter(s, "route");
        A.checkNotNullParameter(l0, "builder");
        NavController.navigate$default(this, s, W.navOptions(l0), null, 4, null);
    }

    public final void navigate(String s, V v0) {
        A.checkNotNullParameter(s, "route");
        NavController.navigate$default(this, s, v0, null, 4, null);
    }

    public final void navigate(String s, V v0, x0 x00) {
        A.checkNotNullParameter(s, "route");
        if(this.c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + s + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        NavGraph navGraph0 = this.i(this.g);
        L l0 = navGraph0.matchRouteComprehensive(s, true, true, navGraph0);
        if(l0 != null) {
            NavDestination navDestination0 = l0.getDestination();
            Bundle bundle0 = navDestination0.addInDefaultArgs(l0.getMatchingArgs());
            if(bundle0 == null) {
                bundle0 = new Bundle();
            }
            Intent intent0 = new Intent();
            Uri uri0 = Uri.parse(NavDestination.Companion.createRoute(navDestination0.getRoute()));
            A.checkExpressionValueIsNotNull(uri0, "Uri.parse(this)");
            intent0.setDataAndType(uri0, null);
            intent0.setAction(null);
            bundle0.putParcelable("android-support-nav:controller:deepLinkIntent", intent0);
            this.l(l0.getDestination(), bundle0, v0, x00);
            return;
        }
        StringBuilder stringBuilder0 = e.y("Navigation destination that matches route ", s, " cannot be found in the navigation graph ");
        stringBuilder0.append(this.c);
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public static void navigate$default(NavController navController0, Object object0, V v0, x0 x00, int v1, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if((v1 & 2) != 0) {
            v0 = null;
        }
        if((v1 & 4) != 0) {
            x00 = null;
        }
        navController0.navigate(object0, v0, x00);
    }

    public static void navigate$default(NavController navController0, String s, V v0, x0 x00, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if((v1 & 2) != 0) {
            v0 = null;
        }
        if((v1 & 4) != 0) {
            x00 = null;
        }
        navController0.navigate(s, v0, x00);
    }

    public boolean navigateUp() {
        Bundle bundle0;
        if(this.h() == 1) {
            Activity activity0 = this.b;
            if(activity0 == null) {
                bundle0 = null;
            }
            else {
                Intent intent0 = activity0.getIntent();
                bundle0 = intent0 == null ? null : intent0.getExtras();
            }
            if((bundle0 == null ? null : bundle0.getIntArray("android-support-nav:controller:deepLinkIds")) != null) {
                if(this.f) {
                    A.checkNotNull(activity0);
                    Intent intent1 = activity0.getIntent();
                    Bundle bundle1 = intent1.getExtras();
                    A.checkNotNull(bundle1);
                    int[] arr_v = bundle1.getIntArray("android-support-nav:controller:deepLinkIds");
                    A.checkNotNull(arr_v);
                    List list0 = b0.toMutableList(arr_v);
                    ArrayList arrayList0 = bundle1.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
                    if(list0.size() >= 2) {
                        int v = ((Number)n0.removeLast(list0)).intValue();
                        if(arrayList0 != null) {
                            Bundle bundle2 = (Bundle)n0.removeLast(arrayList0);
                        }
                        NavDestination navDestination0 = NavController.findDestinationComprehensive$default(this, this.getGraph(), v, false, null, 4, null);
                        if(navDestination0 instanceof NavGraph) {
                            v = NavGraph.Companion.findStartDestination(((NavGraph)navDestination0)).getId();
                        }
                        NavDestination navDestination1 = this.getCurrentDestination();
                        if(navDestination1 != null && v == navDestination1.getId()) {
                            NavDeepLinkBuilder navDeepLinkBuilder0 = this.createDeepLink();
                            Bundle bundle3 = f.bundleOf(new Pair[]{kotlin.t.to("android-support-nav:controller:deepLinkIntent", intent1)});
                            Bundle bundle4 = bundle1.getBundle("android-support-nav:controller:deepLinkExtras");
                            if(bundle4 != null) {
                                bundle3.putAll(bundle4);
                            }
                            navDeepLinkBuilder0.setArguments(bundle3);
                            int v1 = 0;
                            for(Object object0: list0) {
                                if(v1 < 0) {
                                    h0.throwIndexOverflow();
                                }
                                navDeepLinkBuilder0.addDestination(((Number)object0).intValue(), (arrayList0 == null ? null : ((Bundle)arrayList0.get(v1))));
                                ++v1;
                            }
                            navDeepLinkBuilder0.createTaskStackBuilder().startActivities();
                            activity0.finish();
                            return true;
                        }
                    }
                }
                return false;
            }
            NavDestination navDestination2 = this.getCurrentDestination();
            A.checkNotNull(navDestination2);
            int v2 = navDestination2.getId();
            for(NavGraph navGraph0 = navDestination2.getParent(); navGraph0 != null; navGraph0 = navGraph0.getParent()) {
                if(navGraph0.getStartDestinationId() != v2) {
                    Bundle bundle5 = new Bundle();
                    if(activity0 != null) {
                        A.checkNotNull(activity0);
                        if(activity0.getIntent() != null) {
                            A.checkNotNull(activity0);
                            if(activity0.getIntent().getData() != null) {
                                A.checkNotNull(activity0);
                                bundle5.putParcelable("android-support-nav:controller:deepLinkIntent", activity0.getIntent());
                                NavGraph navGraph1 = this.i(this.g);
                                A.checkNotNull(activity0);
                                Intent intent2 = activity0.getIntent();
                                A.checkNotNullExpressionValue(intent2, "activity!!.intent");
                                L l0 = navGraph1.matchDeepLinkComprehensive(new K(intent2), true, true, navGraph1);
                                if((l0 == null ? null : l0.getMatchingArgs()) != null) {
                                    bundle5.putAll(l0.getDestination().addInDefaultArgs(l0.getMatchingArgs()));
                                }
                            }
                        }
                    }
                    NavDeepLinkBuilder.setDestination$default(new NavDeepLinkBuilder(this), navGraph0.getId(), null, 2, null).setArguments(bundle5).createTaskStackBuilder().startActivities();
                    if(activity0 != null) {
                        activity0.finish();
                        return true;
                    }
                    return true;
                }
                v2 = navGraph0.getId();
            }
            return false;
        }
        return this.popBackStack();
    }

    public final void o(s s0, boolean z, v v0) {
        v v1 = this.g;
        s s1 = (s)v1.last();
        if(!A.areEqual(s1, s0)) {
            throw new IllegalStateException(("Attempted to pop " + s0.getDestination() + ", which is not the top of the back stack (" + s1.getDestination() + ')').toString());
        }
        n0.removeLast(v1);
        Navigator navigator0 = this.getNavigatorProvider().getNavigator(s1.getDestination().getNavigatorName());
        NavController.NavControllerNavigatorState navController$NavControllerNavigatorState0 = (NavController.NavControllerNavigatorState)this.y.get(navigator0);
        boolean z1 = true;
        if(navController$NavControllerNavigatorState0 == null) {
        label_12:
            if(!this.m.containsKey(s1)) {
                z1 = false;
            }
        }
        else {
            e0 e00 = navController$NavControllerNavigatorState0.getTransitionsInProgress();
            if(e00 == null) {
                goto label_12;
            }
            else {
                Set set0 = (Set)e00.getValue();
                if(set0 == null || !set0.contains(s1)) {
                    goto label_12;
                }
            }
        }
        Lifecycle.State lifecycle$State0 = s1.getLifecycle().getCurrentState();
        Lifecycle.State lifecycle$State1 = Lifecycle.State.CREATED;
        if(lifecycle$State0.isAtLeast(lifecycle$State1)) {
            if(z) {
                s1.setMaxLifecycle(lifecycle$State1);
                v0.addFirst(new NavBackStackEntryState(s1));
            }
            if(z1) {
                s1.setMaxLifecycle(lifecycle$State1);
            }
            else {
                s1.setMaxLifecycle(Lifecycle.State.DESTROYED);
                this.unlinkChildFromParent$navigation_runtime_release(s1);
            }
        }
        if(!z && !z1) {
            B b0 = this.r;
            if(b0 != null) {
                b0.clear(s1.getId());
            }
        }
    }

    public static void p(NavController navController0, s s0) {
        navController0.o(s0, false, new v());
    }

    public boolean popBackStack() {
        if(this.g.isEmpty()) {
            return false;
        }
        NavDestination navDestination0 = this.getCurrentDestination();
        A.checkNotNull(navDestination0);
        return this.popBackStack(navDestination0.getId(), true);
    }

    public boolean popBackStack(int v, boolean z) {
        return this.popBackStack(v, z, false);
    }

    // 去混淆评级： 低(20)
    public boolean popBackStack(int v, boolean z, boolean z1) {
        return this.m(v, z, z1) && this.d();
    }

    public final boolean popBackStack(Object object0, boolean z) {
        A.checkNotNullParameter(object0, "route");
        return NavController.popBackStack$default(this, object0, z, false, 4, null);
    }

    public final boolean popBackStack(Object object0, boolean z, boolean z1) {
        A.checkNotNullParameter(object0, "route");
        return this.n(this.g(object0), z, z1) && this.d();
    }

    public final boolean popBackStack(String s, boolean z) {
        A.checkNotNullParameter(s, "route");
        return NavController.popBackStack$default(this, s, z, false, 4, null);
    }

    public final boolean popBackStack(String s, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "route");
        return this.n(s, z, z1) && this.d();
    }

    public final boolean popBackStack(boolean z) {
        A.reifiedOperationMarker(6, "T");
        int v = RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(null));
        if(NavController.findDestinationComprehensive$default(this, this.getGraph(), v, true, null, 4, null) != null) {
            return this.popBackStack(v, z, false);
        }
        A.reifiedOperationMarker(4, "T");
        throw new IllegalArgumentException(("Destination with route " + G.getOrCreateKotlinClass(Object.class).getSimpleName() + " cannot be found in navigation graph " + this.getGraph()).toString());
    }

    public final boolean popBackStack(boolean z, boolean z1) {
        A.reifiedOperationMarker(6, "T");
        int v = RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(null));
        if(NavController.findDestinationComprehensive$default(this, this.getGraph(), v, true, null, 4, null) != null) {
            return this.popBackStack(v, z, z1);
        }
        A.reifiedOperationMarker(4, "T");
        throw new IllegalArgumentException(("Destination with route " + G.getOrCreateKotlinClass(Object.class).getSimpleName() + " cannot be found in navigation graph " + this.getGraph()).toString());
    }

    public static boolean popBackStack$default(NavController navController0, Object object0, boolean z, boolean z1, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        return navController0.popBackStack(object0, z, z1);
    }

    public static boolean popBackStack$default(NavController navController0, String s, boolean z, boolean z1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        return navController0.popBackStack(s, z, z1);
    }

    public static boolean popBackStack$default(NavController navController0, boolean z, boolean z1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        A.reifiedOperationMarker(6, "T");
        int v1 = RouteSerializerKt.generateHashCode(kotlinx.serialization.j.serializer(null));
        if(NavController.findDestinationComprehensive$default(navController0, navController0.getGraph(), v1, true, null, 4, null) != null) {
            return navController0.popBackStack(v1, z, z1);
        }
        A.reifiedOperationMarker(4, "T");
        throw new IllegalArgumentException(("Destination with route " + G.getOrCreateKotlinClass(Object.class).getSimpleName() + " cannot be found in navigation graph " + navController0.getGraph()).toString());
    }

    public final void popBackStackFromNavigator$navigation_runtime_release(s s0, a a0) {
        A.checkNotNullParameter(s0, "popUpTo");
        A.checkNotNullParameter(a0, "onComplete");
        v v0 = this.g;
        int v1 = v0.indexOf(s0);
        if(v1 < 0) {
            Log.i("NavController", "Ignoring pop of " + s0 + " as it was not found on the current back stack");
            return;
        }
        if(v1 + 1 != v0.size()) {
            this.m(((s)v0.get(v1 + 1)).getDestination().getId(), true, false);
        }
        NavController.p(this, s0);
        a0.invoke();
        this.r();
        this.d();
    }

    public final List populateVisibleEntries$navigation_runtime_release() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.y.values()) {
            Iterable iterable0 = (Iterable)((NavController.NavControllerNavigatorState)object0).getTransitionsInProgress().getValue();
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: iterable0) {
                if(!arrayList0.contains(((s)object1)) && !((s)object1).getMaxLifecycle().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList1.add(object1);
                }
            }
            n0.addAll(arrayList0, arrayList1);
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object2: this.g) {
            if(!arrayList0.contains(((s)object2)) && ((s)object2).getMaxLifecycle().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList2.add(object2);
            }
        }
        n0.addAll(arrayList0, arrayList2);
        List list0 = new ArrayList();
        for(Object object3: arrayList0) {
            if(!(((s)object3).getDestination() instanceof NavGraph)) {
                ((ArrayList)list0).add(object3);
            }
        }
        return list0;
    }

    public final boolean q(int v, Bundle bundle0, V v1, x0 x00) {
        LinkedHashMap linkedHashMap0 = this.n;
        if(!linkedHashMap0.containsKey(v)) {
            return false;
        }
        String s = (String)linkedHashMap0.get(v);
        n0.removeAll(linkedHashMap0.values(), new NavController.restoreStateInternal.1(s));
        return this.f(this.j(((v)M.asMutableMap(this.o).remove(s))), bundle0, v1, x00);
    }

    public final void r() {
        boolean z = this.w && this.h() > 1;
        this.v.setEnabled(z);
    }

    public void removeOnDestinationChangedListener(x x0) {
        A.checkNotNullParameter(x0, "listener");
        this.s.remove(x0);
    }

    public void restoreState(Bundle bundle0) {
        if(bundle0 == null) {
            return;
        }
        bundle0.setClassLoader(this.a.getClassLoader());
        this.d = bundle0.getBundle("android-support-nav:controller:navigatorState");
        this.e = bundle0.getParcelableArray("android-support-nav:controller:backStack");
        LinkedHashMap linkedHashMap0 = this.o;
        linkedHashMap0.clear();
        int[] arr_v = bundle0.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList arrayList0 = bundle0.getStringArrayList("android-support-nav:controller:backStackIds");
        if(arr_v != null && arrayList0 != null) {
            int v = 0;
            for(int v1 = 0; v < arr_v.length; ++v1) {
                Integer integer0 = (int)arr_v[v];
                Object object0 = arrayList0.get(v1);
                this.n.put(integer0, object0);
                ++v;
            }
        }
        ArrayList arrayList1 = bundle0.getStringArrayList("android-support-nav:controller:backStackStates");
        if(arrayList1 != null) {
            for(Object object1: arrayList1) {
                String s = (String)object1;
                Parcelable[] arr_parcelable = bundle0.getParcelableArray("android-support-nav:controller:backStackStates:" + s);
                if(arr_parcelable != null) {
                    A.checkNotNullExpressionValue(s, "id");
                    v v2 = new v(arr_parcelable.length);
                    for(Object object2: arr_parcelable) {
                        A.checkNotNull(((Parcelable)object2), "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        v2.add(((NavBackStackEntryState)(((Parcelable)object2))));
                    }
                    linkedHashMap0.put(s, v2);
                }
            }
        }
        this.f = bundle0.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    public Bundle saveState() {
        Bundle bundle2;
        ArrayList arrayList0 = new ArrayList();
        Bundle bundle0 = new Bundle();
        for(Object object0: this.x.getNavigators().entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            Bundle bundle1 = ((Navigator)((Map.Entry)object0).getValue()).onSaveState();
            if(bundle1 != null) {
                arrayList0.add(s);
                bundle0.putBundle(s, bundle1);
            }
        }
        if(arrayList0.isEmpty()) {
            bundle2 = null;
        }
        else {
            bundle2 = new Bundle();
            bundle0.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList0);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle0);
        }
        v v0 = this.g;
        if(!v0.isEmpty()) {
            if(bundle2 == null) {
                bundle2 = new Bundle();
            }
            Parcelable[] arr_parcelable = new Parcelable[v0.size()];
            int v1 = 0;
            for(Object object1: v0) {
                arr_parcelable[v1] = new NavBackStackEntryState(((s)object1));
                ++v1;
            }
            bundle2.putParcelableArray("android-support-nav:controller:backStack", arr_parcelable);
        }
        LinkedHashMap linkedHashMap0 = this.n;
        if(!linkedHashMap0.isEmpty()) {
            if(bundle2 == null) {
                bundle2 = new Bundle();
            }
            int[] arr_v = new int[linkedHashMap0.size()];
            ArrayList arrayList1 = new ArrayList();
            int v2 = 0;
            for(Object object2: linkedHashMap0.entrySet()) {
                int v3 = ((Number)((Map.Entry)object2).getKey()).intValue();
                String s1 = (String)((Map.Entry)object2).getValue();
                arr_v[v2] = v3;
                arrayList1.add(s1);
                ++v2;
            }
            bundle2.putIntArray("android-support-nav:controller:backStackDestIds", arr_v);
            bundle2.putStringArrayList("android-support-nav:controller:backStackIds", arrayList1);
        }
        LinkedHashMap linkedHashMap1 = this.o;
        if(!linkedHashMap1.isEmpty()) {
            if(bundle2 == null) {
                bundle2 = new Bundle();
            }
            ArrayList arrayList2 = new ArrayList();
            for(Object object3: linkedHashMap1.entrySet()) {
                String s2 = (String)((Map.Entry)object3).getKey();
                v v4 = (v)((Map.Entry)object3).getValue();
                arrayList2.add(s2);
                Parcelable[] arr_parcelable1 = new Parcelable[v4.size()];
                int v5 = 0;
                for(Object object4: v4) {
                    if(v5 < 0) {
                        h0.throwIndexOverflow();
                    }
                    arr_parcelable1[v5] = (NavBackStackEntryState)object4;
                    ++v5;
                }
                bundle2.putParcelableArray("android-support-nav:controller:backStackStates:" + s2, arr_parcelable1);
            }
            bundle2.putStringArrayList("android-support-nav:controller:backStackStates", arrayList2);
        }
        if(this.f) {
            if(bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", this.f);
        }
        return bundle2;
    }

    public void setGraph(int v) {
        this.setGraph(this.getNavInflater().inflate(v), null);
    }

    public void setGraph(int v, Bundle bundle0) {
        this.setGraph(this.getNavInflater().inflate(v), bundle0);
    }

    public void setGraph(NavGraph navGraph0) {
        A.checkNotNullParameter(navGraph0, "graph");
        this.setGraph(navGraph0, null);
    }

    public void setGraph(NavGraph navGraph0, Bundle bundle0) {
        int v = 0;
        A.checkNotNullParameter(navGraph0, "graph");
        v v1 = this.g;
        if(!v1.isEmpty() && this.getHostLifecycleState$navigation_runtime_release() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        if(A.areEqual(this.c, navGraph0)) {
            int v2 = navGraph0.getNodes().size();
            while(v < v2) {
                NavDestination navDestination1 = (NavDestination)navGraph0.getNodes().valueAt(v);
                NavGraph navGraph4 = this.c;
                A.checkNotNull(navGraph4);
                int v3 = navGraph4.getNodes().keyAt(v);
                NavGraph navGraph5 = this.c;
                A.checkNotNull(navGraph5);
                navGraph5.getNodes().replace(v3, navDestination1);
                ++v;
            }
            for(Object object6: v1) {
                Iterable iterable1 = o0.asReversed(SequencesKt___SequencesKt.toList(NavDestination.Companion.getHierarchy(((s)object6).getDestination())));
                NavDestination navDestination2 = this.c;
                A.checkNotNull(navDestination2);
                for(Object object7: iterable1) {
                    NavDestination navDestination3 = (NavDestination)object7;
                    if((!A.areEqual(navDestination3, this.c) || !A.areEqual(navDestination2, navGraph0)) && navDestination2 instanceof NavGraph) {
                        navDestination2 = ((NavGraph)navDestination2).findNode(navDestination3.getId());
                        A.checkNotNull(navDestination2);
                    }
                }
                ((s)object6).setDestination(navDestination2);
            }
        }
        else {
            NavGraph navGraph1 = this.c;
            if(navGraph1 != null) {
                for(Object object0: new ArrayList(this.n.keySet())) {
                    A.checkNotNullExpressionValue(((Integer)object0), "id");
                    this.b(((int)(((Integer)object0))));
                }
                this.m(navGraph1.getId(), true, false);
            }
            this.c = navGraph0;
            Bundle bundle1 = this.d;
            if(bundle1 != null) {
                ArrayList arrayList0 = bundle1.getStringArrayList("android-support-nav:controller:navigatorState:names");
                if(arrayList0 != null) {
                    for(Object object1: arrayList0) {
                        A0 a00 = this.x;
                        A.checkNotNullExpressionValue(((String)object1), "name");
                        Navigator navigator0 = a00.getNavigator(((String)object1));
                        Bundle bundle2 = bundle1.getBundle(((String)object1));
                        if(bundle2 != null) {
                            navigator0.onRestoreState(bundle2);
                        }
                    }
                }
            }
            Parcelable[] arr_parcelable = this.e;
            LinkedHashMap linkedHashMap0 = this.y;
            if(arr_parcelable != null) {
                while(v < arr_parcelable.length) {
                    Parcelable parcelable0 = arr_parcelable[v];
                    A.checkNotNull(parcelable0, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                    NavBackStackEntryState navBackStackEntryState0 = (NavBackStackEntryState)parcelable0;
                    NavDestination navDestination0 = NavController.findDestination$default(this, navBackStackEntryState0.getDestinationId(), null, 2, null);
                    Context context0 = this.a;
                    if(navDestination0 != null) {
                        s s0 = navBackStackEntryState0.instantiate(context0, navDestination0, this.getHostLifecycleState$navigation_runtime_release(), this.r);
                        Navigator navigator1 = this.x.getNavigator(navDestination0.getNavigatorName());
                        Object object2 = linkedHashMap0.get(navigator1);
                        if(object2 == null) {
                            object2 = new NavController.NavControllerNavigatorState(this, navigator1);
                            linkedHashMap0.put(navigator1, object2);
                        }
                        v1.add(s0);
                        ((NavController.NavControllerNavigatorState)object2).addInternal(s0);
                        NavGraph navGraph2 = s0.getDestination().getParent();
                        if(navGraph2 != null) {
                            this.k(s0, this.getBackStackEntry(navGraph2.getId()));
                        }
                        ++v;
                        continue;
                    }
                    StringBuilder stringBuilder0 = e.y("Restoring the Navigation back stack failed: destination ", NavDestination.Companion.getDisplayName(context0, navBackStackEntryState0.getDestinationId()), " cannot be found from the current destination ");
                    stringBuilder0.append(this.getCurrentDestination());
                    throw new IllegalStateException(stringBuilder0.toString());
                }
                this.r();
                this.e = null;
            }
            Iterable iterable0 = this.x.getNavigators().values();
            ArrayList arrayList1 = new ArrayList();
            for(Object object3: iterable0) {
                if(!((Navigator)object3).isAttached()) {
                    arrayList1.add(object3);
                }
            }
            for(Object object4: arrayList1) {
                Navigator navigator2 = (Navigator)object4;
                Object object5 = linkedHashMap0.get(navigator2);
                if(object5 == null) {
                    object5 = new NavController.NavControllerNavigatorState(this, navigator2);
                    linkedHashMap0.put(navigator2, object5);
                }
                navigator2.onAttach(((NavController.NavControllerNavigatorState)object5));
            }
            if(this.c == null || !v1.isEmpty()) {
                this.d();
                return;
            }
            if(this.f) {
                goto label_82;
            }
            Activity activity0 = this.b;
            if(activity0 == null) {
                goto label_82;
            }
            A.checkNotNull(activity0);
            if(!this.handleDeepLink(activity0.getIntent())) {
            label_82:
                NavGraph navGraph3 = this.c;
                A.checkNotNull(navGraph3);
                this.l(navGraph3, bundle0, null, null);
            }
        }
    }

    public final void setHostLifecycleState$navigation_runtime_release(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "<set-?>");
        this.t = lifecycle$State0;
    }

    public void setLifecycleOwner(F f0) {
        A.checkNotNullParameter(f0, "owner");
        if(A.areEqual(f0, this.p)) {
            return;
        }
        F f1 = this.p;
        androidx.navigation.v v0 = this.u;
        if(f1 != null) {
            androidx.lifecycle.y y0 = f1.getLifecycle();
            if(y0 != null) {
                y0.removeObserver(v0);
            }
        }
        this.p = f0;
        f0.getLifecycle().addObserver(v0);
    }

    public void setNavigatorProvider(A0 a00) {
        A.checkNotNullParameter(a00, "navigatorProvider");
        if(!this.g.isEmpty()) {
            throw new IllegalStateException("NavigatorProvider must be set before setGraph call");
        }
        this.x = a00;
    }

    public void setOnBackPressedDispatcher(OnBackPressedDispatcher onBackPressedDispatcher0) {
        A.checkNotNullParameter(onBackPressedDispatcher0, "dispatcher");
        if(A.areEqual(onBackPressedDispatcher0, this.q)) {
            return;
        }
        F f0 = this.p;
        if(f0 == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.v.remove();
        this.q = onBackPressedDispatcher0;
        onBackPressedDispatcher0.addCallback(f0, this.v);
        androidx.lifecycle.y y0 = f0.getLifecycle();
        y0.removeObserver(this.u);
        y0.addObserver(this.u);
    }

    public void setViewModelStore(O0 o00) {
        A.checkNotNullParameter(o00, "viewModelStore");
        androidx.navigation.A a0 = B.Companion;
        if(A.areEqual(this.r, a0.getInstance(o00))) {
            return;
        }
        if(!this.g.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.r = a0.getInstance(o00);
    }

    public final s unlinkChildFromParent$navigation_runtime_release(s s0) {
        A.checkNotNullParameter(s0, "child");
        s s1 = (s)this.l.remove(s0);
        Integer integer0 = null;
        if(s1 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap0 = this.m;
        AtomicInteger atomicInteger0 = (AtomicInteger)linkedHashMap0.get(s1);
        if(atomicInteger0 != null) {
            integer0 = atomicInteger0.decrementAndGet();
        }
        if(integer0 != null && ((int)integer0) == 0) {
            Navigator navigator0 = this.x.getNavigator(s1.getDestination().getNavigatorName());
            NavController.NavControllerNavigatorState navController$NavControllerNavigatorState0 = (NavController.NavControllerNavigatorState)this.y.get(navigator0);
            if(navController$NavControllerNavigatorState0 != null) {
                navController$NavControllerNavigatorState0.markTransitionComplete(s1);
            }
            linkedHashMap0.remove(s1);
        }
        return s1;
    }

    public final void updateBackStackLifecycle$navigation_runtime_release() {
        Object object2;
        List list0 = s0.toMutableList(this.g);
        if(list0.isEmpty()) {
            return;
        }
        NavDestination navDestination0 = ((s)s0.last(list0)).getDestination();
        ArrayList arrayList0 = new ArrayList();
        if(navDestination0 instanceof g) {
            for(Object object0: s0.reversed(list0)) {
                NavDestination navDestination1 = ((s)object0).getDestination();
                arrayList0.add(navDestination1);
                if(!(navDestination1 instanceof g) && !(navDestination1 instanceof NavGraph)) {
                    break;
                }
            }
        }
        HashMap hashMap0 = new HashMap();
        for(Object object1: s0.reversed(list0)) {
            s s0 = (s)object1;
            Lifecycle.State lifecycle$State0 = s0.getMaxLifecycle();
            NavDestination navDestination2 = s0.getDestination();
            if(navDestination0 != null && navDestination2.getId() == navDestination0.getId()) {
                Lifecycle.State lifecycle$State1 = Lifecycle.State.RESUMED;
                if(lifecycle$State0 != lifecycle$State1) {
                    Navigator navigator0 = this.getNavigatorProvider().getNavigator(s0.getDestination().getNavigatorName());
                    NavController.NavControllerNavigatorState navController$NavControllerNavigatorState0 = (NavController.NavControllerNavigatorState)this.y.get(navigator0);
                    if(navController$NavControllerNavigatorState0 == null) {
                        object2 = null;
                    }
                    else {
                        e0 e00 = navController$NavControllerNavigatorState0.getTransitionsInProgress();
                        if(e00 != null) {
                            Set set0 = (Set)e00.getValue();
                            if(set0 != null) {
                                object2 = Boolean.valueOf(set0.contains(s0));
                            }
                        }
                    }
                    if(!A.areEqual(object2, Boolean.TRUE)) {
                        AtomicInteger atomicInteger0 = (AtomicInteger)this.m.get(s0);
                        if(atomicInteger0 == null || atomicInteger0.get() != 0) {
                            hashMap0.put(s0, lifecycle$State1);
                            goto label_38;
                        }
                    }
                    hashMap0.put(s0, Lifecycle.State.STARTED);
                }
            label_38:
                NavDestination navDestination3 = (NavDestination)s0.firstOrNull(arrayList0);
                if(navDestination3 != null && navDestination3.getId() == navDestination2.getId()) {
                    n0.removeFirst(arrayList0);
                }
                navDestination0 = navDestination0.getParent();
            }
            else if(!arrayList0.isEmpty() && navDestination2.getId() == ((NavDestination)s0.first(arrayList0)).getId()) {
                NavDestination navDestination4 = (NavDestination)n0.removeFirst(arrayList0);
                if(lifecycle$State0 == Lifecycle.State.RESUMED) {
                    s0.setMaxLifecycle(Lifecycle.State.STARTED);
                }
                else {
                    Lifecycle.State lifecycle$State2 = Lifecycle.State.STARTED;
                    if(lifecycle$State0 != lifecycle$State2) {
                        hashMap0.put(s0, lifecycle$State2);
                    }
                }
                NavGraph navGraph0 = navDestination4.getParent();
                if(navGraph0 == null || arrayList0.contains(navGraph0)) {
                    continue;
                }
                arrayList0.add(navGraph0);
            }
            else {
                s0.setMaxLifecycle(Lifecycle.State.CREATED);
            }
        }
        for(Object object3: list0) {
            s s1 = (s)object3;
            Lifecycle.State lifecycle$State3 = (Lifecycle.State)hashMap0.get(s1);
            if(lifecycle$State3 == null) {
                s1.updateState();
            }
            else {
                s1.setMaxLifecycle(lifecycle$State3);
            }
        }
    }
}

