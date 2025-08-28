package net.daum.android.cafe.external.retrofit;

import Hb.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.U;
import okhttp3.W;
import retrofit2.s;

public final class g {
    public final ArrayList a;
    public final HashMap b;

    public g() {
        super();
        this.a = new ArrayList();
        this.b = new HashMap();
    }

    public g add(String s, Object object0) {
        ArrayList arrayList0 = this.a;
        if(s == null) {
            throw new NullPointerException("fieldName == null");
        }
        arrayList0.add(new f(s, object0));
        return this;
    }

    public W build() {
        U u0 = new U();
        for(Object object0: this.a) {
            f f0 = (f)object0;
            Object object1 = f0.b;
            if(object1 != null) {
                Class class0 = object1.getClass();
                s s0 = (s)this.b.get(class0);
                if(s0 == null) {
                    s0 = new n(1);
                }
                try {
                    String s1 = (String)s0.convert(object1);
                    u0.add(f0.a, s1);
                }
                catch(IOException iOException0) {
                    iOException0.printStackTrace();
                }
            }
        }
        return u0.build();
    }

    public g setConverter(Class class0, s s0) {
        HashMap hashMap0 = this.b;
        if(class0 == null) {
            throw new NullPointerException("class == null");
        }
        hashMap0.put(class0, s0);
        return this;
    }
}

