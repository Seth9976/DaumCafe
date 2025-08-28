package com.google.firebase.crashlytics.internal.settings;

import I5.g;
import P5.c;
import com.google.firebase.crashlytics.internal.common.i;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

public final class a {
    public final File a;

    public a(c c0) {
        super();
        this.a = c0.getCommonFile("com.crashlytics.settings.json");
    }

    public JSONObject readCachedSettings() {
        JSONObject jSONObject1;
        FileInputStream fileInputStream0;
        g.getLogger().d("Checking for cached settings...");
        JSONObject jSONObject0 = null;
        try {
            File file0 = this.a;
            if(file0.exists()) {
                fileInputStream0 = new FileInputStream(file0);
                jSONObject1 = new JSONObject(i.streamToString(fileInputStream0));
                jSONObject0 = fileInputStream0;
            }
            else {
                goto label_10;
            }
            goto label_26;
        }
        catch(Exception exception0) {
            goto label_14;
        }
        catch(Throwable throwable0) {
            fileInputStream0 = null;
            throwable1 = throwable0;
            i.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
            throw throwable1;
        }
        try {
            jSONObject1 = new JSONObject(i.streamToString(fileInputStream0));
            jSONObject0 = fileInputStream0;
            goto label_26;
        }
        catch(Exception exception0) {
            goto label_15;
            try {
            label_10:
                g.getLogger().v("Settings file does not exist.");
                jSONObject1 = null;
                goto label_26;
            }
            catch(Exception exception0) {
            }
            catch(Throwable throwable0) {
                fileInputStream0 = null;
                throwable1 = throwable0;
                i.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
                throw throwable1;
            }
        label_14:
            fileInputStream0 = null;
            try {
            label_15:
                g.getLogger().e("Failed to fetch cached settings", exception0);
                goto label_19;
            }
            catch(Throwable throwable1) {
            }
            i.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
            throw throwable1;
        }
        catch(Throwable throwable1) {
            i.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
            throw throwable1;
        }
    label_19:
        i.closeOrLog(fileInputStream0, "Error while closing settings cache file.");
        return null;
    label_26:
        i.closeOrLog(((Closeable)jSONObject0), "Error while closing settings cache file.");
        return jSONObject1;
    }

    public void writeCachedSettings(long v, JSONObject jSONObject0) {
        FileWriter fileWriter1;
        FileWriter fileWriter0;
        g.getLogger().v("Writing settings to cache file...");
        if(jSONObject0 != null) {
            try {
                fileWriter0 = null;
                jSONObject0.put("expires_at", v);
                fileWriter1 = new FileWriter(this.a);
                goto label_8;
            }
            catch(Exception exception0) {
                goto label_13;
                try {
                label_8:
                    fileWriter1.write(jSONObject0.toString());
                    fileWriter1.flush();
                    goto label_23;
                }
                catch(Exception exception0) {
                }
                catch(Throwable throwable0) {
                    fileWriter0 = fileWriter1;
                    i.closeOrLog(fileWriter0, "Failed to close settings writer.");
                    throw throwable0;
                }
                fileWriter0 = fileWriter1;
                try {
                label_13:
                    g.getLogger().e("Failed to cache settings", exception0);
                    goto label_17;
                }
                catch(Throwable throwable0) {
                }
                i.closeOrLog(fileWriter0, "Failed to close settings writer.");
                throw throwable0;
            }
            catch(Throwable throwable0) {
                i.closeOrLog(fileWriter0, "Failed to close settings writer.");
                throw throwable0;
            }
        label_17:
            i.closeOrLog(fileWriter0, "Failed to close settings writer.");
            return;
        label_23:
            i.closeOrLog(fileWriter1, "Failed to close settings writer.");
        }
    }
}

