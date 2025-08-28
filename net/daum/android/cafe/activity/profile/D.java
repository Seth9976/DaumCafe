package net.daum.android.cafe.activity.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.text.ParseException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.K;

public final class d {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = new Intent(context0, ProfileActivity.class);
    }

    public final d datetime(long v) {
        this.b.putExtra("datetime", v);
        return this;
    }

    public final d datetimeFrom(String s) {
        long v;
        A.checkNotNullParameter(s, "regDttm");
        try {
            v = 0L;
            v = K.parseYYYYMMddHHmmss(s).getTime();
        }
        catch(ParseException unused_ex) {
        }
        return this.datetime(v);
    }

    public final d flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final d grpcode(String s) {
        A.checkNotNullParameter(s, "grpcode");
        this.b.putExtra("grpcode", s);
        return this;
    }

    public final void start() {
        this.a.startActivity(this.b);
    }

    public final void startForResult(int v) {
        Context context0 = this.a;
        Intent intent0 = this.b;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }

    public final d userid(String s) {
        A.checkNotNullParameter(s, "userid");
        this.b.putExtra("userid", s);
        return this;
    }
}

