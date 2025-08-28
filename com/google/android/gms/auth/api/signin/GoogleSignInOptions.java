package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import o4.a;
import o4.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v4.b;

public class GoogleSignInOptions extends AbstractSafeParcelable implements d, f, ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN;
    public static final GoogleSignInOptions DEFAULT_SIGN_IN;
    public final int b;
    public final ArrayList c;
    public final Account d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final ArrayList j;
    public final String k;
    public static final e l;
    public static final Scope zaa;
    public static final Scope zab;
    public static final Scope zac;
    public static final Scope zad;
    public static final Scope zae;

    static {
        GoogleSignInOptions.zaa = new Scope("profile");
        GoogleSignInOptions.zab = new Scope("email");
        GoogleSignInOptions.zac = new Scope("openid");
        Scope scope0 = new Scope("https://www.googleapis.com/auth/games_lite");
        GoogleSignInOptions.zad = scope0;
        GoogleSignInOptions.zae = new Scope("https://www.googleapis.com/auth/games");
        a a0 = new a();
        a0.requestId();
        a0.requestProfile();
        GoogleSignInOptions.DEFAULT_SIGN_IN = a0.build();
        a a1 = new a();
        a1.requestScopes(scope0, new Scope[0]);
        GoogleSignInOptions.DEFAULT_GAMES_SIGN_IN = a1.build();
        GoogleSignInOptions.CREATOR = new o4.f();
        GoogleSignInOptions.l = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public GoogleSignInOptions(int v, ArrayList arrayList0, Account account0, boolean z, boolean z1, boolean z2, String s, String s1, HashMap hashMap0, String s2) {
        super();
        this.b = v;
        this.c = arrayList0;
        this.d = account0;
        this.e = z;
        this.f = z1;
        this.g = z2;
        this.h = s;
        this.i = s1;
        this.j = new ArrayList(hashMap0.values());
        this.k = s2;
    }

    public static HashMap a(ArrayList arrayList0) {
        HashMap hashMap0 = new HashMap();
        if(arrayList0 == null) {
            return hashMap0;
        }
        for(Object object0: arrayList0) {
            hashMap0.put(((GoogleSignInOptionsExtensionParcelable)object0).getType(), ((GoogleSignInOptionsExtensionParcelable)object0));
        }
        return hashMap0;
    }

    @Override
    public boolean equals(Object object0) {
        String s = this.h;
        ArrayList arrayList0 = this.c;
        if(object0 == null) {
            return false;
        }
        try {
            if(this.j.size() <= 0 && ((GoogleSignInOptions)object0).j.size() <= 0 && arrayList0.size() == ((GoogleSignInOptions)object0).getScopes().size() && arrayList0.containsAll(((GoogleSignInOptions)object0).getScopes())) {
                Account account0 = this.d;
                if(account0 != null) {
                    if(account0.equals(((GoogleSignInOptions)object0).getAccount())) {
                    label_10:
                        if(!TextUtils.isEmpty(s)) {
                            if(s.equals(((GoogleSignInOptions)object0).getServerClientId())) {
                            label_14:
                                boolean z = ((GoogleSignInOptions)object0).isForceCodeForRefreshToken();
                                if(this.g == z) {
                                    boolean z1 = ((GoogleSignInOptions)object0).isIdTokenRequested();
                                    if(this.e == z1) {
                                        boolean z2 = ((GoogleSignInOptions)object0).isServerAuthCodeRequested();
                                        if(this.f == z2) {
                                            String s1 = ((GoogleSignInOptions)object0).getLogSessionId();
                                            return TextUtils.equals(this.k, s1);
                                        }
                                    }
                                }
                            }
                        }
                        else if(TextUtils.isEmpty(((GoogleSignInOptions)object0).getServerClientId())) {
                            goto label_14;
                        }
                    }
                }
                else if(((GoogleSignInOptions)object0).getAccount() == null) {
                    goto label_10;
                }
            }
        }
        catch(ClassCastException unused_ex) {
        }
        return false;
    }

    public Account getAccount() {
        return this.d;
    }

    public ArrayList getExtensions() {
        return this.j;
    }

    public String getLogSessionId() {
        return this.k;
    }

    public Scope[] getScopeArray() {
        return (Scope[])this.c.toArray(new Scope[this.c.size()]);
    }

    public ArrayList getScopes() {
        return new ArrayList(this.c);
    }

    public String getServerClientId() {
        return this.h;
    }

    @Override
    public int hashCode() {
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = this.c;
        int v = arrayList1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(((Scope)arrayList1.get(v1)).getScopeUri());
        }
        Collections.sort(arrayList0);
        p4.a a0 = new p4.a();
        a0.addObject(arrayList0);
        a0.addObject(this.d);
        a0.addObject(this.h);
        a0.zaa(this.g);
        a0.zaa(this.e);
        a0.zaa(this.f);
        a0.addObject(this.k);
        return a0.hash();
    }

    public boolean isForceCodeForRefreshToken() {
        return this.g;
    }

    public boolean isIdTokenRequested() {
        return this.e;
    }

    public boolean isServerAuthCodeRequested() {
        return this.f;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        int v1 = b.beginObjectHeader(parcel0);
        b.writeInt(parcel0, 1, this.b);
        b.writeTypedList(parcel0, 2, this.getScopes(), false);
        b.writeParcelable(parcel0, 3, this.getAccount(), v, false);
        b.writeBoolean(parcel0, 4, this.isIdTokenRequested());
        b.writeBoolean(parcel0, 5, this.isServerAuthCodeRequested());
        b.writeBoolean(parcel0, 6, this.isForceCodeForRefreshToken());
        b.writeString(parcel0, 7, this.getServerClientId(), false);
        b.writeString(parcel0, 8, this.i, false);
        b.writeTypedList(parcel0, 9, this.getExtensions(), false);
        b.writeString(parcel0, 10, this.getLogSessionId(), false);
        b.finishObjectHeader(parcel0, v1);
    }

    public static GoogleSignInOptions zab(String s) {
        String s1 = null;
        if(TextUtils.isEmpty(s)) {
            return null;
        }
        JSONObject jSONObject0 = new JSONObject(s);
        HashSet hashSet0 = new HashSet();
        JSONArray jSONArray0 = jSONObject0.getJSONArray("scopes");
        int v = jSONArray0.length();
        for(int v1 = 0; v1 < v; ++v1) {
            hashSet0.add(new Scope(jSONArray0.getString(v1)));
        }
        String s2 = jSONObject0.has("accountName") ? jSONObject0.optString("accountName") : null;
        Account account0 = TextUtils.isEmpty(s2) ? null : new Account(s2, "com.google");
        ArrayList arrayList0 = new ArrayList(hashSet0);
        boolean z = jSONObject0.getBoolean("idTokenRequested");
        boolean z1 = jSONObject0.getBoolean("serverAuthRequested");
        boolean z2 = jSONObject0.getBoolean("forceCodeForRefreshToken");
        String s3 = jSONObject0.has("serverClientId") ? jSONObject0.optString("serverClientId") : null;
        if(jSONObject0.has("hostedDomain")) {
            s1 = jSONObject0.optString("hostedDomain");
        }
        return new GoogleSignInOptions(3, arrayList0, account0, z, z1, z2, s3, s1, new HashMap(), null);
    }

    public final String zaf() {
        String s = this.i;
        String s1 = this.h;
        JSONObject jSONObject0 = new JSONObject();
        try {
            JSONArray jSONArray0 = new JSONArray();
            Collections.sort(this.c, GoogleSignInOptions.l);
            for(Object object0: this.c) {
                jSONArray0.put(((Scope)object0).getScopeUri());
            }
            jSONObject0.put("scopes", jSONArray0);
            Account account0 = this.d;
            if(account0 != null) {
                jSONObject0.put("accountName", account0.name);
            }
            jSONObject0.put("idTokenRequested", this.e);
            jSONObject0.put("forceCodeForRefreshToken", this.g);
            jSONObject0.put("serverAuthRequested", this.f);
            if(!TextUtils.isEmpty(s1)) {
                jSONObject0.put("serverClientId", s1);
            }
            if(!TextUtils.isEmpty(s)) {
                jSONObject0.put("hostedDomain", s);
            }
            return jSONObject0.toString();
        }
        catch(JSONException jSONException0) {
        }
        throw new RuntimeException(jSONException0);
    }
}

