package P2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class g {
    public final ArrayList a;

    public g() {
        super();
        this.a = new ArrayList();
    }

    public e get(Class class0, Class class1) {
        f f0;
        __monitor_enter(this);
        try {
            if(!class1.isAssignableFrom(class0)) {
                Iterator iterator0 = this.a.iterator();
                do {
                    if(!iterator0.hasNext()) {
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + class0 + " to " + class1);
                    }
                    Object object0 = iterator0.next();
                    f0 = (f)object0;
                }
                while(!f0.handles(class0, class1));
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_12:
        __monitor_exit(this);
        return f0.c;
    label_14:
        __monitor_exit(this);
        return h.get();
    }

    public List getTranscodeClasses(Class class0, Class class1) {
        List list0;
        __monitor_enter(this);
        try {
            list0 = new ArrayList();
            if(!class1.isAssignableFrom(class0)) {
                Iterator iterator0 = this.a.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_10;
                    }
                    Object object0 = iterator0.next();
                    f f0 = (f)object0;
                    if(f0.handles(class0, class1) && !((ArrayList)list0).contains(f0.b)) {
                        ((ArrayList)list0).add(f0.b);
                    }
                }
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return list0;
        try {
        label_12:
            ((ArrayList)list0).add(class1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return list0;
    }

    public void register(Class class0, Class class1, e e0) {
        __monitor_enter(this);
        try {
            f f0 = new f(class0, class1, e0);
            this.a.add(f0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

