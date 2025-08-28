package androidx.constraintlayout.core.widgets.analyzer;

import B.e;
import java.util.ArrayList;

public class h implements f {
    public final v a;
    public DependencyNode.Type b;
    public int c;
    public int d;
    public boolean delegateToWidgetRun;
    public i e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean readyToSolve;
    public boolean resolved;
    public f updateDelegate;
    public int value;

    public h(v v0) {
        super();
        this.updateDelegate = null;
        this.delegateToWidgetRun = false;
        this.readyToSolve = false;
        this.b = DependencyNode.Type.UNKNOWN;
        this.d = 1;
        this.e = null;
        this.resolved = false;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.a = v0;
    }

    public void addDependency(f f0) {
        this.f.add(f0);
        if(this.resolved) {
            f0.update(f0);
        }
    }

    public void clear() {
        this.g.clear();
        this.f.clear();
        this.resolved = false;
        this.value = 0;
        this.readyToSolve = false;
        this.delegateToWidgetRun = false;
    }

    public String name() {
        String s = this.a.a.getDebugName();
        StringBuilder stringBuilder0 = e.x((this.b == DependencyNode.Type.LEFT || this.b == DependencyNode.Type.RIGHT ? s + "_HORIZONTAL" : s + "_VERTICAL"), ":");
        stringBuilder0.append(this.b.name());
        return stringBuilder0.toString();
    }

    public void resolve(int v) {
        if(this.resolved) {
            return;
        }
        this.resolved = true;
        this.value = v;
        for(Object object0: this.f) {
            ((f)object0).update(((f)object0));
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.a.a.getDebugName());
        stringBuilder0.append(":");
        stringBuilder0.append(this.b);
        stringBuilder0.append("(");
        Integer integer0 = this.resolved ? this.value : "unresolved";
        stringBuilder0.append(integer0);
        stringBuilder0.append(") <t=");
        stringBuilder0.append(this.g.size());
        stringBuilder0.append(":d=");
        stringBuilder0.append(this.f.size());
        stringBuilder0.append(">");
        return stringBuilder0.toString();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.f
    public void update(f f0) {
        ArrayList arrayList0 = this.g;
        for(Object object0: arrayList0) {
            if(!((h)object0).resolved) {
                return;
            }
            if(false) {
                break;
            }
        }
        this.readyToSolve = true;
        f f1 = this.updateDelegate;
        if(f1 != null) {
            f1.update(this);
        }
        if(this.delegateToWidgetRun) {
            this.a.update(this);
            return;
        }
        h h0 = null;
        int v = 0;
        for(Object object1: arrayList0) {
            h h1 = (h)object1;
            if(!(h1 instanceof i)) {
                ++v;
                h0 = h1;
            }
        }
        if(h0 != null && v == 1 && h0.resolved) {
            i i0 = this.e;
            if(i0 != null) {
                if(i0.resolved) {
                    this.c = this.d * i0.value;
                    goto label_31;
                }
                return;
            }
        label_31:
            this.resolve(h0.value + this.c);
        }
        f f2 = this.updateDelegate;
        if(f2 != null) {
            f2.update(this);
        }
    }
}

