package androidx.recyclerview.widget;

import B.e;
import android.util.SparseArray;

public final class v1 {
    public int a;
    public SparseArray b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public long n;
    public int o;
    public int p;
    public int q;

    public v1() {
        super();
        this.a = -1;
        this.c = 0;
        this.d = 0;
        this.e = 1;
        this.f = 0;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    public final void a(int v) {
        if((this.e & v) == 0) {
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(v) + " but it is " + Integer.toBinaryString(this.e));
        }
    }

    public boolean didStructureChange() {
        return this.g;
    }

    public Object get(int v) {
        return this.b == null ? null : this.b.get(v);
    }

    // 去混淆评级： 低(20)
    public int getItemCount() {
        return this.h ? this.c - this.d : this.f;
    }

    public int getRemainingScrollHorizontal() {
        return this.p;
    }

    public int getRemainingScrollVertical() {
        return this.q;
    }

    public int getTargetScrollPosition() {
        return this.a;
    }

    public boolean hasTargetScrollPosition() {
        return this.a != -1;
    }

    public boolean isMeasuring() {
        return this.j;
    }

    public boolean isPreLayout() {
        return this.h;
    }

    public void put(int v, Object object0) {
        if(this.b == null) {
            this.b = new SparseArray();
        }
        this.b.put(v, object0);
    }

    public void remove(int v) {
        SparseArray sparseArray0 = this.b;
        if(sparseArray0 == null) {
            return;
        }
        sparseArray0.remove(v);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("State{mTargetPosition=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", mData=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", mItemCount=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", mIsMeasuring=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", mPreviousLayoutItemCount=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", mStructureChanged=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", mInPreLayout=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", mRunSimpleAnimations=");
        stringBuilder0.append(this.k);
        stringBuilder0.append(", mRunPredictiveAnimations=");
        return e.s(stringBuilder0, this.l, '}');
    }

    public boolean willRunPredictiveAnimations() {
        return this.l;
    }

    public boolean willRunSimpleAnimations() {
        return this.k;
    }
}

