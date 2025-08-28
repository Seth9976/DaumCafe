package N1;

import B.e;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.G;
import androidx.collection.h;
import androidx.core.util.l;
import androidx.fragment.app.A0;
import androidx.fragment.app.Fragment.SavedState;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class n extends Q0 implements p {
    public final y b;
    public final A0 c;
    public final G d;
    public final G e;
    public final G f;
    public j g;
    public final f h;
    public boolean i;
    public boolean j;

    public n(A0 a00, y y0) {
        super();
        this.d = new G();
        this.e = new G();
        this.f = new G();
        f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f0.a = new CopyOnWriteArrayList();
        this.h = f0;
        this.i = false;
        this.j = false;
        this.c = a00;
        this.b = y0;
        super.setHasStableIds(true);
    }

    public n(J j0) {
        this(j0.getChildFragmentManager(), j0.getLifecycle());
    }

    public n(O o0) {
        this(o0.getSupportFragmentManager(), o0.getLifecycle());
    }

    public static void a(View view0, FrameLayout frameLayout0) {
        if(frameLayout0.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if(view0.getParent() == frameLayout0) {
            return;
        }
        if(frameLayout0.getChildCount() > 0) {
            frameLayout0.removeAllViews();
        }
        if(view0.getParent() != null) {
            ((ViewGroup)view0.getParent()).removeView(view0);
        }
        frameLayout0.addView(view0);
    }

    public final void b() {
        G g0;
        if(this.j && !this.c.isStateSaved()) {
            h h0 = new h();
            for(int v1 = 0; true; ++v1) {
                g0 = this.d;
                G g1 = this.f;
                if(v1 >= g0.size()) {
                    break;
                }
                long v2 = g0.keyAt(v1);
                if(!this.containsItem(v2)) {
                    h0.add(v2);
                    g1.remove(v2);
                }
            }
            if(!this.i) {
                this.j = false;
                for(int v = 0; v < g0.size(); ++v) {
                    long v3 = g0.keyAt(v);
                    if(!g1.containsKey(v3)) {
                        J j0 = (J)g0.get(v3);
                        if(j0 == null) {
                            h0.add(v3);
                        }
                        else {
                            View view0 = j0.getView();
                            if(view0 == null || view0.getParent() == null) {
                                h0.add(v3);
                            }
                        }
                    }
                }
            }
            for(Object object0: h0) {
                this.e(((long)(((Long)object0))));
            }
        }
    }

    public final Long c(int v) {
        Long long0 = null;
        for(int v1 = 0; true; ++v1) {
            G g0 = this.f;
            if(v1 >= g0.size()) {
                break;
            }
            if(((int)(((Integer)g0.valueAt(v1)))) == v) {
                if(long0 != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                long0 = g0.keyAt(v1);
                continue;
            }
        }
        return long0;
    }

    public boolean containsItem(long v) {
        return v >= 0L && v < ((long)this.getItemCount());
    }

    public abstract J createFragment(int arg1);

    public final void d(o o0) {
        J j0 = (J)this.d.get(o0.getItemId());
        if(j0 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout0 = (FrameLayout)o0.itemView;
        View view0 = j0.getView();
        if(!j0.isAdded() && view0 != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        A0 a00 = this.c;
        if(j0.isAdded() && view0 == null) {
            a00.registerFragmentLifecycleCallbacks(new b(this, j0, frameLayout0), false);
            return;
        }
        if(j0.isAdded() && view0.getParent() != null) {
            if(view0.getParent() != frameLayout0) {
                n.a(view0, frameLayout0);
            }
            return;
        }
        if(j0.isAdded()) {
            n.a(view0, frameLayout0);
            return;
        }
        if(!a00.isStateSaved()) {
            a00.registerFragmentLifecycleCallbacks(new b(this, j0, frameLayout0), false);
            f f0 = this.h;
            List list0 = f0.dispatchPreAdded(j0);
            try {
                j0.setMenuVisibility(false);
                a00.beginTransaction().add(j0, "f" + o0.getItemId()).setMaxLifecycle(j0, Lifecycle.State.STARTED).commitNow();
                this.g.b(false);
            }
            catch(Throwable throwable0) {
                f0.dispatchPostEvents(list0);
                throw throwable0;
            }
            f0.dispatchPostEvents(list0);
            return;
        }
        if(a00.isDestroyed()) {
            return;
        }
        a a0 = new a(this, o0);
        this.b.addObserver(a0);
    }

    public final void e(long v) {
        G g0 = this.d;
        J j0 = (J)g0.get(v);
        if(j0 == null) {
            return;
        }
        if(j0.getView() != null) {
            ViewParent viewParent0 = j0.getView().getParent();
            if(viewParent0 != null) {
                ((FrameLayout)viewParent0).removeAllViews();
            }
        }
        boolean z = this.containsItem(v);
        G g1 = this.e;
        if(!z) {
            g1.remove(v);
        }
        if(!j0.isAdded()) {
            g0.remove(v);
            return;
        }
        A0 a00 = this.c;
        if(a00.isStateSaved()) {
            this.j = true;
            return;
        }
        f f0 = this.h;
        if(j0.isAdded() && this.containsItem(v)) {
            List list0 = f0.dispatchPreSavedInstanceState(j0);
            Fragment.SavedState fragment$SavedState0 = a00.saveFragmentInstanceState(j0);
            f0.dispatchPostEvents(list0);
            g1.put(v, fragment$SavedState0);
        }
        List list1 = f0.dispatchPreRemoved(j0);
        try {
            a00.beginTransaction().remove(j0).commitNow();
            g0.remove(v);
        }
        catch(Throwable throwable0) {
            f0.dispatchPostEvents(list1);
            throw throwable0;
        }
        f0.dispatchPostEvents(list1);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public long getItemId(int v) [...] // Inlined contents

    @Override  // androidx.recyclerview.widget.Q0
    public void onAttachedToRecyclerView(RecyclerView recyclerView0) {
        l.checkArgument(this.g == null);
        j j0 = new j(this);
        this.g = j0;
        j0.d = j.a(recyclerView0);
        g g0 = new g(j0);
        j0.a = g0;
        j0.d.registerOnPageChangeCallback(g0);
        N1.h h0 = new N1.h(j0);
        j0.b = h0;
        this.registerAdapterDataObserver(h0);
        i i0 = new i(j0);
        j0.c = i0;
        this.b.addObserver(i0);
    }

    public final void onBindViewHolder(o o0, int v) {
        long v1 = o0.getItemId();
        int v2 = ((FrameLayout)o0.itemView).getId();
        Long long0 = this.c(v2);
        G g0 = this.f;
        if(long0 != null && ((long)long0) != v1) {
            this.e(((long)long0));
            g0.remove(((long)long0));
        }
        g0.put(v1, v2);
        G g1 = this.d;
        if(!g1.containsKey(((long)v))) {
            J j0 = this.createFragment(v);
            j0.setInitialSavedState(((Fragment.SavedState)this.e.get(((long)v))));
            g1.put(((long)v), j0);
        }
        if(((FrameLayout)o0.itemView).isAttachedToWindow()) {
            this.d(o0);
        }
        this.b();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((o)z10), v);
    }

    public final o onCreateViewHolder(ViewGroup viewGroup0, int v) {
        FrameLayout frameLayout0 = new FrameLayout(viewGroup0.getContext());
        frameLayout0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout0.setId(View.generateViewId());
        frameLayout0.setSaveEnabled(false);
        return new o(frameLayout0);  // 初始化器: Landroidx/recyclerview/widget/z1;-><init>(Landroid/view/View;)V
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onDetachedFromRecyclerView(RecyclerView recyclerView0) {
        j j0 = this.g;
        j0.getClass();
        j.a(recyclerView0).unregisterOnPageChangeCallback(j0.a);
        j0.f.unregisterAdapterDataObserver(j0.b);
        j0.f.b.removeObserver(j0.c);
        j0.d = null;
        this.g = null;
    }

    public final boolean onFailedToRecycleView(o o0) {
        return true;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public boolean onFailedToRecycleView(z1 z10) {
        return this.onFailedToRecycleView(((o)z10));
    }

    public final void onViewAttachedToWindow(o o0) {
        this.d(o0);
        this.b();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewAttachedToWindow(z1 z10) {
        this.onViewAttachedToWindow(((o)z10));
    }

    public final void onViewRecycled(o o0) {
        Long long0 = this.c(((FrameLayout)o0.itemView).getId());
        if(long0 != null) {
            this.e(((long)long0));
            this.f.remove(((long)long0));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onViewRecycled(z1 z10) {
        this.onViewRecycled(((o)z10));
    }

    public void registerFragmentTransactionCallback(m m0) {
        this.h.registerCallback(m0);
    }

    @Override  // N1.p
    public final void restoreState(Parcelable parcelable0) {
        G g0 = this.e;
        if(g0.isEmpty()) {
            G g1 = this.d;
            if(g1.isEmpty()) {
                if(((Bundle)parcelable0).getClassLoader() == null) {
                    ((Bundle)parcelable0).setClassLoader(this.getClass().getClassLoader());
                }
                for(Object object0: ((Bundle)parcelable0).keySet()) {
                    String s = (String)object0;
                    if(s.startsWith("f#") && s.length() > 2) {
                        g1.put(Long.parseLong(s.substring(2)), this.c.getFragment(((Bundle)parcelable0), s));
                    }
                    else {
                        if(!s.startsWith("s#") || s.length() <= 2) {
                            throw new IllegalArgumentException("Unexpected key in savedState: " + s);
                        }
                        long v = Long.parseLong(s.substring(2));
                        Fragment.SavedState fragment$SavedState0 = (Fragment.SavedState)((Bundle)parcelable0).getParcelable(s);
                        if(this.containsItem(v)) {
                            g0.put(v, fragment$SavedState0);
                        }
                    }
                }
                if(!g1.isEmpty()) {
                    this.j = true;
                    this.i = true;
                    this.b();
                    Handler handler0 = new Handler(Looper.getMainLooper());
                    c c0 = new c(this);
                    d d0 = new d(handler0, c0);
                    this.b.addObserver(d0);
                    handler0.postDelayed(c0, 10000L);
                }
                return;
            }
        }
        throw new IllegalStateException("Expected the adapter to be \'fresh\' while restoring state.");
    }

    @Override  // N1.p
    public final Parcelable saveState() {
        G g0 = this.d;
        G g1 = this.e;
        Parcelable parcelable0 = new Bundle(g1.size() + g0.size());
        for(int v1 = 0; v1 < g0.size(); ++v1) {
            long v2 = g0.keyAt(v1);
            J j0 = (J)g0.get(v2);
            if(j0 != null && j0.isAdded()) {
                this.c.putFragment(((Bundle)parcelable0), e.m(v2, "f#"), j0);
            }
        }
        for(int v = 0; v < g1.size(); ++v) {
            long v3 = g1.keyAt(v);
            if(this.containsItem(v3)) {
                ((Bundle)parcelable0).putParcelable(e.m(v3, "s#"), ((Parcelable)g1.get(v3)));
            }
        }
        return parcelable0;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public void unregisterFragmentTransactionCallback(m m0) {
        this.h.unregisterCallback(m0);
    }
}

