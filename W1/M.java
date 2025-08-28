package W1;

public final class m implements Runnable {
    public final Object b;
    public final n c;

    public m(n n0, Object object0) {
        super();
        this.c = n0;
        this.b = object0;
    }

    @Override
    public void run() {
        Object object0 = this.c.d;
        __monitor_enter(object0);
        try {
            Object object1 = this.c.e.apply(this.b);
            n n0 = this.c;
            Object object2 = n0.b;
            if(object2 == null && object1 != null) {
                n0.b = object1;
                n0.f.postValue(object1);
            }
            else if(object2 != null && !object2.equals(object1)) {
                this.c.b = object1;
                this.c.f.postValue(object1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

