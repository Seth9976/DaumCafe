package u4;

import K4.a;
import android.accounts.Account;
import androidx.collection.h;
import java.util.Collection;

public final class i {
    public Account a;
    public h b;
    public String c;
    public String d;
    public final a e;

    public i() {
        super();
        this.e = a.zaa;
    }

    public j build() {
        return new j(this.a, this.b, null, 0, null, this.c, this.d, this.e, false);
    }

    public i setRealClientPackageName(String s) {
        this.c = s;
        return this;
    }

    public final i zaa(Collection collection0) {
        if(this.b == null) {
            this.b = new h();
        }
        this.b.addAll(collection0);
        return this;
    }

    public final i zab(Account account0) {
        this.a = account0;
        return this;
    }

    public final i zac(String s) {
        this.d = s;
        return this;
    }
}

