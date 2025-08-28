package H1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.h;
import androidx.fragment.app.J;
import androidx.fragment.app.Z0;
import java.util.ArrayList;
import java.util.List;

public class w extends Z0 {
    public w() {
        super();
    }

    @Override  // androidx.fragment.app.Z0
    public void addTarget(Object object0, View view0) {
        if(object0 != null) {
            ((I)object0).addTarget(view0);
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void addTargets(Object object0, ArrayList arrayList0) {
        int v = 0;
        if(((I)object0) == null) {
            return;
        }
        if(((I)object0) instanceof Q) {
            int v1 = ((Q)(((I)object0))).getTransitionCount();
            while(v < v1) {
                this.addTargets(((Q)(((I)object0))).getTransitionAt(v), arrayList0);
                ++v;
            }
            return;
        }
        if(!w.d(((I)object0)) && Z0.c(((I)object0).getTargets())) {
            int v2 = arrayList0.size();
            while(v < v2) {
                ((I)object0).addTarget(((View)arrayList0.get(v)));
                ++v;
            }
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void beginDelayedTransition(ViewGroup viewGroup0, Object object0) {
        M.beginDelayedTransition(viewGroup0, ((I)object0));
    }

    @Override  // androidx.fragment.app.Z0
    public boolean canHandle(Object object0) {
        return object0 instanceof I;
    }

    @Override  // androidx.fragment.app.Z0
    public Object cloneTransition(Object object0) {
        return object0 != null ? ((I)object0).clone() : null;
    }

    // 去混淆评级： 低(30)
    public static boolean d(I i0) {
        return !Z0.c(i0.getTargetIds()) || !Z0.c(i0.getTargetNames()) || !Z0.c(i0.getTargetTypes());
    }

    @Override  // androidx.fragment.app.Z0
    public Object mergeTransitionsInSequence(Object object0, Object object1, Object object2) {
        Object object3 = (I)object0;
        if(object3 != null && ((I)object1) != null) {
            object3 = new Q().addTransition(((I)object3)).addTransition(((I)object1)).setOrdering(1);
        }
        else if(object3 == null) {
            object3 = ((I)object1) == null ? null : ((I)object1);
        }
        if(((I)object2) != null) {
            Object object4 = new Q();
            if(object3 != null) {
                ((Q)object4).addTransition(((I)object3));
            }
            ((Q)object4).addTransition(((I)object2));
            return object4;
        }
        return object3;
    }

    @Override  // androidx.fragment.app.Z0
    public Object mergeTransitionsTogether(Object object0, Object object1, Object object2) {
        Object object3 = new Q();
        if(object0 != null) {
            ((Q)object3).addTransition(((I)object0));
        }
        if(object1 != null) {
            ((Q)object3).addTransition(((I)object1));
        }
        if(object2 != null) {
            ((Q)object3).addTransition(((I)object2));
        }
        return object3;
    }

    @Override  // androidx.fragment.app.Z0
    public void removeTarget(Object object0, View view0) {
        if(object0 != null) {
            ((I)object0).removeTarget(view0);
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void replaceTargets(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
        int v = 0;
        if(((I)object0) instanceof Q) {
            int v1 = ((Q)(((I)object0))).getTransitionCount();
            while(v < v1) {
                this.replaceTargets(((Q)(((I)object0))).getTransitionAt(v), arrayList0, arrayList1);
                ++v;
            }
            return;
        }
        if(!w.d(((I)object0))) {
            List list0 = ((I)object0).getTargets();
            if(list0.size() == arrayList0.size() && list0.containsAll(arrayList0)) {
                int v2 = arrayList1 == null ? 0 : arrayList1.size();
                while(v < v2) {
                    ((I)object0).addTarget(((View)arrayList1.get(v)));
                    ++v;
                }
                for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
                    ((I)object0).removeTarget(((View)arrayList0.get(v3)));
                }
            }
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void scheduleHideFragmentView(Object object0, View view0, ArrayList arrayList0) {
        ((I)object0).addListener(new r(view0, arrayList0));
    }

    @Override  // androidx.fragment.app.Z0
    public void scheduleRemoveTargets(Object object0, Object object1, ArrayList arrayList0, Object object2, ArrayList arrayList1, Object object3, ArrayList arrayList2) {
        ((I)object0).addListener(new s(this, object1, arrayList0, object2, arrayList1, object3, arrayList2));
    }

    @Override  // androidx.fragment.app.Z0
    public void setEpicenter(Object object0, Rect rect0) {
        if(object0 != null) {
            ((I)object0).setEpicenterCallback(new v(rect0));
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void setEpicenter(Object object0, View view0) {
        if(view0 != null) {
            Rect rect0 = new Rect();
            Z0.b(view0, rect0);
            ((I)object0).setEpicenterCallback(new q(rect0));
        }
    }

    @Override  // androidx.fragment.app.Z0
    public void setListenerForTransitionEnd(J j0, Object object0, h h0, Runnable runnable0) {
        h0.setOnCancelListener(new t(((I)object0)));
        ((I)object0).addListener(new u(runnable0));
    }

    @Override  // androidx.fragment.app.Z0
    public void setSharedElementTargets(Object object0, View view0, ArrayList arrayList0) {
        List list0 = ((Q)object0).getTargets();
        list0.clear();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Z0.a(((View)arrayList0.get(v1)), list0);
        }
        list0.add(view0);
        arrayList0.add(view0);
        this.addTargets(((Q)object0), arrayList0);
    }

    @Override  // androidx.fragment.app.Z0
    public void swapSharedElementTargets(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
        if(((Q)object0) != null) {
            ((Q)object0).getTargets().clear();
            ((Q)object0).getTargets().addAll(arrayList1);
            this.replaceTargets(((Q)object0), arrayList0, arrayList1);
        }
    }

    @Override  // androidx.fragment.app.Z0
    public Object wrapTransitionInSet(Object object0) {
        if(object0 == null) {
            return null;
        }
        Object object1 = new Q();
        ((Q)object1).addTransition(((I)object0));
        return object1;
    }
}

