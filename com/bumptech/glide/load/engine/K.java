package com.bumptech.glide.load.engine;

import D2.m;
import D2.r;
import D2.u;
import I2.W;
import I2.X;
import K2.d;
import com.bumptech.glide.Priority;
import com.bumptech.glide.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class k {
    public final ArrayList a;
    public final ArrayList b;
    public j c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public E h;
    public r i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public m n;
    public Priority o;
    public z p;
    public boolean q;
    public boolean r;

    public k() {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final ArrayList a() {
        ArrayList arrayList0 = this.b;
        if(!this.m) {
            this.m = true;
            arrayList0.clear();
            ArrayList arrayList1 = this.b();
            int v = arrayList1.size();
            for(int v1 = 0; v1 < v; ++v1) {
                W w0 = (W)arrayList1.get(v1);
                if(!arrayList0.contains(w0.sourceKey)) {
                    arrayList0.add(w0.sourceKey);
                }
                for(int v2 = 0; v2 < w0.alternateKeys.size(); ++v2) {
                    if(!arrayList0.contains(w0.alternateKeys.get(v2))) {
                        arrayList0.add(w0.alternateKeys.get(v2));
                    }
                }
            }
        }
        return arrayList0;
    }

    public final ArrayList b() {
        ArrayList arrayList0 = this.a;
        if(!this.l) {
            this.l = true;
            arrayList0.clear();
            List list0 = this.c.getRegistry().getModelLoaders(this.d);
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                W w0 = ((X)list0.get(v1)).buildLoadData(this.d, this.e, this.f, this.i);
                if(w0 != null) {
                    arrayList0.add(w0);
                }
            }
        }
        return arrayList0;
    }

    public final u c(Class class0) {
        u u0 = (u)this.j.get(class0);
        if(u0 == null) {
            for(Object object0: this.j.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(((Class)map$Entry0.getKey()).isAssignableFrom(class0)) {
                    u0 = (u)map$Entry0.getValue();
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        if(u0 == null) {
            if(this.j.isEmpty() && this.q) {
                throw new IllegalArgumentException("Missing transformation for " + class0 + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return d.get();
        }
        return u0;
    }
}

