package androidx.navigation;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public final class NavGraph.Companion {
    public NavGraph.Companion(s s0) {
        super();
    }

    public final t childHierarchy(NavGraph navGraph0) {
        A.checkNotNullParameter(navGraph0, "<this>");
        return SequencesKt__SequencesKt.generateSequence(navGraph0, androidx.navigation.NavGraph.Companion.childHierarchy.1.INSTANCE);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/navigation/NavDestination;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.NavGraph.Companion.childHierarchy.1 extends Lambda implements l {
            public static final androidx.navigation.NavGraph.Companion.childHierarchy.1 INSTANCE;

            static {
                androidx.navigation.NavGraph.Companion.childHierarchy.1.INSTANCE = new androidx.navigation.NavGraph.Companion.childHierarchy.1();
            }

            public androidx.navigation.NavGraph.Companion.childHierarchy.1() {
                super(1);
            }

            public final NavDestination invoke(NavDestination navDestination0) {
                A.checkNotNullParameter(navDestination0, "it");
                return navDestination0 instanceof NavGraph ? ((NavGraph)navDestination0).findNode(((NavGraph)navDestination0).getStartDestinationId()) : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((NavDestination)object0));
            }
        }

    }

    public final NavDestination findStartDestination(NavGraph navGraph0) {
        A.checkNotNullParameter(navGraph0, "<this>");
        return (NavDestination)SequencesKt___SequencesKt.last(this.childHierarchy(navGraph0));
    }
}

