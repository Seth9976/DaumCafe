package okhttp3;

import Zd.c;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.L;
import kotlin.jvm.internal.A;
import okio.n;

public final class E0 extends Reader {
    public final n b;
    public final Charset c;
    public boolean d;
    public InputStreamReader e;

    public E0(n n0, Charset charset0) {
        A.checkNotNullParameter(n0, "source");
        A.checkNotNullParameter(charset0, "charset");
        super();
        this.b = n0;
        this.c = charset0;
    }

    @Override
    public void close() {
        L l0;
        this.d = true;
        InputStreamReader inputStreamReader0 = this.e;
        if(inputStreamReader0 == null) {
            l0 = null;
        }
        else {
            inputStreamReader0.close();
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            this.b.close();
        }
    }

    @Override
    public int read(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "cbuf");
        if(this.d) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader0 = this.e;
        if(inputStreamReader0 == null) {
            inputStreamReader0 = new InputStreamReader(this.b.inputStream(), c.readBomAsCharset(this.b, this.c));
            this.e = inputStreamReader0;
        }
        return inputStreamReader0.read(arr_c, v, v1);
    }
}

