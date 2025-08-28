package androidx.navigation;

import U7.l;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import androidx.navigation.serialization.RouteSerializerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlinx.serialization.j;

public final class NavDestination.Companion {
    public NavDestination.Companion(s s0) {
        super();
    }

    public final String createRoute(String s) {
        return s == null ? "" : "android-app://androidx.navigation/" + s;
    }

    public final String getDisplayName(Context context0, int v) {
        String s;
        A.checkNotNullParameter(context0, "context");
        if(v <= 0xFFFFFF) {
            return String.valueOf(v);
        }
        try {
            s = context0.getResources().getResourceName(v);
        }
        catch(Resources.NotFoundException unused_ex) {
            s = String.valueOf(v);
        }
        A.checkNotNullExpressionValue(s, "try {\n                  …tring()\n                }");
        return s;
    }

    public final t getHierarchy(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "<this>");
        return SequencesKt__SequencesKt.generateSequence(navDestination0, androidx.navigation.NavDestination.Companion.hierarchy.1.INSTANCE);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/navigation/NavDestination;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavDestination.Companion.hierarchy.1 extends Lambda implements l {
            public static final androidx.navigation.NavDestination.Companion.hierarchy.1 INSTANCE;

            static {
                androidx.navigation.NavDestination.Companion.hierarchy.1.INSTANCE = new androidx.navigation.NavDestination.Companion.hierarchy.1();
            }

            public androidx.navigation.NavDestination.Companion.hierarchy.1() {
                super(1);
            }

            public final NavDestination invoke(NavDestination navDestination0) {
                A.checkNotNullParameter(navDestination0, "it");
                return navDestination0.getParent();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((NavDestination)object0));
            }
        }

    }

    public static void getHierarchy$annotations(NavDestination navDestination0) {
    }

    public final boolean hasRoute(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "<this>");
        A.reifiedOperationMarker(4, "T");
        return this.hasRoute(navDestination0, G.getOrCreateKotlinClass(Object.class));
    }

    public final boolean hasRoute(NavDestination navDestination0, d d0) {
        A.checkNotNullParameter(navDestination0, "<this>");
        A.checkNotNullParameter(d0, "route");
        return RouteSerializerKt.generateHashCode(j.serializer(d0)) == navDestination0.getId();
    }

    public final Class parseClassFromNameInternal(Context context0, String s, Class class0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "expectedClassType");
        NavDestination.Companion.getClass();
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "expectedClassType");
        String s1 = s.charAt(0) == 46 ? context0.getPackageName() + s : s;
        Class class1 = (Class)NavDestination.access$getClasses$cp().get(s1);
        if(class1 == null) {
            try {
                class1 = Class.forName(s1, true, context0.getClassLoader());
                NavDestination.access$getClasses$cp().put(s, class1);
            }
            catch(ClassNotFoundException classNotFoundException0) {
                throw new IllegalArgumentException(classNotFoundException0);
            }
        }
        A.checkNotNull(class1);
        if(!class0.isAssignableFrom(class1)) {
            throw new IllegalArgumentException((s1 + " must be a subclass of " + class0).toString());
        }
        return class1;
    }
}

