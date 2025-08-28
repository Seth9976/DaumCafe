package androidx.navigation;

import U7.l;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;

public abstract class NavDeepLinkDslBuilderKt {
    public static final NavDeepLink navDeepLink(l l0) {
        A.checkNotNullParameter(l0, "deepLinkBuilder");
        J j0 = new J();
        l0.invoke(j0);
        return j0.build$navigation_common_release();
    }

    public static final NavDeepLink navDeepLink(String s, Map map0, l l0) {
        A.checkNotNullParameter(s, "basePath");
        A.checkNotNullParameter(map0, "typeMap");
        A.checkNotNullParameter(l0, "deepLinkBuilder");
        A.reifiedOperationMarker(4, "T");
        return NavDeepLinkDslBuilderKt.navDeepLink(s, G.getOrCreateKotlinClass(Object.class), map0, l0);
    }

    public static final NavDeepLink navDeepLink(String s, d d0, Map map0, l l0) {
        A.checkNotNullParameter(s, "basePath");
        A.checkNotNullParameter(d0, "route");
        A.checkNotNullParameter(map0, "typeMap");
        A.checkNotNullParameter(l0, "deepLinkBuilder");
        J j0 = new J(s, d0, map0);
        l0.invoke(j0);
        return j0.build$navigation_common_release();
    }

    public static NavDeepLink navDeepLink$default(String s, Map map0, l l0, int v, Object object0) {
        if((v & 2) != 0) {
            map0 = G0.emptyMap();
        }
        if((v & 4) != 0) {
            l0 = androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1.INSTANCE;
        }
        A.checkNotNullParameter(s, "basePath");
        A.checkNotNullParameter(map0, "typeMap");
        A.checkNotNullParameter(l0, "deepLinkBuilder");
        A.reifiedOperationMarker(4, "T");
        return NavDeepLinkDslBuilderKt.navDeepLink(s, G.getOrCreateKotlinClass(Object.class), map0, l0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Landroidx/navigation/J;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/J;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1 extends Lambda implements l {
            public static final androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1 INSTANCE;

            static {
                androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1.INSTANCE = new androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1();
            }

            public androidx.navigation.NavDeepLinkDslBuilderKt.navDeepLink.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((J)object0));
                return L.INSTANCE;
            }

            public final void invoke(J j0) {
                A.checkNotNullParameter(j0, "$this$null");
            }
        }

    }
}

