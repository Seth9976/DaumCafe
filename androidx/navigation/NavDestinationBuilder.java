package androidx.navigation;

import U7.l;
import androidx.navigation.serialization.RouteSerializerKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlinx.serialization.b;
import kotlinx.serialization.j;

public class NavDestinationBuilder {
    public final Navigator a;
    public final int b;
    public final String c;
    public final Map d;
    public CharSequence e;
    public final LinkedHashMap f;
    public final ArrayList g;
    public final LinkedHashMap h;

    @f
    public NavDestinationBuilder(Navigator navigator0, int v) {
        A.checkNotNullParameter(navigator0, "navigator");
        this(navigator0, v, null);
    }

    public NavDestinationBuilder(Navigator navigator0, int v, String s) {
        A.checkNotNullParameter(navigator0, "navigator");
        super();
        this.a = navigator0;
        this.b = v;
        this.c = s;
        this.f = new LinkedHashMap();
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
    }

    public NavDestinationBuilder(Navigator navigator0, String s) {
        A.checkNotNullParameter(navigator0, "navigator");
        this(navigator0, -1, s);
    }

    public NavDestinationBuilder(Navigator navigator0, d d0, Map map0) {
        A.checkNotNullParameter(navigator0, "navigator");
        int v;
        A.checkNotNullParameter(map0, "typeMap");
        if(d0 == null) {
            v = -1;
        }
        else {
            b b0 = j.serializer(d0);
            v = b0 == null ? -1 : RouteSerializerKt.generateHashCode(b0);
        }
        String s = null;
        if(d0 != null) {
            b b1 = j.serializer(d0);
            if(b1 != null) {
                s = RouteSerializerKt.generateRoutePattern$default(b1, map0, null, 2, null);
            }
        }
        this(navigator0, v, s);
        if(d0 != null) {
            for(Object object0: RouteSerializerKt.generateNavArguments(j.serializer(d0), map0)) {
                String s1 = ((h)object0).getName();
                m m0 = ((h)object0).getArgument();
                this.f.put(s1, m0);
            }
        }
        this.d = map0;
    }

    @f
    public final void action(int v, l l0) {
        A.checkNotNullParameter(l0, "actionBuilder");
        k k0 = new k();
        l0.invoke(k0);
        androidx.navigation.j j0 = k0.build$navigation_common_release();
        this.h.put(v, j0);
    }

    public final void argument(String s, l l0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "argumentBuilder");
        n n0 = new n();
        l0.invoke(n0);
        m m0 = n0.build();
        this.f.put(s, m0);
    }

    public final void argument(String s, m m0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(m0, "argument");
        this.f.put(s, m0);
    }

    public NavDestination build() {
        NavDestination navDestination0 = this.a.createDestination();
        navDestination0.setLabel(this.e);
        for(Object object0: this.f.entrySet()) {
            navDestination0.addArgument(((String)((Map.Entry)object0).getKey()), ((m)((Map.Entry)object0).getValue()));
        }
        for(Object object1: this.g) {
            navDestination0.addDeepLink(((NavDeepLink)object1));
        }
        for(Object object2: this.h.entrySet()) {
            navDestination0.putAction(((Number)((Map.Entry)object2).getKey()).intValue(), ((androidx.navigation.j)((Map.Entry)object2).getValue()));
        }
        String s = this.c;
        if(s != null) {
            navDestination0.setRoute(s);
        }
        int v = this.b;
        if(v != -1) {
            navDestination0.setId(v);
        }
        return navDestination0;
    }

    public final void deepLink(l l0) {
        A.checkNotNullParameter(l0, "navDeepLink");
        J j0 = new J();
        l0.invoke(j0);
        NavDeepLink navDeepLink0 = j0.build$navigation_common_release();
        this.g.add(navDeepLink0);
    }

    public final void deepLink(NavDeepLink navDeepLink0) {
        A.checkNotNullParameter(navDeepLink0, "navDeepLink");
        this.g.add(navDeepLink0);
    }

    public final void deepLink(String s) {
        A.checkNotNullParameter(s, "uriPattern");
        NavDeepLink navDeepLink0 = new NavDeepLink(s);
        this.g.add(navDeepLink0);
    }

    public final void deepLink(String s, l l0) {
        A.checkNotNullParameter(s, "basePath");
        A.checkNotNullParameter(l0, "navDeepLink");
        A.reifiedOperationMarker(4, "T");
        this.deepLink(s, G.getOrCreateKotlinClass(Object.class), l0);
    }

    public final void deepLink(String s, d d0, l l0) {
        A.checkNotNullParameter(s, "basePath");
        A.checkNotNullParameter(d0, "route");
        A.checkNotNullParameter(l0, "navDeepLink");
        Map map0 = this.d;
        if(map0 == null) {
            throw new IllegalStateException(("Cannot add deeplink from KClass [" + d0 + "]. Use the NavDestinationBuilder constructor that takes a KClass with the same arguments.").toString());
        }
        for(Object object0: RouteSerializerKt.generateNavArguments(j.serializer(d0), map0)) {
            h h0 = (h)object0;
            m m0 = (m)this.f.get(h0.getName());
            if(m0 == null || !A.areEqual(m0.getType(), h0.getArgument().getType())) {
                throw new IllegalArgumentException(("Cannot add deeplink from KClass [" + d0 + "]. DeepLink contains unknown argument [" + h0.getName() + "]. Ensure deeplink arguments matches the destination\'s route from KClass").toString());
            }
            if(false) {
                break;
            }
        }
        this.deepLink(NavDeepLinkDslBuilderKt.navDeepLink(s, d0, map0, l0));
    }

    public final void deepLinkSafeArgs(String s) {
        A.checkNotNullParameter(s, "basePath");
        A.reifiedOperationMarker(4, "T");
        this.deepLink(s, G.getOrCreateKotlinClass(Object.class), androidx.navigation.NavDestinationBuilder.deepLink.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0003 \u0001*\u00020\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Landroidx/navigation/NavDestination;", "D", "Landroidx/navigation/J;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/J;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.navigation.NavDestinationBuilder.deepLink.1 extends Lambda implements l {
            public static final androidx.navigation.NavDestinationBuilder.deepLink.1 INSTANCE;

            static {
                androidx.navigation.NavDestinationBuilder.deepLink.1.INSTANCE = new androidx.navigation.NavDestinationBuilder.deepLink.1();
            }

            public androidx.navigation.NavDestinationBuilder.deepLink.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((J)object0));
                return L.INSTANCE;
            }

            public final void invoke(J j0) {
                A.checkNotNullParameter(j0, "$this$deepLink");
            }
        }

    }

    public final int getId() {
        return this.b;
    }

    public final CharSequence getLabel() {
        return this.e;
    }

    public final String getRoute() {
        return this.c;
    }

    public final void setLabel(CharSequence charSequence0) {
        this.e = charSequence0;
    }
}

