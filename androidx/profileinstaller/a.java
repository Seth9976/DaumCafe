package androidx.profileinstaller;

import F9.n;
import android.content.res.AssetManager;
import android.os.Build.VERSION;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import jeb.synthetic.TWR;

public final class a {
    public final AssetManager a;
    public final Executor b;
    public final f c;
    public final byte[] d;
    public final File e;
    public final String f;
    public final String g;
    public final String h;
    public boolean i;
    public b[] j;
    public byte[] k;

    public a(AssetManager assetManager0, Executor executor0, f f0, String s, String s1, String s2, File file0) {
        super();
        byte[] arr_b;
        this.i = false;
        this.a = assetManager0;
        this.b = executor0;
        this.c = f0;
        this.f = s;
        this.g = s1;
        this.h = s2;
        this.e = file0;
        int v = Build.VERSION.SDK_INT;
        if(v >= 0x1F) {
            arr_b = p.a;
        }
        else {
            arr_b = v == 28 || v == 29 || v == 30 ? p.b : null;
        }
        this.d = arr_b;
    }

    public final FileInputStream a(AssetManager assetManager0, String s) {
        try {
            return assetManager0.openFd(s).createInputStream();
        }
        catch(FileNotFoundException fileNotFoundException0) {
            String s1 = fileNotFoundException0.getMessage();
            if(s1 != null && s1.contains("compressed")) {
                this.c.onDiagnosticReceived(5, null);
            }
            return null;
        }
    }

    public final void b(Serializable serializable0, int v) {
        n n0 = new n(this, v, serializable0, 3);
        this.b.execute(n0);
    }

    public boolean deviceAllowsProfileInstallerAotWrites() {
        if(this.d == null) {
            this.b(Build.VERSION.SDK_INT, 3);
            return false;
        }
        File file0 = this.e;
        if(!file0.exists()) {
            try {
                if(!file0.createNewFile()) {
                    this.b(null, 4);
                    return false;
                }
                this.i = true;
                return true;
            }
            catch(IOException unused_ex) {
            }
        }
        else if(!file0.canWrite()) {
            this.b(null, 4);
            return false;
        }
        else {
            this.i = true;
            return true;
        }
        this.b(null, 4);
        return false;
    }

    public a read() {
        FileInputStream fileInputStream1;
        b[] arr_b2;
        FileInputStream fileInputStream0;
        AssetManager assetManager0 = this.a;
        f f0 = this.c;
        if(!this.i) {
            throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
        }
        byte[] arr_b = this.d;
        if(arr_b == null) {
            return this;
        }
        try {
            fileInputStream0 = this.a(assetManager0, this.g);
            goto label_14;
        }
        catch(FileNotFoundException fileNotFoundException0) {
            f0.onResultReceived(6, fileNotFoundException0);
        }
        catch(IOException iOException0) {
            f0.onResultReceived(7, iOException0);
        }
        fileInputStream0 = null;
    label_14:
        if(fileInputStream0 != null) {
            try {
                try {
                    byte[] arr_b1 = k.e(fileInputStream0, 4);
                    if(!Arrays.equals(k.a, arr_b1)) {
                        throw new IllegalStateException("Invalid magic");
                    }
                    arr_b2 = k.k(fileInputStream0, k.e(fileInputStream0, 4), this.f);
                    goto label_37;
                }
                catch(IOException iOException1) {
                    f0.onResultReceived(7, iOException1);
                }
                catch(IllegalStateException illegalStateException0) {
                    f0.onResultReceived(8, illegalStateException0);
                }
            }
            catch(Throwable throwable0) {
                goto label_32;
            }
            try {
                fileInputStream0.close();
            }
            catch(IOException iOException2) {
                f0.onResultReceived(7, iOException2);
            }
            arr_b2 = null;
            goto label_41;
            try {
            label_32:
                fileInputStream0.close();
            }
            catch(IOException iOException3) {
                f0.onResultReceived(7, iOException3);
            }
            throw throwable0;
            try {
            label_37:
                fileInputStream0.close();
            }
            catch(IOException iOException4) {
                f0.onResultReceived(7, iOException4);
            }
        label_41:
            this.j = arr_b2;
        }
        b[] arr_b3 = this.j;
        if(arr_b3 != null && Build.VERSION.SDK_INT >= 0x1F) {
            try {
                fileInputStream1 = this.a(assetManager0, this.h);
            }
            catch(FileNotFoundException fileNotFoundException1) {
                goto label_57;
            }
            catch(IOException iOException5) {
                goto label_60;
            }
            catch(IllegalStateException illegalStateException1) {
                goto label_63;
            }
            if(fileInputStream1 != null) {
                try {
                    byte[] arr_b4 = k.e(fileInputStream1, 4);
                    if(!Arrays.equals(k.b, arr_b4)) {
                        throw new IllegalStateException("Invalid magic");
                    }
                    this.j = k.h(fileInputStream1, k.e(fileInputStream1, 4), arr_b, arr_b3);
                    goto label_54;
                }
                catch(Throwable throwable1) {
                    try {
                        TWR.safeClose$NT(fileInputStream1, throwable1);
                        throw throwable1;
                    label_54:
                        fileInputStream1.close();
                        return this;
                    }
                    catch(FileNotFoundException fileNotFoundException1) {
                    }
                    catch(IOException iOException5) {
                        goto label_60;
                    }
                    catch(IllegalStateException illegalStateException1) {
                        goto label_63;
                    }
                }
            label_57:
                f0.onResultReceived(9, fileNotFoundException1);
                return this;
            label_60:
                f0.onResultReceived(7, iOException5);
                return this;
            label_63:
                this.j = null;
                f0.onResultReceived(8, illegalStateException1);
                return this;
            }
            return this;
        }
        return this;
    }

