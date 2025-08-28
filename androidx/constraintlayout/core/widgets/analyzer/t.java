package androidx.constraintlayout.core.widgets.analyzer;

import B.e;
import j0.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import n0.b;
import n0.f;

public final class t {
    public final ArrayList a;
    public final int b;
    public boolean c;
    public int d;
    public ArrayList e;
    public int f;
    public static int g;

    public t(int v) {
        super();
        this.a = new ArrayList();
        this.c = false;
        this.e = null;
        this.f = -1;
        int v1 = t.g;
        t.g = v1 + 1;
        this.b = v1;
        this.d = v;
    }

    public boolean add(f f0) {
        ArrayList arrayList0 = this.a;
        if(arrayList0.contains(f0)) {
            return false;
        }
        arrayList0.add(f0);
        return true;
    }

    public void apply() {
        if(this.e == null) {
            return;
        }
        if(!this.c) {
            return;
        }
        for(int v = 0; v < this.e.size(); ++v) {
            ((s)this.e.get(v)).apply();
        }
    }

    public void cleanup(ArrayList arrayList0) {
        int v = this.a.size();
        if(this.f != -1 && v > 0) {
            for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                t t0 = (t)arrayList0.get(v1);
                if(this.f == t0.b) {
                    this.moveTo(this.d, t0);
                }
            }
        }
        if(v == 0) {
            arrayList0.remove(this);
        }
    }

    public void clear() {
        this.a.clear();
    }

    public int getId() {
        return this.b;
    }

    public int getOrientation() {
        return this.d;
    }

    public boolean intersectWith(t t0) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.a;
            if(v >= arrayList0.size()) {
                break;
            }
            f f0 = (f)arrayList0.get(v);
            if(t0.a.contains(f0)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAuthoritative() {
        return this.c;
    }

    public int measureWrap(g g0, int v) {
        int v4;
        int v3;
        ArrayList arrayList0 = this.a;
        if(arrayList0.size() == 0) {
            return 0;
        }
        n0.g g1 = (n0.g)((f)arrayList0.get(0)).getParent();
        g0.reset();
        g1.addToSolver(g0, false);
        for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
            ((f)arrayList0.get(v2)).addToSolver(g0, false);
        }
        if(v == 0 && g1.mHorizontalChainsSize > 0) {
            b.applyChainConstraints(g1, g0, arrayList0, 0);
        }
        if(v == 1 && g1.mVerticalChainsSize > 0) {
            b.applyChainConstraints(g1, g0, arrayList0, 1);
        }
        try {
            g0.minimize();
        }
        catch(Exception exception0) {
            System.err.println(exception0.toString() + "\n" + Arrays.toString(exception0.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.e = new ArrayList();
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            f f0 = (f)arrayList0.get(v1);
            s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
            s0.a = new WeakReference(f0);
            s0.b = g0.getObjectVariableValue(f0.mLeft);
            s0.c = g0.getObjectVariableValue(f0.mTop);
            s0.d = g0.getObjectVariableValue(f0.mRight);
            s0.e = g0.getObjectVariableValue(f0.mBottom);
            s0.f = g0.getObjectVariableValue(f0.mBaseline);
            s0.g = v;
            this.e.add(s0);
        }
        if(v == 0) {
            v3 = g0.getObjectVariableValue(g1.mLeft);
            v4 = g0.getObjectVariableValue(g1.mRight);
            g0.reset();
            return v4 - v3;
        }
        v3 = g0.getObjectVariableValue(g1.mTop);
        v4 = g0.getObjectVariableValue(g1.mBottom);
        g0.reset();
        return v4 - v3;
    }

    public void moveTo(int v, t t0) {
        for(Object object0: this.a) {
            f f0 = (f)object0;
            t0.add(f0);
            if(v == 0) {
                f0.horizontalGroup = t0.getId();
            }
            else {
                f0.verticalGroup = t0.getId();
            }
        }
        this.f = t0.b;
    }

    public void setAuthoritative(boolean z) {
        this.c = z;
    }

    public void setOrientation(int v) {
        this.d = v;
    }

    public int size() {
        return this.a.size();
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = this.d;
        if(v == 0) {
            s = "Horizontal";
        }
        else {
            switch(v) {
                case 1: {
                    s = "Vertical";
                    break;
                }
                case 2: {
                    s = "Both";
                    break;
                }
                default: {
                    s = "Unknown";
                }
            }
        }
        stringBuilder0.append(s);
        stringBuilder0.append(" [");
        String s1 = e.l(this.b, "] <", stringBuilder0);
        for(Object object0: this.a) {
            StringBuilder stringBuilder1 = e.x(s1, " ");
            stringBuilder1.append(((f)object0).getDebugName());
            s1 = stringBuilder1.toString();
        }
        return s1 + " >";
    }
}

