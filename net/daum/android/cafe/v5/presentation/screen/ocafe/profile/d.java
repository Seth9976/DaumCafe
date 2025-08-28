package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import G0.g;
import G1.o;
import Qd.f;
import android.app.SharedElementCallback.OnSharedElementsReadyListener;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import androidx.core.view.G0;
import androidx.fragment.app.I0;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MissingSchemeDataException;
import com.google.android.exoplayer2.drm.b;
import j4.l;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.z;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.mf.login.ui.DaumLoginBridgeActivity;
import net.daum.mf.login.ui.web.DaumLoginMailCreationActivity;
import ob.h;
import s0.y1;
import u5.j;
import u5.p;
import za.q;
import zd.a;

public final class d implements g, o, f, Sd.d, c, I0, l, net.daum.android.cafe.widget.cafelayout.tabbar.sub.c, y1, p, w3.c, x3.d {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 2: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                if(((ActivityResult)object0).getResultCode() == -1) {
                    Intent intent0 = ((ActivityResult)object0).getData();
                    if(intent0 != null) {
                        String s = intent0.getStringExtra("DELTED_POST_ID");
                        if(s != null) {
                            ((OcafeProfilePostsFragment)object1).p().deletedPost(s);
                        }
                    }
                }
                return;
            }
            case 3: {
                A.checkNotNullParameter(((DaumLoginBridgeActivity)object1), "this$0");
                A.checkNotNullParameter(((ActivityResult)object0), "result");
                ResultReceiver resultReceiver0 = ((DaumLoginBridgeActivity)object1).q;
                if(resultReceiver0 != null) {
                    int v = ((ActivityResult)object0).getResultCode();
                    Bundle bundle0 = null;
                    if(((ActivityResult)object0).getResultCode() == -1) {
                        Intent intent1 = ((ActivityResult)object0).getData();
                        if(intent1 != null) {
                            bundle0 = intent1.getExtras();
                        }
                    }
                    resultReceiver0.send(v, bundle0);
                }
                ((DaumLoginBridgeActivity)object1).setResult(((ActivityResult)object0).getResultCode(), ((ActivityResult)object0).getData());
                ((DaumLoginBridgeActivity)object1).finish();
                return;
            }
            default: {
                A.checkNotNullParameter(((DaumLoginMailCreationActivity)object1), "this$0");
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                net.daum.mf.login.ui.web.g g0 = ((DaumLoginMailCreationActivity)object1).p;
                if(g0 != null) {
                    g0.onFileChooserResult(((ActivityResult)object0));
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.tabbar.sub.c
    public void onClickButton(TabBarButton.Type tabBarButton$Type0, View view0) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        A.checkNotNullParameter(view0, "v");
        net.daum.android.cafe.widget.cafelayout.tabbar.sub.c c0 = ((a)this.c).d;
        if(c0 != null) {
            c0.onClickButton(tabBarButton$Type0, view0);
        }
    }

    @Override  // u5.p
    public void onConfigureTab(j j0, int v) {
        A.checkNotNullParameter(j0, "tab");
        j0.setText(((CharSequence)((Pair)((ArrayList)this.c).get(v)).getFirst()));
        j0.setCustomView(V0.tab_52);
    }

    @Override  // androidx.fragment.app.I0
    public void onFragmentResult(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "<unused var>");
        A.checkNotNullParameter(bundle0, "result");
        Intent intent0 = new Intent().replaceExtras(bundle0);
        ((OcafeProfileCreateOrEditActivity)this.c).setResult(-1, intent0);
        ((OcafeProfileCreateOrEditActivity)this.c).finish();
    }

    @Override  // G1.o
    public void onRefresh() {
        if(this.b != 14) {
            ((q)this.c).b.loadData();
            return;
        }
        ((za.l)this.c).c.loadData();
    }

    @Override  // Sd.d
    public void onScroll(int v, int v1) {
        ((t9.f)this.c).c.onScroll(v, v1);
    }

    @Override  // w3.c
    public void onSessionReleased(com.google.android.exoplayer2.drm.a a0) {
        b b0 = (b)this.c;
        b0.k.remove(a0);
        if(b0.o == a0) {
            b0.o = null;
        }
        if(b0.p == a0) {
            b0.p = null;
        }
        ArrayList arrayList0 = b0.l;
        if(arrayList0.size() > 1 && arrayList0.get(0) == a0) {
            ((com.google.android.exoplayer2.drm.a)arrayList0.get(1)).provision();
        }
        arrayList0.remove(a0);
    }

    @Override  // s0.y1
    public void onSharedElementsReady() {
        s0.c.a(((SharedElementCallback.OnSharedElementsReadyListener)this.c));
    }

    @Override  // Qd.f
    public void onTagSelected(Rd.a a0, int v) {
        String s = a0.getText();
        ((h)this.c).b.etKeyword.setText(s);
        ((h)this.c).b.etKeyword.setSelection(s.length());
    }

    @Override  // G0.g
    public void onTouchExplorationStateChanged(boolean z) {
        if(this.b != 5) {
            v5.l l0 = (v5.l)this.c;
            if(l0.h != null && !z.u(l0.h)) {
                G0.setImportantForAccessibility(l0.d, (z ? 2 : 1));
            }
            return;
        }
        ((com.google.android.material.search.b)this.c).setFocusableInTouchMode(z);
    }

    @Override  // j4.l
    public void sendTo(Object object0) {
        if(this.b != 10) {
            ((s3.c)(((w3.g)object0))).onDrmSessionManagerError(((DefaultDrmSessionManager.MissingSchemeDataException)this.c));
            return;
        }
        ((s3.c)(((w3.g)object0))).onDrmSessionManagerError(((Exception)this.c));
    }

    @Override  // x3.d
    public long timeUsToTargetTime(long v) {
        return ((j4.q)this.c).getSampleNumber(v);
    }
}

