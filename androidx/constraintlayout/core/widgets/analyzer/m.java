package androidx.constraintlayout.core.widgets.analyzer;

import n0.a;
import n0.f;

public final class m extends v {
    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void applyToWidget() {
        f f0 = this.a;
        if(f0 instanceof a) {
            switch(((a)f0).getBarrierType()) {
                case 0: 
                case 1: {
                    this.a.setX(this.start.value);
                    break;
                }
                default: {
                    this.a.setY(this.start.value);
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void c() {
        f f0 = this.a;
        if(f0 instanceof a) {
            this.start.delegateToWidgetRun = true;
            int v = ((a)f0).getBarrierType();
            boolean z = ((a)f0).getAllowsGoneWidget();
            int v1 = 0;
            switch(v) {
                case 0: {
                    this.start.b = DependencyNode.Type.LEFT;
                    while(v1 < ((a)f0).mWidgetsCount) {
                        f f4 = ((a)f0).mWidgets[v1];
                        if(z || f4.getVisibility() != 8) {
                            h h3 = f4.mHorizontalRun.start;
                            h3.f.add(this.start);
                            this.start.g.add(h3);
                        }
                        ++v1;
                    }
                    this.j(this.a.mHorizontalRun.start);
                    this.j(this.a.mHorizontalRun.end);
                    break;
                }
                case 1: {
                    this.start.b = DependencyNode.Type.RIGHT;
                    while(v1 < ((a)f0).mWidgetsCount) {
                        f f1 = ((a)f0).mWidgets[v1];
                        if(z || f1.getVisibility() != 8) {
                            h h0 = f1.mHorizontalRun.end;
                            h0.f.add(this.start);
                            this.start.g.add(h0);
                        }
                        ++v1;
                    }
                    this.j(this.a.mHorizontalRun.start);
                    this.j(this.a.mHorizontalRun.end);
                    return;
                }
                case 2: {
                    this.start.b = DependencyNode.Type.TOP;
                    while(v1 < ((a)f0).mWidgetsCount) {
                        f f2 = ((a)f0).mWidgets[v1];
                        if(z || f2.getVisibility() != 8) {
                            h h1 = f2.mVerticalRun.start;
                            h1.f.add(this.start);
                            this.start.g.add(h1);
                        }
                        ++v1;
                    }
                    this.j(this.a.mVerticalRun.start);
                    this.j(this.a.mVerticalRun.end);
                    return;
                }
                case 3: {
                    this.start.b = DependencyNode.Type.BOTTOM;
                    while(v1 < ((a)f0).mWidgetsCount) {
                        f f3 = ((a)f0).mWidgets[v1];
                        if(z || f3.getVisibility() != 8) {
                            h h2 = f3.mVerticalRun.end;
                            h2.f.add(this.start);
                            this.start.g.add(h2);
                        }
                        ++v1;
                    }
                    this.j(this.a.mVerticalRun.start);
                    this.j(this.a.mVerticalRun.end);
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void d() {
        this.b = null;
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
    public void update(androidx.constraintlayout.core.widgets.analyzer.f f0) {
        a a0 = (a)this.a;
        int v = a0.getBarrierType();
        int v1 = 0;
        int v2 = -1;
        for(Object object0: this.start.g) {
            int v3 = ((h)object0).value;
            if(v2 == -1 || v3 < v2) {
                v2 = v3;
            }
            if(v1 < v3) {
                v1 = v3;
            }
        }
        if(v != 0 && v != 2) {
            this.start.resolve(a0.getMargin() + v1);
            return;
        }
        this.start.resolve(a0.getMargin() + v2);
    }
}

