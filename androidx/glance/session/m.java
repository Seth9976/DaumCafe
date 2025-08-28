package androidx.glance.session;

import N4.c;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.core.splashscreen.p;
import androidx.room.support.b;
import androidx.work.impl.model.J;
import c3.f;
import c3.i;
import coil.g;
import com.google.android.material.internal.v;
import f3.D;
import i4.k;
import j4.G;
import j4.Y;
import j4.l;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import l6.d;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.search.result.SearchTab;
import r3.O;
import r3.h;
import u.a;
import u5.j;
import v5.E;

public final class m implements c, p, o, b, f, i, g, v, k, G, l, k3.c, n3.p, h, a, u5.p, E, vd.g {
    public final int b;

    public m(int v) {
        this.b = v;
        super();
    }

    @Override  // u.a, c3.f, n3.p
    public Object apply(Object object0) {
        switch(this.b) {
            case 2: {
                if(((List)object0) != null) {
                    Object object2 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                    for(Object object3: ((List)object0)) {
                        ((ArrayList)object2).add(((J)object3).toWorkInfo());
                    }
                    return object2;
                }
                return null;
            }
            case 15: {
                return ((d)object0).toByteArray();
            }
            case 16: {
                return ((Cursor)object0).getCount() <= 0 ? false : true;
            }
            default: {
                Object object1 = new ArrayList();
                while(((Cursor)object0).moveToNext()) {
                    D d0 = f3.E.builder().setBackendName(((Cursor)object0).getString(1)).setPriority(q3.a.valueOf(((Cursor)object0).getInt(2)));
                    String s = ((Cursor)object0).getString(3);
                    ((ArrayList)object1).add(d0.setExtras((s == null ? null : Base64.decode(s, 0))).build());
                }
                return object1;
            }
        }
    }

    @Override  // vd.g
    public Object build(Context context0) {
        switch(this.b) {
            case 9: {
                return new e9.b(context0);
            }
            case 21: {
                return new ob.b(context0);
            }
            default: {
                return new oc.a(context0);
            }
        }
    }

    @Override  // i4.k
    public String buildCacheKey(h4.k k0) {
        return k0.key == null ? i4.o.generateKey(k0.uri) : k0.key;
    }

    @Override  // v5.E
    public int countLength(Editable editable0) {
        return editable0 == null ? 0 : editable0.length();
    }

    @Override  // coil.g
    public coil.h create(coil.request.l l0) {
        return coil.h.NONE;
    }

    // 去混淆评级： 低(25)
    @Override  // j4.G
    public boolean evaluate(Object object0) {
        String s = Y.toLowerInvariant(((String)object0));
        return !TextUtils.isEmpty(s) && (!s.contains("text") || s.contains("text/vtt")) && !s.contains("html") && !s.contains("xml");
    }

    @Override  // androidx.room.support.b
    public long getMillis() {
        return SystemClock.uptimeMillis();
    }

    @Override  // r3.h
    public void invokeListener(O o0) {
        if(this.b != 23) {
            o0.onSeekProcessed();
            return;
        }
        o0.onPositionDiscontinuity(1);
    }

    @Override  // androidx.glance.session.o
    public long markNow() {
        return System.currentTimeMillis();
    }

    @Override  // com.google.android.material.internal.v
    public void onAnimationUpdate(ValueAnimator valueAnimator0, View view0) {
        switch(this.b) {
            case 4: {
                view0.setTranslationX(((float)(((Float)valueAnimator0.getAnimatedValue()))));
                return;
            }
            case 5: {
                Float float0 = (Float)valueAnimator0.getAnimatedValue();
                view0.setScaleX(((float)float0));
                view0.setScaleY(((float)float0));
                return;
            }
            case 6: {
                view0.setTranslationY(((float)(((Float)valueAnimator0.getAnimatedValue()))));
                return;
            }
            default: {
                view0.setAlpha(((float)(((Float)valueAnimator0.getAnimatedValue()))));
            }
        }
    }

    @Override  // u5.p
    public void onConfigureTab(j j0, int v) {
        int v1;
        if(this.b != 19) {
            Object object0 = null;
            A.checkNotNullParameter(j0, "tab");
            for(Object object1: SearchTab.getEntries()) {
                if(((SearchTab)object1).getIndex() == v) {
                    object0 = object1;
                    break;
                }
            }
            if(((SearchTab)object0) != null) {
                j0.setText(((SearchTab)object0).getResName());
            }
            j0.setCustomView(V0.tab_52);
            return;
        }
        A.checkNotNullParameter(j0, "tab");
        j0.setCustomView(V0.tab_52);
        switch(v) {
            case 0: {
                v1 = Z0.cafe;
                break;
            }
            case 1: {
                v1 = Z0.board;
                break;
            }
            default: {
                v1 = Z0.following;
            }
        }
        j0.setText(v1);
    }

    @Override  // c3.i
    public void onSchedule(Exception exception0) {
    }

    @Override  // j4.l
    public void sendTo(Object object0) {
        switch(this.b) {
            case 26: {
                ((s3.c)(((w3.g)object0))).onDrmSessionReleased();
                return;
            }
            case 27: {
                ((s3.c)(((w3.g)object0))).onDrmSessionAcquired();
                return;
            }
            case 28: {
                ((s3.c)(((w3.g)object0))).onDrmKeysRestored();
                return;
            }
            default: {
                ((s3.c)(((w3.g)object0))).onDrmKeysLoaded();
            }
        }
    }

    @Override  // androidx.core.splashscreen.p
    public boolean shouldKeepOnScreen() {
        return true;
    }

    @Override  // k3.c
    public Object shouldRetry(Object object0, Object object1) {
        URL uRL0 = ((d3.c)object1).b;
        if(uRL0 != null) {
            j3.a.d("CctTransportBackend", "Following redirect to: %s", uRL0);
            return new d3.b(((d3.c)object1).b, ((d3.b)object0).b, ((d3.b)object0).c);
        }
        return null;
    }

    @Override  // N4.c
    public Object then(N4.j j0) {
        return this.b == 13 ? 403 : -1;
    }
}

