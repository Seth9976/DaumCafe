package J6;

import G6.c;
import com.kakao.emoticon.util.g;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class i {
    public final g a;

    public i() {
        super();
        this.a = new g(1000);
    }

    public String getSafeKey(c c0) {
        String s;
        g g0 = this.a;
        __monitor_enter(g0);
        try {
            s = (String)this.a.get(c0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(g0);
            throw throwable0;
        }
        __monitor_exit(g0);
        if(s == null) {
            try {
                MessageDigest messageDigest0 = MessageDigest.getInstance("SHA-256");
                c0.updateDiskCacheKey(messageDigest0);
                s = M6.c.sha256BytesToHex(messageDigest0.digest());
            }
            catch(UnsupportedEncodingException | NoSuchAlgorithmException unsupportedEncodingException0) {
                throw new RuntimeException(unsupportedEncodingException0);
            }
        }
        g g1 = this.a;
        __monitor_enter(g1);
        try {
            this.a.put(c0, s);
        }
        catch(Throwable throwable1) {
            __monitor_exit(g1);
            throw throwable1;
        }
        __monitor_exit(g1);
        return s;
    }
}

