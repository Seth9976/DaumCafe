package com.kakao.adfit.n;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver.OnWindowFocusChangeListener;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.A;

public abstract class k0 {
    public static final k a(View view0, View.OnAttachStateChangeListener view$OnAttachStateChangeListener0) {
        public static final class a implements k {
            private boolean b;
            final View c;
            final View.OnAttachStateChangeListener d;

            public a(View view0, View.OnAttachStateChangeListener view$OnAttachStateChangeListener0) {
                this.c = view0;
                this.d = view$OnAttachStateChangeListener0;
                super();
            }

            @Override  // com.kakao.adfit.n.k
            public void a() {
                if(this.b()) {
                    return;
                }
                try {
                    this.b = true;
                    this.c.removeOnAttachStateChangeListener(this.d);
                }
                catch(Exception unused_ex) {
                }
            }

            public boolean b() {
                return this.b;
            }
        }

        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(view$OnAttachStateChangeListener0, "listener");
        view0.addOnAttachStateChangeListener(view$OnAttachStateChangeListener0);
        return new a(view0, view$OnAttachStateChangeListener0);
    }

    public static final k a(View view0, ViewTreeObserver.OnPreDrawListener viewTreeObserver$OnPreDrawListener0) {
        public static final class b implements k {
            private boolean b;
            final ViewTreeObserver c;
            final ViewTreeObserver.OnPreDrawListener d;

            public b(ViewTreeObserver viewTreeObserver0, ViewTreeObserver.OnPreDrawListener viewTreeObserver$OnPreDrawListener0) {
                this.c = viewTreeObserver0;
                this.d = viewTreeObserver$OnPreDrawListener0;
                super();
            }

            @Override  // com.kakao.adfit.n.k
            public void a() {
                if(this.b()) {
                    return;
                }
                try {
                    this.b = true;
                    if(this.c.isAlive()) {
                        this.c.removeOnPreDrawListener(this.d);
                    }
                }
                catch(Exception unused_ex) {
                }
            }

            public boolean b() {
                return this.b;
            }
        }

        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(viewTreeObserver$OnPreDrawListener0, "listener");
        ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
        viewTreeObserver0.addOnPreDrawListener(viewTreeObserver$OnPreDrawListener0);
        return new b(viewTreeObserver0, viewTreeObserver$OnPreDrawListener0);
    }

    public static final k a(View view0, ViewTreeObserver.OnWindowFocusChangeListener viewTreeObserver$OnWindowFocusChangeListener0) {
        public static final class c implements k {
            private boolean b;
            final ViewTreeObserver c;
            final ViewTreeObserver.OnWindowFocusChangeListener d;

            public c(ViewTreeObserver viewTreeObserver0, ViewTreeObserver.OnWindowFocusChangeListener viewTreeObserver$OnWindowFocusChangeListener0) {
                this.c = viewTreeObserver0;
                this.d = viewTreeObserver$OnWindowFocusChangeListener0;
                super();
            }

            @Override  // com.kakao.adfit.n.k
            public void a() {
                if(this.b()) {
                    return;
                }
                try {
                    this.b = true;
                    if(this.c.isAlive()) {
                        this.c.removeOnWindowFocusChangeListener(this.d);
                    }
                }
                catch(Exception unused_ex) {
                }
            }

            public boolean b() {
                return this.b;
            }
        }

        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(viewTreeObserver$OnWindowFocusChangeListener0, "listener");
        ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
        viewTreeObserver0.addOnWindowFocusChangeListener(viewTreeObserver$OnWindowFocusChangeListener0);
        return new c(viewTreeObserver0, viewTreeObserver$OnWindowFocusChangeListener0);
    }
}

