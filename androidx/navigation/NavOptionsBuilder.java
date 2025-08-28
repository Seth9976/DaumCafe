package androidx.navigation;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlin.text.T;

public final class NavOptionsBuilder {
    public final U a;
    public boolean b;
    public boolean c;
    public int d;
    public String e;
    public boolean f;
    public boolean g;
    public d h;
    public Object i;

    public NavOptionsBuilder() {
        super();
        this.a = new U();
        this.d = -1;
    }

    public final void anim(l l0) {
        A.checkNotNullParameter(l0, "animBuilder");
        e e0 = new e();
        l0.invoke(e0);
        this.a.setEnterAnim(e0.getEnter()).setExitAnim(e0.getExit()).setPopEnterAnim(e0.getPopEnter()).setPopExitAnim(e0.getPopExit());
    }

    public final V build$navigation_common_release() {
        U u0 = this.a;
        u0.setLaunchSingleTop(this.b);
        u0.setRestoreState(this.c);
        String s = this.e;
        if(s != null) {
            u0.setPopUpTo(s, this.f, this.g);
            return u0.build();
        }
        d d0 = this.h;
        if(d0 != null) {
            A.checkNotNull(d0);
            u0.setPopUpTo(d0, this.f, this.g);
            return u0.build();
        }
        Object object0 = this.i;
        if(object0 != null) {
            A.checkNotNull(object0);
            u0.setPopUpTo(object0, this.f, this.g);
            return u0.build();
        }
        u0.setPopUpTo(this.d, this.f, this.g);
        return u0.build();
    }

    public final boolean getLaunchSingleTop() {
        return this.b;
    }

    public final int getPopUpTo() {
        return this.d;
    }

    @f
    public static void getPopUpTo$annotations() {
    }

    public final int getPopUpToId() {
        return this.d;
    }

    public final String getPopUpToRoute() {
        return this.e;
    }

    public final d getPopUpToRouteClass() {
        return this.h;
    }

    public final Object getPopUpToRouteObject() {
        return this.i;
    }

    public final boolean getRestoreState() {
        return this.c;
    }

    public final void popUpTo(int v, l l0) {
        A.checkNotNullParameter(l0, "popUpToBuilder");
        this.setPopUpToId$navigation_common_release(v);
        C0 c00 = new C0();
        l0.invoke(c00);
        this.f = c00.getInclusive();
        this.g = c00.getSaveState();
    }

    public final void popUpTo(l l0) {
        A.checkNotNullParameter(l0, "popUpToBuilder");
        A.reifiedOperationMarker(4, "T");
        this.popUpTo(G.getOrCreateKotlinClass(Object.class), l0);
    }

    public final void popUpTo(Object object0, l l0) {
        A.checkNotNullParameter(object0, "route");
        A.checkNotNullParameter(l0, "popUpToBuilder");
        if(object0 != null) {
            this.i = object0;
            this.f = false;
        }
        this.setPopUpToId$navigation_common_release(-1);
        C0 c00 = new C0();
        l0.invoke(c00);
        this.f = c00.getInclusive();
        this.g = c00.getSaveState();
    }

