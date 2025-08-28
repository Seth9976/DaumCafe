package androidx.navigation;

import B.e;
import U7.l;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import s0.B1;

public final class NavDeepLinkBuilder {
    public final Context a;
    public final Intent b;
    public NavGraph c;
    public final ArrayList d;
    public Bundle e;

    public NavDeepLinkBuilder(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0;
        super();
        this.a = context0;
        Activity activity0 = (Activity)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.generateSequence(context0, androidx.navigation.NavDeepLinkBuilder.activity.1.INSTANCE), androidx.navigation.NavDeepLinkBuilder.activity.2.INSTANCE));
        if(activity0 == null) {
            intent0 = context0.getPackageManager().getLaunchIntentForPackage(context0.getPackageName());
            if(intent0 == null) {
                intent0 = new Intent();
            }
        }
        else {
            intent0 = new Intent(context0, activity0.getClass());
        }
        intent0.addFlags(0x10008000);
        this.b = intent0;
        this.d = new ArrayList();

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/Context;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavDeepLinkBuilder.activity.1 extends Lambda implements l {
            public static final androidx.navigation.NavDeepLinkBuilder.activity.1 INSTANCE;

            static {
                androidx.navigation.NavDeepLinkBuilder.activity.1.INSTANCE = new androidx.navigation.NavDeepLinkBuilder.activity.1();
            }

            public androidx.navigation.NavDeepLinkBuilder.activity.1() {
                super(1);
            }

            public final Context invoke(Context context0) {
                A.checkNotNullParameter(context0, "it");
                ContextWrapper contextWrapper0 = context0 instanceof ContextWrapper ? ((ContextWrapper)context0) : null;
                return contextWrapper0 == null ? null : contextWrapper0.getBaseContext();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/app/Activity;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavDeepLinkBuilder.activity.2 extends Lambda implements l {
            public static final androidx.navigation.NavDeepLinkBuilder.activity.2 INSTANCE;

            static {
                androidx.navigation.NavDeepLinkBuilder.activity.2.INSTANCE = new androidx.navigation.NavDeepLinkBuilder.activity.2();
            }

            public androidx.navigation.NavDeepLinkBuilder.activity.2() {
                super(1);
            }

            public final Activity invoke(Context context0) {
                A.checkNotNullParameter(context0, "it");
                return context0 instanceof Activity ? ((Activity)context0) : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }
        }

    }

    public NavDeepLinkBuilder(NavController navController0) {
        A.checkNotNullParameter(navController0, "navController");
        this(navController0.getContext());
        this.c = navController0.getGraph();
    }

    public final NavDestination a(int v) {
        v v1 = new v();
        NavGraph navGraph0 = this.c;
        A.checkNotNull(navGraph0);
        v1.add(navGraph0);
        while(!v1.isEmpty()) {
            NavDestination navDestination0 = (NavDestination)v1.removeFirst();
            if(navDestination0.getId() == v) {
                return navDestination0;
            }
            if(navDestination0 instanceof NavGraph) {
                for(Object object0: ((NavGraph)navDestination0)) {
                    v1.add(((NavDestination)object0));
                }
            }
        }
        return null;
    }

    public final NavDeepLinkBuilder addDestination(int v) {
        return NavDeepLinkBuilder.addDestination$default(this, v, null, 2, null);
    }

    public final NavDeepLinkBuilder addDestination(int v, Bundle bundle0) {
        H h0 = new H(v, bundle0);
        this.d.add(h0);
        if(this.c != null) {
            this.b();
        }
        return this;
    }

    public final NavDeepLinkBuilder addDestination(String s) {
        A.checkNotNullParameter(s, "route");
        return NavDeepLinkBuilder.addDestination$default(this, s, null, 2, null);
    }

    public final NavDeepLinkBuilder addDestination(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "route");
        H h0 = new H(NavDestination.Companion.createRoute(s).hashCode(), bundle0);
        this.d.add(h0);
        if(this.c != null) {
            this.b();
        }
        return this;
    }

    public static NavDeepLinkBuilder addDestination$default(NavDeepLinkBuilder navDeepLinkBuilder0, int v, Bundle bundle0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            bundle0 = null;
        }
        return navDeepLinkBuilder0.addDestination(v, bundle0);
    }

    public static NavDeepLinkBuilder addDestination$default(NavDeepLinkBuilder navDeepLinkBuilder0, String s, Bundle bundle0, int v, Object object0) {
        if((v & 2) != 0) {
            bundle0 = null;
        }
        return navDeepLinkBuilder0.addDestination(s, bundle0);
    }

    public final void b() {
        for(Object object0: this.d) {
            int v = ((H)object0).getDestinationId();
            if(this.a(v) == null) {
                StringBuilder stringBuilder0 = e.y("Navigation destination ", NavDestination.Companion.getDisplayName(this.a, v), " cannot be found in the navigation graph ");
                stringBuilder0.append(this.c);
                throw new IllegalArgumentException(stringBuilder0.toString());
            }
            if(false) {
                break;
            }
        }
    }

    public final PendingIntent createPendingIntent() {
        int v;
        Bundle bundle0 = this.e;
        if(bundle0 == null) {
            v = 0;
        }
        else {
            v = 0;
            for(Object object0: bundle0.keySet()) {
                Object object1 = bundle0.get(((String)object0));
                v = v * 0x1F + (object1 == null ? 0 : object1.hashCode());
            }
        }
        for(Object object2: this.d) {
            v = v * 0x1F + ((H)object2).getDestinationId();
            Bundle bundle1 = ((H)object2).getArguments();
            if(bundle1 != null) {
                for(Object object3: bundle1.keySet()) {
                    Object object4 = bundle1.get(((String)object3));
                    v = v * 0x1F + (object4 == null ? 0 : object4.hashCode());
                }
            }
        }
        PendingIntent pendingIntent0 = this.createTaskStackBuilder().getPendingIntent(v, 0xC000000);
        A.checkNotNull(pendingIntent0);
        return pendingIntent0;
    }

    public final B1 createTaskStackBuilder() {
        int v;
        Context context0;
        if(this.c == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        ArrayList arrayList0 = this.d;
        if(arrayList0.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator0 = arrayList0.iterator();
        NavDestination navDestination0 = null;
        while(true) {
            boolean z = iterator0.hasNext();
            context0 = this.a;
            v = 0;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            int v1 = ((H)object0).getDestinationId();
            Bundle bundle0 = ((H)object0).getArguments();
            NavDestination navDestination1 = this.a(v1);
            if(navDestination1 != null) {
                int[] arr_v = navDestination1.buildDeepLinkIds(navDestination0);
                while(v < arr_v.length) {
                    arrayList1.add(((int)arr_v[v]));
                    arrayList2.add(bundle0);
                    ++v;
                }
                navDestination0 = navDestination1;
                continue;
            }
            StringBuilder stringBuilder0 = e.y("Navigation destination ", NavDestination.Companion.getDisplayName(context0, v1), " cannot be found in the navigation graph ");
            stringBuilder0.append(this.c);
            throw new IllegalArgumentException(stringBuilder0.toString());
        }
        int[] arr_v1 = s0.toIntArray(arrayList1);
        Intent intent0 = this.b;
        intent0.putExtra("android-support-nav:controller:deepLinkIds", arr_v1);
        intent0.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
        B1 b10 = B1.create(context0).addNextIntentWithParentStack(new Intent(intent0));
        A.checkNotNullExpressionValue(b10, "create(context).addNextI…rentStack(Intent(intent))");
        int v2 = b10.getIntentCount();
        while(v < v2) {
            Intent intent1 = b10.editIntentAt(v);
            if(intent1 != null) {
                intent1.putExtra("android-support-nav:controller:deepLinkIntent", intent0);
            }
            ++v;
        }
        return b10;
    }

    public final NavDeepLinkBuilder setArguments(Bundle bundle0) {
        this.e = bundle0;
        this.b.putExtra("android-support-nav:controller:deepLinkExtras", bundle0);
        return this;
    }

    public final NavDeepLinkBuilder setComponentName(ComponentName componentName0) {
        A.checkNotNullParameter(componentName0, "componentName");
        this.b.setComponent(componentName0);
        return this;
    }

    public final NavDeepLinkBuilder setComponentName(Class class0) {
        A.checkNotNullParameter(class0, "activityClass");
        return this.setComponentName(new ComponentName(this.a, class0));
    }

    public final NavDeepLinkBuilder setDestination(int v) {
        return NavDeepLinkBuilder.setDestination$default(this, v, null, 2, null);
    }

    public final NavDeepLinkBuilder setDestination(int v, Bundle bundle0) {
        this.d.clear();
        H h0 = new H(v, bundle0);
        this.d.add(h0);
        if(this.c != null) {
            this.b();
        }
        return this;
    }

    public final NavDeepLinkBuilder setDestination(String s) {
        A.checkNotNullParameter(s, "destRoute");
        return NavDeepLinkBuilder.setDestination$default(this, s, null, 2, null);
    }

    public final NavDeepLinkBuilder setDestination(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "destRoute");
        this.d.clear();
        H h0 = new H(NavDestination.Companion.createRoute(s).hashCode(), bundle0);
        this.d.add(h0);
        if(this.c != null) {
            this.b();
        }
        return this;
    }

    public static NavDeepLinkBuilder setDestination$default(NavDeepLinkBuilder navDeepLinkBuilder0, int v, Bundle bundle0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            bundle0 = null;
        }
        return navDeepLinkBuilder0.setDestination(v, bundle0);
    }

    public static NavDeepLinkBuilder setDestination$default(NavDeepLinkBuilder navDeepLinkBuilder0, String s, Bundle bundle0, int v, Object object0) {
        if((v & 2) != 0) {
            bundle0 = null;
        }
        return navDeepLinkBuilder0.setDestination(s, bundle0);
    }

    public final NavDeepLinkBuilder setGraph(int v) {
        I i0 = new I();
        return this.setGraph(new T(this.a, i0).inflate(v));
    }

    public final NavDeepLinkBuilder setGraph(NavGraph navGraph0) {
        A.checkNotNullParameter(navGraph0, "navGraph");
        this.c = navGraph0;
        this.b();
        return this;
    }
}

