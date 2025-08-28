package t4;

public abstract class g0 {
    public final f0 a;

    public g0(f0 f00) {
        super();
        this.a = f00;
    }

    public abstract void zaa();

    public final void zab(i0 i00) {
        i00.a.lock();
        if(i00.k != this.a) {
            i00.a.unlock();
            return;
        }
        try {
            this.zaa();
        }
        catch(Throwable throwable0) {
            i00.a.unlock();
            throw throwable0;
        }
        i00.a.unlock();
    }
}

