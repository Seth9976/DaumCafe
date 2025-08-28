package P5;

import D0.d;
import I5.g;
import L5.v;
import M5.E1;
import M5.F1;
import M5.J0;
import M5.Q0;
import M5.z1;
import com.google.firebase.crashlytics.internal.common.L;
import com.google.firebase.crashlytics.internal.settings.h;
import com.google.firebase.crashlytics.internal.settings.k;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import jeb.synthetic.TWR;

public final class b {
    public final AtomicInteger a;
    public final c b;
    public final k c;
    public final com.google.firebase.crashlytics.internal.common.k d;
    public static final Charset e;
    public static final int f;
    public static final N5.c g;
    public static final d h;
    public static final a i;

    static {
        b.e = Charset.forName("UTF-8");
        b.f = 15;
        b.g = new N5.c();
        b.h = new d(1);
        b.i = new a(0);
    }

    public b(c c0, k k0, com.google.firebase.crashlytics.internal.common.k k1) {
        super();
        this.a = new AtomicInteger(0);
        this.b = c0;
        this.c = k0;
        this.d = k1;
    }

    public static void a(List list0) {
        for(Object object0: list0) {
            ((File)object0).delete();
        }
    }

    public final ArrayList b() {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.addAll(this.b.getPriorityReports());
        arrayList0.addAll(this.b.getNativeReports());
        Collections.sort(arrayList0, b.h);
        List list0 = this.b.getReports();
        Collections.sort(list0, b.h);
        arrayList0.addAll(list0);
        return arrayList0;
    }

    public static String c(File file0) {
        String s;
        byte[] arr_b = new byte[0x2000];
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            int v;
            while((v = fileInputStream0.read(arr_b)) > 0) {
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            s = new String(byteArrayOutputStream0.toByteArray(), b.e);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(fileInputStream0, throwable0);
            throw throwable0;
        }
        fileInputStream0.close();
        return s;
    }

    public static void d(File file0, String s) {
        OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(new FileOutputStream(file0), b.e);
        try {
            outputStreamWriter0.write(s);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(outputStreamWriter0, throwable0);
            throw throwable0;
        }
        outputStreamWriter0.close();
    }

    public void deleteAllReports() {
        b.a(this.b.getReports());
        b.a(this.b.getPriorityReports());
        b.a(this.b.getNativeReports());
    }

    public void finalizeReports(String s, long v) {
        File file0;
        N5.c c1;
        boolean z;
        c c0 = this.b;
        c0.cleanupPreviousFileSystems();
        SortedSet sortedSet0 = this.getOpenSessionIds();
        if(s != null) {
            sortedSet0.remove(s);
        }
        if(sortedSet0.size() > 8) {
            while(sortedSet0.size() > 8) {
                String s1 = (String)sortedSet0.last();
                g.getLogger().d("Removing session over cap: " + s1);
                c0.deleteSessionFiles(s1);
                sortedSet0.remove(s1);
            }
        }
        for(Object object0: sortedSet0) {
            String s2 = (String)object0;
            g.getLogger().v("Finalizing report for session " + s2);
            List list0 = c0.getSessionFiles(s2, b.i);
            if(list0.isEmpty()) {
                g.getLogger().v("Session " + s2 + " has no events.");
            }
            else {
                Collections.sort(list0);
                ArrayList arrayList0 = new ArrayList();
                Iterator iterator1 = list0.iterator();
            alab1:
                while(true) {
                    while(true) {
                        z = false;
                    label_25:
                        boolean z1 = iterator1.hasNext();
                        c1 = b.g;
                        if(!z1) {
                            break alab1;
                        }
                        Object object1 = iterator1.next();
                        file0 = (File)object1;
                        try {
                            arrayList0.add(c1.eventFromJson(b.c(file0)));
                            if(z) {
                                z = true;
                                goto label_25;
                            }
                            String s3 = file0.getName();
                            if(!s3.startsWith("event")) {
                                continue;
                            }
                            goto label_38;
                        }
                        catch(IOException iOException0) {
                        }
                        break;
                    }
                    g.getLogger().w("Could not add event to report for " + file0, iOException0);
                    goto label_25;
                label_38:
                    if(s3.endsWith("_")) {
                        z = true;
                        goto label_25;
                    }
                }
                if(arrayList0.isEmpty()) {
                    g.getLogger().w("Could not parse event files for session " + s2);
                }
                else {
                    String s4 = v.readUserId(s2, c0);
                    String s5 = this.d.getAppQualitySessionId(s2);
                    File file1 = c0.getSessionFile(s2, "report");
                    try {
                        F1 f10 = c1.reportFromJson(b.c(file1)).withSessionEndFields(v, z, s4).withAppQualitySessionId(s5).withEvents(arrayList0);
                        E1 e10 = f10.getSession();
                        if(e10 != null) {
                            g.getLogger().d("appQualitySessionId: " + s5);
                            b.d((z ? c0.getPriorityReport(e10.getIdentifier()) : c0.getReport(e10.getIdentifier())), c1.reportToJson(f10));
                        }
                        goto label_57;
                    }
                    catch(IOException iOException1) {
                    }
                    g.getLogger().w("Could not synthesize final report file for " + file1, iOException1);
                }
            }
        label_57:
            c0.deleteSessionFiles(s2);
        }
        int v1 = ((h)this.c).getSettingsSync().sessionData.maxCompleteSessionsCount;
        ArrayList arrayList1 = this.b();
        int v2 = arrayList1.size();
        if(v2 > v1) {
            for(Object object2: arrayList1.subList(v1, v2)) {
                ((File)object2).delete();
            }
        }
    }

