package j0;

import androidx.constraintlayout.core.SolverVariable.Type;
import java.util.Arrays;

public final class n implements Comparable {
    public static final int STRENGTH_BARRIER = 6;
    public static final int STRENGTH_CENTERING = 7;
    public static final int STRENGTH_EQUALITY = 5;
    public static final int STRENGTH_FIXED = 8;
    public static final int STRENGTH_HIGH = 3;
    public static final int STRENGTH_HIGHEST = 4;
    public static final int STRENGTH_LOW = 1;
    public static final int STRENGTH_MEDIUM = 2;
    public static final int STRENGTH_NONE;
    public String b;
    public int c;
    public float computedValue;
    public final float[] d;
    public final float[] e;
    public SolverVariable.Type f;
    public c[] g;
    public int h;
    public boolean i;
    public int id;
    public boolean inGoal;
    public boolean isFinalValue;
    public int j;
    public float k;
    public int strength;
    public int usageInRowCount;

    public n(SolverVariable.Type solverVariable$Type0, String s) {
        super();
        this.id = -1;
        this.c = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.d = new float[9];
        this.e = new float[9];
        this.g = new c[16];
        this.h = 0;
        this.usageInRowCount = 0;
        this.i = false;
        this.j = -1;
        this.k = 0.0f;
        this.f = solverVariable$Type0;
    }

    public n(String s, SolverVariable.Type solverVariable$Type0) {
        super();
        this.id = -1;
        this.c = -1;
        this.strength = 0;
        this.isFinalValue = false;
        this.d = new float[9];
        this.e = new float[9];
        this.g = new c[16];
        this.h = 0;
        this.usageInRowCount = 0;
        this.i = false;
        this.j = -1;
        this.k = 0.0f;
        this.b = s;
        this.f = solverVariable$Type0;
    }

    public final void addToRow(c c0) {
        for(int v = 0; true; ++v) {
            int v1 = this.h;
            if(v >= v1) {
                break;
            }
            if(this.g[v] == c0) {
                return;
            }
        }
        c[] arr_c = this.g;
        if(v1 >= arr_c.length) {
            this.g = (c[])Arrays.copyOf(arr_c, arr_c.length * 2);
        }
        int v2 = this.h;
        this.g[v2] = c0;
        this.h = v2 + 1;
    }

    public int compareTo(n n0) {
        return this.id - n0.id;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((n)object0));
    }

    public String getName() {
        return this.b;
    }

    public final void removeFromRow(c c0) {
        int v = this.h;
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.g[v1] == c0) {
                while(v1 < v - 1) {
                    this.g[v1] = this.g[v1 + 1];
                    ++v1;
                }
                --this.h;
                return;
            }
        }
    }

    public void reset() {
        this.b = null;
        this.f = SolverVariable.Type.UNKNOWN;
        this.strength = 0;
        this.id = -1;
        this.c = -1;
        this.computedValue = 0.0f;
        this.isFinalValue = false;
        this.i = false;
        this.j = -1;
        this.k = 0.0f;
        int v = this.h;
        for(int v1 = 0; v1 < v; ++v1) {
            this.g[v1] = null;
        }
        this.h = 0;
        this.usageInRowCount = 0;
        this.inGoal = false;
        Arrays.fill(this.e, 0.0f);
    }

    public void setFinalValue(g g0, float f) {
        this.computedValue = f;
        this.isFinalValue = true;
        this.i = false;
        this.j = -1;
        this.k = 0.0f;
        int v = this.h;
        this.c = -1;
        for(int v1 = 0; v1 < v; ++v1) {
            this.g[v1].updateFromFinalVariable(g0, this, false);
        }
        this.h = 0;
    }

    public void setName(String s) {
        this.b = s;
    }

    public void setSynonym(g g0, n n0, float f) {
        this.i = true;
        this.j = n0.id;
        this.k = f;
        int v = this.h;
        this.c = -1;
        for(int v1 = 0; v1 < v; ++v1) {
            this.g[v1].updateFromSynonymVariable(g0, this, false);
        }
        this.h = 0;
        g0.displayReadableRows();
    }

    public void setType(SolverVariable.Type solverVariable$Type0, String s) {
        this.f = solverVariable$Type0;
    }

    @Override
    public String toString() {
        return this.b == null ? "" + this.id : "" + this.b;
    }

    public final void updateReferencesWithNewDefinition(g g0, c c0) {
        int v = this.h;
        for(int v1 = 0; v1 < v; ++v1) {
            this.g[v1].updateFromRow(g0, c0, false);
        }
        this.h = 0;
    }
}

