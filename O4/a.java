package o4;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import u4.s;

public final class a {
    public final HashSet a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;
    public Account f;
    public String g;
    public final HashMap h;
    public String i;

    public a() {
        super();
        this.a = new HashSet();
        this.h = new HashMap();
    }

    public a(GoogleSignInOptions googleSignInOptions0) {
        super();
        this.a = new HashSet();
        this.h = new HashMap();
        s.checkNotNull(googleSignInOptions0);
        this.a = new HashSet(googleSignInOptions0.c);
        this.b = googleSignInOptions0.f;
        this.c = googleSignInOptions0.g;
        this.d = googleSignInOptions0.e;
        this.e = googleSignInOptions0.h;
        this.f = googleSignInOptions0.d;
        this.g = googleSignInOptions0.i;
        this.h = GoogleSignInOptions.a(googleSignInOptions0.j);
        this.i = googleSignInOptions0.k;
    }

    public a addExtension(b b0) {
        Integer integer0 = b0.a();
        HashMap hashMap0 = this.h;
        if(hashMap0.containsKey(integer0)) {
            throw new IllegalStateException("Only one extension per type may be added");
        }
        List list0 = b0.b();
        if(list0 != null) {
            this.a.addAll(list0);
        }
        hashMap0.put(b0.a(), new GoogleSignInOptionsExtensionParcelable(b0));
        return this;
    }

    public GoogleSignInOptions build() {
        HashSet hashSet0 = this.a;
        if(hashSet0.contains(GoogleSignInOptions.zae)) {
            Scope scope0 = GoogleSignInOptions.zad;
            if(hashSet0.contains(scope0)) {
                hashSet0.remove(scope0);
            }
        }
        if(this.d && (this.f == null || !hashSet0.isEmpty())) {
            this.requestId();
        }
        return new GoogleSignInOptions(3, new ArrayList(hashSet0), this.f, this.d, this.b, this.c, this.e, this.g, this.h, this.i);
    }

    public a requestEmail() {
        this.a.add(GoogleSignInOptions.zab);
        return this;
    }

    public a requestId() {
        this.a.add(GoogleSignInOptions.zac);
        return this;
    }

    public a requestIdToken(String s) {
        boolean z = true;
        this.d = true;
        s.checkNotEmpty(s);
        if(this.e != null && !this.e.equals(s)) {
            z = false;
        }
        s.checkArgument(z, "two different server client ids provided");
        this.e = s;
        return this;
    }

    public a requestProfile() {
        this.a.add(GoogleSignInOptions.zaa);
        return this;
    }

    public a requestScopes(Scope scope0, Scope[] arr_scope) {
        this.a.add(scope0);
        List list0 = Arrays.asList(arr_scope);
        this.a.addAll(list0);
        return this;
    }

    public a requestServerAuthCode(String s) {
        this.requestServerAuthCode(s, false);
        return this;
    }

    public a requestServerAuthCode(String s, boolean z) {
        boolean z1 = true;
        this.b = true;
        s.checkNotEmpty(s);
        if(this.e != null && !this.e.equals(s)) {
            z1 = false;
        }
        s.checkArgument(z1, "two different server client ids provided");
        this.e = s;
        this.c = z;
        return this;
    }

    public a setAccountName(String s) {
        this.f = new Account(s.checkNotEmpty(s), "com.google");
        return this;
    }

    public a setHostedDomain(String s) {
        this.g = s.checkNotEmpty(s);
        return this;
    }

    public a setLogSessionId(String s) {
        this.i = s;
        return this;
    }
}

