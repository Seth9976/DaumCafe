package i4;

import android.net.Uri;
import android.util.Pair;
import androidx.glance.session.m;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache.CacheException;
import com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException;
import h4.i;
import j4.H;
import j4.Y;
import j4.a;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class o {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 0x20000;
    public static final k DEFAULT_CACHE_KEY_FACTORY;

    static {
        o.DEFAULT_CACHE_KEY_FACTORY = new m(12);
    }

    public static void a(AtomicBoolean atomicBoolean0) {
        if(Thread.interrupted() || atomicBoolean0 != null && atomicBoolean0.get()) {
            throw new InterruptedException();
        }
    }

    public static void cache(h4.k k0, b b0, i i0, i4.m m0, AtomicBoolean atomicBoolean0) {
        o.cache(k0, b0, null, new f(b0, i0), new byte[0x20000], null, 0, m0, atomicBoolean0, false);
    }

    public static void cache(h4.k k0, b b0, k k1, f f0, byte[] arr_b, H h0, int v, i4.m m0, AtomicBoolean atomicBoolean0, boolean z) {
        boolean z2;
        long v15;
        long v14;
        long v13;
        long v1;
        n n0;
        a.checkNotNull(f0);
        a.checkNotNull(arr_b);
        String s = ((m)(k1 == null ? o.DEFAULT_CACHE_KEY_FACTORY : k1)).buildCacheKey(k0);
        if(m0 == null) {
            long v2 = k0.length;
            if(v2 == -1L) {
                long v3 = u.getContentLength(((z)b0).getContentMetadata(s));
                v2 = v3 == -1L ? -1L : v3 - k0.absoluteStreamPosition;
            }
            v1 = v2;
            n0 = null;
        }
        else {
            n0 = new n(m0);
            Pair pair0 = o.getCached(k0, b0, k1);
            n0.init(((long)(((Long)pair0.first))), ((long)(((Long)pair0.second))));
            v1 = (long)(((Long)pair0.first));
        }
        long v4 = v1;
        long v5 = k0.absoluteStreamPosition;
        while(v4 != 0L) {
            o.a(atomicBoolean0);
            long v6 = ((z)b0).getCachedLength(s, v5, (v1 == -1L ? v4 : 0x7FFFFFFFFFFFFFFFL));
            if(v6 <= 0L) {
                long v7 = -v6;
                long v8 = v7 == 0x7FFFFFFFFFFFFFFFL ? -1L : v7;
                boolean z1 = v8 == v4;
                long v9 = v5 - k0.absoluteStreamPosition;
                long v10 = v8 == -1L ? -1L : v8 + v9;
                long v11 = v9;
            alab1:
                while(true) {
                    if(h0 != null) {
                        h0.proceed(v);
                    }
                    o.a(atomicBoolean0);
                    int v12 = Long.compare(v10, -1L);
                    if(v12 == 0) {
                        goto label_52;
                    }
                    else {
                        try {
                            v13 = v11;
                            v14 = v7;
                            v15 = f0.open(k0.subrange(v13, v10 - v13));
                            z2 = true;
                            goto label_56;
                        }
                        catch(IOException iOException0) {
                        }
                        catch(Throwable throwable0) {
                            Y.closeQuietly(f0);
                            throw throwable0;
                        }
                        if(!z1) {
                            throw iOException0;
                        }
                        boolean z3 = false;
                        Throwable throwable1 = iOException0;
                        try {
                            while(throwable1 != null) {
                                if(throwable1 instanceof DataSourceException && ((DataSourceException)throwable1).reason == 0) {
                                    z3 = true;
                                    break;
                                }
                                throwable1 = throwable1.getCause();
                            }
                            if(!z3) {
                                throw iOException0;
                            }
                            Y.closeQuietly(f0);
                            v15 = -1L;
                            z2 = false;
                            goto label_56;
                        label_52:
                            v13 = v11;
                            v14 = v7;
                            v15 = -1L;
                            z2 = false;
                        label_56:
                            if(!z2) {
                                v15 = f0.open(k0.subrange(v13, -1L));
                            }
                            if(z1 && n0 != null && v15 != -1L) {
                                n0.onRequestLengthResolved(v15 + v13);
                            }
                            while(true) {
                                if(v13 == v10) {
                                    break alab1;
                                }
                                o.a(atomicBoolean0);
                                int v16 = f0.read(arr_b, 0, (v12 == 0 ? arr_b.length : ((int)Math.min(arr_b.length, v10 - v13))));
                                if(v16 != -1) {
                                    v13 += (long)v16;
                                    if(n0 == null) {
                                        continue;
                                    }
                                    n0.onBytesCached(((long)v16));
                                    continue;
                                }
                                if(n0 != null) {
                                    n0.onRequestLengthResolved(v13);
                                }
                                break alab1;
                            }
                        }
                        catch(PriorityTaskManager.PriorityTooLowException unused_ex) {
                            Y.closeQuietly(f0);
                            v7 = v14;
                            v11 = v13;
                            continue;
                        }
                        catch(Throwable throwable0) {
                            Y.closeQuietly(f0);
                            throw throwable0;
                        }
                    }
                    goto label_56;
                }
                Y.closeQuietly(f0);
                if(v13 - v9 < v14) {
                    if(z && v1 != -1L) {
                        throw new EOFException();
                    }
                    break;
                }
                v6 = v14;
            }
            v5 += v6;
            if(v1 != -1L) {
                v4 -= v6;
            }
        }
    }

    public static String generateKey(Uri uri0) {
        return uri0.toString();
    }

    public static Pair getCached(h4.k k0, b b0, k k1) {
        String s = ((m)(k1 == null ? o.DEFAULT_CACHE_KEY_FACTORY : k1)).buildCacheKey(k0);
        long v = k0.absoluteStreamPosition;
        long v1 = k0.length;
        if(v1 == -1L) {
            long v2 = u.getContentLength(((z)b0).getContentMetadata(s));
            v1 = v2 == -1L ? -1L : v2 - k0.absoluteStreamPosition;
        }
        long v3 = v;
        long v4 = v1;
        long v5 = 0L;
        while(v4 != 0L) {
            int v6 = Long.compare(v4, -1L);
            long v7 = ((z)b0).getCachedLength(s, v3, (v6 == 0 ? 0x7FFFFFFFFFFFFFFFL : v4));
            if(v7 > 0L) {
                v5 += v7;
            }
            else {
                v7 = -v7;
                if(v7 != 0x7FFFFFFFFFFFFFFFL) {
                    goto label_17;
                }
                break;
            }
        label_17:
            v3 += v7;
            if(v6 == 0) {
                v7 = 0L;
            }
            v4 -= v7;
        }
        return Pair.create(v1, v5);
    }

    public static void remove(h4.k k0, b b0, k k1) {
        if(k1 == null) {
            k1 = o.DEFAULT_CACHE_KEY_FACTORY;
        }
        o.remove(b0, ((m)k1).buildCacheKey(k0));
    }

    public static void remove(b b0, String s) {
        z z0 = (z)b0;
        for(Object object0: z0.getCachedSpans(s)) {
            l l0 = (l)object0;
            try {
                z0.removeSpan(l0);
            }
            catch(Cache.CacheException unused_ex) {
            }
        }
    }
}

