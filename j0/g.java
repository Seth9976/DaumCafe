package j0;

import B.e;
import androidx.compose.animation.j0;
import androidx.constraintlayout.core.SolverVariable.Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import java.util.Arrays;

public final class g {
    public static long ARRAY_ROW_CREATION = 0L;
    public static final boolean DEBUG = false;
    public static final boolean FULL_DEBUG = false;
    public static long OPTIMIZED_ARRAY_ROW_CREATION = 0L;
    public static boolean OPTIMIZED_ENGINE = false;
    public static boolean SIMPLIFY_SYNONYMS = true;
    public static boolean SKIP_COLUMNS = true;
    public static boolean USE_BASIC_SYNONYMS = true;
    public static boolean USE_DEPENDENCY_ORDERING = false;
    public static boolean USE_SYNONYMS = true;
    public int a;
    public int b;
    public final m c;
    public int d;
    public int e;
    public c[] f;
    public boolean[] g;
    public boolean graphOptimizer;
    public int h;
    public boolean hasSimpleDefinition;
    public int i;
    public int j;
    public final d k;
    public n[] l;
    public int m;
    public c n;
    public boolean newgraphOptimizer;
    public static h sMetrics;

    public g() {
        super();
        this.a = 1000;
        this.hasSimpleDefinition = false;
        this.b = 0;
        this.d = 0x20;
        this.e = 0x20;
        this.graphOptimizer = false;
        this.newgraphOptimizer = false;
        this.g = new boolean[0x20];
        this.h = 1;
        this.i = 0;
        this.j = 0x20;
        this.l = new n[1000];
        this.m = 0;
        this.f = new c[0x20];
        this.h();
        d d0 = new d();
        this.k = d0;
        this.c = new m(d0);
        if(g.OPTIMIZED_ENGINE) {
            this.n = new f(d0);
            return;
        }
        this.n = new c(d0);
    }

    public final n a(SolverVariable.Type solverVariable$Type0, String s) {
        n n0 = (n)this.k.c.acquire();
        if(n0 == null) {
            n0 = new n(solverVariable$Type0, s);
        }
        else {
            n0.reset();
        }
        n0.setType(solverVariable$Type0, s);
        int v = this.a;
        if(this.m >= v) {
            this.a = v * 2;
            this.l = (n[])Arrays.copyOf(this.l, v * 2);
        }
        int v1 = this.m;
        this.m = v1 + 1;
        this.l[v1] = n0;
        return n0;
    }

    public void addCenterPoint(n0.f f0, n0.f f1, float f2, int v) {
        n n0 = this.createObjectVariable(f0.getAnchor(ConstraintAnchor.Type.LEFT));
        n n1 = this.createObjectVariable(f0.getAnchor(ConstraintAnchor.Type.TOP));
        n n2 = this.createObjectVariable(f0.getAnchor(ConstraintAnchor.Type.RIGHT));
        n n3 = this.createObjectVariable(f0.getAnchor(ConstraintAnchor.Type.BOTTOM));
        n n4 = this.createObjectVariable(f1.getAnchor(ConstraintAnchor.Type.LEFT));
        n n5 = this.createObjectVariable(f1.getAnchor(ConstraintAnchor.Type.TOP));
        n n6 = this.createObjectVariable(f1.getAnchor(ConstraintAnchor.Type.RIGHT));
        n n7 = this.createObjectVariable(f1.getAnchor(ConstraintAnchor.Type.BOTTOM));
        c c0 = this.createRow();
        c0.createRowWithAngle(n1, n3, n5, n7, ((float)(Math.sin(f2) * ((double)v))));
        this.addConstraint(c0);
        c c1 = this.createRow();
        c1.createRowWithAngle(n0, n2, n4, n6, ((float)(Math.cos(f2) * ((double)v))));
        this.addConstraint(c1);
    }

