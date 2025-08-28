package u4;

import K4.a;
import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.api.o;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class j {
    public final Account a;
    public final Set b;
    public final Set c;
    public final Map d;
    public final int e;
    public final View f;
    public final String g;
    public final String h;
    public final a i;
    public Integer j;

    public j(Account account0, Set set0, Map map0, int v, View view0, String s, String s1, a a0) {
        this(account0, set0, map0, v, view0, s, s1, a0, false);
    }

    public j(Account account0, Set set0, Map map0, int v, View view0, String s, String s1, a a0, boolean z) {
        super();
        this.a = account0;
        Set set1 = set0 == null ? Collections.emptySet() : Collections.unmodifiableSet(set0);
        this.b = set1;
        if(map0 == null) {
            map0 = Collections.emptyMap();
        }
        this.d = map0;
        this.f = view0;
        this.e = v;
        this.g = s;
        this.h = s1;
        if(a0 == null) {
            a0 = a.zaa;
        }
        this.i = a0;
        HashSet hashSet0 = new HashSet(set1);
        for(Object object0: map0.values()) {
            hashSet0.addAll(((A)object0).zaa);
        }
        this.c = Collections.unmodifiableSet(hashSet0);
    }

    public static j createDefault(Context context0) {
        return new o(context0).zaa();
    }

    public Account getAccount() {
        return this.a;
    }

    @Deprecated
    public String getAccountName() {
        return this.a == null ? null : this.a.name;
    }

    public Account getAccountOrDefault() {
        return this.a == null ? new Account("<<default account>>", "com.google") : this.a;
    }

    public Set getAllRequestedScopes() {
        return this.c;
    }

    public Set getApplicableScopes(com.google.android.gms.common.api.j j0) {
        A a0 = (A)this.d.get(j0);
        Set set0 = this.b;
        if(a0 != null && !a0.zaa.isEmpty()) {
            Set set1 = new HashSet(set0);
            set1.addAll(a0.zaa);
            return set1;
        }
        return set0;
    }

    public int getGravityForPopups() {
        return this.e;
    }

    public String getRealClientPackageName() {
        return this.g;
    }

    public Set getRequiredScopes() {
        return this.b;
    }

    public View getViewForPopups() {
        return this.f;
    }

    public final a zaa() {
        return this.i;
    }

    public final Integer zab() {
        return this.j;
    }

    public final String zac() {
        return this.h;
    }

    public final Map zad() {
        return this.d;
    }

    public final void zae(Integer integer0) {
        this.j = integer0;
    }
}

