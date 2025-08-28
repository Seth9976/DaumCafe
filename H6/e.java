package H6;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import jeb.synthetic.TWR;

public final class e implements Closeable {
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final int f;
    public long g;
    public final int h;
    public long i;
    public BufferedWriter j;
    public final LinkedHashMap k;
    public int l;
    public long m;
    public final ThreadPoolExecutor n;
    public final a o;

    public e(File file0, int v, int v1, long v2) {
        super();
        this.i = 0L;
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.m = 0L;
        this.n = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.o = new a(this);
        this.b = file0;
        this.f = v;
        this.c = new File(file0, "journal");
        this.d = new File(file0, "journal.tmp");
        this.e = new File(file0, "journal.bkp");
        this.h = v1;
        this.g = v2;
    }

    public static String a(FileInputStream fileInputStream0) {
        StringWriter stringWriter0;
        InputStreamReader inputStreamReader0 = new InputStreamReader(fileInputStream0, h.b);
        try {
            stringWriter0 = new StringWriter();
            char[] arr_c = new char[0x400];
            int v;
            while((v = inputStreamReader0.read(arr_c)) != -1) {
                stringWriter0.write(arr_c, 0, v);
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(inputStreamReader0, throwable0);
            throw throwable0;
        }
        inputStreamReader0.close();
        return stringWriter0.toString();
    }

    public static void b(e e0, b b0, boolean z) {
        c c0;
        __monitor_enter(e0);
        try {
            c0 = b0.a;
            if(c0.f != b0) {
                throw new IllegalStateException();
            }
            if(z && !c0.e) {
                int v1 = 0;
                while(true) {
                    if(v1 >= e0.h) {
                        break;
                    }
                    if(!b0.b[v1]) {
                        b0.abort();
                        throw new IllegalStateException("Newly created entry didn\'t create value for index " + v1);
                    }
                    if(c0.getDirtyFile(v1).exists()) {
                        ++v1;
                        continue;
                    }
                    b0.abort();
                    goto label_15;
                }
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
    label_15:
        __monitor_exit(e0);
        return;
        try {
        label_17:
            for(int v = 0; v < e0.h; ++v) {
                File file0 = c0.getDirtyFile(v);
                if(!z) {
                    e.c(file0);
                }
                else if(file0.exists()) {
                    File file1 = c0.getCleanFile(v);
                    file0.renameTo(file1);
                    long v2 = c0.b[v];
                    long v3 = file1.length();
                    c0.b[v] = v3;
                    e0.i = e0.i - v2 + v3;
                }
            }
            ++e0.l;
            c0.f = null;
            if((c0.e | z) == 0) {
                e0.k.remove(c0.a);
                e0.j.append("REMOVE");
                e0.j.append(' ');
                e0.j.append(c0.a);
                e0.j.append('\n');
            }
            else {
                c0.e = true;
                e0.j.append("CLEAN");
                e0.j.append(' ');
                e0.j.append(c0.a);
                e0.j.append(c0.getLengths());
                e0.j.append('\n');
                if(z) {
                    long v4 = e0.m;
                    e0.m = v4 + 1L;
                    c0.g = v4;
                }
            }
            e0.j.flush();
            if(e0.i > e0.g || e0.e()) {
                e0.n.submit(e0.o);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
    }

    public static void c(File file0) {
        if(file0.exists() && !file0.delete()) {
            throw new IOException();
        }
    }

    @Override
    public void close() {
        __monitor_enter(this);
        try {
            if(this.j != null) {
                for(Object object0: new ArrayList(this.k.values())) {
                    b b0 = ((c)object0).f;
                    if(b0 != null) {
                        b0.abort();
                    }
                }
                this.k();
                this.j.close();
                this.j = null;
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_16:
        __monitor_exit(this);
        return;
    label_18:
        __monitor_exit(this);
    }

    public final b d(long v, String s) {
        b b0;
        c c0;
        __monitor_enter(this);
        try {
            if(this.j == null) {
                throw new IllegalStateException("cache is closed");
            }
            c0 = (c)this.k.get(s);
            if(Long.compare(v, -1L) == 0) {
            }
            else if(c0 != null && c0.g == v) {
            }
            else {
                goto label_26;
            }
            if(c0 == null) {
                c0 = new c(this, s);
                this.k.put(s, c0);
                goto label_13;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(c0.f != null) {
            __monitor_exit(this);
            return null;
        }
        try {
        label_13:
            b0 = new b(this, c0);
            c0.f = b0;
            this.j.append("DIRTY");
            this.j.append(' ');
            this.j.append(s);
            this.j.append('\n');
            this.j.flush();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return b0;
    label_26:
        __monitor_exit(this);
        return null;
    }

    public void delete() {
        this.close();
        h.a(this.b);
    }

    public final boolean e() {
        return this.l >= 2000 && this.l >= this.k.size();
    }

    public b edit(String s) {
        return this.d(-1L, s);
    }

    public final void f() {
        e.c(this.d);
        Iterator iterator0 = this.k.values().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            c c0 = (c)object0;
            int v = this.h;
            int v1 = 0;
            if(c0.f == null) {
                while(v1 < v) {
                    this.i += c0.b[v1];
                    ++v1;
                }
            }
            else {
                c0.f = null;
                while(v1 < v) {
                    e.c(c0.getCleanFile(v1));
                    e.c(c0.getDirtyFile(v1));
                    ++v1;
                }
                iterator0.remove();
            }
        }
    }

    public void flush() {
        __monitor_enter(this);
        try {
            if(this.j == null) {
                throw new IllegalStateException("cache is closed");
            }
            this.k();
            this.j.flush();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void g() {
        File file0 = this.c;
        g g0 = new g(new FileInputStream(file0), h.a);
        try {
            String s = g0.readLine();
            String s1 = g0.readLine();
            String s2 = g0.readLine();
            String s3 = g0.readLine();
            String s4 = g0.readLine();
            if(!"libcore.io.DiskLruCache".equals(s) || !"1".equals(s1) || !Integer.toString(this.f).equals(s2) || !Integer.toString(this.h).equals(s3) || !"".equals(s4)) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + "]");
            }
            int v = 0;
            try {
                while(true) {
                    this.h(g0.readLine());
                    ++v;
                }
            }
            catch(EOFException unused_ex) {
            }
            this.l = v - this.k.size();
            if(g0.hasUnterminatedLine()) {
                this.i();
            }
            else {
                this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file0, true), h.a));
            }
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
            g0.close();
            return;
        }
        catch(RuntimeException runtimeException0) {
            throw runtimeException0;
        }
        catch(Exception unused_ex) {
            return;
        }
        try {
        label_24:
            g0.close();
            throw throwable0;
        }
        catch(RuntimeException runtimeException1) {
            throw runtimeException1;
        }
        catch(Exception unused_ex) {
            throw throwable0;
        }
    }

    public d get(String s) {
        d d0;
        int v;
        c c0;
        __monitor_enter(this);
        try {
            if(this.j == null) {
                throw new IllegalStateException("cache is closed");
            }
            c0 = (c)this.k.get(s);
            if(c0 == null) {
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_5:
        __monitor_exit(this);
        return null;
    label_7:
        if(!c0.e) {
            __monitor_exit(this);
            return null;
        }
        try {
            File[] arr_file = c0.c;
            v = 0;
            while(true) {
            label_12:
                if(v >= arr_file.length) {
                    ++this.l;
                    this.j.append("READ");
                    this.j.append(' ');
                    this.j.append(s);
                    this.j.append('\n');
                    if(this.e()) {
                        this.n.submit(this.o);
                    }
                    d0 = new d(this, s, c0.g, c0.c, c0.b);
                    break;
                }
                goto label_23;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return d0;
        try {
        label_23:
            if(!arr_file[v].exists()) {
                goto label_29;
            }
            ++v;
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_29:
        __monitor_exit(this);
        return null;
    }

    public File getDirectory() {
        return this.b;
    }

    public long getMaxSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.g;
    }

    public final void h(String s) {
        String[] arr_s;
        String s1;
        int v = s.indexOf(0x20);
        if(v == -1) {
            throw new IOException("unexpected journal line: " + s);
        }
        int v1 = s.indexOf(0x20, v + 1);
        LinkedHashMap linkedHashMap0 = this.k;
        if(v1 == -1) {
            s1 = s.substring(v + 1);
            if(v == 6 && s.startsWith("REMOVE")) {
                linkedHashMap0.remove(s1);
                return;
            }
        }
        else {
            s1 = s.substring(v + 1, v1);
        }
        c c0 = (c)linkedHashMap0.get(s1);
        if(c0 == null) {
            c0 = new c(this, s1);
            linkedHashMap0.put(s1, c0);
        }
        if(v1 != -1 && v == 5 && s.startsWith("CLEAN")) {
            arr_s = s.substring(v1 + 1).split(" ");
            c0.e = true;
            c0.f = null;
            if(arr_s.length != c0.h.h) {
                throw new IOException("unexpected journal line: " + Arrays.toString(arr_s));
            }
            try {
                for(int v2 = 0; v2 < arr_s.length; ++v2) {
                    c0.b[v2] = Long.parseLong(arr_s[v2]);
                }
            }
            catch(NumberFormatException unused_ex) {
                throw new IOException("unexpected journal line: " + Arrays.toString(arr_s));
            }
            return;
        }
        if(v1 == -1 && v == 5 && s.startsWith("DIRTY")) {
            c0.f = new b(this, c0);
            return;
        }
        if(v1 == -1 && v == 4 && s.startsWith("READ")) {
            try {
                return;
            }
            catch(NumberFormatException unused_ex) {
                throw new IOException("unexpected journal line: " + Arrays.toString(arr_s));
            }
        }
        throw new IOException("unexpected journal line: " + s);
    }

    public final void i() {
        BufferedWriter bufferedWriter1;
        __monitor_enter(this);
        try {
            BufferedWriter bufferedWriter0 = this.j;
            if(bufferedWriter0 != null) {
                bufferedWriter0.close();
            }
            bufferedWriter1 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d), h.a));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            bufferedWriter1.write("libcore.io.DiskLruCache");
            bufferedWriter1.write("\n");
            bufferedWriter1.write("1");
            bufferedWriter1.write("\n");
            bufferedWriter1.write(Integer.toString(this.f));
            bufferedWriter1.write("\n");
            bufferedWriter1.write(Integer.toString(this.h));
            bufferedWriter1.write("\n");
            bufferedWriter1.write("\n");
            Iterator iterator0 = this.k.values().iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_26;
                }
                Object object0 = iterator0.next();
                c c0 = (c)object0;
                if(c0.f == null) {
                    bufferedWriter1.write("CLEAN " + c0.a + c0.getLengths() + '\n');
                }
                else {
                    bufferedWriter1.write("DIRTY " + c0.a + '\n');
                }
            }
        }
        catch(Throwable throwable1) {
        }
        try {
            bufferedWriter1.close();
            throw throwable1;
        label_26:
            bufferedWriter1.close();
            if(this.c.exists()) {
                e.j(this.c, this.e, true);
            }
            e.j(this.d, this.c, false);
            this.e.delete();
            this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c, true), h.a));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public boolean isClosed() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.j == null;
    }

    public static void j(File file0, File file1, boolean z) {
        if(z) {
            e.c(file1);
        }
        if(!file0.renameTo(file1)) {
            throw new IOException();
        }
    }

    public final void k() {
        while(this.i > this.g) {
            Object object0 = this.k.entrySet().iterator().next();
            this.remove(((String)((Map.Entry)object0).getKey()));
        }
    }

    public static e open(File file0, int v, int v1, long v2) {
        if(v2 <= 0L) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if(v1 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file1 = new File(file0, "journal.bkp");
        if(file1.exists()) {
            File file2 = new File(file0, "journal");
            if(file2.exists()) {
                file1.delete();
            }
            else {
                e.j(file1, file2, false);
            }
        }
        e e0 = new e(file0, v, v1, v2);
        if(e0.c.exists()) {
            try {
                e0.g();
                e0.f();
                return e0;
            }
            catch(IOException iOException0) {
                System.out.println("DiskLruCache " + file0 + " is corrupt: " + iOException0.getMessage() + ", removing");
                e0.delete();
            }
        }
        file0.mkdirs();
        e e1 = new e(file0, v, v1, v2);
        e1.i();
        return e1;
    }

    public boolean remove(String s) {
        __monitor_enter(this);
        try {
            if(this.j == null) {
                throw new IllegalStateException("cache is closed");
            }
            c c0 = (c)this.k.get(s);
            if(c0 != null && c0.f == null) {
                for(int v = 0; v < this.h; ++v) {
                    File file0 = c0.getCleanFile(v);
                    if(file0.exists() && !file0.delete()) {
                        throw new IOException("failed to delete " + file0);
                    }
                    this.i -= c0.b[v];
                    c0.b[v] = 0L;
                }
                ++this.l;
                this.j.append("REMOVE");
                this.j.append(' ');
                this.j.append(s);
                this.j.append('\n');
                this.k.remove(s);
                if(this.e()) {
                    this.n.submit(this.o);
                }
                goto label_26;
            }
            goto label_28;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_26:
        __monitor_exit(this);
        return true;
    label_28:
        __monitor_exit(this);
        return false;
    }

    public void setMaxSize(long v) {
        __monitor_enter(this);
        try {
            this.g = v;
            this.n.submit(this.o);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public long size() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.i;
    }
}

