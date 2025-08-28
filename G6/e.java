package g6;

import N4.m;
import a6.f;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import c6.c;
import com.google.firebase.installations.FirebaseInstallationsException.Status;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.InstallationResponse.ResponseCode;
import com.google.firebase.installations.remote.TokenResult.ResponseCode;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import u4.s;
import y4.a;
import y4.k;

public final class e {
    public final Context a;
    public final c b;
    public final h c;
    public static final Pattern d;
    public static final Charset e;

    static {
        e.d = Pattern.compile("[0-9]+s");
        e.e = Charset.forName("UTF-8");
    }

    public e(Context context0, c c0) {
        super();
        this.a = context0;
        this.b = c0;
        this.c = new h();
    }

    public static URL a(String s) {
        try {
            return new URL("https://firebaseinstallations.googleapis.com/v1/" + s);
        }
        catch(MalformedURLException malformedURLException0) {
            throw new FirebaseInstallationsException(malformedURLException0.getMessage(), Status.UNAVAILABLE);
        }
    }

    public static void b(HttpURLConnection httpURLConnection0, String s, String s1, String s2) {
        InputStream inputStream0 = httpURLConnection0.getErrorStream();
        CharSequence charSequence0 = null;
        if(inputStream0 != null) {
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, e.e));
            try {
                StringBuilder stringBuilder0 = new StringBuilder();
                String s3;
                while((s3 = bufferedReader0.readLine()) != null) {
                    stringBuilder0.append(s3);
                    stringBuilder0.append('\n');
                }
                charSequence0 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", httpURLConnection0.getResponseCode(), httpURLConnection0.getResponseMessage(), stringBuilder0);
                goto label_15;
            }
            catch(IOException unused_ex) {
                goto label_15;
            }
            catch(Throwable throwable0) {
            }
            try {
                bufferedReader0.close();
            }
            catch(IOException unused_ex) {
            }
            throw throwable0;
            try {
            label_15:
                bufferedReader0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        if(!TextUtils.isEmpty(charSequence0)) {
            Log.w("Firebase-Installations", ((String)charSequence0));
            Log.w("Firebase-Installations", "Firebase options used while communicating with Firebase server APIs: " + s1 + ", " + s2 + (TextUtils.isEmpty(s) ? "" : ", " + s));
        }
    }

