package L5;

import I5.g;
import com.google.firebase.crashlytics.internal.common.i;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

public final class q implements d {
    public final File a;
    public n b;
    public static final Charset c;

    static {
        q.c = Charset.forName("UTF-8");
    }

    public q(File file0) {
        super();
        this.a = file0;
    }

    public final void a() {
        File file0 = this.a;
        if(this.b == null) {
            try {
                this.b = new n(file0);
            }
            catch(IOException iOException0) {
                g.getLogger().e("Could not open log file: " + file0, iOException0);
            }
        }
    }

    @Override  // L5.d
    public void closeLogFile() {
        i.closeOrLog(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override  // L5.d
    public void deleteLogFile() {
        this.closeLogFile();
        this.a.delete();
    }

    @Override  // L5.d
    public byte[] getLogAsBytes() {
        p p0;
        if(this.a.exists()) {
            this.a();
            n n0 = this.b;
            if(n0 == null) {
                p0 = null;
            }
            else {
                int[] arr_v = {0};
                byte[] arr_b = new byte[n0.usedBytes()];
                try {
                    this.b.forEach(new o(arr_b, arr_v));
                }
                catch(IOException iOException0) {
                    g.getLogger().e("A problem occurred while reading the Crashlytics log file.", iOException0);
                }
                p0 = new p(arr_b, arr_v[0]);
            }
        }
        else {
            p0 = null;
        }
        if(p0 == null) {
            return null;
        }
        byte[] arr_b1 = new byte[p0.offset];
        System.arraycopy(p0.bytes, 0, arr_b1, 0, p0.offset);
        return arr_b1;
    }

    @Override  // L5.d
    public String getLogAsString() {
        byte[] arr_b = this.getLogAsBytes();
        return arr_b == null ? null : new String(arr_b, q.c);
    }

    @Override  // L5.d
    public void writeToLog(long v, String s) {
        this.a();
        if(this.b != null) {
            if(s == null) {
                s = "null";
            }
            try {
                if(s.length() > 0x4000) {
                    s = "..." + s.substring(s.length() - 0x4000);
                }
                this.b.add(String.format(Locale.US, "%d %s%n", v, s.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(q.c));
                while(true) {
                    if(this.b.isEmpty() || this.b.usedBytes() <= 0x10000) {
                        return;
                    }
                    this.b.remove();
                }
            }
            catch(IOException iOException0) {
            }
            g.getLogger().e("There was a problem writing to the Crashlytics log.", iOException0);
        }
    }
}

