package com.kakao.adfit.m;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.A;

public final class e {
    private final Context a;
    private f b;

    public e(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        f f0 = this.c();
        this.b = f0;
        if(f0 != null) {
            b b0 = f0.d();
            if(!A.areEqual(b0.c(), "3.15.3")) {
                if(!b0.b().a()) {
                    this.a(b0);
                }
                this.a();
            }
        }
    }

    public final void a() {
        try {
            try {
                f f0 = this.c();
                if(f0 != null) {
                    f0.a();
                }
            }
            catch(Exception exception0) {
                com.kakao.adfit.n.f.b(("Failed to delete the log: " + exception0));
            }
            this.b = null;
        }
        catch(Throwable throwable0) {
            this.b = null;
            throw throwable0;
        }
    }

    public final void a(a a0) {
        A.checkNotNullParameter(a0, "action");
        f f0 = this.c();
        if(f0 != null) {
            b b0 = f0.d();
            if(b0 != null) {
                if(!b0.b().b()) {
                    if(!b0.b().a()) {
                        this.a(b0);
                    }
                    this.a();
                }
                try {
                    f f1 = this.c();
                    if(f1 != null) {
                        f1.a(a0);
                    }
                }
                catch(Exception exception0) {
                    com.kakao.adfit.n.f.b(("Failed to write the log: " + exception0));
                    this.b = null;
                }
            }
        }
    }

    public final void a(b b0) {
        A.checkNotNullParameter(b0, "log");
        new d(this.a).a(b0);
    }

    public final void b() {
        try {
            f f0 = this.c();
            if(f0 != null) {
                f0.c();
            }
        }
        catch(Exception exception0) {
            com.kakao.adfit.n.f.b(("Failed to flush the log: " + exception0));
            this.b = null;
        }
    }

    private final f c() {
        if(this.b == null) {
            try {
                File file0 = this.a.getFilesDir();
                A.checkNotNullExpressionValue(file0, "context.filesDir");
                this.b = f.g.a(file0);
                return this.b;
            }
            catch(Exception exception0) {
                com.kakao.adfit.n.f.b(("Failed to open the log: " + exception0));
            }
        }
        return this.b;
    }
}

