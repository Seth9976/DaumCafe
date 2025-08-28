package I2;

import W2.r;
import androidx.core.util.i;
import com.bumptech.glide.Registry.NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public final class h0 {
    public final ArrayList a;
    public final g0 b;
    public final HashSet c;
    public final i d;
    public static final g0 e;
    public static final e0 f;

    static {
        h0.e = new g0();  // 初始化器: Ljava/lang/Object;-><init>()V
        h0.f = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public h0(i i0) {
        super();
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = i0;
        this.b = h0.e;
    }

    public final ArrayList a(Class class0) {
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList();
            for(Object object0: this.a) {
                f0 f00 = (f0)object0;
                if(!this.c.contains(f00) && f00.handles(class0)) {
                    this.c.add(f00);
                    arrayList0.add(((X)r.checkNotNull(f00.c.build(this))));
                    this.c.remove(f00);
                }
            }
        }
        catch(Throwable throwable0) {
            try {
                this.c.clear();
                throw throwable0;
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        }
        __monitor_exit(this);
        return arrayList0;
    }

    public final ArrayList b(Class class0) {
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList();
            for(Object object0: this.a) {
                f0 f00 = (f0)object0;
                if(!arrayList0.contains(f00.b) && f00.handles(class0)) {
                    arrayList0.add(f00.b);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arrayList0;
    }

    public X build(Class class0, Class class1) {
        X x1;
        X x0;
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList();
            boolean z = false;
            for(Object object0: this.a) {
                f0 f00 = (f0)object0;
                if(this.c.contains(f00)) {
                    z = true;
                }
                else if(f00.handles(class0, class1)) {
                    this.c.add(f00);
                    arrayList0.add(((X)r.checkNotNull(f00.c.build(this))));
                    this.c.remove(f00);
                }
            }
            if(arrayList0.size() > 1) {
                x0 = this.b.build(arrayList0, this.d);
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_17:
        __monitor_exit(this);
        return x0;
        try {
        label_19:
            if(arrayList0.size() == 1) {
                x1 = (X)arrayList0.get(0);
                goto label_21;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_21:
        __monitor_exit(this);
        return x1;
    label_23:
        if(z) {
            __monitor_exit(this);
            return h0.f;
        }
        try {
            throw new Registry.NoModelLoaderAvailableException(class0, class1);
        }
        catch(Throwable throwable0) {
        }
        try {
        label_28:
            this.c.clear();
            throw throwable0;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    }

    public final ArrayList c(Class class0, Class class1) {
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList();
            Iterator iterator0 = this.a.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                f0 f00 = (f0)object0;
                if(f00.handles(class0, class1)) {
                    iterator0.remove();
                    arrayList0.add(f00.c);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arrayList0;
    }
}

