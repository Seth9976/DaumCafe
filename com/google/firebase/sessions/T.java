package com.google.firebase.sessions;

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
import y4.n;

public final class t {
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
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
            String s1 = ((ActivityManager.RunningAppProcessInfo)object2).processName;
            A.checkNotNullExpressionValue(s1, "runningAppProcessInfo.processName");
            list1.add(new s(s1, ((ActivityManager.RunningAppProcessInfo)object2).pid, ((ActivityManager.RunningAppProcessInfo)object2).importance, A.areEqual(((ActivityManager.RunningAppProcessInfo)object2).processName, s)));
        }
        return list1;
    }

    public final s getCurrentProcessDetails(Context context0) {
        A.checkNotNullParameter(context0, "context");
        int v = Process.myPid();
        for(Object object0: this.getAppProcessDetails(context0)) {
            if(((s)object0).getPid() == v) {
                return ((s)object0) == null ? new s(this.getProcessName$com_google_firebase_firebase_sessions(), v, 0, false) : ((s)object0);
            }
            if(false) {
                break;
            }
        }
        return new s(this.getProcessName$com_google_firebase_firebase_sessions(), v, 0, false);
    }

    public final String getProcessName$com_google_firebase_firebase_sessions() {
        if(Build.VERSION.SDK_INT >= 33) {
            String s = Process.myProcessName();
            A.checkNotNullExpressionValue(s, "myProcessName()");
            return s;
        }
        String s1 = Application.getProcessName();
        if(s1 != null) {
            return s1;
        }
        String s2 = n.getMyProcessName();
        return s2 == null ? "" : s2;
    }
}