    public a transcodeIfNeeded() {
        ByteArrayOutputStream byteArrayOutputStream0;
        f f0 = this.c;
        b[] arr_b = this.j;
        if(arr_b != null) {
            byte[] arr_b1 = this.d;
            if(arr_b1 != null) {
                if(!this.i) {
                    throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
                }
                try {
                    byteArrayOutputStream0 = new ByteArrayOutputStream();
                }
                catch(IOException iOException0) {
                    goto label_22;
                }
                catch(IllegalStateException illegalStateException0) {
                    goto label_25;
                }
                try {
                    byteArrayOutputStream0.write(k.a);
                    byteArrayOutputStream0.write(arr_b1);
                    if(!k.n(byteArrayOutputStream0, arr_b1, arr_b)) {
                        f0.onResultReceived(5, null);
                        this.j = null;
                        goto label_12;
                    }
                    goto label_14;
                }
                catch(Throwable throwable0) {
                    goto label_17;
                }
                try {
                label_12:
                    byteArrayOutputStream0.close();
                    return this;
                }
                catch(IOException iOException0) {
                    goto label_22;
                }
                catch(IllegalStateException illegalStateException0) {
                    goto label_25;
                }
                try {
                label_14:
                    this.k = byteArrayOutputStream0.toByteArray();
                    goto label_19;
                }
                catch(Throwable throwable0) {
                    try {
                    label_17:
                        TWR.safeClose$NT(byteArrayOutputStream0, throwable0);
                        throw throwable0;
                    label_19:
                        byteArrayOutputStream0.close();
                        goto label_26;
                    }
                    catch(IOException iOException0) {
                    }
                    catch(IllegalStateException illegalStateException0) {
                        goto label_25;
                    }
                }
            label_22:
                f0.onResultReceived(7, iOException0);
                goto label_26;
            label_25:
                f0.onResultReceived(8, illegalStateException0);
            label_26:
                this.j = null;
                return this;
            }
        }
        return this;
    }

    public boolean write() {
        byte[] arr_b = this.k;
        if(arr_b == null) {
            return false;
        }
        if(this.i) {
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
                    try {
                        FileOutputStream fileOutputStream0 = new FileOutputStream(this.e);
                        try {
                            FileChannel fileChannel0 = fileOutputStream0.getChannel();
                            try {
                                FileLock fileLock0 = fileChannel0.tryLock();
                                try {
                                    if(fileLock0 == null || !fileLock0.isValid()) {
                                        throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                    }
                                    byte[] arr_b1 = new byte[0x200];
                                    int v;
                                    while((v = byteArrayInputStream0.read(arr_b1)) > 0) {
                                        fileOutputStream0.write(arr_b1, 0, v);
                                    }
                                    this.b(null, 1);
                                }
                                catch(Throwable throwable4) {
                                    TWR.safeClose$NT(fileLock0, throwable4);
                                    throw throwable4;
                                }
                                fileLock0.close();
                            }
                            catch(Throwable throwable3) {
                                TWR.safeClose$NT(fileChannel0, throwable3);
                                throw throwable3;
                            }
                            fileChannel0.close();
                        }
                        catch(Throwable throwable2) {
                            TWR.safeClose$NT(fileOutputStream0, throwable2);
                            throw throwable2;
                        }
                        fileOutputStream0.close();
                    }
                    catch(Throwable throwable1) {
                        TWR.safeClose$NT(byteArrayInputStream0, throwable1);
                        throw throwable1;
                    }
                    byteArrayInputStream0.close();
                    this.k = null;
                    this.j = null;
                    return true;
                }
                catch(FileNotFoundException fileNotFoundException0) {
                    this.b(fileNotFoundException0, 6);
                }
                catch(IOException iOException0) {
                    this.b(iOException0, 7);
                }
                this.k = null;
                this.j = null;
                return false;
            }
            catch(Throwable throwable0) {
                this.k = null;
                this.j = null;
                throw throwable0;
            }
        }
        throw new IllegalStateException("This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?");
    }
}

