package Q2;

import W2.k;
import android.content.Context;
import android.net.ConnectivityManager;

public final class z implements k {
    public final Context a;

    public z(Context context0) {
        super();
        this.a = context0;
    }

    public ConnectivityManager get() {
        return (ConnectivityManager)this.a.getSystemService("connectivity");
    }

    @Override  // W2.k
    public Object get() {
        return this.get();
    }
}

