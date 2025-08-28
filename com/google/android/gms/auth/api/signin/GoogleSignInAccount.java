package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import androidx.collection.h;
import androidx.compose.animation.j0;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o4.c;
import o4.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u4.s;
import v4.b;
import y4.f;
import y4.i;

public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Uri g;
    public String h;
    public final long i;
    public final String j;
    public final ArrayList k;
    public final String l;
    public final String m;
    public final HashSet n;
    public static f zaa;

    static {
        GoogleSignInAccount.CREATOR = new d();
        GoogleSignInAccount.zaa = i.getInstance();
    }

    public GoogleSignInAccount(int v, String s, String s1, String s2, String s3, Uri uri0, String s4, long v1, String s5, ArrayList arrayList0, String s6, String s7) {
        super();
        this.n = new HashSet();
        this.b = v;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = s3;
        this.g = uri0;
        this.h = s4;
        this.i = v1;
        this.j = s5;
        this.k = arrayList0;
        this.l = s6;
        this.m = s7;
    }

    public static GoogleSignInAccount createDefault() {
        Account account0 = new Account("<<default account>>", "com.google");
        HashSet hashSet0 = new HashSet();
        return GoogleSignInAccount.zaa(null, null, account0.name, null, null, null, null, 0L, account0.name, hashSet0);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == null) {
            return false;
        }
        if(object0 == this) {
            return true;
        }
        return object0 instanceof GoogleSignInAccount ? ((GoogleSignInAccount)object0).j.equals(this.j) && ((GoogleSignInAccount)object0).getRequestedScopes().equals(this.getRequestedScopes()) : false;
    }

    public static GoogleSignInAccount fromAccount(Account account0) {
        h h0 = new h();
        return GoogleSignInAccount.zaa(null, null, account0.name, null, null, null, null, 0L, account0.name, h0);
    }

    public Account getAccount() {
        return this.e == null ? null : new Account(this.e, "com.google");
    }

    public String getDisplayName() {
        return this.f;
    }

    public String getEmail() {
        return this.e;
    }

    public String getFamilyName() {
        return this.m;
    }

    public String getGivenName() {
        return this.l;
    }

    public Set getGrantedScopes() {
        return new HashSet(this.k);
    }

    public String getId() {
        return this.c;
    }

    public String getIdToken() {
        return this.d;
    }

    public Uri getPhotoUrl() {
        return this.g;
    }

    public Set getRequestedScopes() {
        Set set0 = new HashSet(this.k);
        set0.addAll(this.n);
        return set0;
    }

    public String getServerAuthCode() {
        return this.h;
    }

    @Override
    public int hashCode() {
        return this.getRequestedScopes().hashCode() + j0.e(0x20F, 0x1F, this.j);
    }

    public boolean isExpired() {
        return ((i)GoogleSignInAccount.zaa).currentTimeMillis() / 1000L >= this.i - 300L;
    }

    public GoogleSignInAccount requestExtraScopes(Scope[] arr_scope) {
        if(arr_scope != null) {
            Collections.addAll(this.n, arr_scope);
        }
        return this;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeString(parcel0, 2, this.getId(), false);
        b.writeString(parcel0, 3, this.getIdToken(), false);
        b.writeString(parcel0, 4, this.getEmail(), false);
        b.writeString(parcel0, 5, this.getDisplayName(), false);
        b.writeParcelable(parcel0, 6, this.getPhotoUrl(), v, false);
        b.writeString(parcel0, 7, this.getServerAuthCode(), false);
        b.writeLong(parcel0, 8, this.i);
        b.writeString(parcel0, 9, this.j, false);
        b.writeTypedList(parcel0, 10, this.k, false);
        b.writeString(parcel0, 11, this.getGivenName(), false);
        b.writeString(parcel0, 12, this.getFamilyName(), false);
        b.finishObjectHeader(parcel0, v1);
    }

    public static GoogleSignInAccount zaa(String s, String s1, String s2, String s3, String s4, String s5, Uri uri0, Long long0, String s6, Set set0) {
        return new GoogleSignInAccount(3, s, s1, s2, s3, uri0, null, ((long)long0), s.checkNotEmpty(s6), new ArrayList(((Collection)s.checkNotNull(set0))), s4, s5);
    }

    public static GoogleSignInAccount zab(String s) {
        String s1 = null;
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        JSONObject jSONObject0 = new JSONObject(s);
        String s2 = jSONObject0.optString("photoUrl");
        Uri uri0 = TextUtils.isEmpty(s2) ? null : Uri.parse(s2);
        long v = Long.parseLong(jSONObject0.getString("expirationTime"));
        HashSet hashSet0 = new HashSet();
        JSONArray jSONArray0 = jSONObject0.getJSONArray("grantedScopes");
        int v1 = jSONArray0.length();
        for(int v2 = 0; v2 < v1; ++v2) {
            hashSet0.add(new Scope(jSONArray0.getString(v2)));
        }
        GoogleSignInAccount googleSignInAccount0 = GoogleSignInAccount.zaa(jSONObject0.optString("id"), (jSONObject0.has("tokenId") ? jSONObject0.optString("tokenId") : null), (jSONObject0.has("email") ? jSONObject0.optString("email") : null), (jSONObject0.has("displayName") ? jSONObject0.optString("displayName") : null), (jSONObject0.has("givenName") ? jSONObject0.optString("givenName") : null), (jSONObject0.has("familyName") ? jSONObject0.optString("familyName") : null), uri0, v, jSONObject0.getString("obfuscatedIdentifier"), hashSet0);
        if(jSONObject0.has("serverAuthCode")) {
            s1 = jSONObject0.optString("serverAuthCode");
        }
        googleSignInAccount0.h = s1;
        return googleSignInAccount0;
    }

    public final String zac() {
        return this.j;
    }

    public final String zad() {
        JSONObject jSONObject0 = new JSONObject();
        try {
            if(this.getId() != null) {
                jSONObject0.put("id", this.getId());
            }
            if(this.getIdToken() != null) {
                jSONObject0.put("tokenId", this.getIdToken());
            }
            if(this.getEmail() != null) {
                jSONObject0.put("email", this.getEmail());
            }
            if(this.getDisplayName() != null) {
                jSONObject0.put("displayName", this.getDisplayName());
            }
            if(this.getGivenName() != null) {
                jSONObject0.put("givenName", this.getGivenName());
            }
            if(this.getFamilyName() != null) {
                jSONObject0.put("familyName", this.getFamilyName());
            }
            Uri uri0 = this.getPhotoUrl();
            if(uri0 != null) {
                jSONObject0.put("photoUrl", uri0.toString());
            }
            if(this.getServerAuthCode() != null) {
                jSONObject0.put("serverAuthCode", this.getServerAuthCode());
            }
            jSONObject0.put("expirationTime", this.i);
            jSONObject0.put("obfuscatedIdentifier", this.j);
            JSONArray jSONArray0 = new JSONArray();
            Scope[] arr_scope = (Scope[])this.k.toArray(new Scope[this.k.size()]);
            Arrays.sort(arr_scope, c.zaa);
            for(int v = 0; v < arr_scope.length; ++v) {
                jSONArray0.put(arr_scope[v].getScopeUri());
            }
            jSONObject0.put("grantedScopes", jSONArray0);
        }
        catch(JSONException jSONException0) {
            throw new RuntimeException(jSONException0);
        }
        jSONObject0.remove("serverAuthCode");
        return jSONObject0.toString();
    }
}

