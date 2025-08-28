package androidx.constraintlayout.core.widgets.analyzer;

public class i extends h {
    public int wrapValue;

    public i(v v0) {
        super(v0);
        if(v0 instanceof o) {
            this.b = DependencyNode.Type.HORIZONTAL_DIMENSION;
            return;
        }
        this.b = DependencyNode.Type.VERTICAL_DIMENSION;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.h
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
}

