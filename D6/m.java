package d6;

import android.text.TextUtils;
import f6.f;
import h6.a;
import h6.b;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class m {
    public static final long AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
    public final a a;
    public static final Pattern b;
    public static m c;

    static {
        m.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS = TimeUnit.HOURS.toSeconds(1L);
        m.b = Pattern.compile("\\AA[\\w-]{38}\\z");
    }

    public m(a a0) {
        super();
        this.a = a0;
    }

    public long currentTimeInMillis() {
        return ((b)this.a).currentTimeMillis();
    }

    public long currentTimeInSecs() {
        return TimeUnit.MILLISECONDS.toSeconds(this.currentTimeInMillis());
    }

    public static m getInstance() {
        return m.getInstance(b.getInstance());
    }

    public static m getInstance(a a0) {
        if(m.c == null) {
            m.c = new m(a0);
        }
        return m.c;
    }

    public long getRandomDelayForSyncPrevention() {
        return (long)(Math.random() * 1000.0);
    }

    public boolean isAuthTokenExpired(f f0) {
        if(TextUtils.isEmpty(f0.getAuthToken())) {
            return true;
        }
        long v = f0.getTokenCreationEpochInSecs();
        return f0.getExpiresInSecs() + v < this.currentTimeInSecs() + m.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
    }
}

