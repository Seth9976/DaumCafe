package A5;

import android.content.Context;
import android.text.TextUtils;
import u4.r;
import u4.s;
import u4.u;
import y4.o;

public final class p {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public p(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        super();
        s.checkState(!o.isEmptyOrWhitespace(s), "ApplicationId must be set.");
        this.b = s;
        this.a = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = s5;
        this.g = s6;
    }

    // 去混淆评级： 中等(80)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof p ? r.equal(this.b, ((p)object0).b) && r.equal(this.a, ((p)object0).a) && r.equal(this.c, ((p)object0).c) && r.equal(this.d, ((p)object0).d) && r.equal(this.e, ((p)object0).e) && r.equal(this.f, ((p)object0).f) && r.equal(this.g, ((p)object0).g) : false;
    }

    public static p fromResource(Context context0) {
        u u0 = new u(context0);
        String s = u0.getString("google_app_id");
        return TextUtils.isEmpty(s) ? null : new p(s, u0.getString("google_api_key"), u0.getString("firebase_database_url"), u0.getString("ga_trackingId"), u0.getString("gcm_defaultSenderId"), u0.getString("google_storage_bucket"), u0.getString("project_id"));
    }

    public String getApiKey() {
        return this.a;
    }

    public String getApplicationId() {
        return this.b;
    }

    public String getDatabaseUrl() {
        return this.c;
    }

    public String getGaTrackingId() {
        return this.d;
    }

    public String getGcmSenderId() {
        return this.e;
    }

    public String getProjectId() {
        return this.g;
    }

    public String getStorageBucket() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return r.hashCode(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g});
    }

    @Override
    public String toString() {
        return r.toStringHelper(this).add("applicationId", this.b).add("apiKey", this.a).add("databaseUrl", this.c).add("gcmSenderId", this.e).add("storageBucket", this.f).add("projectId", this.g).toString();
    }
}

