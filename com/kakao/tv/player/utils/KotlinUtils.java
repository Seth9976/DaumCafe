package com.kakao.tv.player.utils;

import U7.l;
import android.os.Parcel;
import android.os.SystemClock;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.core.view.G0;
import androidx.lifecycle.X;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000Z\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001A\u001D\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000\u00A2\u0006\u0004\b\u0003\u0010\u0004\u001A\u001D\u0010\u0005\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000\u00A2\u0006\u0004\b\u0005\u0010\u0004\u001A\u0015\u0010\b\u001A\u00020\u0007*\u0004\u0018\u00010\u0006H\u0000\u00A2\u0006\u0004\b\b\u0010\t\u001A\u0015\u0010\u000B\u001A\u00020\u0007*\u0004\u0018\u00010\nH\u0000\u00A2\u0006\u0004\b\u000B\u0010\f\u001A\u0015\u0010\r\u001A\u00020\u0007*\u0004\u0018\u00010\nH\u0000\u00A2\u0006\u0004\b\r\u0010\f\u001A1\u0010\u0013\u001A\u00020\u0012\"\u0004\b\u0000\u0010\u000E*\b\u0012\u0004\u0012\u00028\u00000\u000F2\u0012\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0010\u00A2\u0006\u0004\b\u0013\u0010\u0014\u001A1\u0010\u0019\u001A\u00020\u0012*\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001A\u00020\u00162\u0012\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0010\u00A2\u0006\u0004\b\u0019\u0010\u001A\u001A\u001B\u0010\u001C\u001A\u00020\u0012*\u0004\u0018\u00010\u00152\u0006\u0010\u001B\u001A\u00020\u0007\u00A2\u0006\u0004\b\u001C\u0010\u001D\u001A\u0013\u0010\u001B\u001A\u00020\u0012*\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u001B\u0010\u001E\u001A\u0013\u0010\u001F\u001A\u00020\u0012*\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u001F\u0010\u001E\u001A\u0019\u0010 \u001A\u00020\u0012*\u00020\u00152\u0006\u0010\u001B\u001A\u00020\u0007\u00A2\u0006\u0004\b \u0010\u001D\u001A-\u0010#\u001A\b\u0012\u0004\u0012\u00028\u00000\"\"\u0004\b\u0000\u0010!*\b\u0012\u0004\u0012\u00028\u00000\"2\b\u0010#\u001A\u0004\u0018\u00018\u0000\u00A2\u0006\u0004\b#\u0010$\u001A\u001B\u0010\'\u001A\u00020%*\u00020%2\u0006\u0010&\u001A\u00020\u0000H\u0000\u00A2\u0006\u0004\b\'\u0010(\u001A%\u0010+\u001A\u00020\u0006*\u00020\u00062\u0006\u0010)\u001A\u00020\u00062\b\u0010*\u001A\u0004\u0018\u00010\u0006H\u0000\u00A2\u0006\u0004\b+\u0010,\u001A\'\u0010/\u001A\u0004\u0018\u00010\u0006*\u00020\u00062\u0006\u0010-\u001A\u00020\u00002\b\b\u0002\u0010.\u001A\u00020\u0000H\u0000\u00A2\u0006\u0004\b/\u00100\u001AC\u00107\u001A\u00020\u0012\"\u0004\b\u0000\u00101\"\u0004\b\u0001\u00102*\u0002032\"\u00106\u001A\u001E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000104j\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`5H\u0000\u00A2\u0006\u0004\b7\u00108\u001A;\u00109\u001A\u001E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000104j\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`5\"\u0004\b\u0000\u00101\"\u0004\b\u0001\u00102*\u000203H\u0000\u00A2\u0006\u0004\b9\u0010:\"\u0016\u0010;\u001A\u00020\u00168\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b;\u0010<\"\u0014\u0010=\u001A\u00020\u00168\u0002X\u0082T\u00A2\u0006\u0006\n\u0004\b=\u0010<\u00A8\u0006>"}, d2 = {"", "a", "b", "gcd", "(II)I", "lcm", "", "", "isNumeric", "(Ljava/lang/String;)Z", "", "isNull", "(Ljava/lang/Object;)Z", "isNotNull", "E", "", "Lkotlin/Function1;", "isMatchConsumer", "Lkotlin/L;", "removeIfMatch", "(Ljava/util/List;LU7/l;)V", "Landroid/view/View;", "", "debounceTime", "action", "clickWithDebounce", "(Landroid/view/View;JLU7/l;)V", "visible", "setVisible", "(Landroid/view/View;Z)V", "(Landroid/view/View;)V", "gone", "setVisibleWithAnimationByLaidOut", "T", "Landroidx/lifecycle/X;", "default", "(Landroidx/lifecycle/X;Ljava/lang/Object;)Landroidx/lifecycle/X;", "", "decimals", "round", "(FI)F", "oldValue", "newValue", "replaceIfNotNull", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "startIndex", "endIndex", "substringOrNull", "(Ljava/lang/String;II)Ljava/lang/String;", "A", "B", "Landroid/os/Parcel;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hashMap", "writeGenericHashMap", "(Landroid/os/Parcel;Ljava/util/HashMap;)V", "readGenericHashMap", "(Landroid/os/Parcel;)Ljava/util/HashMap;", "lastClickTime", "J", "INTERVAL_THRESHOLD", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class KotlinUtils {
    private static final long INTERVAL_THRESHOLD = 500L;
    private static long lastClickTime;

    public static final void clickWithDebounce(View view0, long v, l l0) {
        A.checkNotNullParameter(l0, "action");
        if(view0 != null) {
            view0.setOnClickListener(new View.OnClickListener(v, l0) {
                final l $action;
                final long $debounceTime;

                {
                    this.$debounceTime = v;
                    this.$action = l0;
                    super();
                }

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                    A.checkNotNullParameter(view0, "v");
                    if(SystemClock.elapsedRealtime() - KotlinUtils.lastClickTime < this.$debounceTime) {
                        return;
                    }
                    this.$action.invoke(view0);
                    KotlinUtils.lastClickTime = SystemClock.elapsedRealtime();
                }
            });
        }
    }

    public static void clickWithDebounce$default(View view0, long v, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 500L;
        }
        KotlinUtils.clickWithDebounce(view0, v, l0);
    }

    public static final X default(X x0, Object object0) {
        A.checkNotNullParameter(x0, "$this$default");
        x0.setValue(object0);
        return x0;
    }

    public static final int gcd(int v, int v1) {
        if(v <= 0) {
            v = -v;
        }
        if(v1 <= 0) {
            v1 = -v1;
        }
        while(v != v1) {
            if(v > v1) {
                v -= v1;
            }
            else {
                v1 -= v;
            }
        }
        return v;
    }

    public static final void gone(View view0) {
        KotlinUtils.setVisible(view0, false);
    }

    public static final boolean isNotNull(Object object0) {
        return object0 != null;
    }

    public static final boolean isNull(Object object0) {
        return object0 == null;
    }

    public static final boolean isNumeric(String s) {
        return s == null ? false : new Regex("\\d+").matches(s);
    }

    public static final int lcm(int v, int v1) {
        return v * v1 / KotlinUtils.gcd(v, v1);
    }

    public static final HashMap readGenericHashMap(Parcel parcel0) {
        A.checkNotNullParameter(parcel0, "$this$readGenericHashMap");
        HashMap hashMap0 = new HashMap();
        parcel0.readMap(hashMap0, String.class.getClassLoader());
        HashMap hashMap1 = new HashMap();
        for(Object object0: hashMap0.entrySet()) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = null;
            if(object1 == null) {
                object1 = null;
            }
            Object object3 = ((Map.Entry)object0).getValue();
            if(object3 != null) {
                object2 = object3;
            }
            if(object1 != null && object2 != null) {
                hashMap1.put(object1, object2);
            }
        }
        return hashMap1;
    }

    public static final void removeIfMatch(List list0, l l0) {
        A.checkNotNullParameter(list0, "$this$removeIfMatch");
        A.checkNotNullParameter(l0, "isMatchConsumer");
        int v = list0.size() - 1;
        int v1 = 0;
        while(v1 <= v && v >= 0) {
            if(((Boolean)l0.invoke(list0.get(v1))).booleanValue()) {
                list0.remove(v1);
                --v;
            }
            else {
                ++v1;
            }
        }
    }

    public static final String replaceIfNotNull(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "$this$replaceIfNotNull");
        A.checkNotNullParameter(s1, "oldValue");
        return s2 == null ? s : N.replace$default(s, s1, s2, false, 4, null);
    }

    public static final float round(float f, int v) {
        float f1 = (float)Math.pow(10.0, v);
        return ((float)Math.rint(f * f1)) / f1;
    }

    public static final void setVisible(View view0, boolean z) {
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    public static final void setVisibleWithAnimationByLaidOut(View view0, boolean z) {
        A.checkNotNullParameter(view0, "$this$setVisibleWithAnimationByLaidOut");
        if(G0.isLaidOut(view0)) {
            if(z) {
                AnimationUtil.fadeInView$default(view0, 0L, null, 3, null);
                return;
            }
            if(view0.getVisibility() == 0) {
                AnimationUtil.fadeOutView$default(view0, 0L, null, 3, null);
            }
        }
        else {
            KotlinUtils.setVisible(view0, z);
        }
    }

    public static final String substringOrNull(String s, int v, int v1) {
        A.checkNotNullParameter(s, "$this$substringOrNull");
        try {
            String s1 = s.substring(v, v1);
            A.checkNotNullExpressionValue(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return s1;
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public static String substringOrNull$default(String s, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = s.length();
        }
        return KotlinUtils.substringOrNull(s, v, v1);
    }

    public static final void visible(View view0) {
        KotlinUtils.setVisible(view0, true);
    }

    public static final void writeGenericHashMap(Parcel parcel0, HashMap hashMap0) {
        A.checkNotNullParameter(parcel0, "$this$writeGenericHashMap");
        A.checkNotNullParameter(hashMap0, "hashMap");
        parcel0.writeMap(new HashMap(hashMap0));
    }
}

