package yc;

import Ac.b;
import Ac.d;
import Ac.f;
import Ac.j;
import android.content.Context;
import android.net.Uri;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import zc.h;
import zc.l;

public final class q extends B {
    public static final int $stable;
    public static final p Companion;
    public final l b;

    static {
        q.Companion = new p(null);
        q.$stable = 8;
    }

    public q(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        h h0;
        super(uri0);
        Uri uri1 = this.a;
        if(uri1 == null) {
            h0 = new h();
        }
        else {
            List list0 = uri1.getPathSegments();
            if(list0.contains("event")) {
                String s = uri1.toString();
                A.checkNotNullExpressionValue(s, "toString(...)");
                h0 = new d(s);
            }
            else {
                A.checkNotNull(list0);
                String s1 = (String)s0.firstOrNull(list0);
                if(s1 == null) {
                    h0 = new b();
                }
                else {
                    switch(s1) {
                        case "c": {
                            String s2 = (String)s0.getOrNull(list0, 1);
                            if(s2 == null) {
                                h0 = new h();
                            }
                            else {
                                long v = Long.parseLong(s2);
                                String s3 = (String)s0.getOrNull(list0, 2);
                                if(s3 == null) {
                                    h0 = new h();
                                }
                                else {
                                    String s4 = (String)s0.getOrNull(list0, 3);
                                    h0 = s4 == null ? new h() : new Ac.h(v, s3, s4);
                                }
                            }
                            break;
                        }
                        case "p": {
                            String s5 = (String)s0.getOrNull(list0, 1);
                            if(s5 == null) {
                                h0 = new h();
                            }
                            else {
                                long v1 = Long.parseLong(s5);
                                String s6 = (String)s0.getOrNull(list0, 2);
                                h0 = s6 == null ? new h() : new j(v1, s6);
                            }
                            break;
                        }
                        case "t": {
                            String s7 = (String)s0.getOrNull(list0, 1);
                            h0 = s7 == null ? new h() : new f(Long.parseLong(s7));
                            break;
                        }
                        default: {
                            h0 = new b();
                        }
                    }
                }
            }
        }
        this.b = h0;
    }

    @Override  // yc.B
    public MainTab getStartTab() {
        return MainTab.OCAFE;
    }

    public static final boolean isAcceptablePath(Uri uri0) {
        return q.Companion.isAcceptablePath(uri0);
    }

    @Override  // yc.B
    public void startActivityByScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this.b.startScheme(context0);
    }
}

