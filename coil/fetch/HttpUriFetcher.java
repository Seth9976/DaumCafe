package coil.fetch;

import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.decode.y;
import coil.disk.c;
import coil.disk.o;
import coil.network.CacheResponse;
import coil.network.HttpException;
import coil.request.p;
import coil.util.b;
import java.io.IOException;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.r;
import kotlin.text.T;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.internal.connection.j;
import okhttp3.j0;
import okhttp3.t0;
import okhttp3.v0;
import okhttp3.w0;
import okio.N;
import okio.V;
import okio.m;
import okio.x;

public final class HttpUriFetcher implements n {
    public static final q Companion;
    public final String a;
    public final p b;
    public final l c;
    public final l d;
    public final boolean e;
    public static final okhttp3.p f;
    public static final okhttp3.p g;

    static {
        HttpUriFetcher.Companion = new q(null);
        HttpUriFetcher.f = new okhttp3.n().noCache().noStore().build();
        HttpUriFetcher.g = new okhttp3.n().noCache().onlyIfCached().build();
    }

    public HttpUriFetcher(String s, p p0, l l0, l l1, boolean z) {
        super();
        this.a = s;
        this.b = p0;
        this.c = l0;
        this.d = l1;
        this.e = z;
    }

    public final Object a(w0 w00, d d0) {
        Object object2;
        HttpUriFetcher.executeNetworkRequest.1 httpUriFetcher$executeNetworkRequest$10;
        if(d0 instanceof HttpUriFetcher.executeNetworkRequest.1) {
            httpUriFetcher$executeNetworkRequest$10 = (HttpUriFetcher.executeNetworkRequest.1)d0;
            int v = httpUriFetcher$executeNetworkRequest$10.label;
            if((v & 0x80000000) == 0) {
                httpUriFetcher$executeNetworkRequest$10 = new HttpUriFetcher.executeNetworkRequest.1(this, d0);
            }
            else {
                httpUriFetcher$executeNetworkRequest$10.label = v ^ 0x80000000;
            }
        }
        else {
            httpUriFetcher$executeNetworkRequest$10 = new HttpUriFetcher.executeNetworkRequest.1(this, d0);
        }
        Object object0 = httpUriFetcher$executeNetworkRequest$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(httpUriFetcher$executeNetworkRequest$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                boolean z = coil.util.q.isMainThread();
                l l0 = this.c;
                if(z) {
                    if(this.b.getNetworkCachePolicy().getReadEnabled()) {
                        throw new NetworkOnMainThreadException();
                    }
                    object2 = ((j)((t0)(((okhttp3.q)l0.getValue()))).newCall(w00)).execute();
                    break;
                }
                else {
                    okhttp3.r r0 = ((t0)(((okhttp3.q)l0.getValue()))).newCall(w00);
                    httpUriFetcher$executeNetworkRequest$10.label = 1;
                    object0 = b.await(r0, httpUriFetcher$executeNetworkRequest$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    object2 = (D0)object0;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                object2 = (D0)object0;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((D0)object2).isSuccessful() && ((D0)object2).code() != 304) {
            H0 h00 = ((D0)object2).body();
            if(h00 != null) {
                coil.util.q.closeQuietly(h00);
            }
            throw new HttpException(((D0)object2));
        }
        return object2;
    }

    public static final Object access$executeNetworkRequest(HttpUriFetcher httpUriFetcher0, w0 w00, d d0) {
        return httpUriFetcher0.a(w00, d0);
    }

    public final x b() {
        Object object0 = this.d.getValue();
        A.checkNotNull(object0);
        return ((o)(((coil.disk.d)object0))).getFileSystem();
    }

    public final w0 c() {
        v0 v00 = new v0().url(this.a);
        p p0 = this.b;
        v0 v01 = v00.headers(p0.getHeaders());
        for(Object object0: p0.getTags().asMap().entrySet()) {
            Object object1 = ((Map.Entry)object0).getKey();
            A.checkNotNull(object1, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            v01.tag(((Class)object1), ((Map.Entry)object0).getValue());
        }
        boolean z = p0.getDiskCachePolicy().getReadEnabled();
        boolean z1 = p0.getNetworkCachePolicy().getReadEnabled();
        if(!z1 && z) {
            v01.cacheControl(okhttp3.p.FORCE_CACHE);
            return v01.build();
        }
        if(z1 && !z) {
            if(p0.getDiskCachePolicy().getWriteEnabled()) {
                v01.cacheControl(okhttp3.p.FORCE_NETWORK);
                return v01.build();
            }
            v01.cacheControl(HttpUriFetcher.f);
            return v01.build();
        }
        if(!z1 && !z) {
            v01.cacheControl(HttpUriFetcher.g);
        }
        return v01.build();
    }

    public final CacheResponse d(c c0) {
        Throwable throwable2;
        CacheResponse cacheResponse0;
        try {
            okio.n n0 = N.buffer(this.b().source(((coil.disk.n)c0).getMetadata()));
            try {
                cacheResponse0 = new CacheResponse(n0);
            }
            catch(Throwable throwable0) {
                if(n0 != null) {
                    try {
                        n0.close();
                    }
                    catch(Throwable throwable1) {
                        g.addSuppressed(throwable0, throwable1);
                    }
                }
                throwable2 = throwable0;
                cacheResponse0 = null;
                goto label_18;
            }
            if(n0 == null) {
            label_17:
                throwable2 = null;
            }
            else {
                try {
                    n0.close();
                    goto label_17;
                }
                catch(Throwable throwable2) {
                }
            }
        label_18:
            if(throwable2 != null) {
                throw throwable2;
            }
            A.checkNotNull(cacheResponse0);
            return cacheResponse0;
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    public final y e(c c0) {
        V v0 = ((coil.disk.n)c0).getData();
        x x0 = this.b();
        String s = this.b.getDiskCacheKey();
        if(s == null) {
            s = this.a;
        }
        return ImageSources.create(v0, x0, s, ((coil.disk.n)c0));
    }

    public final c f(c c0, w0 w00, D0 d00, CacheResponse cacheResponse0) {
        c c1;
        Long long0;
        m m2;
        Throwable throwable6;
        L l1;
        m m1;
        L l0;
        m m0;
        D0 d01;
        coil.disk.b b0;
        p p0 = this.b;
        Throwable throwable0 = null;
        if(p0.getDiskCachePolicy().getWriteEnabled() && (!this.e || coil.network.c.Companion.isCacheable(w00, d00))) {
            if(c0 == null) {
                coil.disk.d d0 = (coil.disk.d)this.d.getValue();
                b0 = d0 == null ? null : ((o)d0).openEditor((p0.getDiskCacheKey() == null ? this.a : p0.getDiskCacheKey()));
            }
            else {
                b0 = ((coil.disk.n)c0).closeAndOpenEditor();
            }
            if(b0 == null) {
                return null;
            }
            try {
                if(d00.code() != 304 || cacheResponse0 == null) {
                    goto label_33;
                }
                else {
                    d01 = d00.newBuilder().headers(coil.network.c.Companion.combineHeaders(cacheResponse0.getResponseHeaders(), d00.headers())).build();
                    m0 = N.buffer(this.b().sink(((coil.disk.m)b0).getMetadata(), false));
                    goto label_13;
                }
                c1 = ((coil.disk.m)b0).commitAndOpenSnapshot();
                goto label_85;
            }
            catch(Exception exception0) {
                goto label_81;
            }
            catch(Throwable throwable1) {
                coil.util.q.closeQuietly(d00);
                throw throwable1;
            }
            try {
            label_13:
                new CacheResponse(d01).writeTo(m0);
                l0 = L.INSTANCE;
            }
            catch(Throwable throwable2) {
                if(m0 != null) {
                    try {
                        m0.close();
                    }
                    catch(Throwable throwable3) {
                        try {
                            g.addSuppressed(throwable2, throwable3);
                            throwable0 = throwable2;
                            l0 = null;
                            goto label_29;
                        }
                        catch(Exception exception0) {
                            goto label_81;
                        }
                        catch(Throwable throwable1) {
                            coil.util.q.closeQuietly(d00);
                            throw throwable1;
                        }
                    }
                }
                throwable0 = throwable2;
                l0 = null;
                goto label_29;
            }
            if(m0 != null) {
                try {
                    m0.close();
                }
                catch(Throwable throwable0) {
                }
            }
            try {
            label_29:
                if(throwable0 != null) {
                    throw throwable0;
                }
                A.checkNotNull(l0);
                c1 = ((coil.disk.m)b0).commitAndOpenSnapshot();
                goto label_85;
            label_33:
                m1 = N.buffer(this.b().sink(((coil.disk.m)b0).getMetadata(), false));
            }
            catch(Exception exception0) {
                goto label_81;
            }
            catch(Throwable throwable1) {
                coil.util.q.closeQuietly(d00);
                throw throwable1;
            }
            try {
                new CacheResponse(d00).writeTo(m1);
                l1 = L.INSTANCE;
            }
            catch(Throwable throwable4) {
                if(m1 != null) {
                    try {
                        m1.close();
                    }
                    catch(Throwable throwable5) {
                        try {
                            g.addSuppressed(throwable4, throwable5);
                            throwable6 = throwable4;
                            l1 = null;
                            goto label_52;
                        }
                        catch(Exception exception0) {
                            goto label_81;
                        }
                        catch(Throwable throwable1) {
                            coil.util.q.closeQuietly(d00);
                            throw throwable1;
                        }
                    }
                }
                throwable6 = throwable4;
                l1 = null;
                goto label_52;
            }
            if(m1 != null) {
                try {
                    m1.close();
                }
                catch(Throwable throwable6) {
                    goto label_52;
                }
            }
            throwable6 = null;
            try {
            label_52:
                if(throwable6 != null) {
                    throw throwable6;
                }
                A.checkNotNull(l1);
                m2 = N.buffer(this.b().sink(((coil.disk.m)b0).getData(), false));
            }
            catch(Exception exception0) {
                goto label_81;
            }
            catch(Throwable throwable1) {
                coil.util.q.closeQuietly(d00);
                throw throwable1;
            }
            try {
                H0 h00 = d00.body();
                A.checkNotNull(h00);
                long0 = h00.source().readAll(m2);
            }
            catch(Throwable throwable7) {
                if(m2 != null) {
                    try {
                        m2.close();
                    }
                    catch(Throwable throwable8) {
                        try {
                            g.addSuppressed(throwable7, throwable8);
                            throwable0 = throwable7;
                            long0 = null;
                            goto label_73;
                        }
                        catch(Exception exception0) {
                            goto label_81;
                        }
                        catch(Throwable throwable1) {
                            coil.util.q.closeQuietly(d00);
                            throw throwable1;
                        }
                    }
                }
                throwable0 = throwable7;
                long0 = null;
                goto label_73;
            }
            if(m2 != null) {
                try {
                    m2.close();
                }
                catch(Throwable throwable0) {
                }
            }
            try {
                try {
                label_73:
                    if(throwable0 != null) {
                        throw throwable0;
                    }
                    A.checkNotNull(long0);
                    c1 = ((coil.disk.m)b0).commitAndOpenSnapshot();
                    goto label_85;
                }
                catch(Exception exception0) {
                }
            label_81:
                coil.util.q.abortQuietly(b0);
                throw exception0;
            }
            catch(Throwable throwable1) {
            }
            coil.util.q.closeQuietly(d00);
            throw throwable1;
        label_85:
            coil.util.q.closeQuietly(d00);
            return c1;
        }
        if(c0 != null) {
            coil.util.q.closeQuietly(c0);
        }
        return null;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        HttpUriFetcher httpUriFetcher1;
        D0 d01;
        Object object3;
        H0 h00;
        D0 d00;
        coil.network.c c4;
        c c3;
        HttpUriFetcher httpUriFetcher0;
        Exception exception1;
        c c2;
        Object object2;
        coil.network.c c1;
        c c0;
        coil.fetch.HttpUriFetcher.fetch.1 httpUriFetcher$fetch$10;
        if(d0 instanceof coil.fetch.HttpUriFetcher.fetch.1) {
            httpUriFetcher$fetch$10 = (coil.fetch.HttpUriFetcher.fetch.1)d0;
            int v = httpUriFetcher$fetch$10.label;
            if((v & 0x80000000) == 0) {
                httpUriFetcher$fetch$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        HttpUriFetcher.this = httpUriFetcher0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return HttpUriFetcher.this.fetch(this);
                    }
                };
            }
            else {
                httpUriFetcher$fetch$10.label = v ^ 0x80000000;
            }
        }
        else {
            httpUriFetcher$fetch$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    HttpUriFetcher.this = httpUriFetcher0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return HttpUriFetcher.this.fetch(this);
                }
            };
        }
        Object object0 = httpUriFetcher$fetch$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        j0 j00 = null;
        switch(httpUriFetcher$fetch$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                p p0 = this.b;
                String s = this.a;
                if(p0.getDiskCachePolicy().getReadEnabled()) {
                    coil.disk.d d1 = (coil.disk.d)this.d.getValue();
                    c0 = d1 == null ? null : ((o)d1).openSnapshot((p0.getDiskCacheKey() == null ? s : p0.getDiskCacheKey()));
                }
                else {
                    c0 = null;
                }
                try {
                    if(c0 == null) {
                        c1 = new coil.network.b(this.c(), null).compute();
                    }
                    else {
                        Long long0 = this.b().metadata(((coil.disk.n)c0).getMetadata()).getSize();
                        if(long0 != null && ((long)long0) == 0L) {
                            return new v(this.e(c0), this.getMimeType$coil_base_release(s, null), DataSource.DISK);
                        }
                        if(!this.e) {
                            y y0 = this.e(c0);
                            CacheResponse cacheResponse0 = this.d(c0);
                            if(cacheResponse0 != null) {
                                j00 = cacheResponse0.getContentType();
                            }
                            return new v(y0, this.getMimeType$coil_base_release(s, j00), DataSource.DISK);
                        }
                        c1 = new coil.network.b(this.c(), this.d(c0)).compute();
                        if(c1.getNetworkRequest() == null && c1.getCacheResponse() != null) {
                            return new v(this.e(c0), this.getMimeType$coil_base_release(s, c1.getCacheResponse().getContentType()), DataSource.DISK);
                        }
                    }
                    w0 w00 = c1.getNetworkRequest();
                    A.checkNotNull(w00);
                    httpUriFetcher$fetch$10.L$0 = this;
                    httpUriFetcher$fetch$10.L$1 = c0;
                    httpUriFetcher$fetch$10.L$2 = c1;
                    httpUriFetcher$fetch$10.label = 1;
                    object2 = this.a(w00, httpUriFetcher$fetch$10);
                }
                catch(Exception exception0) {
                    c2 = c0;
                    exception1 = exception0;
                    goto label_113;
                }
                if(object2 == object1) {
                    return object1;
                }
                try {
                    httpUriFetcher0 = this;
                    c3 = c0;
                    c4 = c1;
                    d00 = (D0)object2;
                    h00 = coil.util.q.requireBody(d00);
                    goto label_70;
                }
                catch(Exception exception1) {
                    goto label_112;
                }
            }
            case 1: {
                coil.network.c c5 = (coil.network.c)httpUriFetcher$fetch$10.L$2;
                c2 = (c)httpUriFetcher$fetch$10.L$1;
                httpUriFetcher0 = (HttpUriFetcher)httpUriFetcher$fetch$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    c4 = c5;
                    c3 = c2;
                }
                catch(Exception exception1) {
                    goto label_113;
                }
                try {
                    d00 = (D0)object0;
                    h00 = coil.util.q.requireBody(d00);
                }
                catch(Exception exception1) {
                    goto label_112;
                }
                try {
                label_70:
                    c3 = httpUriFetcher0.f(c3, c4.getNetworkRequest(), d00, c4.getCacheResponse());
                    String s1 = httpUriFetcher0.a;
                    if(c3 != null) {
                        y y1 = httpUriFetcher0.e(c3);
                        CacheResponse cacheResponse1 = httpUriFetcher0.d(c3);
                        if(cacheResponse1 != null) {
                            j00 = cacheResponse1.getContentType();
                        }
                        return new v(y1, httpUriFetcher0.getMimeType$coil_base_release(s1, j00), DataSource.NETWORK);
                    }
                    if(h00.contentLength() > 0L) {
                        return new v(ImageSources.create(h00.source(), httpUriFetcher0.b.getContext()), httpUriFetcher0.getMimeType$coil_base_release(s1, h00.contentType()), (d00.networkResponse() == null ? DataSource.DISK : DataSource.NETWORK));
                    }
                    coil.util.q.closeQuietly(d00);
                    w0 w01 = httpUriFetcher0.c();
                    httpUriFetcher$fetch$10.L$0 = httpUriFetcher0;
                    httpUriFetcher$fetch$10.L$1 = null;
                    httpUriFetcher$fetch$10.L$2 = d00;
                    httpUriFetcher$fetch$10.label = 2;
                    object3 = httpUriFetcher0.a(w01, httpUriFetcher$fetch$10);
                    if(object3 == object1) {
                        return object1;
                    }
                }
                catch(Exception exception2) {
                    goto label_107;
                }
                d01 = d00;
                object0 = object3;
                httpUriFetcher1 = httpUriFetcher0;
                d00 = (D0)object0;
                goto label_101;
            }
            case 2: {
                d01 = (D0)httpUriFetcher$fetch$10.L$2;
                c3 = (c)httpUriFetcher$fetch$10.L$1;
                httpUriFetcher1 = (HttpUriFetcher)httpUriFetcher$fetch$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    d00 = (D0)object0;
                    goto label_101;
                }
                catch(Exception exception3) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        goto label_109;
        try {
        label_101:
            H0 h01 = coil.util.q.requireBody(d00);
            httpUriFetcher1.getClass();
            y y2 = ImageSources.create(h01.source(), httpUriFetcher1.b.getContext());
            j0 j01 = h01.contentType();
            return new v(y2, httpUriFetcher1.getMimeType$coil_base_release(httpUriFetcher1.a, j01), (d00.networkResponse() == null ? DataSource.DISK : DataSource.NETWORK));
        }
        catch(Exception exception2) {
        label_107:
            d01 = d00;
            exception3 = exception2;
        }
        try {
        label_109:
            coil.util.q.closeQuietly(d01);
            throw exception3;
        }
        catch(Exception exception1) {
        label_112:
            c2 = c3;
        }
    label_113:
        if(c2 != null) {
            coil.util.q.closeQuietly(c2);
        }
        throw exception1;
    }

    public final String getMimeType$coil_base_release(String s, j0 j00) {
        String s1 = j00 == null ? null : j00.toString();
        if(s1 == null || kotlin.text.N.startsWith$default(s1, "text/plain", false, 2, null)) {
            String s2 = coil.util.q.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), s);
            if(s2 != null) {
                return s2;
            }
        }
        return s1 == null ? null : T.substringBefore$default(s1, ';', null, 2, null);
    }
}

