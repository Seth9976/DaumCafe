package n0;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import j0.g;
import j0.n;
import java.util.ArrayList;
import java.util.HashMap;

public final class k extends f {
    public static final int HORIZONTAL = 0;
    public static final int RELATIVE_BEGIN = 1;
    public static final int RELATIVE_END = 2;
    public static final int RELATIVE_PERCENT = 0;
    public static final int RELATIVE_UNKNOWN = -1;
    public float T;
    public int U;
    public int V;
    public static final int VERTICAL = 1;
    public d W;
    public int X;
    public int Y;
    public boolean Z;

    public k() {
        super();
        this.T = -1.0f;
        this.U = -1;
        this.V = -1;
        this.W = this.mTop;
        this.X = 0;
        this.Y = 0;
        this.t.clear();
        this.t.add(this.W);
        for(int v = 0; v < this.mListAnchors.length; ++v) {
            this.mListAnchors[v] = this.W;
        }
    }

    @Override  // n0.f
    public void addToSolver(g g0, boolean z) {
        n0.g g1 = (n0.g)this.getParent();
        if(g1 == null) {
            return;
        }
        d d0 = g1.getAnchor(ConstraintAnchor.Type.LEFT);
        d d1 = g1.getAnchor(ConstraintAnchor.Type.RIGHT);
        int v = 1;
        int v1 = this.mParent == null || this.mParent.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1;
        if(this.X == 0) {
            d0 = g1.getAnchor(ConstraintAnchor.Type.TOP);
            d1 = g1.getAnchor(ConstraintAnchor.Type.BOTTOM);
            if(this.mParent == null || this.mParent.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                v = 0;
            }
            v1 = v;
        }
        if(this.Z && this.W.hasFinalValue()) {
            n n0 = g0.createObjectVariable(this.W);
            g0.addEquality(n0, this.W.getFinalValue());
            if(this.U == -1) {
                if(this.V != -1 && v1 != 0) {
                    n n1 = g0.createObjectVariable(d1);
                    g0.addGreaterThan(n0, g0.createObjectVariable(d0), 0, 5);
                    g0.addGreaterThan(n1, n0, 0, 5);
                }
            }
            else if(v1 != 0) {
                g0.addGreaterThan(g0.createObjectVariable(d1), n0, 0, 5);
            }
            this.Z = false;
            return;
        }
        if(this.U != -1) {
            n n2 = g0.createObjectVariable(this.W);
            g0.addEquality(n2, g0.createObjectVariable(d0), this.U, 8);
            if(v1 != 0) {
                g0.addGreaterThan(g0.createObjectVariable(d1), n2, 0, 5);
            }
        }
        else if(this.V != -1) {
            n n3 = g0.createObjectVariable(this.W);
            n n4 = g0.createObjectVariable(d1);
            g0.addEquality(n3, n4, -this.V, 8);
            if(v1 != 0) {
                g0.addGreaterThan(n3, g0.createObjectVariable(d0), 0, 5);
                g0.addGreaterThan(n4, n3, 0, 5);
            }
        }
        else if(this.T != -1.0f) {
            g0.addConstraint(g.createRowDimensionPercent(g0, g0.createObjectVariable(this.W), g0.createObjectVariable(d1), this.T));
        }
    }

    @Override  // n0.f
    public boolean allowedInBarrier() {
        return true;
    }

    @Override  // n0.f
    public void copy(f f0, HashMap hashMap0) {
        super.copy(f0, hashMap0);
        this.T = ((k)f0).T;
        this.U = ((k)f0).U;
        this.V = ((k)f0).V;
        this.setOrientation(((k)f0).X);
    }

    public void cyclePosition() {
        if(this.U != -1) {
            float f = ((float)this.getX()) / ((float)this.getParent().getWidth());
            if(this.X == 0) {
                f = ((float)this.getY()) / ((float)this.getParent().getHeight());
            }
            this.setGuidePercent(f);
            return;
        }
        if(this.T != -1.0f) {
            int v = this.getParent().getWidth() - this.getX();
            if(this.X == 0) {
                v = this.getParent().getHeight() - this.getY();
            }
            this.setGuideEnd(v);
            return;
        }
        if(this.V != -1) {
            int v1 = this.getX();
            if(this.X == 0) {
                v1 = this.getY();
            }
            this.setGuideBegin(v1);
        }
    }

    public d getAnchor() {
        return this.W;
    }

    @Override  // n0.f
    public d getAnchor(ConstraintAnchor.Type constraintAnchor$Type0) {
        switch(j.a[constraintAnchor$Type0.ordinal()]) {
            case 1: 
            case 2: {
                return this.X == 1 ? this.W : null;
            }
            case 3: 
            case 4: {
                return this.X == 0 ? this.W : null;
            }
            default: {
                return null;
            }
        }
    }

    public int getMinimumPosition() {
        return this.Y;
    }

    public int getOrientation() {
        return this.X;
    }

    public int getRelativeBegin() {
        return this.U;
    }

    public int getRelativeBehaviour() {
        if(this.T != -1.0f) {
            return 0;
        }
        if(this.U != -1) {
            return 1;
        }
        return this.V == -1 ? -1 : 2;
    }

    public int getRelativeEnd() {
        return this.V;
    }

    public float getRelativePercent() {
        return this.T;
    }

    @Override  // n0.f
    public String getType() {
        return "Guideline";
    }

    public boolean isPercent() {
        return this.T != -1.0f && this.U == -1 && this.V == -1;
    }

    @Override  // n0.f
    public boolean isResolvedHorizontally() {
        return this.Z;
    }

    @Override  // n0.f
    public boolean isResolvedVertically() {
        return this.Z;
    }

    public void setFinalValue(int v) {
        this.W.setFinalValue(v);
        this.Z = true;
    }

    public void setGuideBegin(int v) {
        if(v > -1) {
            this.T = -1.0f;
            this.U = v;
            this.V = -1;
        }
    }

    public void setGuideEnd(int v) {
        if(v > -1) {
            this.T = -1.0f;
            this.U = -1;
            this.V = v;
        }
    }

    public void setGuidePercent(float f) {
        if(f > -1.0f) {
            this.T = f;
            this.U = -1;
            this.V = -1;
        }
    }

    public void setGuidePercent(int v) {
        this.setGuidePercent(((float)v) / 100.0f);
    }

    public void setMinimumPosition(int v) {
        this.Y = v;
    }

    public void setOrientation(int v) {
        if(this.X == v) {
            return;
        }
        this.X = v;
        ArrayList arrayList0 = this.t;
        arrayList0.clear();
        this.W = this.X == 1 ? this.mLeft : this.mTop;
        arrayList0.add(this.W);
        for(int v1 = 0; v1 < this.mListAnchors.length; ++v1) {
            this.mListAnchors[v1] = this.W;
        }
    }

    @Override  // n0.f
    public void updateFromSolver(g g0, boolean z) {
        if(this.getParent() == null) {
            return;
        }
        int v = g0.getObjectVariableValue(this.W);
        if(this.X == 1) {
            this.setX(v);
            this.setY(0);
            this.setHeight(this.getParent().getHeight());
            this.setWidth(0);
            return;
        }
        this.setX(0);
        this.setY(v);
        this.setWidth(this.getParent().getWidth());
        this.setHeight(0);
    }
}