    public final void popUpTo(String s, l l0) {
        A.checkNotNullParameter(s, "route");
        A.checkNotNullParameter(l0, "popUpToBuilder");
        if(s != null) {
            if(T.isBlank(s)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.e = s;
            this.f = false;
        }
        this.setPopUpToId$navigation_common_release(-1);
        C0 c00 = new C0();
        l0.invoke(c00);
        this.f = c00.getInclusive();
        this.g = c00.getSaveState();
    }

    public final void popUpTo(d d0, l l0) {
        A.checkNotNullParameter(d0, "klass");
        A.checkNotNullParameter(l0, "popUpToBuilder");
        if(d0 != null) {
            this.h = d0;
            this.f = false;
        }
        this.setPopUpToId$navigation_common_release(-1);
        C0 c00 = new C0();
        l0.invoke(c00);
        this.f = c00.getInclusive();
        this.g = c00.getSaveState();
    }

    public static void popUpTo$default(NavOptionsBuilder navOptionsBuilder0, int v, l l0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            l0 = androidx.navigation.NavOptionsBuilder.popUpTo.1.INSTANCE;
        }
        navOptionsBuilder0.popUpTo(v, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/C0;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/C0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.NavOptionsBuilder.popUpTo.1 extends Lambda implements l {
            public static final androidx.navigation.NavOptionsBuilder.popUpTo.1 INSTANCE;

            static {
                androidx.navigation.NavOptionsBuilder.popUpTo.1.INSTANCE = new androidx.navigation.NavOptionsBuilder.popUpTo.1();
            }

            public androidx.navigation.NavOptionsBuilder.popUpTo.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((C0)object0));
                return L.INSTANCE;
            }

            public final void invoke(C0 c00) {
                A.checkNotNullParameter(c00, "$this$null");
            }
        }

    }

    public static void popUpTo$default(NavOptionsBuilder navOptionsBuilder0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = androidx.navigation.NavOptionsBuilder.popUpTo.3.INSTANCE;
        }
        A.checkNotNullParameter(l0, "popUpToBuilder");
        A.reifiedOperationMarker(4, "T");
        navOptionsBuilder0.popUpTo(G.getOrCreateKotlinClass(Object.class), l0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Landroidx/navigation/C0;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/C0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.navigation.NavOptionsBuilder.popUpTo.3 extends Lambda implements l {
            public static final androidx.navigation.NavOptionsBuilder.popUpTo.3 INSTANCE;

            static {
                androidx.navigation.NavOptionsBuilder.popUpTo.3.INSTANCE = new androidx.navigation.NavOptionsBuilder.popUpTo.3();
            }

            public androidx.navigation.NavOptionsBuilder.popUpTo.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((C0)object0));
                return L.INSTANCE;
            }

            public final void invoke(C0 c00) {
                A.checkNotNullParameter(c00, "$this$null");
            }
        }

    }

    public static void popUpTo$default(NavOptionsBuilder navOptionsBuilder0, Object object0, l l0, int v, Object object1) {
        if((v & 2) != 0) {
            l0 = androidx.navigation.NavOptionsBuilder.popUpTo.4.INSTANCE;
        }
        navOptionsBuilder0.popUpTo(object0, l0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Landroidx/navigation/C0;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/C0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.NavOptionsBuilder.popUpTo.4 extends Lambda implements l {
            public static final androidx.navigation.NavOptionsBuilder.popUpTo.4 INSTANCE;

            static {
                androidx.navigation.NavOptionsBuilder.popUpTo.4.INSTANCE = new androidx.navigation.NavOptionsBuilder.popUpTo.4();
            }

            public androidx.navigation.NavOptionsBuilder.popUpTo.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((C0)object0));
                return L.INSTANCE;
            }

            public final void invoke(C0 c00) {
                A.checkNotNullParameter(c00, "$this$null");
            }
        }

    }

    public static void popUpTo$default(NavOptionsBuilder navOptionsBuilder0, String s, l l0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = androidx.navigation.NavOptionsBuilder.popUpTo.2.INSTANCE;
        }
        navOptionsBuilder0.popUpTo(s, l0);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/C0;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/C0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.NavOptionsBuilder.popUpTo.2 extends Lambda implements l {
            public static final androidx.navigation.NavOptionsBuilder.popUpTo.2 INSTANCE;

            static {
                androidx.navigation.NavOptionsBuilder.popUpTo.2.INSTANCE = new androidx.navigation.NavOptionsBuilder.popUpTo.2();
            }

            public androidx.navigation.NavOptionsBuilder.popUpTo.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((C0)object0));
                return L.INSTANCE;
            }

            public final void invoke(C0 c00) {
                A.checkNotNullParameter(c00, "$this$null");
            }
        }

    }

    public final void setLaunchSingleTop(boolean z) {
        this.b = z;
    }

    @f
    public final void setPopUpTo(int v) {
        NavOptionsBuilder.popUpTo$default(this, v, null, 2, null);
    }

    public final void setPopUpToId$navigation_common_release(int v) {
        this.d = v;
        this.f = false;
    }

    public final void setRestoreState(boolean z) {
        this.c = z;
    }
}

