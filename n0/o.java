package n0;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import j0.g;

public final class o extends p {
    public o() {
        super();
    }

    @Override  // n0.f
    public void addToSolver(g g0, boolean z) {
        super.addToSolver(g0, z);
        if(this.mWidgetsCount > 0) {
            f f0 = this.mWidgets[0];
            f0.resetAllConstraints();
            f0.connect(ConstraintAnchor.Type.LEFT, this, ConstraintAnchor.Type.LEFT);
            f0.connect(ConstraintAnchor.Type.RIGHT, this, ConstraintAnchor.Type.RIGHT);
            f0.connect(ConstraintAnchor.Type.TOP, this, ConstraintAnchor.Type.TOP);
            f0.connect(ConstraintAnchor.Type.BOTTOM, this, ConstraintAnchor.Type.BOTTOM);
        }
    }

    @Override  // n0.p
    public void measure(int v, int v1, int v2, int v3) {
        int v4 = this.getPaddingLeft() + this.getPaddingRight();
        int v5 = this.getPaddingTop() + this.getPaddingBottom();
        boolean z = false;
        if(this.mWidgetsCount > 0) {
            v4 += this.mWidgets[0].getWidth();
            v5 += this.mWidgets[0].getHeight();
        }
        int v6 = Math.max(this.getMinWidth(), v4);
        int v7 = Math.max(this.getMinHeight(), v5);
        switch(v) {
            case 0x80000000: {
                v1 = Math.min(v6, v1);
                break;
            }
            case 0: {
                v1 = v6;
                break;
            }
            case 0x40000000: {
                break;
            }
            default: {
                v1 = 0;
            }
        }
        switch(v2) {
            case 0x80000000: {
                v3 = Math.min(v7, v3);
                break;
            }
            case 0: {
                v3 = v7;
                break;
            }
            case 0x40000000: {
                break;
            }
            default: {
                v3 = 0;
            }
        }
        this.setMeasure(v1, v3);
        this.setWidth(v1);
        this.setHeight(v3);
        if(this.mWidgetsCount > 0) {
            z = true;
        }
        this.Z = z;
    }
}

