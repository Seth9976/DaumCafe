package j4;

public final class g {
    public final d a;
    public boolean b;

    public g() {
        this(d.DEFAULT);
    }

    public g(d d0) {
        super();
        this.a = d0;
    }

    public void block() {
        __monitor_enter(this);
        while(!this.b) {
            try {
                this.wait();
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
    }

    public boolean block(long v) {
        __monitor_enter(this);
        try {
            if(v > 0L) {
                long v1 = ((N)this.a).elapsedRealtime();
                long v2 = v + v1;
                if(v2 < v1) {
                    this.block();
                }
                else {
                    while(true) {
                        if(this.b || v1 >= v2) {
                            break;
                        }
                        this.wait(v2 - v1);
                        v1 = ((N)this.a).elapsedRealtime();
                    }
                }
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return this.b;
    label_16:
        __monitor_exit(this);
        return this.b;
    }

    public boolean close() {
        __monitor_enter(this);
        boolean z = this.b;
        this.b = false;
        __monitor_exit(this);
        return z;
    }

    public boolean isOpen() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.b;
    }

    public boolean open() {
        __monitor_enter(this);
        try {
            if(!this.b) {
                this.b = true;
                this.notifyAll();
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return true;
    label_10:
        __monitor_exit(this);
        return false;
    }
}

