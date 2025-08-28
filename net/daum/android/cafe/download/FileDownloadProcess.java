package net.daum.android.cafe.download;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.model.OcafeError.NoSpaceLeftError;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class FileDownloadProcess {
    public static final int $stable = 8;
    public final g a;
    public final P b;
    public final ContentResolver c;

    public FileDownloadProcess(g g0, P p0) {
        A.checkNotNullParameter(g0, "downloadInfo");
        A.checkNotNullParameter(p0, "progressFlow");
        super();
        this.a = g0;
        this.b = p0;
        ContentResolver contentResolver0 = MainApplication.Companion.getInstance().getContentResolver();
        A.checkNotNullExpressionValue(contentResolver0, "getContentResolver(...)");
        this.c = contentResolver0;
    }

    public final Error a(Exception exception0) {
        return new Error(OcafeError.Companion.error(ErrorLayoutType.NONE, exception0), this.a, false, 4, null);
    }

    public static final Object access$process(FileDownloadProcess fileDownloadProcess0, d d0) {
        return fileDownloadProcess0.c(d0);
    }

    public static InputStream b(HttpURLConnection httpURLConnection0) {
        if(N.equals("gzip", httpURLConnection0.getHeaderField("Content-Encoding"), true)) {
            return new GZIPInputStream(httpURLConnection0.getInputStream());
        }
        InputStream inputStream0 = httpURLConnection0.getInputStream();
        A.checkNotNullExpressionValue(inputStream0, "getInputStream(...)");
        return inputStream0;
    }

    public final CafeAsyncState c(d d0) {
        CafeAsyncState cafeAsyncState0;
        P p0;
        InputStream inputStream0;
        Closeable closeable0;
        HttpURLConnection httpURLConnection0;
        g g0 = this.a;
        String s = N.replace$default(N.replace$default(N.replace$default(g0.getSourceUrl(), "[", "%5B", false, 4, null), "]", "%5D", false, 4, null), "|", "%7C", false, 4, null);
        try {
            Q0.ensureActive(d0.getContext());
            URLConnection uRLConnection0 = new URL(s).openConnection();
            A.checkNotNull(uRLConnection0, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection0 = (HttpURLConnection)uRLConnection0;
            int v = httpURLConnection0.getResponseCode();
            if(v != 200) {
                return this.a(new Exception("HTTP " + v + "(" + httpURLConnection0.getResponseMessage()));
            }
        }
        catch(Exception exception0) {
            return this.a(exception0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            return this.a(new Exception(outOfMemoryError0));
        }
        try {
            closeable0 = null;
            inputStream0 = null;
            inputStream0 = FileDownloadProcess.b(httpURLConnection0);
            goto label_16;
        }
        catch(Exception exception1) {
        }
        catch(Throwable throwable0) {
            goto label_63;
        }
        FileOutputStream fileOutputStream0 = null;
        goto label_53;
        try {
        label_16:
            File file0 = V.getCacheDataDir();
            A.checkNotNullExpressionValue(file0, "getCacheDataDir(...)");
            Uri uri0 = l.Companion.createFile(file0, g0.getSourceFileName());
            g0.setTemporaryFileUri(uri0);
            ParcelFileDescriptor parcelFileDescriptor0 = this.c.openFileDescriptor(uri0, "w");
            fileOutputStream0 = new FileOutputStream((parcelFileDescriptor0 == null ? null : parcelFileDescriptor0.getFileDescriptor()));
        }
        catch(Exception exception1) {
            fileOutputStream0 = null;
            goto label_53;
        }
        catch(Throwable throwable0) {
            goto label_63;
        }
        try {
            try {
                long v1 = (long)httpURLConnection0.getContentLength();
                byte[] arr_b = new byte[0x400];
                long v2 = 0L;
                int v3 = 0;
                while(true) {
                    int v4 = inputStream0.read(arr_b);
                    p0 = this.b;
                    if(v4 == -1) {
                        break;
                    }
                    Q0.ensureActive(d0.getContext());
                    fileOutputStream0.write(arr_b, 0, v4);
                    v2 += (long)v4;
                    int v5 = (int)(100L * v2 / v1);
                    if(v3 < v5) {
                        g0.setProgressPercent(v5);
                        ((StateFlowImpl)p0).setValue(((int)(((Number)((StateFlowImpl)p0).getValue()).intValue() + (v5 - v3))));
                        v3 = v5;
                    }
                }
                g0.setProgressPercent(v3);
                ((StateFlowImpl)p0).setValue(((int)(((Number)((StateFlowImpl)p0).getValue()).intValue() + (100 - v3))));
                g0.setDownloadFinished(true);
                cafeAsyncState0 = new Success(g0);
                goto label_66;
            }
            catch(Exception exception1) {
            }
        label_53:
            Throwable throwable1 = exception1.getCause();
            if(throwable1 instanceof ErrnoException) {
                closeable0 = (ErrnoException)throwable1;
            }
            if(closeable0 == null || OsConstants.ENOSPC != closeable0.errno) {
                cafeAsyncState0 = this.a(exception1);
            }
            else {
                NoSpaceLeftError ocafeError$NoSpaceLeftError0 = new NoSpaceLeftError();
                ocafeError$NoSpaceLeftError0.setCause(exception1);
                cafeAsyncState0 = new Error(ocafeError$NoSpaceLeftError0, this.a, false, 4, null);
            }
            goto label_66;
        }
        catch(Throwable throwable0) {
            closeable0 = fileOutputStream0;
        }
        try {
        label_63:
            V.closeSilently(closeable0);
            V.closeSilently(inputStream0);
            throw throwable0;
        label_66:
            V.closeSilently(fileOutputStream0);
            V.closeSilently(inputStream0);
            return cafeAsyncState0;
        }
        catch(Exception exception0) {
            return this.a(exception0);
        }
        catch(OutOfMemoryError outOfMemoryError0) {
            return this.a(new Exception(outOfMemoryError0));
        }
    }

    public final Object execute(d d0) {
        net.daum.android.cafe.download.FileDownloadProcess.execute.1 fileDownloadProcess$execute$10;
        if(d0 instanceof net.daum.android.cafe.download.FileDownloadProcess.execute.1) {
            fileDownloadProcess$execute$10 = (net.daum.android.cafe.download.FileDownloadProcess.execute.1)d0;
            int v = fileDownloadProcess$execute$10.label;
            if((v & 0x80000000) == 0) {
                fileDownloadProcess$execute$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        FileDownloadProcess.this = fileDownloadProcess0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FileDownloadProcess.this.execute(this);
                    }
                };
            }
            else {
                fileDownloadProcess$execute$10.label = v ^ 0x80000000;
            }
        }
        else {
            fileDownloadProcess$execute$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    FileDownloadProcess.this = fileDownloadProcess0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FileDownloadProcess.this.execute(this);
                }
            };
        }
        Object object0 = fileDownloadProcess$execute$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(fileDownloadProcess$execute$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                fileDownloadProcess$execute$10.label = 1;
                object0 = this.c(fileDownloadProcess$execute$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((CafeAsyncState)object0) instanceof Error) {
            Throwable throwable0 = ((Error)(((CafeAsyncState)object0))).getError().getCause();
            AppStateSender.sendDownloadError((throwable0 instanceof Exception ? ((Exception)throwable0) : null), this.a.toString());
        }
        return (CafeAsyncState)object0;
    }
}

