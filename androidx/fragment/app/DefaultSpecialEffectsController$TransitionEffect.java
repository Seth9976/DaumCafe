package androidx.fragment.app;

import Q3.K;
import U7.a;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.d;
import androidx.collection.f;
import androidx.core.os.h;
import androidx.core.view.G0;
import androidx.core.view.M0;
import androidx.core.view.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class DefaultSpecialEffectsController.TransitionEffect extends e1 {
    public final List c;
    public final j1 d;
    public final j1 e;
    public final Z0 f;
    public final Object g;
    public final ArrayList h;
    public final ArrayList i;
    public final f j;
    public final ArrayList k;
    public final ArrayList l;
    public final f m;
    public final f n;
    public final boolean o;
    public final h p;
    public Object q;

    public DefaultSpecialEffectsController.TransitionEffect(List list0, j1 j10, j1 j11, Z0 z00, Object object0, ArrayList arrayList0, ArrayList arrayList1, f f0, ArrayList arrayList2, ArrayList arrayList3, f f1, f f2, boolean z) {
        A.checkNotNullParameter(list0, "transitionInfos");
        A.checkNotNullParameter(z00, "transitionImpl");
        A.checkNotNullParameter(arrayList0, "sharedElementFirstOutViews");
        A.checkNotNullParameter(arrayList1, "sharedElementLastInViews");
        A.checkNotNullParameter(f0, "sharedElementNameMapping");
        A.checkNotNullParameter(arrayList2, "enteringNames");
        A.checkNotNullParameter(arrayList3, "exitingNames");
        A.checkNotNullParameter(f1, "firstOutViews");
        A.checkNotNullParameter(f2, "lastInViews");
        super();
        this.c = list0;
        this.d = j10;
        this.e = j11;
        this.f = z00;
        this.g = object0;
        this.h = arrayList0;
        this.i = arrayList1;
        this.j = f0;
        this.k = arrayList2;
        this.l = arrayList3;
        this.m = f1;
        this.n = f2;
        this.o = z;
        this.p = new h();
    }

    public static void a(View view0, ArrayList arrayList0) {
        if(view0 instanceof ViewGroup) {
            if(!M0.isTransitionGroup(((ViewGroup)view0))) {
                int v = ((ViewGroup)view0).getChildCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    View view1 = ((ViewGroup)view0).getChildAt(v1);
                    if(view1.getVisibility() == 0) {
                        A.checkNotNullExpressionValue(view1, "child");
                        DefaultSpecialEffectsController.TransitionEffect.a(view1, arrayList0);
                    }
                }
            }
            else if(!arrayList0.contains(view0)) {
                arrayList0.add(view0);
            }
        }
        else if(!arrayList0.contains(view0)) {
            arrayList0.add(view0);
        }
    }

    public final Pair b(ViewGroup viewGroup0, j1 j10, j1 j11) {
        Z0 z00;
        Object object0;
        ArrayList arrayList1;
        ArrayList arrayList0;
        View view0 = new View(viewGroup0.getContext());
        Rect rect0 = new Rect();
        List list0 = this.c;
        Iterator iterator0 = list0.iterator();
        View view1 = null;
        int v = 0;
        while(true) {
            boolean z = iterator0.hasNext();
            arrayList0 = this.i;
            arrayList1 = this.h;
            object0 = this.g;
            z00 = this.f;
            if(!z) {
                break;
            }
            Object object1 = iterator0.next();
            if(((o)object1).hasSharedElementTransition() && j11 != null && j10 != null && !this.j.isEmpty() && object0 != null) {
                f f0 = this.m;
                int v1 = v;
                v = 1;
                R0.callSharedElementStartEnd(j10.getFragment(), j11.getFragment(), this.o, f0, true);
                e0.add(viewGroup0, new K(j10, 4, j11, this));
                arrayList1.addAll(f0.values());
                ArrayList arrayList2 = this.l;
                if(!arrayList2.isEmpty()) {
                    Object object2 = arrayList2.get(0);
                    A.checkNotNullExpressionValue(object2, "exitingNames[0]");
                    View view2 = (View)f0.get(((String)object2));
                    z00.setEpicenter(object0, view2);
                    view1 = view2;
                }
                f f1 = this.n;
                arrayList0.addAll(f1.values());
                ArrayList arrayList3 = this.k;
                if(arrayList3.isEmpty()) {
                    v = v1;
                }
                else {
                    Object object3 = arrayList3.get(0);
                    A.checkNotNullExpressionValue(object3, "enteringNames[0]");
                    View view3 = (View)f1.get(((String)object3));
                    if(view3 != null) {
                        e0.add(viewGroup0, new K(z00, 5, view3, rect0));
                    }
                }
                z00.setSharedElementTargets(object0, view0, arrayList1);
                this.f.scheduleRemoveTargets(this.g, null, null, null, null, this.g, this.i);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Object object4 = null;
        Object object5 = null;
        for(Object object6: list0) {
            o o0 = (o)object6;
            j1 j12 = o0.getOperation();
            Object object7 = z00.cloneTransition(o0.getTransition());
            if(object7 != null) {
                ArrayList arrayList5 = new ArrayList();
                View view4 = j12.getFragment().mView;
                A.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                DefaultSpecialEffectsController.TransitionEffect.a(view4, arrayList5);
                if(object0 != null && (j12 == j11 || j12 == j10)) {
                    if(j12 == j11) {
                        arrayList5.removeAll(s0.toSet(arrayList1));
                    }
                    else {
                        arrayList5.removeAll(s0.toSet(arrayList0));
                    }
                }
                if(arrayList5.isEmpty()) {
                    z00.addTarget(object7, view0);
                }
                else {
                    z00.addTargets(object7, arrayList5);
                    this.f.scheduleRemoveTargets(object7, object7, arrayList5, null, null, null, null);
                    if(j12.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                        j12.setAwaitingContainerChanges(false);
                        ArrayList arrayList6 = new ArrayList(arrayList5);
                        arrayList6.remove(j12.getFragment().mView);
                        z00.scheduleHideFragmentView(object7, j12.getFragment().mView, arrayList6);
                        e0.add(viewGroup0, new n(arrayList5, 3));
                    }
                }
                if(j12.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                    arrayList4.addAll(arrayList5);
                    if(v != 0) {
                        z00.setEpicenter(object7, rect0);
                    }
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + object7);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        for(Object object8: arrayList5) {
                            A.checkNotNullExpressionValue(object8, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View)object8));
                        }
                    }
                }
                else {
                    z00.setEpicenter(object7, view1);
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + object7);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        for(Object object9: arrayList5) {
                            A.checkNotNullExpressionValue(object9, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View)object9));
                        }
                    }
                }
                if(o0.isOverlapAllowed()) {
                    object4 = z00.mergeTransitionsTogether(object4, object7, null);
                }
                else {
                    object5 = z00.mergeTransitionsTogether(object5, object7, null);
                }
            }
        }
        Object object10 = z00.mergeTransitionsInSequence(object4, object5, object0);
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Final merged transition: " + object10);
        }
        return new Pair(arrayList4, object10);
    }

    public final void c(ArrayList arrayList0, ViewGroup viewGroup0, a a0) {
        ArrayList arrayList5;
        R0.setViewVisibility(arrayList0, 4);
        Z0 z00 = this.f;
        z00.getClass();
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = this.i;
        int v = arrayList2.size();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = (View)arrayList2.get(v1);
            arrayList1.add(G0.getTransitionName(view0));
            G0.setTransitionName(view0, null);
        }
        boolean z = A0.isLoggingEnabled(2);
        ArrayList arrayList3 = this.h;
        if(z) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for(Object object0: arrayList3) {
                A.checkNotNullExpressionValue(object0, "sharedElementFirstOutViews");
                Log.v("FragmentManager", "View: " + ((View)object0) + " Name: " + G0.getTransitionName(((View)object0)));
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for(Object object1: arrayList2) {
                A.checkNotNullExpressionValue(object1, "sharedElementLastInViews");
                Log.v("FragmentManager", "View: " + ((View)object1) + " Name: " + G0.getTransitionName(((View)object1)));
            }
        }
        a0.invoke();
        int v2 = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for(int v3 = 0; true; ++v3) {
            arrayList5 = this.h;
            if(v3 >= v2) {
                break;
            }
            View view1 = (View)arrayList5.get(v3);
            String s = G0.getTransitionName(view1);
            arrayList4.add(s);
            if(s != null) {
                G0.setTransitionName(view1, null);
                String s1 = (String)this.j.get(s);
                for(int v4 = 0; v4 < v2; ++v4) {
                    if(s1.equals(arrayList1.get(v4))) {
                        G0.setTransitionName(((View)arrayList2.get(v4)), s);
                        break;
                    }
                }
            }
        }
        e0.add(viewGroup0, new Y0(v2, arrayList2, arrayList1, arrayList5, arrayList4));
        R0.setViewVisibility(arrayList0, 0);
        z00.swapSharedElementTargets(this.g, arrayList3, arrayList2);
    }

    public final Object getController() {
        return this.q;
    }

    public final ArrayList getEnteringNames() {
        return this.k;
    }

    public final ArrayList getExitingNames() {
        return this.l;
    }

    public final j1 getFirstOut() {
        return this.d;
    }

    public final f getFirstOutViews() {
        return this.m;
    }

    public final j1 getLastIn() {
        return this.e;
    }

    public final f getLastInViews() {
        return this.n;
    }

    public final ArrayList getSharedElementFirstOutViews() {
        return this.h;
    }

    public final ArrayList getSharedElementLastInViews() {
        return this.i;
    }

    public final f getSharedElementNameMapping() {
        return this.j;
    }

    public final Object getSharedElementTransition() {
        return this.g;
    }

    public final Z0 getTransitionImpl() {
        return this.f;
    }

    public final List getTransitionInfos() {
        return this.c;
    }

    public final h getTransitionSignal() {
        return this.p;
    }

    public static void getTransitionSignal$annotations() {
    }

    public final boolean getTransitioning() {
        Iterable iterable0 = this.c;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(!((o)object0).getOperation().getFragment().mTransitioning) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public final boolean isPop() {
        return this.o;
    }

    @Override  // androidx.fragment.app.e1
    public boolean isSeekingSupported() {
        Z0 z00 = this.f;
        if(z00.isSeekingSupported()) {
            Iterable iterable0 = this.c;
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(Build.VERSION.SDK_INT < 34 || ((o)object0).getTransition() == null || !z00.isSeekingSupported(((o)object0).getTransition())) {
                        return false;
                    }
                }
            }
            return this.g == null || z00.isSeekingSupported(this.g);
        }
        return false;
    }

    @Override  // androidx.fragment.app.e1
    public void onCancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        this.p.cancel();
    }

    @Override  // androidx.fragment.app.e1
    public void onCommit(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        boolean z = viewGroup0.isLaidOut();
        List list0 = this.c;
        if(!z) {
            for(Object object0: list0) {
                j1 j10 = ((o)object0).getOperation();
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup0 + " has not been laid out. Completing operation " + j10);
                }
                ((o)object0).getOperation().completeEffect(this);
            }
            return;
        }
        Object object1 = this.q;
        Z0 z00 = this.f;
        j1 j11 = this.e;
        j1 j12 = this.d;
        if(object1 == null) {
            Pair pair0 = this.b(viewGroup0, j11, j12);
            ArrayList arrayList0 = (ArrayList)pair0.component1();
            Object object2 = pair0.component2();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object3: list0) {
                arrayList1.add(((o)object3).getOperation());
            }
            for(Object object4: arrayList1) {
                l l0 = new l(((j1)object4), this, 1);
                z00.setListenerForTransitionEnd(((j1)object4).getFragment(), object2, this.p, l0);
            }
            this.c(arrayList0, viewGroup0, new a(viewGroup0, object2) {
                final ViewGroup $container;
                final Object $mergedTransition;

                {
                    DefaultSpecialEffectsController.TransitionEffect.this = defaultSpecialEffectsController$TransitionEffect0;
                    this.$container = viewGroup0;
                    this.$mergedTransition = object0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    DefaultSpecialEffectsController.TransitionEffect.this.getTransitionImpl().beginDelayedTransition(this.$container, this.$mergedTransition);
                }
            });
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + j12 + " to " + j11);
            }
        }
        else {
            A.checkNotNull(object1);
            z00.animateToEnd(object1);
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + j12 + " to " + j11);
            }
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onProgress(d d0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(d0, "backEvent");
        A.checkNotNullParameter(viewGroup0, "container");
        Object object0 = this.q;
        if(object0 != null) {
            this.f.setCurrentPlayTime(object0, d0.getProgress());
        }
    }

    @Override  // androidx.fragment.app.e1
    public void onStart(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        boolean z = viewGroup0.isLaidOut();
        List list0 = this.c;
        if(!z) {
            for(Object object0: list0) {
                j1 j10 = ((o)object0).getOperation();
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + viewGroup0 + " has not been laid out. Skipping onStart for operation " + j10);
                }
            }
            return;
        }
        boolean z1 = this.getTransitioning();
        j1 j11 = this.e;
        j1 j12 = this.d;
        if(z1) {
            Object object1 = this.g;
            if(object1 != null && !this.isSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + object1 + " between " + j12 + " and " + j11 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
        }
        if(this.isSeekingSupported() && this.getTransitioning()) {
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            Pair pair0 = this.b(viewGroup0, j11, j12);
            ArrayList arrayList0 = (ArrayList)pair0.component1();
            Object object2 = pair0.component2();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object3: list0) {
                arrayList1.add(((o)object3).getOperation());
            }
            for(Object object4: arrayList1) {
                n n0 = new n(ref$ObjectRef0, 2);
                l l0 = new l(((j1)object4), this, 0);
                this.f.setListenerForTransitionEnd(((j1)object4).getFragment(), object2, this.p, n0, l0);
            }
            this.c(arrayList0, viewGroup0, new a(viewGroup0, object2, ref$ObjectRef0) {
                final ViewGroup $container;
                final Object $mergedTransition;
                final Ref.ObjectRef $seekCancelLambda;

                {
                    DefaultSpecialEffectsController.TransitionEffect.this = defaultSpecialEffectsController$TransitionEffect0;
                    this.$container = viewGroup0;
                    this.$mergedTransition = object0;
                    this.$seekCancelLambda = ref$ObjectRef0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    DefaultSpecialEffectsController.TransitionEffect.this.setController(DefaultSpecialEffectsController.TransitionEffect.this.getTransitionImpl().controlDelayedTransition(this.$container, this.$mergedTransition));
                    Object object0 = this.$mergedTransition;
                    ViewGroup viewGroup0 = this.$container;
                    if(DefaultSpecialEffectsController.TransitionEffect.this.getController() == null) {
                        throw new IllegalStateException(("Unable to start transition " + object0 + " for container " + viewGroup0 + '.').toString());
                    }
                    this.$seekCancelLambda.element = new a(object0, viewGroup0) {
                        final ViewGroup $container;
                        final Object $mergedTransition;

                        {
                            DefaultSpecialEffectsController.TransitionEffect.this = defaultSpecialEffectsController$TransitionEffect0;
                            this.$mergedTransition = object0;
                            this.$container = viewGroup0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            Iterable iterable0 = DefaultSpecialEffectsController.TransitionEffect.this.getTransitionInfos();
                            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                                for(Object object0: iterable0) {
                                    if(!((o)object0).getOperation().isSeeking()) {
                                        if(A0.isLoggingEnabled(2)) {
                                            Log.v("FragmentManager", "Completing animating immediately");
                                        }
                                        h h0 = new h();
                                        J j0 = ((o)DefaultSpecialEffectsController.TransitionEffect.this.getTransitionInfos().get(0)).getOperation().getFragment();
                                        n n0 = new n(DefaultSpecialEffectsController.TransitionEffect.this, 0);
                                        DefaultSpecialEffectsController.TransitionEffect.this.getTransitionImpl().setListenerForTransitionEnd(j0, this.$mergedTransition, h0, n0);
                                        h0.cancel();
                                        return;
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                            }
                            if(A0.isLoggingEnabled(2)) {
                                Log.v("FragmentManager", "Animating to start");
                            }
                            Object object1 = DefaultSpecialEffectsController.TransitionEffect.this.getController();
                            A.checkNotNull(object1);
                            m m0 = new m(0, DefaultSpecialEffectsController.TransitionEffect.this, this.$container);
                            DefaultSpecialEffectsController.TransitionEffect.this.getTransitionImpl().animateToStart(object1, m0);
                        }

                        private static final void invoke$lambda$2(DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect0, ViewGroup viewGroup0) {
                            A.checkNotNullParameter(defaultSpecialEffectsController$TransitionEffect0, "this$0");
                            A.checkNotNullParameter(viewGroup0, "$container");
                            for(Object object0: defaultSpecialEffectsController$TransitionEffect0.getTransitionInfos()) {
                                j1 j10 = ((o)object0).getOperation();
                                View view0 = j10.getFragment().getView();
                                if(view0 != null) {
                                    j10.getFinalState().applyState(view0, viewGroup0);
                                }
                            }
                        }

                        private static final void invoke$lambda$4(DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect0) {
                            A.checkNotNullParameter(defaultSpecialEffectsController$TransitionEffect0, "this$0");
                            if(A0.isLoggingEnabled(2)) {
                                Log.v("FragmentManager", "Transition for all operations has completed");
                            }
                            for(Object object0: defaultSpecialEffectsController$TransitionEffect0.getTransitionInfos()) {
                                ((o)object0).getOperation().completeEffect(defaultSpecialEffectsController$TransitionEffect0);
                            }
                        }
                    };
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Started executing operations from " + DefaultSpecialEffectsController.TransitionEffect.this.getFirstOut() + " to " + DefaultSpecialEffectsController.TransitionEffect.this.getLastIn());
                    }
                }
            });
        }
    }

    public final void setController(Object object0) {
        this.q = object0;
    }
}