    public void addCentering(n n0, n n1, int v, float f, n n2, n n3, int v1, int v2) {
        c c0 = this.createRow();
        if(n1 == n2) {
            c0.variables.put(n0, 1.0f);
            c0.variables.put(n3, 1.0f);
            c0.variables.put(n1, -2.0f);
        }
        else if(Float.compare(f, 0.5f) == 0) {
            c0.variables.put(n0, 1.0f);
            c0.variables.put(n1, -1.0f);
            c0.variables.put(n2, -1.0f);
            c0.variables.put(n3, 1.0f);
            if(v > 0 || v1 > 0) {
                c0.b = (float)(v1 - v);
            }
        }
        else if(f <= 0.0f) {
            c0.variables.put(n0, -1.0f);
            c0.variables.put(n1, 1.0f);
            c0.b = (float)v;
        }
        else if(f >= 1.0f) {
            c0.variables.put(n3, -1.0f);
            c0.variables.put(n2, 1.0f);
            c0.b = (float)(-v1);
        }
        else {
            c0.variables.put(n0, (1.0f - f) * 1.0f);
            c0.variables.put(n1, (1.0f - f) * -1.0f);
            c0.variables.put(n2, -1.0f * f);
            c0.variables.put(n3, 1.0f * f);
            if(v > 0 || v1 > 0) {
                c0.b = ((float)v1) * f + ((float)(-v)) * (1.0f - f);
            }
        }
        if(v2 != 8) {
            c0.addError(this, v2);
        }
        this.addConstraint(c0);
    }

