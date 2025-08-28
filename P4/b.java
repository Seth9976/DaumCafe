package p4;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import u4.s;

public final class b {
    public final ReentrantLock a;
    public final SharedPreferences b;
    public static final ReentrantLock c;
    public static b d;

    static {
        b.c = new ReentrantLock();
    }

    public b(Context context0) {
        super();
        this.a = new ReentrantLock();
        this.b = context0.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String s) {
        String s1;
        ReentrantLock reentrantLock0 = this.a;
        reentrantLock0.lock();
        try {
            s1 = this.b.getString(s, null);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return s1;
    }

    public final void b(String s) {
        ReentrantLock reentrantLock0 = this.a;
        reentrantLock0.lock();
        try {
            this.b.edit().remove(s).apply();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public final void c(String s, String s1) {
        ReentrantLock reentrantLock0 = this.a;
        reentrantLock0.lock();
        try {
            this.b.edit().putString(s, s1).apply();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public void clear() {
        ReentrantLock reentrantLock0 = this.a;
        reentrantLock0.lock();
        try {
            this.b.edit().clear().apply();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public static final String d(String s, String s1) {
        return a.s(new StringBuilder(s.length() + 1 + String.valueOf(s1).length()), s, ":", s1);
    }

    public static b getInstance(Context context0) {
        b b0;
        s.checkNotNull(context0);
        ReentrantLock reentrantLock0 = b.c;
        reentrantLock0.lock();
        try {
            if(b.d == null) {
                b.d = new b(context0.getApplicationContext());
            }
            b0 = b.d;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return b0;
    }

    public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
        String s = this.a("defaultGoogleSignInAccount");
        if(!TextUtils.isEmpty(s)) {
            String s1 = this.a(b.d("googleSignInAccount", s));
            if(s1 != null) {
                try {
                    return GoogleSignInAccount.zab(s1);
                }
                catch(JSONException unused_ex) {
                }
            }
        }
        return null;
    }

    public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
        String s = this.a("defaultGoogleSignInAccount");
        if(!TextUtils.isEmpty(s)) {
            String s1 = this.a(b.d("googleSignInOptions", s));
            if(s1 != null) {
                try {
                    return GoogleSignInOptions.zab(s1);
                }
                catch(JSONException unused_ex) {
                }
            }
        }
        return null;
    }

    public String getSavedRefreshToken() {
        return this.a("refreshToken");
    }

    public void saveDefaultGoogleSignInAccount(GoogleSignInAccount googleSignInAccount0, GoogleSignInOptions googleSignInOptions0) {
        s.checkNotNull(googleSignInAccount0);
        s.checkNotNull(googleSignInOptions0);
        this.c("defaultGoogleSignInAccount", googleSignInAccount0.zac());
        s.checkNotNull(googleSignInAccount0);
        s.checkNotNull(googleSignInOptions0);
        String s = googleSignInAccount0.zac();
        this.c(b.d("googleSignInAccount", s), googleSignInAccount0.zad());
        this.c(b.d("googleSignInOptions", s), googleSignInOptions0.zaf());
    }

    public final void zac() {
        String s = this.a("defaultGoogleSignInAccount");
        this.b("defaultGoogleSignInAccount");
        if(TextUtils.isEmpty(s)) {
            return;
        }
        this.b(b.d("googleSignInAccount", s));
        this.b(b.d("googleSignInOptions", s));
    }
}

