package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

public final class b1 extends Writer {
    public final String b;
    public final StringBuilder c;

    public b1() {
        super();
        this.c = new StringBuilder(0x80);
        this.b = "FragmentManager";
    }

    public final void a() {
        StringBuilder stringBuilder0 = this.c;
        if(stringBuilder0.length() > 0) {
            Log.d(this.b, stringBuilder0.toString());
            stringBuilder0.delete(0, stringBuilder0.length());
        }
    }

    @Override
    public void close() {
        this.a();
    }

    @Override
    public void flush() {
        this.a();
    }

    @Override
    public void write(char[] arr_c, int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            int v3 = arr_c[v + v2];
            if(v3 == 10) {
                this.a();
            }
            else {
                this.c.append(((char)v3));
            }
        }
    }
}

