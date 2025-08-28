package androidx.compose.ui.contentcapture;

import T1.a;
import U7.l;
import android.os.Build.VERSION;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest.Builder;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.i;
import androidx.core.util.e;
import java.util.List;
import java.util.function.Consumer;
import kotlin.collections.B0;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(AndroidContentCaptureManager androidContentCaptureManager0, LongSparseArray longSparseArray0) {
        B0 b00 = e.keyIterator(longSparseArray0);
        while(b00.hasNext()) {
            long v = b00.nextLong();
            ViewTranslationResponse viewTranslationResponse0 = a.q(longSparseArray0.get(v));
            if(viewTranslationResponse0 != null) {
                TranslationResponseValue translationResponseValue0 = a.n(viewTranslationResponse0);
                if(translationResponseValue0 != null) {
                    CharSequence charSequence0 = a.s(translationResponseValue0);
                    if(charSequence0 != null) {
                        o1 o10 = (o1)androidContentCaptureManager0.getCurrentSemanticsNodes$ui_release().get(((int)v));
                        if(o10 != null) {
                            SemanticsNode semanticsNode0 = o10.getSemanticsNode();
                            if(semanticsNode0 != null) {
                                androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n.INSTANCE.getSetTextSubstitution());
                                if(a0 != null) {
                                    l l0 = (l)a0.getAction();
                                    if(l0 != null) {
                                        Boolean boolean0 = (Boolean)l0.invoke(new i(charSequence0.toString(), null, null, 6, null));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onCreateVirtualViewTranslationRequests(AndroidContentCaptureManager androidContentCaptureManager0, long[] arr_v, int[] arr_v1, Consumer consumer0) {
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            o1 o10 = (o1)androidContentCaptureManager0.getCurrentSemanticsNodes$ui_release().get(((int)v1));
            if(o10 != null) {
                SemanticsNode semanticsNode0 = o10.getSemanticsNode();
                if(semanticsNode0 != null) {
                    a.t();
                    ViewTranslationRequest.Builder viewTranslationRequest$Builder0 = a.o(androidContentCaptureManager0.getView().getAutofillId(), ((long)semanticsNode0.getId()));
                    List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u.INSTANCE.getText());
                    if(list0 != null) {
                        String s = i0.a.fastJoinToString$default(list0, "\n", null, null, 0, null, null, 62, null);
                        if(s != null) {
                            a.A(viewTranslationRequest$Builder0, a.m(new i(s, null, null, 6, null)));
                            consumer0.accept(a.p(viewTranslationRequest$Builder0));
                        }
                    }
                }
            }
        }
    }

    public final void onVirtualViewTranslationResponses(AndroidContentCaptureManager androidContentCaptureManager0, LongSparseArray longSparseArray0) {
        if(Build.VERSION.SDK_INT < 0x1F) {
            return;
        }
        if(A.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            b.a(androidContentCaptureManager0, longSparseArray0);
            return;
        }
        androidContentCaptureManager0.getView().post(new Bd.e(13, androidContentCaptureManager0, longSparseArray0));
    }
}

