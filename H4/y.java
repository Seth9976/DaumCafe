package h4;

import android.net.Uri;
import androidx.glance.session.m;
import j4.G;
import java.util.Map;

public interface y extends i {
    public static final G REJECT_PAYWALL_TYPES;

    static {
        y.REJECT_PAYWALL_TYPES = new m(11);
    }

    @Override  // h4.i
    void addTransferListener(N arg1);

    void clearAllRequestProperties();

    void clearRequestProperty(String arg1);

    @Override  // h4.i
    void close();

    int getResponseCode();

    @Override  // h4.i
    Map getResponseHeaders();

    @Override  // h4.i
    Uri getUri();

    @Override  // h4.i
    long open(k arg1);

    @Override  // h4.i
    int read(byte[] arg1, int arg2, int arg3);

    void setRequestProperty(String arg1, String arg2);
}