    public void addConstraint(c c0) {
        int v4;
        boolean z2;
        if(c0 == null) {
            return;
        }
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.constraints;
            if(c0.d) {
                ++h0.simpleconstraints;
            }
        }
        int v = 1;
        if(this.i + 1 >= this.j || this.h + 1 >= this.e) {
            this.e();
        }
        if(c0.d) {
            v4 = 0;
        }
        else {
            c0.updateFromSystem(this);
            if(c0.isEmpty()) {
                return;
            }
            float f = c0.b;
            if(f < 0.0f) {
                c0.b = f * -1.0f;
                c0.variables.invert();
            }
            int v1 = c0.variables.getCurrentSize();
            n n0 = null;
            float f1 = 0.0f;
            float f2 = 0.0f;
            n n1 = null;
            int v2 = 0;
            boolean z = false;
            boolean z1 = false;
            while(v2 < v1) {
                float f3 = c0.variables.getVariableValue(v2);
                n n2 = c0.variables.getVariable(v2);
                if(n2.f != SolverVariable.Type.UNRESTRICTED) {
                    if(n0 == null && f3 < 0.0f) {
                        if(n1 == null) {
                            z1 = n2.usageInRowCount > 1 ? false : true;
                            goto label_55;
                        }
                        else if(f2 > f3) {
                            z1 = n2.usageInRowCount <= 1;
                        label_55:
                            n1 = n2;
                            f2 = f3;
                        }
                        else if(!z1 && n2.usageInRowCount <= 1) {
                            z1 = true;
                            n1 = n2;
                            f2 = f3;
                        }
                    }
                }
                else if(n0 == null) {
                    z = n2.usageInRowCount > 1 ? false : true;
                    goto label_38;
                }
                else if(f1 > f3) {
                    z = n2.usageInRowCount <= 1;
                label_38:
                    n0 = n2;
                    f1 = f3;
                }
                else if(!z && n2.usageInRowCount <= 1) {
                    z = true;
                    n0 = n2;
                    f1 = f3;
                }
                ++v2;
            }
            if(n0 == null) {
                n0 = n1;
            }
            if(n0 == null) {
                z2 = true;
            }
            else {
                c0.b(n0);
                z2 = false;
            }
            if(c0.variables.getCurrentSize() == 0) {
                c0.d = true;
            }
            if(z2) {
                n n3 = this.createExtraVariable();
                c0.a = n3;
                int v3 = this.i;
                this.b(c0);
                if(this.i == v3 + 1) {
                    this.n.initFromRow(c0);
                    this.g(this.n);
                    if(n3.c == -1) {
                        if(c0.a == n3) {
                            n n4 = c0.pickPivot(n3);
                            if(n4 != null) {
                                h h1 = g.sMetrics;
                                if(h1 != null) {
                                    ++h1.pivots;
                                }
                                c0.b(n4);
                            }
                        }
                        if(!c0.d) {
                            c0.a.updateReferencesWithNewDefinition(this, c0);
                        }
                        d d0 = this.k;
                        if(g.OPTIMIZED_ENGINE) {
                            d0.a.release(c0);
                        }
                        else {
                            d0.b.release(c0);
                        }
                        --this.i;
                    }
                }
                else {
                    v = 0;
                }
            }
            else {
                v = 0;
            }
            if(c0.a != null && (c0.a.f == SolverVariable.Type.UNRESTRICTED || c0.b >= 0.0f)) {
                v4 = v;
                goto label_106;
            }
            return;
        }
    label_106:
        if(v4 == 0) {
            this.b(c0);
        }
    }

    public c addEquality(n n0, n n1, int v, int v1) {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.mSimpleEquations;
        }
        if(g.USE_BASIC_SYNONYMS && v1 == 8 && n1.isFinalValue && n0.c == -1) {
            n0.setFinalValue(this, n1.computedValue + ((float)v));
            return null;
        }
        c c0 = this.createRow();
        c0.createRowEquals(n0, n1, v);
        if(v1 != 8) {
            c0.addError(this, v1);
        }
        this.addConstraint(c0);
        return c0;
    }

    public void addEquality(n n0, int v) {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.mSimpleEquations;
        }
        if(g.USE_BASIC_SYNONYMS && n0.c == -1) {
            n0.setFinalValue(this, ((float)v));
            for(int v1 = 0; v1 < this.b + 1; ++v1) {
                n n1 = this.k.d[v1];
                if(n1 != null && n1.i && n1.j == n0.id) {
                    n1.setFinalValue(this, n1.k + ((float)v));
                }
            }
            return;
        }
        int v2 = n0.c;
        if(v2 != -1) {
            c c0 = this.f[v2];
            if(c0.d) {
                c0.b = (float)v;
                return;
            }
            if(c0.variables.getCurrentSize() == 0) {
                c0.d = true;
                c0.b = (float)v;
                return;
            }
            c c1 = this.createRow();
            c1.createRowEquals(n0, v);
            this.addConstraint(c1);
            return;
        }
        c c2 = this.createRow();
        c2.a = n0;
        n0.computedValue = (float)v;
        c2.b = (float)v;
        c2.d = true;
        this.addConstraint(c2);
    }

    public void addGreaterBarrier(n n0, n n1, int v, boolean z) {
        c c0 = this.createRow();
        n n2 = this.createSlackVariable();
        n2.strength = 0;
        c0.createRowGreaterThan(n0, n1, n2, v);
        this.addConstraint(c0);
    }

    public void addGreaterThan(n n0, n n1, int v, int v1) {
        c c0 = this.createRow();
        n n2 = this.createSlackVariable();
        n2.strength = 0;
        c0.createRowGreaterThan(n0, n1, n2, v);
        if(v1 != 8) {
            float f = c0.variables.get(n2);
            n n3 = this.createErrorVariable(v1, null);
            c0.variables.put(n3, ((float)(((int)(f * -1.0f)))));
        }
        this.addConstraint(c0);
    }

    public void addLowerBarrier(n n0, n n1, int v, boolean z) {
        c c0 = this.createRow();
        n n2 = this.createSlackVariable();
        n2.strength = 0;
        c0.createRowLowerThan(n0, n1, n2, v);
        this.addConstraint(c0);
    }

    public void addLowerThan(n n0, n n1, int v, int v1) {
        c c0 = this.createRow();
        n n2 = this.createSlackVariable();
        n2.strength = 0;
        c0.createRowLowerThan(n0, n1, n2, v);
        if(v1 != 8) {
            float f = c0.variables.get(n2);
            n n3 = this.createErrorVariable(v1, null);
            c0.variables.put(n3, ((float)(((int)(f * -1.0f)))));
        }
        this.addConstraint(c0);
    }

    public void addRatio(n n0, n n1, n n2, n n3, float f, int v) {
        c c0 = this.createRow();
        c0.createRowDimensionRatio(n0, n1, n2, n3, f);
        if(v != 8) {
            c0.addError(this, v);
        }
        this.addConstraint(c0);
    }

    public void addSynonym(n n0, n n1, int v) {
        if(n0.c == -1 && v == 0) {
            d d0 = this.k;
            if(n1.i) {
                n1 = d0.d[n1.j];
            }
            if(n0.i) {
                n n2 = d0.d[n0.j];
                return;
            }
            n0.setSynonym(this, n1, 0.0f);
            return;
        }
        this.addEquality(n0, n1, v, 8);
    }

    public final void b(c c0) {
        int v4;
        if(!g.SIMPLIFY_SYNONYMS || !c0.d) {
            int v = this.i;
            this.f[v] = c0;
            c0.a.c = v;
            this.i = v + 1;
            c0.a.updateReferencesWithNewDefinition(this, c0);
        }
        else {
            c0.a.setFinalValue(this, c0.b);
        }
        if(g.SIMPLIFY_SYNONYMS && this.hasSimpleDefinition) {
            for(int v1 = 0; v1 < this.i; ++v1) {
                if(this.f[v1] == null) {
                    System.out.println("WTF");
                }
                c c1 = this.f[v1];
                if(c1 != null && c1.d) {
                    c1.a.setFinalValue(this, c1.b);
                    d d0 = this.k;
                    if(g.OPTIMIZED_ENGINE) {
                        d0.a.release(c1);
                    }
                    else {
                        d0.b.release(c1);
                    }
                    this.f[v1] = null;
                    int v2 = v1 + 1;
                    int v3 = v2;
                    while(true) {
                        v4 = this.i;
                        if(v2 >= v4) {
                            break;
                        }
                        c[] arr_c = this.f;
                        c c2 = arr_c[v2];
                        arr_c[v2 - 1] = c2;
                        n n0 = c2.a;
                        if(n0.c == v2) {
                            n0.c = v2 - 1;
                        }
                        v3 = v2;
                        ++v2;
                    }
                    if(v3 < v4) {
                        this.f[v3] = null;
                    }
                    this.i = v4 - 1;
                    --v1;
                }
            }
            this.hasSimpleDefinition = false;
        }
    }

    public final void c() {
        for(int v = 0; v < this.i; ++v) {
            c c0 = this.f[v];
            c0.a.computedValue = c0.b;
        }
    }

    public n createErrorVariable(int v, String s) {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.errors;
        }
        if(this.h + 1 >= this.e) {
            this.e();
        }
        n n0 = this.a(SolverVariable.Type.ERROR, s);
        int v1 = this.b + 1;
        this.b = v1;
        ++this.h;
        n0.id = v1;
        n0.strength = v;
        this.k.d[v1] = n0;
        this.c.addError(n0);
        return n0;
    }

    public n createExtraVariable() {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.extravariables;
        }
        if(this.h + 1 >= this.e) {
            this.e();
        }
        n n0 = this.a(SolverVariable.Type.SLACK, null);
        int v = this.b + 1;
        this.b = v;
        ++this.h;
        n0.id = v;
        this.k.d[v] = n0;
        return n0;
    }

    public n createObjectVariable(Object object0) {
        n n0 = null;
        if(object0 == null) {
            return null;
        }
        if(this.h + 1 >= this.e) {
            this.e();
        }
        if(object0 instanceof n0.d) {
            n0 = ((n0.d)object0).getSolverVariable();
            d d0 = this.k;
            if(n0 == null) {
                ((n0.d)object0).resetSolverVariable(d0);
                n0 = ((n0.d)object0).getSolverVariable();
            }
            int v = n0.id;
            if(v == -1 || v > this.b || d0.d[v] == null) {
                if(v != -1) {
                    n0.reset();
                }
                int v1 = this.b + 1;
                this.b = v1;
                ++this.h;
                n0.id = v1;
                n0.f = SolverVariable.Type.UNRESTRICTED;
                d0.d[v1] = n0;
            }
        }
        return n0;
    }

    public c createRow() {
        c c0;
        d d0 = this.k;
        if(g.OPTIMIZED_ENGINE) {
            c0 = (c)d0.a.acquire();
            if(c0 == null) {
                c0 = new f(d0);
                ++g.OPTIMIZED_ARRAY_ROW_CREATION;
                return c0;
            }
            c0.reset();
            return c0;
        }
        c0 = (c)d0.b.acquire();
        if(c0 == null) {
            c0 = new c(d0);
            ++g.ARRAY_ROW_CREATION;
            return c0;
        }
        c0.reset();
        return c0;
    }

    public static c createRowDimensionPercent(g g0, n n0, n n1, float f) {
        c c0 = g0.createRow();
        c0.variables.put(n0, -1.0f);
        c0.variables.put(n1, f);
        return c0;
    }

    public n createSlackVariable() {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.slackvariables;
        }
        if(this.h + 1 >= this.e) {
            this.e();
        }
        n n0 = this.a(SolverVariable.Type.SLACK, null);
        int v = this.b + 1;
        this.b = v;
        ++this.h;
        n0.id = v;
        this.k.d[v] = n0;
        return n0;
    }

    public final void d() {
        StringBuilder stringBuilder0 = new StringBuilder("Display Rows (");
        stringBuilder0.append(this.i);
        stringBuilder0.append("x");
        String s = e.l(this.h, ")\n", stringBuilder0);
        System.out.println(s);
    }

    public void displayReadableRows() {
        d d0;
        this.d();
        StringBuilder stringBuilder0 = new StringBuilder(" num vars ");
        String s = e.l(this.b, "\n", stringBuilder0);
        for(int v1 = 0; true; ++v1) {
            d0 = this.k;
            if(v1 >= this.b + 1) {
                break;
            }
            n n0 = d0.d[v1];
            if(n0 != null && n0.isFinalValue) {
                StringBuilder stringBuilder1 = new StringBuilder();
                stringBuilder1.append(s);
                stringBuilder1.append(" $[");
                stringBuilder1.append(v1);
                stringBuilder1.append("] => ");
                stringBuilder1.append(n0);
                stringBuilder1.append(" = ");
                s = e.h(n0.computedValue, "\n", stringBuilder1);
            }
        }
        String s1 = s + "\n";
        for(int v2 = 0; v2 < this.b + 1; ++v2) {
            n[] arr_n = d0.d;
            n n1 = arr_n[v2];
            if(n1 != null && n1.i) {
                n n2 = arr_n[n1.j];
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(s1);
                stringBuilder2.append(" ~[");
                stringBuilder2.append(v2);
                stringBuilder2.append("] => ");
                stringBuilder2.append(n1);
                stringBuilder2.append(" = ");
                stringBuilder2.append(n2);
                stringBuilder2.append(" + ");
                s1 = e.h(n1.k, "\n", stringBuilder2);
            }
        }
        String s2 = s1 + "\n\n #  ";
        for(int v = 0; v < this.i; ++v) {
            StringBuilder stringBuilder3 = j0.s(s2);
            stringBuilder3.append(this.f[v].c());
            s2 = stringBuilder3.toString() + "\n #  ";
        }
        m m0 = this.c;
        if(m0 != null) {
            s2 = s2 + "Goal: " + m0 + "\n";
        }
        System.out.println(s2);
    }

    public void displayVariablesReadableRows() {
        this.d();
        String s = "";
        for(int v = 0; v < this.i; ++v) {
            if(this.f[v].a.f == SolverVariable.Type.UNRESTRICTED) {
                StringBuilder stringBuilder0 = j0.s(s);
                stringBuilder0.append(this.f[v].c());
                s = stringBuilder0.toString() + "\n";
            }
        }
        StringBuilder stringBuilder1 = j0.s(s);
        stringBuilder1.append(this.c);
        stringBuilder1.append("\n");
        System.out.println(stringBuilder1.toString());
    }

    public final void e() {
        int v = this.d * 2;
        this.d = v;
        this.f = (c[])Arrays.copyOf(this.f, v);
        this.k.d = (n[])Arrays.copyOf(this.k.d, this.d);
        int v1 = this.d;
        this.g = new boolean[v1];
        this.e = v1;
        this.j = v1;
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.tableSizeIncrease;
            h0.maxTableSize = Math.max(h0.maxTableSize, v1);
            g.sMetrics.lastTableSize = g.sMetrics.maxTableSize;
        }
    }

    public final void f(m m0) {
        d d0;
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.minimizeGoal;
            h0.maxVariables = Math.max(h0.maxVariables, this.h);
            g.sMetrics.maxRows = Math.max(g.sMetrics.maxRows, this.i);
        }
        for(int v = 0; v < this.i; ++v) {
            c c0 = this.f[v];
            if(c0.a.f != SolverVariable.Type.UNRESTRICTED && c0.b < 0.0f) {
                int v1 = 0;
                boolean z = false;
                while(!z) {
                    h h1 = g.sMetrics;
                    if(h1 != null) {
                        ++h1.bfs;
                    }
                    ++v1;
                    float f = 3.402823E+38f;
                    int v3 = -1;
                    int v4 = -1;
                    int v5 = 0;
                    for(int v2 = 0; true; ++v2) {
                        d0 = this.k;
                        if(v2 >= this.i) {
                            break;
                        }
                        c c1 = this.f[v2];
                        if(c1.a.f != SolverVariable.Type.UNRESTRICTED && !c1.d && c1.b < 0.0f) {
                            if(g.SKIP_COLUMNS) {
                                int v6 = c1.variables.getCurrentSize();
                                for(int v7 = 0; v7 < v6; ++v7) {
                                    n n0 = c1.variables.getVariable(v7);
                                    float f1 = c1.variables.get(n0);
                                    if(f1 > 0.0f) {
                                        for(int v8 = 0; v8 < 9; ++v8) {
                                            float f2 = n0.d[v8] / f1;
                                            if(f2 < f && v8 == v5 || v8 > v5) {
                                                v5 = v8;
                                                v4 = n0.id;
                                                v3 = v2;
                                                f = f2;
                                            }
                                        }
                                    }
                                }
                            }
                            else {
                                for(int v9 = 1; v9 < this.h; ++v9) {
                                    n n1 = d0.d[v9];
                                    float f3 = c1.variables.get(n1);
                                    if(f3 > 0.0f) {
                                        for(int v10 = 0; v10 < 9; ++v10) {
                                            float f4 = n1.d[v10] / f3;
                                            if(f4 < f && v10 == v5 || v10 > v5) {
                                                v4 = v9;
                                                f = f4;
                                                v5 = v10;
                                                v3 = v2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if(v3 == -1) {
                        z = true;
                    }
                    else {
                        c c2 = this.f[v3];
                        c2.a.c = -1;
                        h h2 = g.sMetrics;
                        if(h2 != null) {
                            ++h2.pivots;
                        }
                        c2.b(d0.d[v4]);
                        c2.a.c = v3;
                        c2.a.updateReferencesWithNewDefinition(this, c2);
                    }
                    if(v1 > this.h / 2) {
                        z = true;
                    }
                }
                break;
            }
        }
        this.g(m0);
        this.c();
    }

    public void fillMetrics(h h0) {
        g.sMetrics = h0;
    }

    public final void g(c c0) {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.optimize;
        }
        for(int v = 0; v < this.h; ++v) {
            this.g[v] = false;
        }
        int v1 = 0;
        boolean z = false;
        while(!z) {
            h h1 = g.sMetrics;
            if(h1 != null) {
                ++h1.iterations;
            }
            ++v1;
            if(v1 >= this.h * 2) {
                return;
            }
            if(c0.getKey() != null) {
                this.g[c0.getKey().id] = true;
            }
            n n0 = c0.getPivotCandidate(this, this.g);
            if(n0 != null) {
                boolean[] arr_z = this.g;
                int v2 = n0.id;
                if(arr_z[v2]) {
                    return;
                }
                arr_z[v2] = true;
            }
            if(n0 == null) {
                z = true;
            }
            else {
                float f = 3.402823E+38f;
                int v4 = -1;
                for(int v3 = 0; v3 < this.i; ++v3) {
                    c c1 = this.f[v3];
                    if(c1.a.f != SolverVariable.Type.UNRESTRICTED && !c1.d && c1.variables.contains(n0)) {
                        float f1 = c1.variables.get(n0);
                        if(f1 < 0.0f) {
                            float f2 = -c1.b / f1;
                            if(f2 < f) {
                                v4 = v3;
                                f = f2;
                            }
                        }
                    }
                }
                if(v4 <= -1) {
                    continue;
                }
                c c2 = this.f[v4];
                c2.a.c = -1;
                h h2 = g.sMetrics;
                if(h2 != null) {
                    ++h2.pivots;
                }
                c2.b(n0);
                c2.a.c = v4;
                c2.a.updateReferencesWithNewDefinition(this, c2);
            }
        }
    }

    public d getCache() {
        return this.k;
    }

    public int getMemoryUsed() {
        int v1 = 0;
        for(int v = 0; v < this.i; ++v) {
            c c0 = this.f[v];
            if(c0 != null) {
                int v2 = c0.a == null ? 0 : 4;
                v1 += c0.variables.sizeInBytes() + (v2 + 8);
            }
        }
        return v1;
    }

    public static h getMetrics() {
        return g.sMetrics;
    }

    public int getNumEquations() {
        return this.i;
    }

    public int getNumVariables() {
        return this.b;
    }

    public int getObjectVariableValue(Object object0) {
        n n0 = ((n0.d)object0).getSolverVariable();
        return n0 == null ? 0 : ((int)(n0.computedValue + 0.5f));
    }

    public final void h() {
        d d0 = this.k;
        int v = 0;
        if(g.OPTIMIZED_ENGINE) {
            while(v < this.i) {
                c c0 = this.f[v];
                if(c0 != null) {
                    d0.a.release(c0);
                }
                this.f[v] = null;
                ++v;
            }
            return;
        }
        while(v < this.i) {
            c c1 = this.f[v];
            if(c1 != null) {
                d0.b.release(c1);
            }
            this.f[v] = null;
            ++v;
        }
    }

    public void minimize() {
        h h0 = g.sMetrics;
        if(h0 != null) {
            ++h0.minimize;
        }
        m m0 = this.c;
        if(m0.isEmpty()) {
            this.c();
            return;
        }
        if(!this.graphOptimizer && !this.newgraphOptimizer) {
            this.f(m0);
            return;
        }
        h h1 = g.sMetrics;
        if(h1 != null) {
            ++h1.graphOptimizer;
        }
        for(int v = 0; v < this.i; ++v) {
            if(!this.f[v].d) {
                this.f(m0);
                return;
            }
        }
        h h2 = g.sMetrics;
        if(h2 != null) {
            ++h2.fullySolved;
        }
        this.c();
    }

    public void removeRow(c c0) {
        int v1;
        if(c0.d) {
            n n0 = c0.a;
            if(n0 != null) {
                int v = n0.c;
                if(v != -1) {
                    while(true) {
                        v1 = this.i - 1;
                        if(v >= v1) {
                            break;
                        }
                        c[] arr_c = this.f;
                        c c1 = arr_c[v + 1];
                        n n1 = c1.a;
                        if(n1.c == v + 1) {
                            n1.c = v;
                        }
                        arr_c[v] = c1;
                        ++v;
                    }
                    this.i = v1;
                }
                n n2 = c0.a;
                if(!n2.isFinalValue) {
                    n2.setFinalValue(this, c0.b);
                }
                d d0 = this.k;
                if(g.OPTIMIZED_ENGINE) {
                    d0.a.release(c0);
                    return;
                }
                d0.b.release(c0);
            }
        }
    }

    public void reset() {
        d d0;
        for(int v = 0; true; ++v) {
            d0 = this.k;
            n[] arr_n = d0.d;
            if(v >= arr_n.length) {
                break;
            }
            n n0 = arr_n[v];
            if(n0 != null) {
                n0.reset();
            }
        }
        d0.c.releaseAll(this.l, this.m);
        this.m = 0;
        Arrays.fill(d0.d, null);
        this.b = 0;
        this.c.clear();
        this.h = 1;
        for(int v1 = 0; v1 < this.i; ++v1) {
            c c0 = this.f[v1];
        }
        this.h();
        this.i = 0;
        if(g.OPTIMIZED_ENGINE) {
            this.n = new f(d0);
            return;
        }
        this.n = new c(d0);
    }
}

