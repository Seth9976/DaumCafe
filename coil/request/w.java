package coil.request;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.j0;
import coil.decode.DataSource;
import coil.memory.MemoryCache.Key;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class w extends m {
    public final Drawable a;
    public final l b;
    public final DataSource c;
    public final MemoryCache.Key d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public w(Drawable drawable0, l l0, DataSource dataSource0, MemoryCache.Key memoryCache$Key0, String s, boolean z, boolean z1) {
        super(null);
        this.a = drawable0;
        this.b = l0;
        this.c = dataSource0;
        this.d = memoryCache$Key0;
        this.e = s;
        this.f = z;
        this.g = z1;
    }

    public w(Drawable drawable0, l l0, DataSource dataSource0, MemoryCache.Key memoryCache$Key0, String s, boolean z, boolean z1, int v, s s1) {
        this(drawable0, l0, dataSource0, ((v & 8) == 0 ? memoryCache$Key0 : null), ((v & 16) == 0 ? s : null), ((v & 0x20) == 0 ? z : false), ((v & 0x40) == 0 ? z1 : false));
    }

    public final w copy(Drawable drawable0, l l0, DataSource dataSource0, MemoryCache.Key memoryCache$Key0, String s, boolean z, boolean z1) {
        return new w(drawable0, l0, dataSource0, memoryCache$Key0, s, z, z1);
    }

    public static w copy$default(w w0, Drawable drawable0, l l0, DataSource dataSource0, MemoryCache.Key memoryCache$Key0, String s, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            drawable0 = w0.getDrawable();
        }
        if((v & 2) != 0) {
            l0 = w0.getRequest();
        }
        if((v & 4) != 0) {
            dataSource0 = w0.c;
        }
        if((v & 8) != 0) {
            memoryCache$Key0 = w0.d;
        }
        if((v & 16) != 0) {
            s = w0.e;
        }
        if((v & 0x20) != 0) {
            z = w0.f;
        }
        if((v & 0x40) != 0) {
            z1 = w0.g;
        }
        return w0.copy(drawable0, l0, dataSource0, memoryCache$Key0, s, z, z1);
    }

    // 去混淆评级： 中等(60)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof w && A.areEqual(this.getDrawable(), ((w)object0).getDrawable()) && A.areEqual(this.getRequest(), ((w)object0).getRequest()) && this.c == ((w)object0).c && A.areEqual(this.d, ((w)object0).d) && A.areEqual(this.e, ((w)object0).e) && this.f == ((w)object0).f && this.g == ((w)object0).g;
    }

    public final DataSource getDataSource() {
        return this.c;
    }

    public final String getDiskCacheKey() {
        return this.e;
    }

    @Override  // coil.request.m
    public Drawable getDrawable() {
        return this.a;
    }

    public final MemoryCache.Key getMemoryCacheKey() {
        return this.d;
    }

    @Override  // coil.request.m
    public l getRequest() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.getDrawable().hashCode();
        int v1 = this.getRequest().hashCode();
        int v2 = this.c.hashCode();
        int v3 = 0;
        int v4 = this.d == null ? 0 : this.d.hashCode();
        String s = this.e;
        if(s != null) {
            v3 = s.hashCode();
        }
        return Boolean.hashCode(this.g) + j0.f((((v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + v4) * 0x1F + v3) * 0x1F, 0x1F, this.f);
    }

    public final boolean isPlaceholderCached() {
        return this.g;
    }

    public final boolean isSampled() {
        return this.f;
    }
}

