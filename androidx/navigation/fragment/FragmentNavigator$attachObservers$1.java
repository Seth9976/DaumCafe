package androidx.navigation.fragment;

import U7.l;
import androidx.fragment.app.J;
import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import androidx.navigation.s;
import java.util.Collection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/F;", "kotlin.jvm.PlatformType", "owner", "Lkotlin/L;", "invoke", "(Landroidx/lifecycle/F;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FragmentNavigator.attachObservers.1 extends Lambda implements l {
    final s $entry;
    final J $fragment;

    public FragmentNavigator.attachObservers.1(FragmentNavigator fragmentNavigator0, J j0, s s0) {
        FragmentNavigator.this = fragmentNavigator0;
        this.$fragment = j0;
        this.$entry = s0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((F)object0));
        return L.INSTANCE;
    }

    public final void invoke(F f0) {
        Iterable iterable0 = FragmentNavigator.this.getPendingOps$navigation_fragment_release();
        J j0 = this.$fragment;
        boolean z = false;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(((Pair)object0).getFirst(), j0.getTag())) {
                    z = true;
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        if(f0 != null && !z) {
            y y0 = this.$fragment.getViewLifecycleOwner().getLifecycle();
            if(y0.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                y0.addObserver(((E)FragmentNavigator.access$getFragmentViewObserver$p(FragmentNavigator.this).invoke(this.$entry)));
            }
        }
    }
}

