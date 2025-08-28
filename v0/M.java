package V0;

import androidx.collection.h;
import androidx.core.util.l;
import java.util.Arrays;
import java.util.List;

public abstract class m {
    public final r a;
    public t b;
    public boolean c;
    public boolean d;
    public int[] e;
    public h f;
    public boolean g;
    public int h;
    public int i;
    public o j;

    public m(r r0) {
        super();
        this.h = 0xFF00FF00;
        this.i = 0;
        this.j = new i();
        l.checkNotNull(r0, "metadataLoader cannot be null.");
        this.a = r0;
    }

    public m registerInitCallback(p p0) {
        l.checkNotNull(p0, "initCallback cannot be null");
        if(this.f == null) {
            this.f = new h();
        }
        this.f.add(p0);
        return this;
    }

    public m setEmojiSpanIndicatorColor(int v) {
        this.h = v;
        return this;
    }

    public m setEmojiSpanIndicatorEnabled(boolean z) {
        this.g = z;
        return this;
    }

    public m setGlyphChecker(o o0) {
        l.checkNotNull(o0, "GlyphChecker cannot be null");
        this.j = o0;
        return this;
    }

    public m setMetadataLoadStrategy(int v) {
        this.i = v;
        return this;
    }

    public m setReplaceAll(boolean z) {
        this.c = z;
        return this;
    }

    public m setSpanFactory(t t0) {
        this.b = t0;
        return this;
    }

    public m setUseEmojiAsDefaultStyle(boolean z) {
        return this.setUseEmojiAsDefaultStyle(z, null);
    }

    public m setUseEmojiAsDefaultStyle(boolean z, List list0) {
        this.d = z;
        if(z && list0 != null) {
            this.e = new int[list0.size()];
            int v = 0;
            for(Object object0: list0) {
                this.e[v] = (int)(((Integer)object0));
                ++v;
            }
            Arrays.sort(this.e);
            return this;
        }
        this.e = null;
        return this;
    }

    public m unregisterInitCallback(p p0) {
        l.checkNotNull(p0, "initCallback cannot be null");
        h h0 = this.f;
        if(h0 != null) {
            h0.remove(p0);
        }
        return this;
    }
}

