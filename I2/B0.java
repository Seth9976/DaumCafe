package I2;

import androidx.core.util.i;
import com.bumptech.glide.Registry.NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class b0 {
    public final h0 a;
    public final a0 b;

    public b0(i i0) {
        h0 h00 = new h0(i0);
        super();
        this.b = new a0();
        this.a = h00;
    }

    public void append(Class class0, Class class1, Y y0) {
        __monitor_enter(this);
        try {
            h0 h00 = this.a;
            __monitor_enter(h00);
            try {
                f0 f00 = new f0(class0, class1, y0);
                h00.a.add(h00.a.size(), f00);
            }
            catch(Throwable throwable1) {
                __monitor_exit(h00);
                throw throwable1;
            }
            __monitor_exit(h00);
            this.b.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public X build(Class class0, Class class1) {
        X x0;
        __monitor_enter(this);
        try {
            x0 = this.a.build(class0, class1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return x0;
    }

    public List getDataClasses(Class class0) {
        List list0;
        __monitor_enter(this);
        try {
            list0 = this.a.b(class0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return list0;
    }

    public List getModelLoaders(Object object0) {
        List list0;
        Class class0 = object0.getClass();
        __monitor_enter(this);
        try {
            list0 = this.b.get(class0);
            if(list0 == null) {
                list0 = Collections.unmodifiableList(this.a.a(class0));
                this.b.put(class0, list0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(list0.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(object0);
        }
        int v = list0.size();
        List list1 = Collections.emptyList();
        boolean z = true;
        for(int v1 = 0; v1 < v; ++v1) {
            X x0 = (X)list0.get(v1);
            if(x0.handles(object0)) {
                if(z) {
                    list1 = new ArrayList(v - v1);
                    z = false;
                }
                list1.add(x0);
            }
        }
        if(list1.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(object0, list0);
        }
        return list1;
    }

    public void prepend(Class class0, Class class1, Y y0) {
        __monitor_enter(this);
        try {
            h0 h00 = this.a;
            __monitor_enter(h00);
            try {
                f0 f00 = new f0(class0, class1, y0);
                h00.a.add(0, f00);
            }
            catch(Throwable throwable1) {
                __monitor_exit(h00);
                throw throwable1;
            }
            __monitor_exit(h00);
            this.b.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void remove(Class class0, Class class1) {
        __monitor_enter(this);
        try {
            for(Object object0: this.a.c(class0, class1)) {
                ((Y)object0).teardown();
            }
            this.b.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void replace(Class class0, Class class1, Y y0) {
        __monitor_enter(this);
        try {
            h0 h00 = this.a;
            __monitor_enter(h00);
            try {
                ArrayList arrayList0 = h00.c(class0, class1);
                __monitor_enter(h00);
                try {
                    f0 f00 = new f0(class0, class1, y0);
                    h00.a.add(h00.a.size(), f00);
                }
                catch(Throwable throwable2) {
                    __monitor_exit(h00);
                    throw throwable2;
                }
            }
            catch(Throwable throwable1) {
                __monitor_exit(h00);
                throw throwable1;
            }
            __monitor_exit(h00);
            __monitor_exit(h00);
            for(Object object0: arrayList0) {
                ((Y)object0).teardown();
            }
            this.b.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

