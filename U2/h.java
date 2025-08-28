package u2;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.J;
import com.airbnb.lottie.j;
import com.airbnb.lottie.network.FileExtension;
import com.airbnb.lottie.r;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import w2.d;

public final class h {
    public final f a;
    public final e b;

    public h(f f0, e e0) {
        super();
        this.a = f0;
        this.b = e0;
    }

    public final J a(Context context0, String s, InputStream inputStream0, String s1, String s2) {
        J j0;
        FileExtension fileExtension0;
        if(s1 == null) {
            s1 = "application/json";
        }
        f f0 = this.a;
        if(s1.contains("application/zip") || s1.contains("application/x-zip") || s1.contains("application/x-zip-compressed") || s.split("\\?")[0].endsWith(".lottie")) {
            d.debug("Handling zip response.");
            j0 = s2 == null || f0 == null ? r.fromZipStreamSync(context0, new ZipInputStream(inputStream0), null) : r.fromZipStreamSync(context0, new ZipInputStream(new FileInputStream(f0.d(s, inputStream0, FileExtension.ZIP))), s);
            fileExtension0 = FileExtension.ZIP;
        }
        else if(!s1.contains("application/gzip") && !s1.contains("application/x-gzip") && !s.split("\\?")[0].endsWith(".tgs")) {
            d.debug("Received json response.");
            fileExtension0 = FileExtension.JSON;
            j0 = s2 == null || f0 == null ? r.fromJsonInputStreamSync(inputStream0, null) : r.fromJsonInputStreamSync(new FileInputStream(f0.d(s, inputStream0, fileExtension0).getAbsolutePath()), s);
        }
        else {
            d.debug("Handling gzip response.");
            fileExtension0 = FileExtension.GZIP;
            j0 = s2 == null || f0 == null ? r.fromJsonInputStreamSync(new GZIPInputStream(inputStream0), null) : r.fromJsonInputStreamSync(new GZIPInputStream(new FileInputStream(f0.d(s, inputStream0, fileExtension0))), s);
        }
        if(s2 != null && j0.getValue() != null && f0 != null) {
            f0.getClass();
            String s3 = f.a(s, fileExtension0, true);
            File file0 = new File(f0.c(), s3);
            File file1 = new File(file0.getAbsolutePath().replace(".temp", ""));
            boolean z = file0.renameTo(file1);
            d.debug(("Copying temp file to real file (" + file1 + ")"));
            if(!z) {
                d.warning(("Unable to rename cache file " + file0.getAbsolutePath() + " to " + file1.getAbsolutePath() + "."));
            }
        }
        return j0;
    }

    public J fetchSync(Context context0, String s, String s1) {
        J j2;
        J j1;
        a a0;
        Object object0;
        J j0;
        FileExtension fileExtension0;
        FileInputStream fileInputStream0;
        File file0;
        boolean z = true;
        c c0 = null;
        if(s1 == null) {
            object0 = null;
        }
        else {
            f f0 = this.a;
            if(f0 == null) {
                object0 = null;
            }
            else {
                try {
                    file0 = f0.b(s);
                    if(file0 == null) {
                        goto label_17;
                    }
                    else {
                        fileInputStream0 = new FileInputStream(file0);
                        goto label_8;
                    }
                    goto label_18;
                }
                catch(FileNotFoundException unused_ex) {
                    goto label_17;
                }
            label_8:
                if(file0.getAbsolutePath().endsWith(".zip")) {
                    fileExtension0 = FileExtension.ZIP;
                }
                else {
                    fileExtension0 = file0.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
                }
                StringBuilder stringBuilder0 = B.e.y("Cache hit for ", s, " at ");
                stringBuilder0.append(file0.getAbsolutePath());
                d.debug(stringBuilder0.toString());
                Pair pair0 = new Pair(fileExtension0, fileInputStream0);
                goto label_18;
                try {
                label_17:
                    pair0 = null;
                }
                catch(FileNotFoundException unused_ex) {
                    goto label_17;
                }
            label_18:
                if(pair0 == null) {
                    object0 = null;
                }
                else {
                    FileExtension fileExtension1 = (FileExtension)pair0.first;
                    InputStream inputStream0 = (InputStream)pair0.second;
                    switch(g.a[fileExtension1.ordinal()]) {
                        case 1: {
                            j0 = r.fromZipStreamSync(context0, new ZipInputStream(inputStream0), s1);
                            break;
                        }
                        case 2: {
                            try {
                                j0 = r.fromJsonInputStreamSync(new GZIPInputStream(inputStream0), s1);
                            }
                            catch(IOException iOException0) {
                                j0 = new J(iOException0);
                            }
                            break;
                        }
                        default: {
                            j0 = r.fromJsonInputStreamSync(inputStream0, s1);
                        }
                    }
                    object0 = j0.getValue() == null ? null : ((j)j0.getValue());
                }
            }
        }
        if(object0 != null) {
            return new J(object0);
        }
        d.debug(("Animation for " + s + " not found in cache. Fetching from network."));
        d.debug(("Fetching " + s));
        try {
            c0 = ((b)this.b).fetchSync(s);
            a0 = (a)c0;
            if(a0.isSuccessful()) {
                goto label_50;
            }
            j1 = new J(new IllegalArgumentException(a0.error()));
            goto label_80;
        }
        catch(Exception exception0) {
            j2 = new J(exception0);
            goto label_66;
            try {
            label_50:
                j1 = this.a(context0, s, a0.bodyByteStream(), a0.contentType(), s1);
                StringBuilder stringBuilder1 = new StringBuilder("Completed fetch from network. Success: ");
                if(j1.getValue() == null) {
                    z = false;
                }
                stringBuilder1.append(z);
                d.debug(stringBuilder1.toString());
            }
            catch(Exception exception0) {
                goto label_61;
            }
            catch(Throwable throwable0) {
                goto label_73;
            }
            try {
                a0.close();
            }
            catch(IOException iOException1) {
                d.warning("LottieFetchResult close failed ", iOException1);
            }
            return j1;
            try {
                j1 = new J(new IllegalArgumentException(a0.error()));
                goto label_80;
            }
            catch(Exception exception0) {
            }
            catch(Throwable throwable0) {
                goto label_73;
            }
        label_61:
            c0 = a0;
            try {
                j2 = new J(exception0);
                goto label_66;
            }
            catch(Throwable throwable0) {
            }
            goto label_74;
        }
        catch(Throwable throwable0) {
            goto label_74;
        }
    label_66:
        if(c0 != null) {
            try {
                ((a)c0).close();
                return j2;
            }
            catch(IOException iOException2) {
                d.warning("LottieFetchResult close failed ", iOException2);
            }
        }
        return j2;
    label_73:
        c0 = a0;
    label_74:
        if(c0 != null) {
            try {
                ((a)c0).close();
            }
            catch(IOException iOException3) {
                d.warning("LottieFetchResult close failed ", iOException3);
            }
        }
        throw throwable0;
        try {
        label_80:
            a0.close();
        }
        catch(IOException iOException1) {
            d.warning("LottieFetchResult close failed ", iOException1);
        }
        return j1;
    }
}

