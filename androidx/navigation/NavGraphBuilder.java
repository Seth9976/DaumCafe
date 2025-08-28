package androidx.navigation;

import U7.l;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlinx.serialization.j;

public final class NavGraphBuilder extends NavDestinationBuilder {
    public final A0 i;
    public final int j;
    public final String k;
    public final d l;
    public final Object m;
    public final ArrayList n;

    @f
    public NavGraphBuilder(A0 a00, int v, int v1) {
        A.checkNotNullParameter(a00, "provider");
        super(a00.getNavigator(O.class), v);
        this.n = new ArrayList();
        this.i = a00;
        this.j = v1;
    }

    public NavGraphBuilder(A0 a00, Object object0, d d0, Map map0) {
        A.checkNotNullParameter(a00, "provider");
        A.checkNotNullParameter(object0, "startDestination");
        A.checkNotNullParameter(map0, "typeMap");
        super(a00.getNavigator(O.class), d0, map0);
        this.n = new ArrayList();
        this.i = a00;
        this.m = object0;
    }

    public NavGraphBuilder(A0 a00, String s, String s1) {
        A.checkNotNullParameter(a00, "provider");
        A.checkNotNullParameter(s, "startDestination");
        super(a00.getNavigator(O.class), s1);
        this.n = new ArrayList();
        this.i = a00;
        this.k = s;
    }

    public NavGraphBuilder(A0 a00, d d0, d d1, Map map0) {
        A.checkNotNullParameter(a00, "provider");
        A.checkNotNullParameter(d0, "startDestination");
        A.checkNotNullParameter(map0, "typeMap");
        super(a00.getNavigator(O.class), d1, map0);
        this.n = new ArrayList();
        this.i = a00;
        this.l = d0;
    }

    public final void addDestination(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "destination");
        this.n.add(navDestination0);
    }

    @Override  // androidx.navigation.NavDestinationBuilder
    public NavDestination build() {
        return this.build();
    }

    public NavGraph build() {
        NavGraph navGraph0 = (NavGraph)super.build();
        navGraph0.addDestinations(this.n);
        Object object0 = this.m;
        d d0 = this.l;
        String s = this.k;
        int v = this.j;
        if(v == 0 && s == null && d0 == null && object0 == null) {
            throw this.getRoute() == null ? new IllegalStateException("You must set a start destination id") : new IllegalStateException("You must set a start destination route");
        }
        if(s != null) {
            A.checkNotNull(s);
            navGraph0.setStartDestination(s);
            return navGraph0;
        }
        if(d0 != null) {
            A.checkNotNull(d0);
            navGraph0.setStartDestination(j.serializer(d0), androidx.navigation.NavGraphBuilder.build.1.1.INSTANCE);
            return navGraph0;
        }
        if(object0 != null) {
            A.checkNotNull(object0);
            navGraph0.setStartDestination(object0);
            return navGraph0;
        }
        navGraph0.setStartDestination(v);
        return navGraph0;

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/navigation/NavDestination;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavGraphBuilder.build.1.1 extends Lambda implements l {
            public static final androidx.navigation.NavGraphBuilder.build.1.1 INSTANCE;

            static {
                androidx.navigation.NavGraphBuilder.build.1.1.INSTANCE = new androidx.navigation.NavGraphBuilder.build.1.1();
            }

            public androidx.navigation.NavGraphBuilder.build.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((NavDestination)object0));
            }

            public final String invoke(NavDestination navDestination0) {
                A.checkNotNullParameter(navDestination0, "it");
                String s = navDestination0.getRoute();
                A.checkNotNull(s);
                return s;
            }
        }

    }

    public final void destination(NavDestinationBuilder navDestinationBuilder0) {
        A.checkNotNullParameter(navDestinationBuilder0, "navDestination");
        NavDestination navDestination0 = navDestinationBuilder0.build();
        this.n.add(navDestination0);
    }

    public final A0 getProvider() {
        return this.i;
    }

    public final void unaryPlus(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "<this>");
        this.addDestination(navDestination0);
    }
}