    public final HttpURLConnection c(URL uRL0, String s) {
        String s1;
        HttpURLConnection httpURLConnection0;
        try {
            httpURLConnection0 = (HttpURLConnection)uRL0.openConnection();
        }
        catch(IOException unused_ex) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
        }
        httpURLConnection0.setConnectTimeout(10000);
        httpURLConnection0.setUseCaches(false);
        httpURLConnection0.setReadTimeout(10000);
        httpURLConnection0.addRequestProperty("Content-Type", "application/json");
        httpURLConnection0.addRequestProperty("Accept", "application/json");
        httpURLConnection0.addRequestProperty("Content-Encoding", "gzip");
        httpURLConnection0.addRequestProperty("Cache-Control", "no-cache");
        Context context0 = this.a;
        httpURLConnection0.addRequestProperty("X-Android-Package", context0.getPackageName());
        f f0 = (f)this.b.get();
        if(f0 != null) {
            try {
                httpURLConnection0.addRequestProperty("x-firebase-client", ((String)m.await(((a6.c)f0).getHeartBeatsHeader())));
            }
            catch(ExecutionException executionException0) {
                Log.w("ContentValues", "Failed to get heartbeats header", executionException0);
            }
            catch(InterruptedException interruptedException0) {
                Thread.currentThread().interrupt();
                Log.w("ContentValues", "Failed to get heartbeats header", interruptedException0);
            }
        }
        try {
            s1 = null;
            byte[] arr_b = a.getPackageCertificateHashBytes(context0, context0.getPackageName());
            if(arr_b == null) {
                Log.e("ContentValues", "Could not get fingerprint hash for package: " + context0.getPackageName());
            }
            else {
                s1 = k.bytesToStringUppercase(arr_b, false);
            }
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.e("ContentValues", "No such package: " + context0.getPackageName(), packageManager$NameNotFoundException0);
        }
        httpURLConnection0.addRequestProperty("X-Android-Cert", s1);
        httpURLConnection0.addRequestProperty("x-goog-api-key", s);
        return httpURLConnection0;
    }

    public g createFirebaseInstallation(String s, String s1, String s2, String s3, String s4) {
        g g0;
        h h0 = this.c;
        if(!h0.isRequestAllowed()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
        }
        URL uRL0 = e.a(("projects/" + s2 + "/installations"));
        int v = 0;
        while(v <= 1) {
            TrafficStats.setThreadStatsTag(0x8001);
            HttpURLConnection httpURLConnection0 = this.c(uRL0, s);
            try {
                httpURLConnection0.setRequestMethod("POST");
                httpURLConnection0.setDoOutput(true);
                if(s4 != null) {
                    httpURLConnection0.addRequestProperty("x-goog-fis-android-iid-migration-auth", s4);
                }
                e.g(httpURLConnection0, s1, s3);
                int v1 = httpURLConnection0.getResponseCode();
                h0.setNextRequestTime(v1);
                if(v1 < 200 || v1 >= 300) {
                    e.b(httpURLConnection0, s3, s, s2);
                    if(v1 == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", Status.TOO_MANY_REQUESTS);
                    }
                    if(v1 >= 500 && v1 < 600) {
                        goto label_31;
                    }
                    else {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        g0 = g.builder().setResponseCode(InstallationResponse.ResponseCode.BAD_CONFIG).build();
                    }
                }
                else {
                    g0 = e.e(httpURLConnection0);
                }
                goto label_28;
            }
            catch(AssertionError | IOException unused_ex) {
                goto label_31;
            }
            catch(Throwable throwable0) {
            }
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            throw throwable0;
        label_28:
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            return g0;
        label_31:
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            ++v;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
    }

    public static long d(String s) {
        s.checkArgument(e.d.matcher(s).matches(), "Invalid Expiration Timestamp.");
        return s == null || s.length() == 0 ? 0L : Long.parseLong(s.substring(0, s.length() - 1));
    }

    public void deleteFirebaseInstallation(String s, String s1, String s2, String s3) {
        URL uRL0 = e.a(("projects/" + s2 + "/installations/" + s1));
        int v = 0;
        while(v <= 1) {
            TrafficStats.setThreadStatsTag(0x8002);
            HttpURLConnection httpURLConnection0 = this.c(uRL0, s);
            try {
                httpURLConnection0.setRequestMethod("DELETE");
                httpURLConnection0.addRequestProperty("Authorization", "FIS_v2 " + s3);
                int v1 = httpURLConnection0.getResponseCode();
                if(v1 == 200 || v1 == 401 || v1 == 404) {
                    goto label_21;
                }
                e.b(httpURLConnection0, null, s, s2);
                if(v1 != 429 && (v1 < 500 || v1 >= 600)) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    throw new FirebaseInstallationsException("Bad config while trying to delete FID", Status.BAD_CONFIG);
                }
            }
            catch(IOException throwable0) {
                httpURLConnection0.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw throwable0;
            }
            catch(Throwable unused_ex) {
            }
            ++v;
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            continue;
        label_21:
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            return;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
    }

    public static g e(HttpURLConnection httpURLConnection0) {
        InputStream inputStream0 = httpURLConnection0.getInputStream();
        JsonReader jsonReader0 = new JsonReader(new InputStreamReader(inputStream0, e.e));
        i i0 = j.builder();
        g6.f f0 = g.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            if(s.equals("name")) {
                f0.setUri(jsonReader0.nextString());
            }
            else if(s.equals("fid")) {
                f0.setFid(jsonReader0.nextString());
            }
            else if(s.equals("refreshToken")) {
                f0.setRefreshToken(jsonReader0.nextString());
            }
            else if(s.equals("authToken")) {
                jsonReader0.beginObject();
                while(jsonReader0.hasNext()) {
                    String s1 = jsonReader0.nextName();
                    if(s1.equals("token")) {
                        i0.setToken(jsonReader0.nextString());
                    }
                    else if(s1.equals("expiresIn")) {
                        i0.setTokenExpirationTimestamp(e.d(jsonReader0.nextString()));
                    }
                    else {
                        jsonReader0.skipValue();
                    }
                }
                f0.setAuthToken(i0.build());
                jsonReader0.endObject();
            }
            else {
                jsonReader0.skipValue();
            }
        }
        jsonReader0.endObject();
        jsonReader0.close();
        inputStream0.close();
        return f0.setResponseCode(InstallationResponse.ResponseCode.OK).build();
    }

    public static j f(HttpURLConnection httpURLConnection0) {
        InputStream inputStream0 = httpURLConnection0.getInputStream();
        JsonReader jsonReader0 = new JsonReader(new InputStreamReader(inputStream0, e.e));
        i i0 = j.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            if(s.equals("token")) {
                i0.setToken(jsonReader0.nextString());
            }
            else if(s.equals("expiresIn")) {
                i0.setTokenExpirationTimestamp(e.d(jsonReader0.nextString()));
            }
            else {
                jsonReader0.skipValue();
            }
        }
        jsonReader0.endObject();
        jsonReader0.close();
        inputStream0.close();
        return i0.setResponseCode(TokenResult.ResponseCode.OK).build();
    }

    public static void g(HttpURLConnection httpURLConnection0, String s, String s1) {
        JSONObject jSONObject0;
        try {
            jSONObject0 = new JSONObject();
            jSONObject0.put("fid", s);
            jSONObject0.put("appId", s1);
            jSONObject0.put("authVersion", "FIS_v2");
            jSONObject0.put("sdkVersion", "a:17.2.0");
        }
        catch(JSONException jSONException0) {
            throw new IllegalStateException(jSONException0);
        }
        e.i(httpURLConnection0, jSONObject0.toString().getBytes("UTF-8"));
    }

    public j generateAuthToken(String s, String s1, String s2, String s3) {
        j j0;
        h h0 = this.c;
        if(!h0.isRequestAllowed()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
        }
        URL uRL0 = e.a(("projects/" + s2 + "/installations/" + s1 + "/authTokens:generate"));
        int v = 0;
        while(v <= 1) {
            TrafficStats.setThreadStatsTag(0x8003);
            HttpURLConnection httpURLConnection0 = this.c(uRL0, s);
            try {
                httpURLConnection0.setRequestMethod("POST");
                httpURLConnection0.addRequestProperty("Authorization", "FIS_v2 " + s3);
                httpURLConnection0.setDoOutput(true);
                e.h(httpURLConnection0);
                int v1 = httpURLConnection0.getResponseCode();
                h0.setNextRequestTime(v1);
                if(v1 >= 200 && v1 < 300) {
                    j0 = e.f(httpURLConnection0);
                    goto label_34;
                }
                e.b(httpURLConnection0, null, s, s2);
                switch(v1) {
                    case 401: 
                    case 404: {
                        j0 = j.builder().setResponseCode(TokenResult.ResponseCode.AUTH_ERROR).build();
                        break;
                    }
                    case 429: {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", Status.TOO_MANY_REQUESTS);
                    label_20:
                        if(v1 < 500 || v1 >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            j0 = j.builder().setResponseCode(TokenResult.ResponseCode.BAD_CONFIG).build();
                            break;
                        }
                        goto label_26;
                    }
                    default: {
                        goto label_20;
                    }
                }
            }
            catch(AssertionError | IOException unused_ex) {
            label_26:
                httpURLConnection0.disconnect();
                TrafficStats.clearThreadStatsTag();
                ++v;
                continue;
            }
            catch(Throwable throwable0) {
                httpURLConnection0.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw throwable0;
            }
        label_34:
            httpURLConnection0.disconnect();
            TrafficStats.clearThreadStatsTag();
            return j0;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
    }

    public static void h(HttpURLConnection httpURLConnection0) {
        JSONObject jSONObject1;
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("sdkVersion", "a:17.2.0");
            jSONObject1 = new JSONObject();
            jSONObject1.put("installation", jSONObject0);
        }
        catch(JSONException jSONException0) {
            throw new IllegalStateException(jSONException0);
        }
        e.i(httpURLConnection0, jSONObject1.toString().getBytes("UTF-8"));
    }

    public static void i(HttpURLConnection httpURLConnection0, byte[] arr_b) {
        OutputStream outputStream0 = httpURLConnection0.getOutputStream();
        if(outputStream0 == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream0 = new GZIPOutputStream(outputStream0);
        try {
            gZIPOutputStream0.write(arr_b);
        }
        catch(Throwable throwable0) {
            try {
                gZIPOutputStream0.close();
                outputStream0.close();
            }
            catch(IOException unused_ex) {
            }
            throw throwable0;
        }
        try {
            gZIPOutputStream0.close();
            outputStream0.close();
        }
        catch(IOException unused_ex) {
        }
    }
}

