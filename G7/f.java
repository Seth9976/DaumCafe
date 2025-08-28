package g7;

import android.content.ContentResolver;
import android.content.Context;
import com.kakao.kandinsky.bitmap.repository.BitmapRepository;
import dagger.internal.d;
import dagger.internal.e;

public final class f {
    public final b a;
    public final a b;
    public e c;
    public e d;
    public e e;
    public e f;
    public e g;

    public f(b b0, a a0, h h0) {
        super();
        this.a = b0;
        this.b = a0;
        this.a(b0, h0);
    }

    public final BitmapRepository a() {
        return new BitmapRepository(((Context)d.checkNotNullFromProvides(this.a.a)), ((ContentResolver)this.c.get()), this.b.a);
    }

    public final void a(b b0, h h0) {
        this.c = dagger.internal.a.provider(new g7.e(b0));
        this.d = dagger.internal.a.provider(new g7.d(b0));
        this.e = dagger.internal.a.provider(new b2.a(dagger.internal.a.provider(new c(b0))));
        this.f = dagger.internal.a.provider(new i(h0, dagger.internal.a.provider(new j(h0))));
        this.g = dagger.internal.a.provider(new k(h0, dagger.internal.a.provider(new l(h0))));
    }
}

