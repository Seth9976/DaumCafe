package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.G0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;
import s0.z1;

public final class p extends l1 {
    public p(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        super(viewGroup0);
    }

    @Override  // androidx.fragment.app.l1
    public void collectEffects(List list0, boolean z) {
        ArrayList arrayList18;
        ArrayList arrayList17;
        ArrayList arrayList16;
        ArrayList arrayList15;
        Z0 z02;
        ArrayList arrayList14;
        ArrayList arrayList11;
        Object object9;
        Object object7;
        ArrayList arrayList4;
        boolean z1;
        Object object1;
        A.checkNotNullParameter(list0, "operations");
        for(Object object0: list0) {
            View view0 = ((j1)object0).getFragment().mView;
            A.checkNotNullExpressionValue(view0, "operation.fragment.mView");
            if(SpecialEffectsController.Operation.State.Companion.asOperationState(view0) != SpecialEffectsController.Operation.State.VISIBLE || ((j1)object0).getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                continue;
            }
            goto label_9;
        }
        object0 = null;
    label_9:
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            object1 = listIterator0.previous();
            View view1 = ((j1)object1).getFragment().mView;
            A.checkNotNullExpressionValue(view1, "operation.fragment.mView");
            if(SpecialEffectsController.Operation.State.Companion.asOperationState(view1) == SpecialEffectsController.Operation.State.VISIBLE || ((j1)object1).getFinalState() != SpecialEffectsController.Operation.State.VISIBLE) {
                continue;
            }
            goto label_17;
        }
        object1 = null;
    label_17:
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Executing operations from " + ((j1)object0) + " to " + ((j1)object1));
        }
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        J j0 = ((j1)s0.last(list0)).getFragment();
        for(Object object2: list0) {
            ((j1)object2).getFragment().mAnimationInfo.b = j0.mAnimationInfo.b;
            ((j1)object2).getFragment().mAnimationInfo.c = j0.mAnimationInfo.c;
            ((j1)object2).getFragment().mAnimationInfo.d = j0.mAnimationInfo.d;
            ((j1)object2).getFragment().mAnimationInfo.e = j0.mAnimationInfo.e;
        }
        for(Object object3: list0) {
            j1 j10 = (j1)object3;
            arrayList0.add(new f(j10, z));
            if(!z) {
                if(j10 == ((j1)object1)) {
                    z1 = true;
                }
            }
            else if(j10 == ((j1)object0)) {
                z1 = true;
            }
            else {
                z1 = false;
            }
            arrayList1.add(new o(j10, z, z1));
            j10.addCompletionListener(new m(1, this, j10));
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object4: arrayList1) {
            if(!((o)object4).isVisibilityUnchanged()) {
                arrayList2.add(object4);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for(Object object5: arrayList2) {
            if(((o)object5).getHandlingImpl() != null) {
                arrayList3.add(object5);
            }
        }
        Z0 z00 = null;
        for(Object object6: arrayList3) {
            o o0 = (o)object6;
            Z0 z01 = o0.getHandlingImpl();
            if(z00 != null && z01 != z00) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + o0.getOperation().getFragment() + " returned Transition " + o0.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            z00 = z01;
        }
        if(z00 == null) {
            arrayList4 = arrayList0;
        }
        else {
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            androidx.collection.f f0 = new androidx.collection.f();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            androidx.collection.f f1 = new androidx.collection.f();
            androidx.collection.f f2 = new androidx.collection.f();
            Iterator iterator6 = arrayList3.iterator();
            ArrayList arrayList9 = arrayList7;
            ArrayList arrayList10 = arrayList8;
            while(true) {
                object7 = null;
            label_84:
                if(!iterator6.hasNext()) {
                    goto label_229;
                }
                Object object8 = iterator6.next();
                o o1 = (o)object8;
                if(!o1.hasSharedElementTransition() || ((j1)object0) == null || ((j1)object1) == null) {
                    goto label_218;
                }
                object9 = z00.wrapTransitionInSet(z00.cloneTransition(o1.getSharedElementTransition()));
                arrayList11 = ((j1)object1).getFragment().getSharedElementSourceNames();
                A.checkNotNullExpressionValue(arrayList11, "lastIn.fragment.sharedElementSourceNames");
                ArrayList arrayList12 = ((j1)object0).getFragment().getSharedElementSourceNames();
                A.checkNotNullExpressionValue(arrayList12, "firstOut.fragment.sharedElementSourceNames");
                ArrayList arrayList13 = ((j1)object0).getFragment().getSharedElementTargetNames();
                arrayList14 = arrayList0;
                A.checkNotNullExpressionValue(arrayList13, "firstOut.fragment.sharedElementTargetNames");
                int v = arrayList13.size();
                z02 = z00;
                arrayList15 = arrayList3;
                for(int v1 = 0; v1 < v; ++v1) {
                    int v2 = arrayList11.indexOf(arrayList13.get(v1));
                    if(v2 != -1) {
                        arrayList11.set(v2, arrayList12.get(v1));
                    }
                }
                arrayList16 = ((j1)object1).getFragment().getSharedElementTargetNames();
                A.checkNotNullExpressionValue(arrayList16, "lastIn.fragment.sharedElementTargetNames");
                Pair pair0 = z ? t.to(((j1)object0).getFragment().getEnterTransitionCallback(), ((j1)object1).getFragment().getExitTransitionCallback()) : t.to(((j1)object0).getFragment().getExitTransitionCallback(), ((j1)object1).getFragment().getEnterTransitionCallback());
                z1 z10 = (z1)pair0.component1();
                z1 z11 = (z1)pair0.component2();
                int v3 = arrayList11.size();
                int v4 = 0;
                while(true) {
                    arrayList17 = arrayList6;
                    if(v4 >= v3) {
                        break;
                    }
                    Object object10 = arrayList11.get(v4);
                    A.checkNotNullExpressionValue(object10, "exitingNames[i]");
                    Object object11 = arrayList16.get(v4);
                    A.checkNotNullExpressionValue(object11, "enteringNames[i]");
                    f0.put(((String)object10), ((String)object11));
                    ++v4;
                    arrayList6 = arrayList17;
                }
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator iterator7 = arrayList16.iterator();
                    while(true) {
                        arrayList18 = arrayList5;
                        if(!iterator7.hasNext()) {
                            break;
                        }
                        Object object12 = iterator7.next();
                        Log.v("FragmentManager", "Name: " + ((String)object12));
                        arrayList5 = arrayList18;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for(Object object13: arrayList11) {
                        Log.v("FragmentManager", "Name: " + ((String)object13));
                    }
                }
                else {
                    arrayList18 = arrayList5;
                }
                View view2 = ((j1)object0).getFragment().mView;
                A.checkNotNullExpressionValue(view2, "firstOut.fragment.mView");
                p.g(f1, view2);
                f1.retainAll(arrayList11);
                if(z10 == null) {
                    f0.retainAll(f1.keySet());
                }
                else {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + ((j1)object0));
                    }
                    z10.onMapSharedElements(arrayList11, f1);
                    int v5 = arrayList11.size() - 1;
                    if(v5 >= 0) {
                        while(true) {
                            Object object14 = arrayList11.get(v5);
                            A.checkNotNullExpressionValue(object14, "exitingNames[i]");
                            String s = (String)object14;
                            View view3 = (View)f1.get(s);
                            if(view3 == null) {
                                f0.remove(s);
                            }
                            else if(!A.areEqual(s, G0.getTransitionName(view3))) {
                                String s1 = (String)f0.remove(s);
                                f0.put(G0.getTransitionName(view3), s1);
                            }
                            if(v5 - 1 < 0) {
                                break;
                            }
                            --v5;
                        }
                    }
                }
                View view4 = ((j1)object1).getFragment().mView;
                A.checkNotNullExpressionValue(view4, "lastIn.fragment.mView");
                p.g(f2, view4);
                f2.retainAll(arrayList16);
                f2.retainAll(f0.values());
                if(z11 == null) {
                    R0.retainValues(f0, f2);
                }
                else {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + ((j1)object1));
                    }
                    z11.onMapSharedElements(arrayList16, f2);
                    int v6 = arrayList16.size() - 1;
                    if(v6 >= 0) {
                        while(true) {
                            Object object15 = arrayList16.get(v6);
                            A.checkNotNullExpressionValue(object15, "enteringNames[i]");
                            String s2 = (String)object15;
                            View view5 = (View)f2.get(s2);
                            if(view5 == null) {
                                String s3 = R0.findKeyForValue(f0, s2);
                                if(s3 != null) {
                                    f0.remove(s3);
                                }
                            }
                            else if(!A.areEqual(s2, G0.getTransitionName(view5))) {
                                String s4 = R0.findKeyForValue(f0, s2);
                                if(s4 != null) {
                                    f0.put(s4, G0.getTransitionName(view5));
                                }
                            }
                            if(v6 - 1 < 0) {
                                break;
                            }
                            --v6;
                        }
                    }
                }
                Set set0 = f0.keySet();
                A.checkNotNullExpressionValue(set0, "sharedElementNameMapping.keys");
                Set set1 = f1.entrySet();
                A.checkNotNullExpressionValue(set1, "entries");
                n0.retainAll(set1, new DefaultSpecialEffectsController.retainMatchingViews.1(set0));
                Collection collection0 = f0.values();
                A.checkNotNullExpressionValue(collection0, "sharedElementNameMapping.values");
                Set set2 = f2.entrySet();
                A.checkNotNullExpressionValue(set2, "entries");
                n0.retainAll(set2, new DefaultSpecialEffectsController.retainMatchingViews.1(collection0));
                if(!f0.isEmpty()) {
                    break;
                }
                Log.i("FragmentManager", "Ignoring shared elements transition " + object9 + " between " + ((j1)object0) + " and " + ((j1)object1) + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                arrayList18.clear();
                arrayList17.clear();
                arrayList10 = arrayList11;
                arrayList9 = arrayList16;
                arrayList0 = arrayList14;
                z00 = z02;
                arrayList3 = arrayList15;
                arrayList6 = arrayList17;
                arrayList5 = arrayList18;
            }
            object7 = object9;
            arrayList10 = arrayList11;
            arrayList9 = arrayList16;
            goto label_223;
        label_218:
            z02 = z00;
            arrayList18 = arrayList5;
            arrayList17 = arrayList6;
            arrayList15 = arrayList3;
            arrayList14 = arrayList0;
        label_223:
            arrayList0 = arrayList14;
            z00 = z02;
            arrayList3 = arrayList15;
            arrayList6 = arrayList17;
            arrayList5 = arrayList18;
            goto label_84;
        label_229:
            if(object7 == null) {
                if(!arrayList3.isEmpty()) {
                    for(Object object16: arrayList3) {
                        if(((o)object16).getTransition() != null) {
                            goto label_238;
                        }
                    }
                }
                arrayList4 = arrayList0;
                goto label_245;
            }
        label_238:
            arrayList4 = arrayList0;
            DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect0 = new DefaultSpecialEffectsController.TransitionEffect(arrayList3, ((j1)object0), ((j1)object1), z00, object7, arrayList5, arrayList6, f0, arrayList9, arrayList10, f1, f2, z);
            for(Object object17: arrayList3) {
                ((o)object17).getOperation().addEffect(defaultSpecialEffectsController$TransitionEffect0);
            }
        }
    label_245:
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = new ArrayList();
        for(Object object18: arrayList4) {
            n0.addAll(arrayList20, ((f)object18).getOperation().getEffects$fragment_release());
        }
        boolean z2 = arrayList20.isEmpty();
        boolean z3 = false;
        for(Object object19: arrayList4) {
            f f3 = (f)object19;
            Context context0 = this.getContainer().getContext();
            j1 j11 = f3.getOperation();
            A.checkNotNullExpressionValue(context0, "context");
            P p0 = f3.getAnimation(context0);
            if(p0 == null) {
            }
            else if(p0.animator == null) {
                arrayList19.add(f3);
            }
            else {
                J j1 = j11.getFragment();
                if(j11.getEffects$fragment_release().isEmpty()) {
                    if(j11.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                        j11.setAwaitingContainerChanges(false);
                    }
                    j11.addEffect(new h(f3));
                    z3 = true;
                }
                else {
                    if(!A0.isLoggingEnabled(2)) {
                        continue;
                    }
                    Log.v("FragmentManager", "Ignoring Animator set on " + j1 + " as this Fragment was involved in a Transition.");
                }
            }
        }
        for(Object object20: arrayList19) {
            f f4 = (f)object20;
            j1 j12 = f4.getOperation();
            J j2 = j12.getFragment();
            if(!z2) {
                if(!A0.isLoggingEnabled(2)) {
                    continue;
                }
                Log.v("FragmentManager", "Ignoring Animation set on " + j2 + " as Animations cannot run alongside Transitions.");
            }
            else if(!z3) {
                j12.addEffect(new e(f4));
            }
            else if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + j2 + " as Animations cannot run alongside Animators.");
            }
        }
    }

    public static void g(androidx.collection.f f0, View view0) {
        String s = G0.getTransitionName(view0);
        if(s != null) {
            f0.put(s, view0);
        }
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = ((ViewGroup)view0).getChildAt(v1);
                if(view1.getVisibility() == 0) {
                    A.checkNotNullExpressionValue(view1, "child");
                    p.g(f0, view1);
                }
            }
        }
    }
}

