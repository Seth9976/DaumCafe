package androidx.navigation;

import U7.l;
import V7.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.A0;
import androidx.collection.E0;
import androidx.navigation.serialization.RouteSerializerKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.N;
import kotlin.text.T;
import kotlinx.serialization.b;
import kotlinx.serialization.j;

public class NavGraph extends NavDestination implements a, Iterable {
    public static final NavGraph.Companion Companion;
    public final A0 m;
    public int n;
    public String o;
    public String p;

    static {
        NavGraph.Companion = new NavGraph.Companion(null);
    }

    public NavGraph(Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "navGraphNavigator");
        super(navigator0);
        this.m = new A0(0, 1, null);
    }

    public final void a(int v) {
        if(v == this.getId()) {
            throw new IllegalArgumentException(("Start destination " + v + " cannot use the same id as the graph " + this).toString());
        }
        if(this.p != null) {
            this.b(null);
        }
        this.n = v;
        this.o = null;
    }

    public final void addAll(NavGraph navGraph0) {
        A.checkNotNullParameter(navGraph0, "other");
        Iterator iterator0 = navGraph0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            iterator0.remove();
            this.addDestination(((NavDestination)object0));
        }
    }

    public final void addDestination(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "node");
        int v = navDestination0.getId();
        String s = navDestination0.getRoute();
        if(v == 0 && s == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if(this.getRoute() != null && A.areEqual(s, this.getRoute())) {
            throw new IllegalArgumentException(("Destination " + navDestination0 + " cannot have the same route as graph " + this).toString());
        }
        if(v == this.getId()) {
            throw new IllegalArgumentException(("Destination " + navDestination0 + " cannot have the same id as graph " + this).toString());
        }
        A0 a00 = this.m;
        NavDestination navDestination1 = (NavDestination)a00.get(v);
        if(navDestination1 == navDestination0) {
            return;
        }
        if(navDestination0.getParent() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if(navDestination1 != null) {
            navDestination1.setParent(null);
        }
        navDestination0.setParent(this);
        a00.put(navDestination0.getId(), navDestination0);
    }

    public final void addDestinations(Collection collection0) {
        A.checkNotNullParameter(collection0, "nodes");
        for(Object object0: collection0) {
            NavDestination navDestination0 = (NavDestination)object0;
            if(navDestination0 != null) {
                this.addDestination(navDestination0);
            }
        }
    }

    public final void addDestinations(NavDestination[] arr_navDestination) {
        A.checkNotNullParameter(arr_navDestination, "nodes");
        for(int v = 0; v < arr_navDestination.length; ++v) {
            this.addDestination(arr_navDestination[v]);
        }
    }

    public final void b(String s) {
        int v;
        if(s == null) {
            v = 0;
        }
        else {
            if(A.areEqual(s, this.getRoute())) {
                throw new IllegalArgumentException(("Start destination " + s + " cannot use the same route as the graph " + this).toString());
            }
            if(T.isBlank(s)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            v = NavDestination.Companion.createRoute(s).hashCode();
        }
        this.n = v;
        this.p = s;
    }

    public final void clear() {
        Iterator iterator0 = this.iterator();
        while(iterator0.hasNext()) {
            iterator0.next();
            iterator0.remove();
        }
    }

    @Override  // androidx.navigation.NavDestination
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && object0 instanceof NavGraph && super.equals(object0)) {
            A0 a00 = this.m;
            A0 a01 = ((NavGraph)object0).m;
            if(a00.size() == a01.size() && this.getStartDestinationId() == ((NavGraph)object0).getStartDestinationId()) {
                for(Object object1: SequencesKt__SequencesKt.asSequence(E0.valueIterator(a00))) {
                    if(A.areEqual(((NavDestination)object1), a01.get(((NavDestination)object1).getId()))) {
                        continue;
                    }
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final NavDestination findNode() {
        A.reifiedOperationMarker(6, "T");
        return this.findNode(RouteSerializerKt.generateHashCode(j.serializer(null)));
    }

    public final NavDestination findNode(int v) {
        return NavGraph.findNodeComprehensive$default(this, v, this, false, null, 8, null);
    }

    public final NavDestination findNode(Object object0) {
        return object0 == null ? null : this.findNode(RouteSerializerKt.generateHashCode(j.serializer(G.getOrCreateKotlinClass(object0.getClass()))));
    }

    public final NavDestination findNode(String s) {
        return s == null || T.isBlank(s) ? null : this.findNode(s, true);
    }

    public final NavDestination findNode(String s, boolean z) {
        Object object0 = null;
        A.checkNotNullParameter(s, "route");
        for(Object object1: SequencesKt__SequencesKt.asSequence(E0.valueIterator(this.m))) {
            if(N.equals$default(((NavDestination)object1).getRoute(), s, false, 2, null) || ((NavDestination)object1).matchRoute(s) != null) {
                object0 = object1;
                break;
            }
        }
        if(((NavDestination)object0) == null) {
            if(z && this.getParent() != null) {
                NavGraph navGraph0 = this.getParent();
                A.checkNotNull(navGraph0);
                return navGraph0.findNode(s);
            }
            return null;
        }
        return (NavDestination)object0;
    }

    public final NavDestination findNodeComprehensive(int v, NavDestination navDestination0, boolean z, NavDestination navDestination1) {
        A0 a00 = this.m;
        NavDestination navDestination2 = (NavDestination)a00.get(v);
        if(navDestination1 != null) {
            if(A.areEqual(navDestination2, navDestination1) && A.areEqual(navDestination2.getParent(), navDestination1.getParent())) {
                return navDestination2;
            }
            navDestination2 = null;
        }
        else if(navDestination2 != null) {
            return navDestination2;
        }
        if(z) {
            navDestination2 = null;
            for(Object object0: SequencesKt__SequencesKt.asSequence(E0.valueIterator(a00))) {
                NavDestination navDestination3 = (NavDestination)object0;
                NavDestination navDestination4 = !(navDestination3 instanceof NavGraph) || A.areEqual(navDestination3, navDestination0) ? null : ((NavGraph)navDestination3).findNodeComprehensive(v, this, true, navDestination1);
                if(navDestination4 != null) {
                    navDestination2 = navDestination4;
                    break;
                }
            }
        }
        if(navDestination2 == null) {
            if(this.getParent() != null && !A.areEqual(this.getParent(), navDestination0)) {
                NavGraph navGraph0 = this.getParent();
                A.checkNotNull(navGraph0);
                return navGraph0.findNodeComprehensive(v, this, z, navDestination1);
            }
            return null;
        }
        return navDestination2;
    }

    public static NavDestination findNodeComprehensive$default(NavGraph navGraph0, int v, NavDestination navDestination0, boolean z, NavDestination navDestination1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findNodeComprehensive");
        }
        if((v1 & 8) != 0) {
            navDestination1 = null;
        }
        return navGraph0.findNodeComprehensive(v, navDestination0, z, navDestination1);
    }

    public static final NavDestination findStartDestination(NavGraph navGraph0) {
        return NavGraph.Companion.findStartDestination(navGraph0);
    }

    @Override  // androidx.navigation.NavDestination
    public String getDisplayName() {
        return this.getId() == 0 ? "the root navigation" : super.getDisplayName();
    }

    public final A0 getNodes() {
        return this.m;
    }

    public final String getStartDestDisplayName() {
        if(this.o == null) {
            this.o = this.p == null ? String.valueOf(this.n) : this.p;
        }
        String s = this.o;
        A.checkNotNull(s);
        return s;
    }

    @f
    public final int getStartDestination() {
        return this.getStartDestinationId();
    }

    public final int getStartDestinationId() {
        return this.n;
    }

    public final String getStartDestinationRoute() {
        return this.p;
    }

    @Override  // androidx.navigation.NavDestination
    public int hashCode() {
        int v = this.getStartDestinationId();
        A0 a00 = this.m;
        int v1 = a00.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            v = (v * 0x1F + a00.keyAt(v2)) * 0x1F + ((NavDestination)a00.valueAt(v2)).hashCode();
        }
        return v;
    }

    @Override
    public final Iterator iterator() {
        return new androidx.navigation.N(this);
    }

    @Override  // androidx.navigation.NavDestination
    public L matchDeepLink(K k0) {
        A.checkNotNullParameter(k0, "navDeepLinkRequest");
        return this.matchDeepLinkComprehensive(k0, true, false, this);
    }

    public final L matchDeepLinkComprehensive(K k0, boolean z, boolean z1, NavDestination navDestination0) {
        L l3;
        A.checkNotNullParameter(k0, "navDeepLinkRequest");
        A.checkNotNullParameter(navDestination0, "lastVisited");
        L l0 = super.matchDeepLink(k0);
        L l1 = null;
        if(z) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: this) {
                NavDestination navDestination1 = (NavDestination)object0;
                L l2 = A.areEqual(navDestination1, navDestination0) ? null : navDestination1.matchDeepLink(k0);
                if(l2 != null) {
                    arrayList0.add(l2);
                }
            }
            l3 = (L)s0.maxOrNull(arrayList0);
        }
        else {
            l3 = null;
        }
        NavGraph navGraph0 = this.getParent();
        if(navGraph0 != null && z1 && !A.areEqual(navGraph0, navDestination0)) {
            l1 = navGraph0.matchDeepLinkComprehensive(k0, z, true, this);
        }
        return (L)s0.maxOrNull(h0.listOfNotNull(new L[]{l0, l3, l1}));
    }

    public final L matchRouteComprehensive(String s, boolean z, boolean z1, NavDestination navDestination0) {
        L l3;
        L l2;
        A.checkNotNullParameter(s, "route");
        A.checkNotNullParameter(navDestination0, "lastVisited");
        L l0 = this.matchRoute(s);
        L l1 = null;
        if(z) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: this) {
                NavDestination navDestination1 = (NavDestination)object0;
                if(A.areEqual(navDestination1, navDestination0)) {
                    l2 = null;
                }
                else {
                    l2 = navDestination1 instanceof NavGraph ? ((NavGraph)navDestination1).matchRouteComprehensive(s, true, false, this) : navDestination1.matchRoute(s);
                }
                if(l2 != null) {
                    arrayList0.add(l2);
                }
            }
            l3 = (L)s0.maxOrNull(arrayList0);
        }
        else {
            l3 = null;
        }
        NavGraph navGraph0 = this.getParent();
        if(navGraph0 != null && z1 && !A.areEqual(navGraph0, navDestination0)) {
            l1 = navGraph0.matchRouteComprehensive(s, z, true, this);
        }
        return (L)s0.maxOrNull(h0.listOfNotNull(new L[]{l0, l3, l1}));
    }

    @Override  // androidx.navigation.NavDestination
    public void onInflate(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super.onInflate(context0, attributeSet0);
        TypedArray typedArray0 = context0.getResources().obtainAttributes(attributeSet0, t1.a.NavGraphNavigator);
        A.checkNotNullExpressionValue(typedArray0, "context.resources.obtain…leable.NavGraphNavigator)");
        this.a(typedArray0.getResourceId(t1.a.NavGraphNavigator_startDestination, 0));
        this.o = NavDestination.Companion.getDisplayName(context0, this.n);
        typedArray0.recycle();
    }

    public final void remove(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "node");
        A0 a00 = this.m;
        int v = a00.indexOfKey(navDestination0.getId());
        if(v >= 0) {
            ((NavDestination)a00.valueAt(v)).setParent(null);
            a00.removeAt(v);
        }
    }

    public final void setStartDestination() {
        A.reifiedOperationMarker(6, "T");
        this.setStartDestination(j.serializer(null), androidx.navigation.NavGraph.setStartDestination.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "", "startDestination", "Landroidx/navigation/NavDestination;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.navigation.NavGraph.setStartDestination.1 extends Lambda implements l {
            public static final androidx.navigation.NavGraph.setStartDestination.1 INSTANCE;

            static {
                androidx.navigation.NavGraph.setStartDestination.1.INSTANCE = new androidx.navigation.NavGraph.setStartDestination.1();
            }

            public androidx.navigation.NavGraph.setStartDestination.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((NavDestination)object0));
            }

            public final String invoke(NavDestination navDestination0) {
                A.checkNotNullParameter(navDestination0, "startDestination");
                String s = navDestination0.getRoute();
                A.checkNotNull(s);
                return s;
            }
        }

    }

    public final void setStartDestination(int v) {
        this.a(v);
    }

    public final void setStartDestination(Object object0) {
        A.checkNotNullParameter(object0, "startDestRoute");
        this.setStartDestination(j.serializer(G.getOrCreateKotlinClass(object0.getClass())), new l() {
            final Object $startDestRoute;

            {
                this.$startDestRoute = object0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((NavDestination)object0));
            }

            public final String invoke(NavDestination navDestination0) {
                A.checkNotNullParameter(navDestination0, "startDestination");
                Map map0 = navDestination0.getArguments();
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
                for(Object object0: map0.entrySet()) {
                    linkedHashMap0.put(((Map.Entry)object0).getKey(), ((m)((Map.Entry)object0).getValue()).getType());
                }
                return RouteSerializerKt.generateRouteWithArgs(this.$startDestRoute, linkedHashMap0);
            }
        });
    }

    public final void setStartDestination(String s) {
        A.checkNotNullParameter(s, "startDestRoute");
        this.b(s);
    }

    public final void setStartDestination(b b0, l l0) {
        A.checkNotNullParameter(b0, "serializer");
        A.checkNotNullParameter(l0, "parseRoute");
        int v = RouteSerializerKt.generateHashCode(b0);
        NavDestination navDestination0 = this.findNode(v);
        if(navDestination0 == null) {
            throw new IllegalStateException(("Cannot find startDestination " + b0.getDescriptor().getSerialName() + " from NavGraph. Ensure the starting NavDestination was added with route from KClass.").toString());
        }
        this.b(((String)l0.invoke(navDestination0)));
        this.n = v;
    }

    @Override  // androidx.navigation.NavDestination
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        NavDestination navDestination0 = this.findNode(this.p);
        if(navDestination0 == null) {
            navDestination0 = this.findNode(this.getStartDestinationId());
        }
        stringBuilder0.append(" startDestination=");
        if(navDestination0 == null) {
            String s = this.p;
            if(s == null) {
                String s1 = this.o;
                if(s1 == null) {
                    stringBuilder0.append("0x" + Integer.toHexString(this.n));
                }
                else {
                    stringBuilder0.append(s1);
                }
            }
            else {
                stringBuilder0.append(s);
            }
        }
        else {
            stringBuilder0.append("{");
            stringBuilder0.append(navDestination0.toString());
            stringBuilder0.append("}");
        }
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "sb.toString()");
        return s2;
    }
}

