package android.support.v4.media;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import r1.i;

public final class w {
    public final ArrayList a;
    public final ArrayList b;

    public w() {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public z getCallback(Bundle bundle0) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.b;
            if(v >= arrayList0.size()) {
                break;
            }
            if(i.areSameOptions(((Bundle)arrayList0.get(v)), bundle0)) {
                return (z)this.a.get(v);
            }
        }
        return null;
    }

    public List getCallbacks() {
        return this.a;
    }

    public List getOptionsList() {
        return this.b;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public void putCallback(Bundle bundle0, z z0) {
        ArrayList arrayList1;
        ArrayList arrayList0;
        for(int v = 0; true; ++v) {
            arrayList0 = this.b;
            arrayList1 = this.a;
            if(v >= arrayList0.size()) {
                break;
            }
            if(i.areSameOptions(((Bundle)arrayList0.get(v)), bundle0)) {
                arrayList1.set(v, z0);
                return;
            }
        }
        arrayList1.add(z0);
        arrayList0.add(bundle0);
    }
}

