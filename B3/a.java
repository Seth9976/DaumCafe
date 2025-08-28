package b3;

import android.os.IBinder;
import android.os.IInterface;

public abstract class a implements IInterface {
    public final IBinder a;

    public a(IBinder iBinder0) {
        super();
        this.a = iBinder0;
    }

    @Override  // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}

