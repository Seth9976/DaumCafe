package D2;

import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface m {
    public static final Charset CHARSET = null;
    public static final String STRING_CHARSET_NAME = "UTF-8";

    static {
        m.CHARSET = Charset.forName("UTF-8");
    }

    @Override
    boolean equals(Object arg1);

    @Override
    int hashCode();

    void updateDiskCacheKey(MessageDigest arg1);
}

