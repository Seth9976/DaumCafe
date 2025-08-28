package n0;

import androidx.constraintlayout.core.SolverVariable.Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.analyzer.k;
import androidx.constraintlayout.core.widgets.analyzer.t;
import j0.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public final class d {
    public HashSet a;
    public int b;
    public boolean c;
    public int d;
    public n e;
    public int mMargin;
    public final f mOwner;
    public d mTarget;
    public final ConstraintAnchor.Type mType;

    public d(f f0, ConstraintAnchor.Type constraintAnchor$Type0) {
        super();
        this.a = null;
        this.mMargin = 0;
        this.d = 0x80000000;
        this.mOwner = f0;
        this.mType = constraintAnchor$Type0;
    }

    public final boolean a(f f0, HashSet hashSet0) {
        if(hashSet0.contains(f0)) {
            return false;
        }
        hashSet0.add(f0);
        if(f0 == this.getOwner()) {
            return true;
        }
        ArrayList arrayList0 = f0.getAnchors();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            d d0 = (d)arrayList0.get(v1);
            if(d0.isSimilarDimensionConnection(this) && d0.isConnected() && this.a(d0.getTarget().getOwner(), hashSet0)) {
                return true;
            }
        }
        return false;
    }

    public boolean connect(d d0, int v) {
        return this.connect(d0, v, 0x80000000, false);
    }

    public boolean connect(d d0, int v, int v1, boolean z) {
        if(d0 == null) {
            this.reset();
            return true;
        }
        if(!z && !this.isValidConnection(d0)) {
            return false;
        }
        this.mTarget = d0;
        if(d0.a == null) {
            d0.a = new HashSet();
        }
        HashSet hashSet0 = this.mTarget.a;
        if(hashSet0 != null) {
            hashSet0.add(this);
        }
        this.mMargin = v;
        this.d = v1;
        return true;
    }

    public void copyFrom(d d0, HashMap hashMap0) {
        d d1 = this.mTarget;
        if(d1 != null) {
            HashSet hashSet0 = d1.a;
            if(hashSet0 != null) {
                hashSet0.remove(this);
            }
        }
        d d2 = d0.mTarget;
        this.mTarget = d2 == null ? null : ((f)hashMap0.get(d0.mTarget.mOwner)).getAnchor(d2.getType());
        d d3 = this.mTarget;
        if(d3 != null) {
            if(d3.a == null) {
                d3.a = new HashSet();
            }
            this.mTarget.a.add(this);
        }
        this.mMargin = d0.mMargin;
        this.d = d0.d;
    }

    public void findDependents(int v, ArrayList arrayList0, t t0) {
        HashSet hashSet0 = this.a;
        if(hashSet0 != null) {
            for(Object object0: hashSet0) {
                k.findDependents(((d)object0).mOwner, v, arrayList0, t0);
            }
        }
    }

    public HashSet getDependents() {
        return this.a;
    }

    public int getFinalValue() {
        return this.c ? this.b : 0;
    }

    public int getMargin() {
        if(this.mOwner.getVisibility() == 8) {
            return 0;
        }
        return this.d == 0x80000000 || (this.mTarget == null || this.mTarget.mOwner.getVisibility() != 8) ? this.mMargin : this.d;
    }

    public final d getOpposite() {
        switch(this.mType.ordinal()) {
            case 1: {
                return this.mOwner.mRight;
            }
            case 2: {
                return this.mOwner.mBottom;
            }
            case 3: {
                return this.mOwner.mLeft;
            }
            case 4: {
                return this.mOwner.mTop;
            }
            case 0: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                return null;
            }
            default: {
                throw new AssertionError(this.mType.name());
            }
        }
    }

    public f getOwner() {
        return this.mOwner;
    }

    public n getSolverVariable() {
        return this.e;
    }

    public d getTarget() {
        return this.mTarget;
    }

    public ConstraintAnchor.Type getType() {
        return this.mType;
    }

    public boolean hasCenteredDependents() {
        HashSet hashSet0 = this.a;
        if(hashSet0 == null) {
            return false;
        }
        for(Object object0: hashSet0) {
            if(((d)object0).getOpposite().isConnected()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public boolean hasDependents() {
        return this.a == null ? false : this.a.size() > 0;
    }

    public boolean hasFinalValue() {
        return this.c;
    }

    public boolean isConnected() {
        return this.mTarget != null;
    }

    public boolean isConnectionAllowed(f f0) {
        if(this.a(f0, new HashSet())) {
            return false;
        }
        f f1 = this.getOwner().getParent();
        return f1 == f0 ? true : f0.getParent() == f1;
    }

    public boolean isConnectionAllowed(f f0, d d0) {
        return this.isConnectionAllowed(f0);
    }

    public boolean isSideAnchor() {
        switch(this.mType.ordinal()) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                return true;
            }
            case 0: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                return false;
            }
            default: {
                throw new AssertionError(this.mType.name());
            }
        }
    }

    public boolean isSimilarDimensionConnection(d d0) {
        ConstraintAnchor.Type constraintAnchor$Type0 = d0.getType();
        ConstraintAnchor.Type constraintAnchor$Type1 = this.mType;
        if(constraintAnchor$Type0 == constraintAnchor$Type1) {
            return true;
        }
        switch(constraintAnchor$Type1.ordinal()) {
            case 0: {
                return false;
            }
            case 6: {
                return constraintAnchor$Type0 != ConstraintAnchor.Type.BASELINE;
            }
            case 1: 
            case 3: 
            case 7: {
                return constraintAnchor$Type0 == ConstraintAnchor.Type.LEFT || constraintAnchor$Type0 == ConstraintAnchor.Type.RIGHT || constraintAnchor$Type0 == ConstraintAnchor.Type.CENTER_X;
            }
            case 2: 
            case 4: 
            case 5: 
            case 8: {
                return constraintAnchor$Type0 == ConstraintAnchor.Type.TOP || constraintAnchor$Type0 == ConstraintAnchor.Type.BOTTOM || constraintAnchor$Type0 == ConstraintAnchor.Type.CENTER_Y || constraintAnchor$Type0 == ConstraintAnchor.Type.BASELINE;
            }
            default: {
                throw new AssertionError(this.mType.name());
            }
        }
    }

    public boolean isValidConnection(d d0) {
        if(d0 == null) {
            return false;
        }
        ConstraintAnchor.Type constraintAnchor$Type0 = d0.getType();
        ConstraintAnchor.Type constraintAnchor$Type1 = this.mType;
        if(constraintAnchor$Type0 == constraintAnchor$Type1) {
            return constraintAnchor$Type1 != ConstraintAnchor.Type.BASELINE || d0.getOwner().hasBaseline() && this.getOwner().hasBaseline();
        }
        switch(constraintAnchor$Type1.ordinal()) {
            case 1: 
            case 3: {
                boolean z = constraintAnchor$Type0 == ConstraintAnchor.Type.LEFT || constraintAnchor$Type0 == ConstraintAnchor.Type.RIGHT;
                return d0.getOwner() instanceof n0.k ? z || constraintAnchor$Type0 == ConstraintAnchor.Type.CENTER_X : z;
            }
            case 2: 
            case 4: {
                boolean z1 = constraintAnchor$Type0 == ConstraintAnchor.Type.TOP || constraintAnchor$Type0 == ConstraintAnchor.Type.BOTTOM;
                return d0.getOwner() instanceof n0.k ? z1 || constraintAnchor$Type0 == ConstraintAnchor.Type.CENTER_Y : z1;
            }
            case 5: {
                return constraintAnchor$Type0 != ConstraintAnchor.Type.LEFT && constraintAnchor$Type0 != ConstraintAnchor.Type.RIGHT;
            }
            case 6: {
                return constraintAnchor$Type0 != ConstraintAnchor.Type.BASELINE && constraintAnchor$Type0 != ConstraintAnchor.Type.CENTER_X && constraintAnchor$Type0 != ConstraintAnchor.Type.CENTER_Y;
            }
            case 0: 
            case 7: 
            case 8: {
                return false;
            }
            default: {
                throw new AssertionError(this.mType.name());
            }
        }
    }

    public boolean isVerticalAnchor() {
        switch(this.mType.ordinal()) {
            case 1: 
            case 3: 
            case 6: 
            case 7: {
                return false;
            }
            case 0: 
            case 2: 
            case 4: 
            case 5: 
            case 8: {
                return true;
            }
            default: {
                throw new AssertionError(this.mType.name());
            }
        }
    }

    public void reset() {
        d d0 = this.mTarget;
        if(d0 != null) {
            HashSet hashSet0 = d0.a;
            if(hashSet0 != null) {
                hashSet0.remove(this);
                if(this.mTarget.a.size() == 0) {
                    this.mTarget.a = null;
                }
            }
        }
        this.a = null;
        this.mTarget = null;
        this.mMargin = 0;
        this.d = 0x80000000;
        this.c = false;
        this.b = 0;
    }

    public void resetFinalResolution() {
        this.c = false;
        this.b = 0;
    }

    public void resetSolverVariable(j0.d d0) {
        n n0 = this.e;
        if(n0 == null) {
            this.e = new n(SolverVariable.Type.UNRESTRICTED, null);
            return;
        }
        n0.reset();
    }

    public void setFinalValue(int v) {
        this.b = v;
        this.c = true;
    }

    public void setGoneMargin(int v) {
        if(this.isConnected()) {
            this.d = v;
        }
    }

    public void setMargin(int v) {
        if(this.isConnected()) {
            this.mMargin = v;
        }
    }

    @Override
    public String toString() {
        return this.mOwner.getDebugName() + ":" + this.mType.toString();
    }
}

