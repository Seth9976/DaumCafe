package Q3;

import android.os.Handler.Callback;
import android.os.Message;
import com.kakao.adfit.ads.talk.TalkNativeAdProvider;
import com.kakao.sdk.auth.CustomTabLauncherActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

public final class k implements Handler.Callback {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        switch(this.b) {
            case 0: {
                q q0 = (q)this.c;
                q0.getClass();
                int v = message0.what;
                if(v != 0) {
                    ArrayList arrayList0 = q0.l;
                    switch(v) {
                        case 1: {
                            p p2 = (p)message0.obj;
                            int v5 = p2.index;
                            int v6 = (int)(((Integer)p2.customData));
                            q0.t = v5 != 0 || v6 != ((k0)q0.t).getLength() ? ((k0)q0.t).cloneAndRemove(v5, v6) : ((k0)q0.t).cloneAndClear();
                            for(int v7 = v6 - 1; v7 >= v5; --v7) {
                                o o1 = (o)arrayList0.remove(v7);
                                q0.n.remove(o1.uid);
                                q0.k(v7, -1, -o1.mediaSource.getTimeline().getWindowCount());
                                o1.isRemoved = true;
                                q0.o(o1);
                            }
                            q0.r(p2.onCompletionAction);
                            return true;
                        }
                        case 2: {
                            p p1 = (p)message0.obj;
                            l0 l00 = ((k0)q0.t).cloneAndRemove(p1.index, p1.index + 1);
                            q0.t = l00;
                            q0.t = ((k0)l00).cloneAndInsert(((int)(((Integer)p1.customData))), 1);
                            int v1 = (int)(((Integer)p1.customData));
                            int v2 = Math.min(p1.index, v1);
                            int v3 = Math.max(p1.index, v1);
                            int v4 = ((o)arrayList0.get(v2)).firstWindowIndexInChild;
                            arrayList0.add(v1, arrayList0.remove(p1.index));
                            while(v2 <= v3) {
                                o o0 = (o)arrayList0.get(v2);
                                o0.childIndex = v2;
                                o0.firstWindowIndexInChild = v4;
                                v4 += o0.mediaSource.getTimeline().getWindowCount();
                                ++v2;
                            }
                            q0.r(p1.onCompletionAction);
                            return true;
                        }
                        case 3: {
                            p p0 = (p)message0.obj;
                            q0.t = (l0)p0.customData;
                            q0.r(p0.onCompletionAction);
                            return true;
                        }
                        case 4: {
                            q0.t();
                            return true;
                        }
                        case 5: {
                            q0.n(((Set)message0.obj));
                            return true;
                        }
                        default: {
                            throw new IllegalStateException();
                        }
                    }
                }
                p p3 = (p)message0.obj;
                q0.t = ((k0)q0.t).cloneAndInsert(p3.index, ((Collection)p3.customData).size());
                q0.i(p3.index, ((Collection)p3.customData));
                q0.r(p3.onCompletionAction);
                return true;
            }
            case 1: {
                ((androidx.compose.ui.graphics.layer.q)this.c).a(((androidx.compose.ui.graphics.layer.q)this.c).b);
                return true;
            }
            case 2: {
                return TalkNativeAdProvider.b(((TalkNativeAdProvider)this.c), message0);
            }
            default: {
                return CustomTabLauncherActivity.g(((CustomTabLauncherActivity)this.c), message0);
            }
        }
    }
}

