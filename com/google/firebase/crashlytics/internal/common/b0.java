package com.google.firebase.crashlytics.internal.common;

import D0.d;
import L5.g;
import L5.v;
import M5.F1;
import M5.J0;
import M5.M0;
import M5.P0;
import M5.Q0;
import M5.o1;
import M5.s1;
import M5.y1;
import M5.z1;
import N4.j;
import N4.m;
import P5.b;
import P5.c;
import Q5.a;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.firebase.crashlytics.internal.settings.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

public final class b0 implements J {
    public final K a;
    public final b b;
    public final a c;
    public final g d;
    public final v e;
    public final W f;

    public b0(K k0, b b0, a a0, g g0, v v0, W w0) {
        super();
        this.a = k0;
        this.b = b0;
        this.c = a0;
        this.d = g0;
        this.e = v0;
        this.f = w0;
    }

    public static z1 a(z1 z10, g g0, v v0) {
        o1 o10 = z10.toBuilder();
        String s = g0.getLogString();
        if(s == null) {
            I5.g.getLogger().v("No log data to include with this event.");
        }
        else {
            o10.setLog(s1.builder().setContent(s).build());
        }
        List list0 = b0.b(v0.getCustomKeys());
        List list1 = b0.b(v0.getInternalKeys());
        if(!list0.isEmpty() || !list1.isEmpty()) {
            o10.setApp(z10.getApp().toBuilder().setCustomAttributes(list0).setInternalKeys(list1).build());
        }
        return o10.build();
    }

