package androidx.navigation;

import U7.l;
import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;

public abstract class Navigator {
    public B0 a;
    public boolean b;

    public Navigator() {
        super();
    }

    public final B0 a() {
        B0 b00 = this.a;
        if(b00 == null) {
            throw new IllegalStateException("You cannot access the Navigator\'s state until the Navigator is attached");
        }
        return b00;
    }

    public abstract NavDestination createDestination();

    public final boolean isAttached() {
        return this.b;
    }

    public NavDestination navigate(NavDestination navDestination0, Bundle bundle0, V v0, x0 x00) {
        A.checkNotNullParameter(navDestination0, "destination");
        return navDestination0;
    }

    public void navigate(List list0, V v0, x0 x00) {
        A.checkNotNullParameter(list0, "entries");
        for(Object object0: SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(s0.asSequence(list0), new l(v0, x00) {
            final V $navOptions;
            final x0 $navigatorExtras;

            {
                Navigator.this = navigator0;
                this.$navOptions = v0;
                this.$navigatorExtras = x00;
                super(1);
            }

            public final s invoke(s s0) {
                A.checkNotNullParameter(s0, "backStackEntry");
                NavDestination navDestination0 = s0.getDestination();
                if(navDestination0 == null) {
                    navDestination0 = null;
                }
                if(navDestination0 == null) {
                    return null;
                }
                Bundle bundle0 = s0.getArguments();
                NavDestination navDestination1 = Navigator.this.navigate(navDestination0, bundle0, this.$navOptions, this.$navigatorExtras);
                if(navDestination1 == null) {
                    return null;
                }
                return A.areEqual(navDestination1, navDestination0) ? s0 : Navigator.this.a().createBackStackEntry(navDestination1, navDestination1.addInDefaultArgs(s0.getArguments()));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((s)object0));
            }
        }))) {
            this.a().push(((s)object0));
        }
    }

    public void onAttach(B0 b00) {
        A.checkNotNullParameter(b00, "state");
        this.a = b00;
        this.b = true;
    }

    public void onLaunchSingleTop(s s0) {
        A.checkNotNullParameter(s0, "backStackEntry");
        NavDestination navDestination0 = s0.getDestination();
        if(navDestination0 == null) {
            navDestination0 = null;
        }
        if(navDestination0 == null) {
            return;
        }
        this.navigate(navDestination0, null, W.navOptions(androidx.navigation.Navigator.onLaunchSingleTop.1.INSTANCE), null);
        this.a().onLaunchSingleTop(s0);

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/navigation/NavDestination;", "D", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/NavOptionsBuilder;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.navigation.Navigator.onLaunchSingleTop.1 extends Lambda implements l {
            public static final androidx.navigation.Navigator.onLaunchSingleTop.1 INSTANCE;

            static {
                androidx.navigation.Navigator.onLaunchSingleTop.1.INSTANCE = new androidx.navigation.Navigator.onLaunchSingleTop.1();
            }

            public androidx.navigation.Navigator.onLaunchSingleTop.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((NavOptionsBuilder)object0));
                return L.INSTANCE;
            }

            public final void invoke(NavOptionsBuilder navOptionsBuilder0) {
                A.checkNotNullParameter(navOptionsBuilder0, "$this$navOptions");
                navOptionsBuilder0.setLaunchSingleTop(true);
            }
        }

    }

    public void onRestoreState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "savedState");
    }

    public Bundle onSaveState() {
        return null;
    }

    public void popBackStack(s s0, boolean z) {
        A.checkNotNullParameter(s0, "popUpTo");
        List list0 = (List)this.a().getBackStack().getValue();
        if(!list0.contains(s0)) {
            throw new IllegalStateException(("popBackStack was called with " + s0 + " which does not exist in back stack " + list0).toString());
        }
        ListIterator listIterator0 = list0.listIterator(list0.size());
        s s1 = null;
        while(this.popBackStack()) {
            s1 = (s)listIterator0.previous();
            if(A.areEqual(s1, s0)) {
                break;
            }
        }
        if(s1 != null) {
            this.a().pop(s1, z);
        }
    }

    public boolean popBackStack() {
        return true;
    }
}

