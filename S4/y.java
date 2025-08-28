package s4;

import android.util.Log;

public class y {
    public final boolean a;
    public final String b;
    public final Exception c;
    public static final y d;

    static {
        y.d = new y(true, null, null);
    }

    public y(boolean z, String s, Exception exception0) {
        super();
        this.a = z;
        this.b = s;
        this.c = exception0;
    }

    public String a() {
        return this.b;
    }

    public final void b() {
        if(!this.a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Exception exception0 = this.c;
            if(exception0 != null) {
                Log.d("GoogleCertificatesRslt", this.a(), exception0);
                return;
            }
            Log.d("GoogleCertificatesRslt", this.a());
        }
    }
}

