package com.google.firebase.crashlytics.internal.common;

import I5.g;
import android.annotation.SuppressLint;
import android.app.ActivityManager.MemoryInfo;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public final class i {
    public static final int DEVICE_STATE_BETAOS = 8;
    public static final int DEVICE_STATE_COMPROMISEDLIBRARIES = 0x20;
    public static final int DEVICE_STATE_DEBUGGERATTACHED = 4;
    public static final int DEVICE_STATE_ISSIMULATOR = 1;
    public static final int DEVICE_STATE_JAILBROKEN = 2;
    public static final int DEVICE_STATE_VENDORINTERNAL = 16;
    public static final String LEGACY_SHARED_PREFS_NAME = "com.crashlytics.prefs";
    public static final String SHARED_PREFS_NAME = "com.google.firebase.crashlytics";
    public static final char[] a;

    static {
        i.a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public i() {
        super();
    }

    public static long calculateFreeRamInBytes(Context context0) {
        ActivityManager.MemoryInfo activityManager$MemoryInfo0 = new ActivityManager.MemoryInfo();
        ((ActivityManager)context0.getSystemService("activity")).getMemoryInfo(activityManager$MemoryInfo0);
        return activityManager$MemoryInfo0.availMem;
    }

    public static long calculateTotalRamInBytes(Context context0) {
        ActivityManager.MemoryInfo activityManager$MemoryInfo0;
        Class class0 = i.class;
        __monitor_enter(class0);
        try {
            activityManager$MemoryInfo0 = new ActivityManager.MemoryInfo();
            ((ActivityManager)context0.getSystemService("activity")).getMemoryInfo(activityManager$MemoryInfo0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return activityManager$MemoryInfo0.totalMem;
    }

    public static long calculateUsedDiskSpaceInBytes(String s) {
        StatFs statFs0 = new StatFs(s);
        long v = (long)statFs0.getBlockSize();
        return ((long)statFs0.getBlockCount()) * v - v * ((long)statFs0.getAvailableBlocks());
    }

    @SuppressLint({"MissingPermission"})
    public static boolean canTryConnection(Context context0) {
        if(i.checkPermission(context0, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo networkInfo0 = ((ConnectivityManager)context0.getSystemService("connectivity")).getActiveNetworkInfo();
            return networkInfo0 != null && networkInfo0.isConnectedOrConnecting();
        }
        return true;
    }

    public static boolean checkPermission(Context context0, String s) {
        return context0.checkCallingOrSelfPermission(s) == 0;
    }

    public static void closeOrLog(Closeable closeable0, String s) {
        if(closeable0 != null) {
            try {
                closeable0.close();
            }
            catch(IOException iOException0) {
                g.getLogger().e(s, iOException0);
            }
        }
    }

    public static void closeQuietly(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(RuntimeException runtimeException0) {
            }
            catch(Exception unused_ex) {
                return;
            }
            throw runtimeException0;
        }
    }

    public static String createInstanceIdFrom(String[] arr_s) {
        if(arr_s != null && arr_s.length != 0) {
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                if(s != null) {
                    arrayList0.add(s.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList0);
            StringBuilder stringBuilder0 = new StringBuilder();
            for(Object object0: arrayList0) {
                stringBuilder0.append(((String)object0));
            }
            String s1 = stringBuilder0.toString();
            return s1.length() <= 0 ? null : i.sha1(s1);
        }
        return null;
    }

    public static boolean getBooleanResourceValue(Context context0, String s, boolean z) {
        if(context0 != null) {
            Resources resources0 = context0.getResources();
            if(resources0 != null) {
                int v = i.getResourcesIdentifier(context0, s, "bool");
                if(v > 0) {
                    return resources0.getBoolean(v);
                }
                int v1 = i.getResourcesIdentifier(context0, s, "string");
                return v1 <= 0 ? z : Boolean.parseBoolean(context0.getString(v1));
            }
        }
        return z;
    }

    public static List getBuildIdInfo(Context context0) {
        List list0 = new ArrayList();
        int v = i.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int v1 = i.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int v2 = i.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if(v != 0 && v1 != 0 && v2 != 0) {
            String[] arr_s = context0.getResources().getStringArray(v);
            String[] arr_s1 = context0.getResources().getStringArray(v1);
            String[] arr_s2 = context0.getResources().getStringArray(v2);
            if(arr_s.length == arr_s2.length && arr_s1.length == arr_s2.length) {
                for(int v3 = 0; v3 < arr_s2.length; ++v3) {
                    ((ArrayList)list0).add(new f(arr_s[v3], arr_s1[v3], arr_s2[v3]));
                }
                return list0;
            }
            g.getLogger().d(String.format("Lengths did not match: %d %d %d", ((int)arr_s.length), ((int)arr_s1.length), ((int)arr_s2.length)));
            return list0;
        }
        g.getLogger().d(String.format("Could not find resources: %d %d %d", v, v1, v2));
        return list0;
    }

    public static int getCpuArchitectureInt() {
        return CommonUtils.Architecture.getValue().ordinal();
    }

    public static int getDeviceState() {
        int v = i.isEmulator();
        if(i.isRooted()) {
            v |= 2;
        }
        return i.isDebuggerAttached() ? v | 4 : v;
    }

    public static SharedPreferences getLegacySharedPrefs(Context context0) {
        return context0.getSharedPreferences("com.crashlytics.prefs", 0);
    }

    public static String getMappingFileId(Context context0) {
        int v = i.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if(v == 0) {
            v = i.getResourcesIdentifier(context0, "com.crashlytics.android.build_id", "string");
        }
        return v == 0 ? null : context0.getResources().getString(v);
    }

    // 去混淆评级： 低(20)
    public static boolean getProximitySensorEnabled(Context context0) {
        return i.isEmulator() ? false : ((SensorManager)context0.getSystemService("sensor")).getDefaultSensor(8) != null;
    }

    public static String getResourcePackageName(Context context0) {
        int v = context0.getApplicationContext().getApplicationInfo().icon;
        if(v > 0) {
            try {
                String s = context0.getResources().getResourcePackageName(v);
                return "android".equals(s) ? context0.getPackageName() : s;
            }
            catch(Resources.NotFoundException unused_ex) {
                return context0.getPackageName();
            }
        }
        return context0.getPackageName();
    }

    public static int getResourcesIdentifier(Context context0, String s, String s1) {
        return context0.getResources().getIdentifier(s, s1, i.getResourcePackageName(context0));
    }

    public static SharedPreferences getSharedPrefs(Context context0) {
        return context0.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static String hexify(byte[] arr_b) {
        char[] arr_c = new char[arr_b.length * 2];
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v];
            arr_c[v * 2] = i.a[(v1 & 0xFF) >>> 4];
            arr_c[v * 2 + 1] = i.a[v1 & 15];
        }
        return new String(arr_c);
    }

    public static boolean isAppDebuggable(Context context0) {
        return (context0.getApplicationInfo().flags & 2) != 0;
    }

    // 去混淆评级： 低(20)
    public static boolean isDebuggerAttached() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    // 去混淆评级： 低(30)
    public static boolean isEmulator() {
        return Build.PRODUCT.contains("sdk") || (Build.HARDWARE.contains("goldfish") || Build.HARDWARE.contains("ranchu"));
    }

    @Deprecated
    public static boolean isLoggingEnabled(Context context0) {
        return false;
    }

    public static boolean isRooted() {
        boolean z = i.isEmulator();
        if(!z && Build.TAGS != null && Build.TAGS.contains("test-keys")) {
            return true;
        }
        return new File("/system/app/Superuser.apk").exists() ? true : !z && new File("/system/xbin/su").exists();
    }

    public static boolean nullSafeEquals(String s, String s1) {
        return s == null ? s1 == null : s.equals(s1);
    }

    public static String padWithZerosToMaxIntWidth(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("value must be zero or greater");
        }
        return String.format(Locale.US, "%1$10s", v).replace(' ', '0');
    }

    public static String sha1(String s) {
        MessageDigest messageDigest0;
        byte[] arr_b = s.getBytes();
        try {
            messageDigest0 = MessageDigest.getInstance("SHA-1");
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            g.getLogger().e("Could not create hashing algorithm: SHA-1, returning empty string.", noSuchAlgorithmException0);
            return "";
        }
        messageDigest0.update(arr_b);
        return i.hexify(messageDigest0.digest());
    }

    public static String streamToString(InputStream inputStream0) {
        Scanner scanner0 = new Scanner(inputStream0).useDelimiter("\\A");
        return scanner0.hasNext() ? scanner0.next() : "";
    }
}

