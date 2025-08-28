package androidx.fragment.app;

import U7.a;
import androidx.navigation.fragment.o;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class n implements Runnable {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                androidx.fragment.app.DefaultSpecialEffectsController.TransitionEffect.onStart.4.2.invoke$lambda$4(((DefaultSpecialEffectsController.TransitionEffect)this.c));
                return;
            }
            case 1: {
                ((J)this.c).mViewLifecycleOwner.g.performRestore(((J)this.c).mSavedViewRegistryState);
                ((J)this.c).mSavedViewRegistryState = null;
                return;
            }
            case 2: {
                A.checkNotNullParameter(((Ref.ObjectRef)this.c), "$seekCancelLambda");
                a a0 = (a)((Ref.ObjectRef)this.c).element;
                if(a0 != null) {
                    a0.invoke();
                }
                return;
            }
            case 3: {
                A.checkNotNullParameter(((ArrayList)this.c), "$transitioningViews");
                R0.setViewVisibility(((ArrayList)this.c), 4);
                return;
            }
            default: {
                for(Object object0: ((A0)this.c).o) {
                    ((o)(((u0)object0))).onBackStackChangeCancelled();
                }
            }
        }
    }
}

