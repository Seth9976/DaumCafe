package P5;

import I5.g;
import android.app.Application;
import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class c {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final File f;

    public c(Context context0) {
        super();
        File file0 = context0.getFilesDir();
        this.a = file0;
        File file1 = new File(file0, ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator + Application.getProcessName().replaceAll("[^a-zA-Z0-9.]", "_"));
        c.b(file1);
        this.b = file1;
        File file2 = new File(file1, "open-sessions");
        c.b(file2);
        this.c = file2;
        File file3 = new File(file1, "reports");
        c.b(file3);
        this.d = file3;
        File file4 = new File(file1, "priority-reports");
        c.b(file4);
        this.e = file4;
        File file5 = new File(file1, "native-reports");
        c.b(file5);
        this.f = file5;
    }

    public static void a(File file0) {
        if(file0.exists() && c.c(file0)) {
            g.getLogger().d("Deleted previous Crashlytics file system: " + file0.getPath());
        }
    }

    public static void b(File file0) {
        Class class0 = c.class;
        __monitor_enter(class0);
        try {
            if(file0.exists()) {
                if(!file0.isDirectory()) {
                    g.getLogger().d("Unexpected non-directory file: " + file0 + "; deleting file and creating new directory.");
                    file0.delete();
                    goto label_9;
                }
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
    label_7:
        __monitor_exit(class0);
        return;
        try {
        label_9:
            if(!file0.mkdirs()) {
                g.getLogger().e("Could not create Crashlytics-specific directory: " + file0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    public static boolean c(File file0) {
        File[] arr_file = file0.listFiles();
        if(arr_file != null) {
            for(int v = 0; v < arr_file.length; ++v) {
                c.c(arr_file[v]);
            }
        }
        return file0.delete();
    }

    public void cleanupPreviousFileSystems() {
        c.a(new File(this.a, ".com.google.firebase.crashlytics"));
        c.a(new File(this.a, ".com.google.firebase.crashlytics-ndk"));
        c.a(new File(this.a, ".com.google.firebase.crashlytics.files.v1"));
    }

    public static List d(Object[] arr_object) {
        return arr_object == null ? Collections.emptyList() : Arrays.asList(arr_object);
    }

    public void deleteAllCrashlyticsFiles() {
        c.c(this.b);
    }

    public boolean deleteSessionFiles(String s) {
        return c.c(new File(this.c, s));
    }

    public List getAllOpenSessionIds() {
        return c.d(this.c.list());
    }

    public File getCommonFile(String s) {
        return new File(this.b, s);
    }

    public List getCommonFiles(FilenameFilter filenameFilter0) {
        return c.d(this.b.listFiles(filenameFilter0));
    }

    public File getNativeReport(String s) {
        return new File(this.f, s);
    }

    public List getNativeReports() {
        return c.d(this.f.listFiles());
    }

    public File getNativeSessionDir(String s) {
        File file0 = new File(this.c, s);
        file0.mkdirs();
        File file1 = new File(file0, "native");
        file1.mkdirs();
        return file1;
    }

    public File getPriorityReport(String s) {
        return new File(this.e, s);
    }

    public List getPriorityReports() {
        return c.d(this.e.listFiles());
    }

    public File getReport(String s) {
        return new File(this.d, s);
    }

    public List getReports() {
        return c.d(this.d.listFiles());
    }

    public File getSessionFile(String s, String s1) {
        File file0 = new File(this.c, s);
        file0.mkdirs();
        return new File(file0, s1);
    }

    public List getSessionFiles(String s, FilenameFilter filenameFilter0) {
        File file0 = new File(this.c, s);
        file0.mkdirs();
        return c.d(file0.listFiles(filenameFilter0));
    }
}