    public static List b(Map map0) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.ensureCapacity(map0.size());
        for(Object object0: map0.entrySet()) {
            arrayList0.add(M0.builder().setKey(((String)((Map.Entry)object0).getKey())).setValue(((String)((Map.Entry)object0).getValue())).build());
        }
        Collections.sort(arrayList0, new d(8));
        return Collections.unmodifiableList(arrayList0);
    }

    public final void c(Throwable throwable0, Thread thread0, String s, String s1, long v, boolean z) {
        boolean z1 = s1.equals("crash");
        z1 z10 = b0.a(this.a.captureEventData(throwable0, thread0, s1, v, 4, 8, z), this.d, this.e);
        List list0 = this.e.getRolloutsState();
        if(!list0.isEmpty()) {
            o1 o10 = z10.toBuilder();
            o10.setRollouts(y1.builder().setRolloutAssignments(list0).build());
            z10 = o10.build();
        }
        this.b.persistEvent(z10, s, z1);
    }

    public static String convertInputStreamToString(InputStream inputStream0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        byte[] arr_b = new byte[0x2000];
        int v;
        while((v = inputStream0.read(arr_b)) != -1) {
            byteArrayOutputStream0.write(arr_b, 0, v);
        }
        return byteArrayOutputStream0.toString(StandardCharsets.UTF_8.name());
    }

    public static b0 create(Context context0, W w0, c c0, com.google.firebase.crashlytics.internal.common.a a0, g g0, v v0, R5.d d0, k k0, a0 a00, com.google.firebase.crashlytics.internal.common.k k1) {
        return new b0(new K(context0, w0, a0, d0, k0), new b(c0, k0, k1), a.create(context0, k0, a00), g0, v0, w0);
    }

    public void finalizeSessionWithNativeEvent(String s, List list0, J0 j00) {
        I5.g.getLogger().d("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            P0 p00 = ((Z)object0).asFilePayload();
            if(p00 != null) {
                arrayList0.add(p00);
            }
        }
        Q0 q00 = Q0.builder().setFiles(Collections.unmodifiableList(arrayList0)).build();
        this.b.finalizeSessionWithNativeEvent(s, q00, j00);
    }

    public void finalizeSessions(long v, String s) {
        this.b.finalizeReports(s, v);
    }

    public boolean hasReportsToSend() {
        return this.b.hasFinalizedReports();
    }

    public SortedSet listSortedOpenSessionIds() {
        return this.b.getOpenSessionIds();
    }

    @Override  // com.google.firebase.crashlytics.internal.common.J
    public void onBeginSession(String s, long v) {
        F1 f10 = this.a.captureReportData(s, v);
        this.b.persistReport(f10);
    }

    @Override  // com.google.firebase.crashlytics.internal.common.J
    public void onCustomKey(String s, String s1) {
        this.e.setCustomKey(s, s1);
    }

    @Override  // com.google.firebase.crashlytics.internal.common.J
    public void onLog(long v, String s) {
        this.d.writeToLog(v, s);
    }

    @Override  // com.google.firebase.crashlytics.internal.common.J
    public void onUserId(String s) {
        this.e.setUserId(s);
    }

    public void persistFatalEvent(Throwable throwable0, Thread thread0, String s, long v) {
        I5.g.getLogger().v("Persisting fatal event for session " + s);
        this.c(throwable0, thread0, s, "crash", v, true);
    }

    public void persistNonFatalEvent(Throwable throwable0, Thread thread0, String s, long v) {
        I5.g.getLogger().v("Persisting non-fatal event for session " + s);
        this.c(throwable0, thread0, s, "error", v, false);
    }

    public void persistRelevantAppExitInfoEvent(String s, List list0, g g0, v v0) {
        ApplicationExitInfo applicationExitInfo0;
        String s1;
        b b0 = this.b;
        long v1 = b0.getStartTimestampMillis(s);
        Iterator iterator0 = list0.iterator();
        do {
            s1 = null;
            if(!iterator0.hasNext()) {
                goto label_10;
            }
            Object object0 = iterator0.next();
            applicationExitInfo0 = (ApplicationExitInfo)object0;
            if(applicationExitInfo0.getTimestamp() < v1) {
                goto label_10;
            }
        }
        while(applicationExitInfo0.getReason() != 6);
        goto label_11;
    label_10:
        applicationExitInfo0 = null;
    label_11:
        if(applicationExitInfo0 == null) {
            I5.g.getLogger().v("No relevant ApplicationExitInfo occurred during session: " + s);
            return;
        }
        try {
            InputStream inputStream0 = applicationExitInfo0.getTraceInputStream();
            if(inputStream0 != null) {
                s1 = b0.convertInputStreamToString(inputStream0);
            }
        }
        catch(IOException iOException0) {
            I5.g.getLogger().w("Could not get input trace in application exit info: " + applicationExitInfo0.toString() + " Error: " + iOException0);
        }
        J0 j00 = J0.builder().setImportance(applicationExitInfo0.getImportance()).setProcessName(applicationExitInfo0.getProcessName()).setReasonCode(applicationExitInfo0.getReason()).setTimestamp(applicationExitInfo0.getTimestamp()).setPid(applicationExitInfo0.getPid()).setPss(applicationExitInfo0.getPss()).setRss(applicationExitInfo0.getRss()).setTraceFile(s1).build();
        z1 z10 = this.a.captureAnrEventData(j00);
        I5.g.getLogger().d("Persisting anr for session " + s);
        z1 z11 = b0.a(z10, g0, v0);
        List list1 = v0.getRolloutsState();
        if(!list1.isEmpty()) {
            o1 o10 = z11.toBuilder();
            o10.setRollouts(y1.builder().setRolloutAssignments(list1).build());
            z11 = o10.build();
        }
        b0.persistEvent(z11, s, true);
    }

    public void removeAllReports() {
        this.b.deleteAllReports();
    }

    public j sendReports(Executor executor0) {
        return this.sendReports(executor0, null);
    }

    public j sendReports(Executor executor0, String s) {
        List list0 = this.b.loadFinalizedReports();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            L l0 = (L)object0;
            if(s == null || s.equals(l0.getSessionId())) {
                if(l0.getReport().getFirebaseInstallationId() == null) {
                    String s1 = this.f.fetchTrueFid();
                    l0 = L.create(l0.getReport().withFirebaseInstallationId(s1), l0.getSessionId(), l0.getReportFile());
                }
                arrayList0.add(this.c.enqueueReport(l0, s != null).continueWith(executor0, new Bd.g(this, 16)));
            }
        }
        return m.whenAll(arrayList0);
    }
}

