package L5;

import I5.g;
import P5.c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class i {
    public final c a;
    public static final Charset b;

    static {
        i.b = Charset.forName("UTF-8");
    }

    public i(c c0) {
        super();
        this.a = c0;
    }

    public static HashMap a(String s) {
        JSONObject jSONObject0 = new JSONObject(s);
        HashMap hashMap0 = new HashMap();
        Iterator iterator0 = jSONObject0.keys();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s1 = (String)object0;
            hashMap0.put(s1, (jSONObject0.isNull(s1) ? null : jSONObject0.optString(s1, null)));
        }
        return hashMap0;
    }

    public static ArrayList b(String s) {
        JSONArray jSONArray0 = new JSONObject(s).getJSONArray("rolloutsState");
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < jSONArray0.length(); ++v) {
            String s1 = jSONArray0.getString(v);
            try {
                JSONObject jSONObject0 = new JSONObject(s1);
                arrayList0.add(r.create(jSONObject0.getString("rolloutId"), jSONObject0.getString("parameterKey"), jSONObject0.getString("parameterValue"), jSONObject0.getString("variantId"), jSONObject0.getLong("templateVersion")));
            }
            catch(Exception exception0) {
                g.getLogger().w("Failed de-serializing rollouts state. " + s1, exception0);
            }
        }
        return arrayList0;
    }

    public final Map c(String s, boolean z) {
        Map map0;
        Exception exception1;
        FileInputStream fileInputStream1;
        FileInputStream fileInputStream0;
        File file0 = z ? this.getInternalKeysFileForSession(s) : this.getKeysFileForSession(s);
        if(file0.exists() && file0.length() != 0L) {
            try {
                fileInputStream0 = null;
                fileInputStream1 = null;
                fileInputStream1 = new FileInputStream(file0);
            }
            catch(Exception exception0) {
                exception1 = exception0;
                goto label_14;
            }
            catch(Throwable throwable0) {
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close user metadata file.");
                throw throwable0;
            }
            try {
                map0 = i.a(com.google.firebase.crashlytics.internal.common.i.streamToString(fileInputStream1));
                goto label_22;
            }
            catch(Exception exception1) {
                try {
                label_14:
                    g.getLogger().w("Error deserializing user metadata.", exception1);
                    i.e(file0);
                }
                catch(Throwable throwable0) {
                    fileInputStream0 = fileInputStream1;
                    com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close user metadata file.");
                    throw throwable0;
                }
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream1, "Failed to close user metadata file.");
                return Collections.emptyMap();
            }
            catch(Throwable throwable0) {
                fileInputStream0 = fileInputStream1;
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close user metadata file.");
            throw throwable0;
        label_22:
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream1, "Failed to close user metadata file.");
            return map0;
        }
        i.e(file0);
        return Collections.emptyMap();
    }

    public static String d(List list0) {
        HashMap hashMap0 = new HashMap();
        JSONArray jSONArray0 = new JSONArray();
        for(int v = 0; v < list0.size(); ++v) {
            Object object0 = list0.get(v);
            String s = ((X5.c)r.ROLLOUT_ASSIGNMENT_JSON_ENCODER).encode(object0);
            try {
                jSONArray0.put(new JSONObject(s));
            }
            catch(JSONException jSONException0) {
                g.getLogger().w("Exception parsing rollout assignment!", jSONException0);
            }
        }
        hashMap0.put("rolloutsState", jSONArray0);
        return new JSONObject(hashMap0).toString();
    }

    public static void e(File file0) {
        if(file0.exists() && file0.delete()) {
            g.getLogger().i("Deleted corrupt file: " + file0.getAbsolutePath());
        }
    }

    public File getInternalKeysFileForSession(String s) {
        return this.a.getSessionFile(s, "internal-keys");
    }

    public File getKeysFileForSession(String s) {
        return this.a.getSessionFile(s, "keys");
    }

    public File getRolloutsStateForSession(String s) {
        return this.a.getSessionFile(s, "rollouts-state");
    }

    public File getUserDataFileForSession(String s) {
        return this.a.getSessionFile(s, "user-data");
    }

    public Map readKeyData(String s) {
        return this.c(s, false);
    }

    public List readRolloutsState(String s) {
        List list0;
        FileInputStream fileInputStream0;
        File file0 = this.getRolloutsStateForSession(s);
        if(file0.exists() && file0.length() != 0L) {
            try {
                try {
                    fileInputStream0 = null;
                    fileInputStream0 = new FileInputStream(file0);
                    list0 = i.b(com.google.firebase.crashlytics.internal.common.i.streamToString(fileInputStream0));
                    g.getLogger().d("Loaded rollouts state:\n" + list0 + "\nfor session " + s);
                    goto label_15;
                }
                catch(Exception exception0) {
                }
                g.getLogger().w("Error deserializing rollouts state.", exception0);
                i.e(file0);
            }
            catch(Throwable throwable0) {
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close rollouts state file.");
                throw throwable0;
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close rollouts state file.");
            return Collections.emptyList();
        label_15:
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close rollouts state file.");
            return list0;
        }
        i.e(file0);
        return Collections.emptyList();
    }

    public String readUserId(String s) {
        String s1;
        FileInputStream fileInputStream1;
        File file0 = this.getUserDataFileForSession(s);
        FileInputStream fileInputStream0 = null;
        if(file0.exists() && file0.length() != 0L) {
            try {
                fileInputStream1 = null;
                fileInputStream1 = new FileInputStream(file0);
                goto label_8;
            }
            catch(Exception exception0) {
                goto label_13;
            }
            catch(Throwable throwable0) {
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close user metadata file.");
            throw throwable0;
            try {
                try {
                label_8:
                    JSONObject jSONObject0 = new JSONObject(com.google.firebase.crashlytics.internal.common.i.streamToString(fileInputStream1));
                    s1 = jSONObject0.isNull("userId") ? null : jSONObject0.optString("userId", null);
                    g.getLogger().d("Loaded userId " + s1 + " for session " + s);
                    goto label_21;
                }
                catch(Exception exception0) {
                }
            label_13:
                g.getLogger().w("Error deserializing user metadata.", exception0);
                i.e(file0);
            }
            catch(Throwable throwable0) {
                fileInputStream0 = fileInputStream1;
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream0, "Failed to close user metadata file.");
                throw throwable0;
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream1, "Failed to close user metadata file.");
            return null;
        label_21:
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(fileInputStream1, "Failed to close user metadata file.");
            return s1;
        }
        g.getLogger().d("No userId set for session " + s);
        i.e(file0);
        return null;
    }

    public void writeKeyData(String s, Map map0) {
        this.writeKeyData(s, map0, false);
    }

    public void writeKeyData(String s, Map map0, boolean z) {
        BufferedWriter bufferedWriter1;
        String s1;
        BufferedWriter bufferedWriter0;
        File file0 = z ? this.getInternalKeysFileForSession(s) : this.getKeysFileForSession(s);
        try {
            bufferedWriter0 = null;
            s1 = new JSONObject(map0).toString();
            bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0), i.b));
            goto label_7;
        }
        catch(Exception exception0) {
            goto label_12;
            try {
            label_7:
                bufferedWriter1.write(s1);
                bufferedWriter1.flush();
                goto label_23;
            }
            catch(Exception exception0) {
            }
            catch(Throwable throwable0) {
                bufferedWriter0 = bufferedWriter1;
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close key/value metadata file.");
                throw throwable0;
            }
            bufferedWriter0 = bufferedWriter1;
            try {
            label_12:
                g.getLogger().w("Error serializing key/value metadata.", exception0);
                i.e(file0);
                goto label_17;
            }
            catch(Throwable throwable0) {
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close key/value metadata file.");
            throw throwable0;
        }
        catch(Throwable throwable0) {
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close key/value metadata file.");
            throw throwable0;
        }
    label_17:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close key/value metadata file.");
        return;
    label_23:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter1, "Failed to close key/value metadata file.");
    }

    public void writeRolloutState(String s, List list0) {
        BufferedWriter bufferedWriter1;
        String s1;
        BufferedWriter bufferedWriter0;
        File file0 = this.getRolloutsStateForSession(s);
        if(list0.isEmpty()) {
            i.e(file0);
            return;
        }
        try {
            bufferedWriter0 = null;
            s1 = i.d(list0);
            bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0), i.b));
            goto label_10;
        }
        catch(Exception exception0) {
            goto label_15;
            try {
            label_10:
                bufferedWriter1.write(s1);
                bufferedWriter1.flush();
                goto label_26;
            }
            catch(Exception exception0) {
            }
            catch(Throwable throwable0) {
                bufferedWriter0 = bufferedWriter1;
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close rollouts state file.");
                throw throwable0;
            }
            bufferedWriter0 = bufferedWriter1;
            try {
            label_15:
                g.getLogger().w("Error serializing rollouts state.", exception0);
                i.e(file0);
                goto label_20;
            }
            catch(Throwable throwable0) {
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close rollouts state file.");
            throw throwable0;
        }
        catch(Throwable throwable0) {
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close rollouts state file.");
            throw throwable0;
        }
    label_20:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close rollouts state file.");
        return;
    label_26:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter1, "Failed to close rollouts state file.");
    }

    public void writeUserData(String s, String s1) {
        BufferedWriter bufferedWriter1;
        h h0;
        File file0 = this.getUserDataFileForSession(s);
        BufferedWriter bufferedWriter0 = null;
        try {
            h0 = new h();  // 初始化器: Lorg/json/JSONObject;-><init>()V
            h0.put("userId", s1);
            bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0), i.b));
            goto label_8;
        }
        catch(Exception exception0) {
            goto label_13;
            try {
            label_8:
                bufferedWriter1.write(h0.toString());
                bufferedWriter1.flush();
                goto label_23;
            }
            catch(Exception exception0) {
            }
            catch(Throwable throwable0) {
                bufferedWriter0 = bufferedWriter1;
                com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
                throw throwable0;
            }
            bufferedWriter0 = bufferedWriter1;
            try {
            label_13:
                g.getLogger().w("Error serializing user metadata.", exception0);
                goto label_17;
            }
            catch(Throwable throwable0) {
            }
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
            throw throwable0;
        }
        catch(Throwable throwable0) {
            com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
            throw throwable0;
        }
    label_17:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter0, "Failed to close user metadata file.");
        return;
    label_23:
        com.google.firebase.crashlytics.internal.common.i.closeOrLog(bufferedWriter1, "Failed to close user metadata file.");
    }
}

