package i2;

import Z7.B;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.RealImageLoader;
import coil.d;
import coil.decode.DataSource;
import coil.memory.MemoryCache.Key;
import coil.request.l;
import coil.request.p;
import coil.request.v;
import coil.size.Scale;
import coil.size.b;
import coil.size.c;
import coil.size.e;
import coil.size.j;
import coil.util.a;
import coil.util.o;
import coil.util.q;
import coil.util.w;
import com.google.common.base.z;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;

public final class i {
    public static final h Companion = null;
    public static final String EXTRA_DISK_CACHE_KEY = "coil#disk_cache_key";
    public static final String EXTRA_IS_SAMPLED = "coil#is_sampled";
    public static final String EXTRA_TRANSFORMATION_INDEX = "coil#transformation_";
    public static final String EXTRA_TRANSFORMATION_SIZE = "coil#transformation_size";
    public final coil.i a;
    public final v b;

    static {
        i.Companion = new h(null);
    }

    public i(coil.i i0, v v0, w w0) {
        super();
        this.a = i0;
        this.b = v0;
    }

    public final f getCacheValue(l l0, MemoryCache.Key memoryCache$Key0, j j0, Scale scale0) {
        if(!l0.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        g g0 = ((RealImageLoader)this.a).getMemoryCache();
        f f0 = g0 == null ? null : ((i2.j)g0).get(memoryCache$Key0);
        return f0 == null || !this.isCacheValueValid$coil_base_release(l0, memoryCache$Key0, f0, j0, scale0) ? null : f0;
    }

    public final boolean isCacheValueValid$coil_base_release(l l0, MemoryCache.Key memoryCache$Key0, f f0, j j0, Scale scale0) {
        Bitmap.Config bitmap$Config0 = a.getSafeConfig(f0.getBitmap());
        if(!this.b.isConfigValidForHardware(l0, bitmap$Config0)) {
            return false;
        }
        Object object0 = f0.getExtras().get("coil#is_sampled");
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        boolean z = boolean0 == null ? false : boolean0.booleanValue();
        if(b.isOriginal(j0)) {
            return !z;
        }
        String s = (String)memoryCache$Key0.getExtras().get("coil#transformation_size");
        if(s != null) {
            return A.areEqual(s, j0.toString());
        }
        int v = f0.getBitmap().getWidth();
        int v1 = f0.getBitmap().getHeight();
        e e0 = j0.getWidth();
        int v2 = 0x7FFFFFFF;
        int v3 = e0 instanceof c ? ((c)e0).px : 0x7FFFFFFF;
        e e1 = j0.getHeight();
        if(e1 instanceof c) {
            v2 = ((c)e1).px;
        }
        boolean z1 = false;
        double f1 = coil.decode.h.computeSizeMultiplier(v, v1, v3, v2, scale0);
        if(o.getAllowInexactSize(l0)) {
            double f2 = B.coerceAtMost(f1, 1.0);
            z1 = true;
            if(Math.abs(((double)v3) - ((double)v) * f2) > 1.0 && Math.abs(((double)v2) - f2 * ((double)v1)) > 1.0) {
                return f1 == 1.0 || z1 ? f1 <= 1.0 || !z : false;
            }
            return true;
        }
        if(!q.isMinOrMax(v3) && Math.abs(v3 - v) > 1 || !q.isMinOrMax(v2) && Math.abs(v2 - v1) > 1) {
            return f1 == 1.0 || z1 ? f1 <= 1.0 || !z : false;
        }
        return true;
    }

    public final MemoryCache.Key newCacheKey(l l0, Object object0, p p0, coil.h h0) {
        MemoryCache.Key memoryCache$Key0 = l0.getMemoryCacheKey();
        if(memoryCache$Key0 != null) {
            return memoryCache$Key0;
        }
        ((d)h0).keyStart(l0, object0);
        String s = ((RealImageLoader)this.a).getComponents().key(object0, p0);
        ((d)h0).keyEnd(l0, s);
        if(s == null) {
            return null;
        }
        List list0 = l0.getTransformations();
        Map map0 = l0.getParameters().memoryCacheKeys();
        if(list0.isEmpty() && map0.isEmpty()) {
            return new MemoryCache.Key(s, null, 2, null);
        }
        Map map1 = G0.toMutableMap(map0);
        if(!list0.isEmpty()) {
            List list1 = l0.getTransformations();
            if(list1.size() <= 0) {
                map1.put("coil#transformation_size", p0.getSize().toString());
                return new MemoryCache.Key(s, map1);
            }
            z.y(list1.get(0));
            new StringBuilder("coil#transformation_").append(0);
            throw null;
        }
        return new MemoryCache.Key(s, map1);
    }

    public final coil.request.w newResult(coil.intercept.c c0, l l0, MemoryCache.Key memoryCache$Key0, f f0) {
        BitmapDrawable bitmapDrawable0 = new BitmapDrawable(l0.getContext().getResources(), f0.getBitmap());
        DataSource dataSource0 = DataSource.MEMORY_CACHE;
        Object object0 = f0.getExtras().get("coil#disk_cache_key");
        Boolean boolean0 = null;
        String s = object0 instanceof String ? ((String)object0) : null;
        Object object1 = f0.getExtras().get("coil#is_sampled");
        if(object1 instanceof Boolean) {
            boolean0 = (Boolean)object1;
        }
        return boolean0 == null ? new coil.request.w(bitmapDrawable0, l0, dataSource0, memoryCache$Key0, s, false, q.isPlaceholderCached(c0)) : new coil.request.w(bitmapDrawable0, l0, dataSource0, memoryCache$Key0, s, boolean0.booleanValue(), q.isPlaceholderCached(c0));
    }

    public final boolean setCacheValue(MemoryCache.Key memoryCache$Key0, l l0, coil.intercept.b b0) {
        if(!l0.getMemoryCachePolicy().getWriteEnabled()) {
            return false;
        }
        g g0 = ((RealImageLoader)this.a).getMemoryCache();
        if(g0 != null && memoryCache$Key0 != null) {
            Drawable drawable0 = b0.getDrawable();
            BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
            if(bitmapDrawable0 != null) {
                Bitmap bitmap0 = bitmapDrawable0.getBitmap();
                if(bitmap0 != null) {
                    LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                    linkedHashMap0.put("coil#is_sampled", Boolean.valueOf(b0.isSampled()));
                    String s = b0.getDiskCacheKey();
                    if(s != null) {
                        linkedHashMap0.put("coil#disk_cache_key", s);
                    }
                    ((i2.j)g0).set(memoryCache$Key0, new f(bitmap0, linkedHashMap0));
                    return true;
                }
            }
        }
        return false;
    }
}

