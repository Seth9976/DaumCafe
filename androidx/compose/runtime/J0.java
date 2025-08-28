package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class j0 {
    public static final int $stable = 8;
    public final int a;
    public String b;
    public final int c;
    public ArrayList d;
    public boolean e;
    public int f;

    public j0(int v, String s, int v1) {
        super();
        this.a = v;
        this.b = s;
        this.c = v1;
    }

    public final boolean a(d d0) {
        ArrayList arrayList0 = this.d;
        if(arrayList0 != null) {
            int v = arrayList0.size();
            int v1 = 0;
            while(v1 < v) {
                Object object0 = arrayList0.get(v1);
                if(!A.areEqual(object0, d0) && (!(object0 instanceof j0) || !((j0)object0).a(d0))) {
                    ++v1;
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public final void addGroupAfter(C1 c10, int v, int v1) {
        ArrayList arrayList0 = this.d;
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            this.d = arrayList0;
        }
        int v2 = 0;
        if(v >= 0) {
            d d0 = c10.tryAnchor$runtime_release(v);
            if(d0 != null) {
                int v3 = arrayList0.size();
                while(true) {
                    if(v2 >= v3) {
                        v2 = -1;
                        break;
                    }
                    Object object0 = arrayList0.get(v2);
                    if(A.areEqual(object0, d0) || object0 instanceof j0 && ((j0)object0).a(d0)) {
                        break;
                    }
                    ++v2;
                }
            }
        }
        arrayList0.add(v2, c10.anchor(v1));
    }

    public final j0 b() {
        Object object0 = null;
        ArrayList arrayList0 = this.d;
        j0 j00 = null;
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                Object object1 = arrayList0.get(v);
                if(object1 instanceof j0 && !((j0)object1).e) {
                    object0 = object1;
                    break;
                }
            }
        }
        if(object0 instanceof j0) {
            j00 = (j0)object0;
        }
        if(j00 != null) {
            j0 j01 = j00.b();
            return j01 == null ? this : j01;
        }
        return this;
    }

    public final void close(int v) {
        this.e = true;
        this.f = v;
    }

    public final void endGrouplessCall(int v) {
        this.b().close(v);
    }

    public final boolean getClosed() {
        return this.e;
    }

    public final int getDataEndOffset() {
        return this.f;
    }

    public final int getDataStartOffset() {
        return this.c;
    }

    public final ArrayList getGroups() {
        return this.d;
    }

    public final int getKey() {
        return this.a;
    }

    public final String getSourceInformation() {
        return this.b;
    }

    public final boolean removeAnchor(d d0) {
        ArrayList arrayList0 = this.d;
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                Object object0 = arrayList0.get(v);
                if(!(object0 instanceof d)) {
                    if(object0 instanceof j0 && !((j0)object0).removeAnchor(d0)) {
                        arrayList0.remove(v);
                    }
                }
                else if(A.areEqual(object0, d0)) {
                    arrayList0.remove(v);
                }
            }
            if(arrayList0.isEmpty()) {
                this.d = null;
                return false;
            }
        }
        return true;
    }

    public final void reportGroup(C1 c10, int v) {
        j0 j00 = this.b();
        d d0 = c10.anchor(v);
        ArrayList arrayList0 = j00.d == null ? new ArrayList() : j00.d;
        j00.d = arrayList0;
        arrayList0.add(d0);
    }

    public final void reportGroup(x1 x10, int v) {
        j0 j00 = this.b();
        d d0 = x10.anchor(v);
        ArrayList arrayList0 = j00.d == null ? new ArrayList() : j00.d;
        j00.d = arrayList0;
        arrayList0.add(d0);
    }

    public final void setClosed(boolean z) {
        this.e = z;
    }

    public final void setDataEndOffset(int v) {
        this.f = v;
    }

    public final void setGroups(ArrayList arrayList0) {
        this.d = arrayList0;
    }

    public final void setSourceInformation(String s) {
        this.b = s;
    }

    public final void startGrouplessCall(int v, String s, int v1) {
        j0 j00 = this.b();
        j0 j01 = new j0(v, s, v1);
        ArrayList arrayList0 = j00.d == null ? new ArrayList() : j00.d;
        j00.d = arrayList0;
        arrayList0.add(j01);
    }
}

