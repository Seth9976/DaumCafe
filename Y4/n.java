package y4;

import android.os.Process;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;
import java.io.IOException;
import u4.s;

public abstract class n {
    public static String a;
    public static int b;

    public static String getMyProcessName() {
        BufferedReader bufferedReader0;
        if(n.a == null) {
            int v = n.b;
            if(v == 0) {
                v = Process.myPid();
                n.b = v;
            }
            String s = null;
            if(v > 0) {
                try {
                    StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
                    try {
                        bufferedReader0 = new BufferedReader(new FileReader("/proc/" + v + "/cmdline"));
                    }
                    catch(Throwable throwable1) {
                        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                        throw throwable1;
                    }
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                }
                catch(IOException unused_ex) {
                    bufferedReader0 = null;
                    l.closeQuietly(bufferedReader0);
                    n.a = s;
                    return n.a;
                }
                catch(Throwable throwable0) {
                    l.closeQuietly(((Closeable)s));
                    throw throwable0;
                }
                try {
                    String s1 = bufferedReader0.readLine();
                    s.checkNotNull(s1);
                    s = s1.trim();
                }
                catch(IOException throwable0) {
                    s = bufferedReader0;
                    l.closeQuietly(((Closeable)s));
                    throw throwable0;
                }
                catch(Throwable unused_ex) {
                }
                l.closeQuietly(bufferedReader0);
            }
            n.a = s;
        }
        return n.a;
    }
}

