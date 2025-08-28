package u4;

import android.content.Context;
import android.content.res.Resources;
import s4.h;

public final class u {
    public final Resources a;
    public final String b;

    public u(Context context0) {
        super();
        s.checkNotNull(context0);
        Resources resources0 = context0.getResources();
        this.a = resources0;
        this.b = resources0.getResourcePackageName(h.common_google_play_services_unknown_issue);
    }

    public String getString(String s) {
        int v = this.a.getIdentifier(s, "string", this.b);
        return v == 0 ? null : this.a.getString(v);
    }
}

