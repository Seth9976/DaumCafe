package androidx.constraintlayout.core.widgets.analyzer;

import n0.k;

public final class l extends v {
    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void applyToWidget() {
        if(((k)this.a).getOrientation() == 1) {
            this.a.setX(this.start.value);
            return;
        }
        this.a.setY(this.start.value);
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void c() {
        k k0 = (k)this.a;
        int v = k0.getRelativeBegin();
        int v1 = k0.getRelativeEnd();
        if(k0.getOrientation() == 1) {
            if(v != -1) {
                this.start.g.add(this.a.mParent.mHorizontalRun.start);
                this.a.mParent.mHorizontalRun.start.f.add(this.start);
                this.start.c = v;
            }
            else if(v1 == -1) {
                this.start.delegateToWidgetRun = true;
                this.start.g.add(this.a.mParent.mHorizontalRun.end);
                this.a.mParent.mHorizontalRun.end.f.add(this.start);
            }
            else {
                this.start.g.add(this.a.mParent.mHorizontalRun.end);
                this.a.mParent.mHorizontalRun.end.f.add(this.start);
                this.start.c = -v1;
            }
            this.j(this.a.mHorizontalRun.start);
            this.j(this.a.mHorizontalRun.end);
            return;
        }
        if(v != -1) {
            this.start.g.add(this.a.mParent.mVerticalRun.start);
            this.a.mParent.mVerticalRun.start.f.add(this.start);
            this.start.c = v;
        }
        else if(v1 == -1) {
            this.start.delegateToWidgetRun = true;
            this.start.g.add(this.a.mParent.mVerticalRun.end);
            this.a.mParent.mVerticalRun.end.f.add(this.start);
        }
        else {
            this.start.g.add(this.a.mParent.mVerticalRun.end);
            this.a.mParent.mVerticalRun.end.f.add(this.start);
            this.start.c = -v1;
        }
        this.j(this.a.mVerticalRun.start);
        this.j(this.a.mVerticalRun.end);
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void d() {
        this.start.clear();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final boolean h() {
        return false;
    }

    public final void j(h h0) {
        this.start.f.add(h0);
        h0.g.add(this.start);
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void update(f f0) {
        h h0 = this.start;
        if(!h0.readyToSolve) {
            return;
        }
        if(h0.resolved) {
            return;
        }
        float f1 = (float)((h)h0.g.get(0)).value;
        this.start.resolve(((int)(((k)this.a).getRelativePercent() * f1 + 0.5f)));
    }
}

