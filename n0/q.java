package n0;

import j0.d;
import java.util.ArrayList;

public class q extends f {
    public ArrayList mChildren;

    public q() {
        super();
        this.mChildren = new ArrayList();
    }

    public q(int v, int v1) {
        super(v, v1);
        this.mChildren = new ArrayList();
    }

    public q(int v, int v1, int v2, int v3) {
        super(v, v1, v2, v3);
        this.mChildren = new ArrayList();
    }

    public void add(f f0) {
        this.mChildren.add(f0);
        if(f0.getParent() != null) {
            ((q)f0.getParent()).remove(f0);
        }
        f0.setParent(this);
    }

    public void add(f[] arr_f) {
        for(int v = 0; v < arr_f.length; ++v) {
            this.add(arr_f[v]);
        }
    }

    public ArrayList getChildren() {
        return this.mChildren;
    }

    public g getRootConstraintContainer() {
        f f0 = this.getParent();
        g g0 = this instanceof g ? ((g)this) : null;
        while(f0 != null) {
            f f1 = f0.getParent();
            if(f0 instanceof g) {
                g0 = (g)f0;
            }
            f0 = f1;
        }
        return g0;
    }

    public void layout() {
        ArrayList arrayList0 = this.mChildren;
        if(arrayList0 == null) {
            return;
        }
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)this.mChildren.get(v1);
            if(f0 instanceof q) {
                ((q)f0).layout();
            }
        }
    }

    public void remove(f f0) {
        this.mChildren.remove(f0);
        f0.reset();
    }

    public void removeAllChildren() {
        this.mChildren.clear();
    }

    @Override  // n0.f
    public void reset() {
        this.mChildren.clear();
        super.reset();
    }

    @Override  // n0.f
    public void resetSolverVariables(d d0) {
        super.resetSolverVariables(d0);
        int v = this.mChildren.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((f)this.mChildren.get(v1)).resetSolverVariables(d0);
        }
    }

    @Override  // n0.f
    public void setOffset(int v, int v1) {
        super.setOffset(v, v1);
        int v2 = this.mChildren.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            ((f)this.mChildren.get(v3)).setOffset(this.y + this.A, this.z + this.B);
        }
    }
}

