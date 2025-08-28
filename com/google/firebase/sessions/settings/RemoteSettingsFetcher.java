package com.google.firebase.sessions.settings;

import U7.p;
import android.net.Uri.Builder;
import com.google.firebase.sessions.b;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map.Entry;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import org.json.JSONObject;

public final class RemoteSettingsFetcher implements a {
    public static final e Companion;
    public final b a;
    public final m b;
    public final String c;

    static {
        RemoteSettingsFetcher.Companion = new e(null);
    }

    public RemoteSettingsFetcher(b b0, m m0, String s) {
        A.checkNotNullParameter(b0, "appInfo");
        A.checkNotNullParameter(m0, "blockingDispatcher");
        A.checkNotNullParameter(s, "baseUrl");
        super();
        this.a = b0;
        this.b = m0;
        this.c = s;
    }

    public RemoteSettingsFetcher(b b0, m m0, String s, int v, s s1) {
        if((v & 4) != 0) {
            s = "firebase-settings.crashlytics.com";
        }
        this(b0, m0, s);
    }

    public static final URL access$settingsUrl(RemoteSettingsFetcher remoteSettingsFetcher0) {
        remoteSettingsFetcher0.getClass();
        return new URL(new Uri.Builder().scheme("https").authority(remoteSettingsFetcher0.c).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp").appendPath(remoteSettingsFetcher0.a.getAppId()).appendPath("settings").appendQueryParameter("build_version", remoteSettingsFetcher0.a.getAndroidAppInfo().getAppBuildVersion()).appendQueryParameter("display_version", remoteSettingsFetcher0.a.getAndroidAppInfo().getVersionName()).build().toString());
    }

    @Override  // com.google.firebase.sessions.settings.a
    public Object doConfigFetch(Map map0, p p0, p p1, d d0) {
        com.google.firebase.sessions.settings.RemoteSettingsFetcher.doConfigFetch.2 remoteSettingsFetcher$doConfigFetch$20 = new p(map0, p0, p1, null) {
            final Map $headerOptions;
            final p $onFailure;
            final p $onSuccess;
            int label;

            {
                RemoteSettingsFetcher.this = remoteSettingsFetcher0;
                this.$headerOptions = map0;
                this.$onSuccess = p0;
                this.$onFailure = p1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.google.firebase.sessions.settings.RemoteSettingsFetcher.doConfigFetch.2(RemoteSettingsFetcher.this, this.$headerOptions, this.$onSuccess, this.$onFailure, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.google.firebase.sessions.settings.RemoteSettingsFetcher.doConfigFetch.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            URLConnection uRLConnection0 = RemoteSettingsFetcher.access$settingsUrl(RemoteSettingsFetcher.this).openConnection();
                            A.checkNotNull(uRLConnection0, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                            ((HttpsURLConnection)uRLConnection0).setRequestMethod("GET");
                            ((HttpsURLConnection)uRLConnection0).setRequestProperty("Accept", "application/json");
                            for(Object object2: this.$headerOptions.entrySet()) {
                                ((HttpsURLConnection)uRLConnection0).setRequestProperty(((String)((Map.Entry)object2).getKey()), ((String)((Map.Entry)object2).getValue()));
                            }
                            int v = ((HttpsURLConnection)uRLConnection0).getResponseCode();
                            if(v == 200) {
                                InputStream inputStream0 = ((HttpsURLConnection)uRLConnection0).getInputStream();
                                BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
                                StringBuilder stringBuilder0 = new StringBuilder();
                                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                                while(true) {
                                    String s = bufferedReader0.readLine();
                                    ref$ObjectRef0.element = s;
                                    if(s == null) {
                                        break;
                                    }
                                    stringBuilder0.append(s);
                                }
                                bufferedReader0.close();
                                inputStream0.close();
                                JSONObject jSONObject0 = new JSONObject(stringBuilder0.toString());
                                this.label = 1;
                                if(this.$onSuccess.invoke(jSONObject0, this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                this.label = 2;
                                if(this.$onFailure.invoke("Bad response code: " + v, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        catch(Exception exception0) {
                        label_38:
                            this.label = 3;
                            if(this.$onFailure.invoke((exception0.getMessage() == null ? exception0.toString() : exception0.getMessage()), this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        try {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        catch(Exception exception0) {
                            goto label_38;
                        }
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = j.withContext(this.b, remoteSettingsFetcher$doConfigFetch$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

