package f6;

import A5.i;
import com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import jeb.synthetic.TWR;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    public File a;
    public final i b;

    public d(i i0) {
        super();
        this.b = i0;
    }

    public final File a() {
        if(this.a == null) {
            __monitor_enter(this);
            try {
                if(this.a == null) {
                    this.a = new File(this.b.getApplicationContext().getFilesDir(), "PersistedInstallation." + this.b.getPersistenceKey() + ".json");
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.a;
    }

    public void clearForTesting() {
        this.a().delete();
    }

    public f insertOrUpdatePersistedInstallationEntry(f f0) {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("Fid", f0.getFirebaseInstallationId());
            jSONObject0.put("Status", f0.getRegistrationStatus().ordinal());
            jSONObject0.put("AuthToken", f0.getAuthToken());
            jSONObject0.put("RefreshToken", f0.getRefreshToken());
            jSONObject0.put("TokenCreationEpochInSecs", f0.getTokenCreationEpochInSecs());
            jSONObject0.put("ExpiresInSecs", f0.getExpiresInSecs());
            jSONObject0.put("FisError", f0.getFisError());
            File file0 = File.createTempFile("PersistedInstallation", "tmp", this.b.getApplicationContext().getFilesDir());
            FileOutputStream fileOutputStream0 = new FileOutputStream(file0);
            fileOutputStream0.write(jSONObject0.toString().getBytes("UTF-8"));
            fileOutputStream0.close();
            file0.renameTo(this.a());
        }
        catch(JSONException | IOException unused_ex) {
        }
        return f0;
    }

    public f readPersistedInstallationEntryValue() {
        JSONObject jSONObject0;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        byte[] arr_b = new byte[0x4000];
        try {
            FileInputStream fileInputStream0 = new FileInputStream(this.a());
            try {
                int v;
                while((v = fileInputStream0.read(arr_b, 0, 0x4000)) >= 0) {
                    byteArrayOutputStream0.write(arr_b, 0, v);
                }
                jSONObject0 = new JSONObject(byteArrayOutputStream0.toString());
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(fileInputStream0, throwable0);
                throw throwable0;
            }
            fileInputStream0.close();
        }
        catch(IOException | JSONException unused_ex) {
            jSONObject0 = new JSONObject();
        }
        String s = jSONObject0.optString("Fid", null);
        int v1 = jSONObject0.optInt("Status", PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String s1 = jSONObject0.optString("AuthToken", null);
        String s2 = jSONObject0.optString("RefreshToken", null);
        long v2 = jSONObject0.optLong("TokenCreationEpochInSecs", 0L);
        long v3 = jSONObject0.optLong("ExpiresInSecs", 0L);
        String s3 = jSONObject0.optString("FisError", null);
        return f.builder().setFirebaseInstallationId(s).setRegistrationStatus(PersistedInstallation.RegistrationStatus.values()[v1]).setAuthToken(s1).setRefreshToken(s2).setTokenCreationEpochInSecs(v2).setExpiresInSecs(v3).setFisError(s3).build();
    }
}

