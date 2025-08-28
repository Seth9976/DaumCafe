package I5;

import M5.m1;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final m1 buildProcessDetails(String s) {
        A.checkNotNullParameter(s, "processName");
        return i.buildProcessDetails$default(this, s, 0, 0, false, 14, null);
    }

    public final m1 buildProcessDetails(String s, int v) {
        A.checkNotNullParameter(s, "processName");
        return i.buildProcessDetails$default(this, s, v, 0, false, 12, null);
    }

    public final m1 buildProcessDetails(String s, int v, int v1) {
        A.checkNotNullParameter(s, "processName");
        return i.buildProcessDetails$default(this, s, v, v1, false, 8, null);
    }

    public final m1 buildProcessDetails(String s, int v, int v1, boolean z) {
        A.checkNotNullParameter(s, "processName");
        m1 m10 = m1.builder().setProcessName(s).setPid(v).setImportance(v1).setDefaultProcess(z).build();
        A.checkNotNullExpressionValue(m10, "builder()\n      .setProc…ltProcess)\n      .build()");
        return m10;
    }

    public static m1 buildProcessDetails$default(i i0, String s, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        if((v2 & 8) != 0) {
            z = false;
        }
        return i0.buildProcessDetails(s, v, v1, z);
    }

    public final List getAppProcessDetails(Context context0) {
        A.checkNotNullParameter(context0, "context");
        int v = context0.getApplicationInfo().uid;
        String s = context0.getApplicationInfo().processName;
        Object object0 = context0.getSystemService("activity");
        List list0 = null;
        ActivityManager activityManager0 = object0 instanceof ActivityManager ? ((ActivityManager)object0) : null;
        if(activityManager0 != null) {
            list0 = activityManager0.getRunningAppProcesses();
        }
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        Iterable iterable0 = s0.filterNotNull(list0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: iterable0) {
            if(((ActivityManager.RunningAppProcessInfo)object1).uid == v) {
                arrayList0.add(object1);
            }
        }
        List list1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object2: arrayList0) {
            list1.add(m1.builder().setProcessName(((ActivityManager.RunningAppProcessInfo)object2).processName).setPid(((ActivityManager.RunningAppProcessInfo)object2).pid).setImportance(((ActivityManager.RunningAppProcessInfo)object2).importance).setDefaultProcess(A.areEqual(((ActivityManager.RunningAppProcessInfo)object2).processName, s)).build());
        }
        return list1;
    }

    public final m1 getCurrentProcessDetails(Context context0) {
        String s;
        Object object0 = null;
        A.checkNotNullParameter(context0, "context");
        int v = Process.myPid();
        for(Object object1: this.getAppProcessDetails(context0)) {
            if(((m1)object1).getPid() == v) {
                object0 = object1;
                break;
            }
        }
        if(((m1)object0) == null) {
            if(Build.VERSION.SDK_INT >= 33) {
                s = Process.myProcessName();
                A.checkNotNullExpressionValue(s, "{\n      Process.myProcessName()\n    }");
                return i.buildProcessDetails$default(this, s, v, 0, false, 12, null);
            }
            s = Application.getProcessName();
            if(s == null) {
                s = "";
            }
            return i.buildProcessDetails$default(this, s, v, 0, false, 12, null);
        }
        return (m1)object0;
    }
}