    public void finalizeSessionWithNativeEvent(String s, Q0 q00, J0 j00) {
        File file0 = this.b.getSessionFile(s, "report");
        g.getLogger().d("Writing native session report for " + s + " to file: " + file0);
        String s1 = this.d.getAppQualitySessionId(s);
        try {
            String s2 = b.c(file0);
            F1 f10 = b.g.reportFromJson(s2).withNdkPayload(q00).withApplicationExitInfo(j00).withAppQualitySessionId(s1);
            b.d(this.b.getNativeReport(s), b.g.reportToJson(f10));
        }
        catch(IOException iOException0) {
            g.getLogger().w("Could not synthesize final native report file for " + file0, iOException0);
        }
    }

    public SortedSet getOpenSessionIds() {
        return new TreeSet(this.b.getAllOpenSessionIds()).descendingSet();
    }

    public long getStartTimestampMillis(String s) {
        return this.b.getSessionFile(s, "start-time").lastModified();
    }

    // 去混淆评级： 低(30)
    public boolean hasFinalizedReports() {
        return !this.b.getReports().isEmpty() || !this.b.getPriorityReports().isEmpty() || !this.b.getNativeReports().isEmpty();
    }

    public List loadFinalizedReports() {
        ArrayList arrayList0 = this.b();
        List list0 = new ArrayList();
        for(Object object0: arrayList0) {
            File file0 = (File)object0;
            try {
                String s = b.c(file0);
                ((ArrayList)list0).add(L.create(b.g.reportFromJson(s), file0.getName(), file0));
            }
            catch(IOException iOException0) {
                g.getLogger().w("Could not load report file " + file0 + "; deleting", iOException0);
                file0.delete();
            }
        }
        return list0;
    }

    public void persistEvent(z1 z10, String s) {
        this.persistEvent(z10, s, false);
    }

    public void persistEvent(z1 z10, String s, boolean z) {
        c c0 = this.b;
        int v = ((h)this.c).getSettingsSync().sessionData.maxCustomExceptionEvents;
        String s1 = b.g.eventToJson(z10);
        Object[] arr_object = {this.a.getAndIncrement()};
        try {
            b.d(c0.getSessionFile(s, "event" + String.format(Locale.US, "%010d", arr_object) + (z ? "_" : "")), s1);
        }
        catch(IOException iOException0) {
            g.getLogger().w("Could not persist event for session " + s, iOException0);
        }
        List list0 = c0.getSessionFiles(s, new a(1));
        Collections.sort(list0, new d(2));
        int v1 = list0.size();
        for(Object object0: list0) {
            if(v1 <= v) {
                break;
            }
            c.c(((File)object0));
            --v1;
        }
    }

    public void persistReport(F1 f10) {
        c c0 = this.b;
        E1 e10 = f10.getSession();
        if(e10 == null) {
            g.getLogger().d("Could not get session for report");
            return;
        }
        String s = e10.getIdentifier();
        try {
            String s1 = b.g.reportToJson(f10);
            b.d(c0.getSessionFile(s, "report"), s1);
            File file0 = c0.getSessionFile(s, "start-time");
            long v = e10.getStartedAt();
            OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(new FileOutputStream(file0), b.e);
            try {
                outputStreamWriter0.write("");
                file0.setLastModified(v * 1000L);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(outputStreamWriter0, throwable0);
                throw throwable0;
            }
            outputStreamWriter0.close();
        }
        catch(IOException iOException0) {
            g.getLogger().d("Could not persist report for session " + s, iOException0);
        }
    }
}

