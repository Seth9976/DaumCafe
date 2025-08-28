package y4;

import A4.c;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import u4.s;

public abstract class q {
    public static final int a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;
    public static final Method f;
    public static final Method g;
    public static final Method h;
    public static final Method i;

    static {
        Method method7;
        Method method6;
        Method method5;
        Method method4;
        Method method3;
        Method method2;
        Class class1;
        Method method1;
        Class class0 = WorkSource.class;
        q.a = Process.myUid();
        Method method0 = null;
        try {
            method1 = null;
            method1 = class0.getMethod("add", Integer.TYPE);
        }
        catch(Exception unused_ex) {
        }
        try {
            q.b = method1;
            class1 = String.class;
            method2 = null;
            method2 = class0.getMethod("add", Integer.TYPE, class1);
        }
        catch(Exception unused_ex) {
        }
        try {
            q.c = method2;
            method3 = null;
            method3 = class0.getMethod("size", null);
        }
        catch(Exception unused_ex) {
        }
        try {
            q.d = method3;
            method4 = null;
            method4 = class0.getMethod("get", Integer.TYPE);
        }
        catch(Exception unused_ex) {
        }
        try {
            q.e = method4;
            method5 = null;
            method5 = class0.getMethod("getName", Integer.TYPE);
        }
        catch(Exception unused_ex) {
        }
        try {
            q.f = method5;
            method6 = class0.getMethod("createWorkChain", null);
        }
        catch(Exception exception0) {
            Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", exception0);
            method6 = null;
        }
        try {
            q.g = method6;
            method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, class1);
        }
        catch(Exception exception1) {
            Log.w("WorkSourceUtil", "Missing WorkChain class", exception1);
            method7 = null;
        }
        try {
            q.h = method7;
            method0 = class0.getMethod("isEmpty", null);
            method0.setAccessible(true);
        }
        catch(Exception unused_ex) {
        }
        q.i = method0;
    }

    public static void add(WorkSource workSource0, int v, String s) {
        Method method0 = q.c;
        if(method0 != null) {
            if(s == null) {
                s = "";
            }
            try {
                method0.invoke(workSource0, v, s);
            }
            catch(Exception exception0) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", exception0);
            }
            return;
        }
        Method method1 = q.b;
        if(method1 != null) {
            try {
                method1.invoke(workSource0, v);
            }
            catch(Exception exception1) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", exception1);
            }
        }
    }

    public static WorkSource fromPackage(Context context0, String s) {
        ApplicationInfo applicationInfo0;
        if(context0 != null && context0.getPackageManager() != null && s != null) {
            try {
                applicationInfo0 = c.packageManager(context0).getApplicationInfo(s, 0);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                Log.e("WorkSourceUtil", "Could not find package: " + s);
                return null;
            }
            if(applicationInfo0 == null) {
                Log.e("WorkSourceUtil", "Could not get applicationInfo from package: " + s);
                return null;
            }
            int v = applicationInfo0.uid;
            WorkSource workSource0 = new WorkSource();
            q.add(workSource0, v, s);
            return workSource0;
        }
        return null;
    }

    public static WorkSource fromPackageAndModuleExperimentalPi(Context context0, String s, String s1) {
        ApplicationInfo applicationInfo0;
        int v;
        if(context0 != null && context0.getPackageManager() != null && s1 != null && s != null) {
            try {
                v = -1;
                applicationInfo0 = c.packageManager(context0).getApplicationInfo(s, 0);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                Log.e("WorkSourceUtil", "Could not find package: " + s);
                goto label_10;
            }
            if(applicationInfo0 == null) {
                Log.e("WorkSourceUtil", "Could not get applicationInfo from package: " + s);
            }
            else {
                v = applicationInfo0.uid;
            }
        label_10:
            if(v < 0) {
                return null;
            }
            WorkSource workSource0 = new WorkSource();
            Method method0 = q.g;
            if(method0 != null) {
                Method method1 = q.h;
                if(method1 != null) {
                    try {
                        Object object0 = method0.invoke(workSource0, null);
                        int v1 = q.a;
                        if(v != v1) {
                            method1.invoke(object0, v, s);
                        }
                        method1.invoke(object0, v1, s1);
                        return workSource0;
                    }
                    catch(Exception exception0) {
                    }
                    Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", exception0);
                    return workSource0;
                }
            }
            q.add(workSource0, v, s);
            return workSource0;
        }
        Log.w("WorkSourceUtil", "Unexpected null arguments");
        return null;
    }

    public static int get(WorkSource workSource0, int v) {
        Method method0 = q.e;
        if(method0 != null) {
            try {
                Object object0 = method0.invoke(workSource0, v);
                s.checkNotNull(object0);
                return (int)(((Integer)object0));
            }
            catch(Exception exception0) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", exception0);
            }
        }
        return 0;
    }

    public static String getName(WorkSource workSource0, int v) {
        Method method0 = q.f;
        if(method0 != null) {
            try {
                return (String)method0.invoke(workSource0, v);
            }
            catch(Exception exception0) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", exception0);
            }
        }
        return null;
    }

    public static List getNames(WorkSource workSource0) {
        List list0 = new ArrayList();
        int v1 = workSource0 == null ? 0 : q.size(workSource0);
        if(v1 != 0) {
            for(int v = 0; v < v1; ++v) {
                String s = q.getName(workSource0, v);
                if(!o.isEmptyOrWhitespace(s)) {
                    s.checkNotNull(s);
                    ((ArrayList)list0).add(s);
                }
            }
        }
        return list0;
    }

    public static boolean hasWorkSourcePermission(Context context0) {
        if(context0 == null) {
            return false;
        }
        return context0.getPackageManager() == null ? false : c.packageManager(context0).checkPermission("android.permission.UPDATE_DEVICE_STATS", context0.getPackageName()) == 0;
    }

    public static boolean isEmpty(WorkSource workSource0) {
        Method method0 = q.i;
        if(method0 != null) {
            try {
                Object object0 = method0.invoke(workSource0, null);
                s.checkNotNull(object0);
                return ((Boolean)object0).booleanValue();
            }
            catch(Exception exception0) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", exception0);
            }
        }
        return q.size(workSource0) == 0;
    }

    public static int size(WorkSource workSource0) {
        Method method0 = q.d;
        if(method0 != null) {
            try {
                Object object0 = method0.invoke(workSource0, null);
                s.checkNotNull(object0);
                return (int)(((Integer)object0));
            }
            catch(Exception exception0) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", exception0);
            }
        }
        return 0;
    }
}

