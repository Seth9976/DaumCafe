package net.daum.android.cafe.activity.write.article;

import B1.b;
import B1.d;
import Ca.c;
import H5.h;
import Sb.i;
import U7.l;
import android.content.Context;
import android.text.style.CharacterStyle;
import android.widget.FrameLayout;
import androidx.compose.ui.graphics.O;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.core.f;
import com.kakao.kandinsky.launcher.KandinskyBuilder;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItem;
import com.kakao.kphotopicker.PhotoPickerConfig;
import io.reactivex.exceptions.UndeliverableException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import jeb.synthetic.TWR;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.external.editor.g;
import net.daum.android.cafe.external.retrofit.x;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableEnterCondition;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import retrofit2.r;

public final class o implements l {
    public final int b;

    public o(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1;
        int v = 0;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((OpenGraphItem)object0), "it");
                return L.INSTANCE;
            }
            case 1: {
                Throwable throwable0 = (Throwable)object0;
                return L.INSTANCE;
            }
            case 2: {
                Throwable throwable1 = (Throwable)object0;
                return L.INSTANCE;
            }
            case 3: {
                Throwable throwable2 = (Throwable)object0;
                return L.INSTANCE;
            }
            case 4: {
                if(((Throwable)object0) instanceof CancellationException) {
                    AppStateSender.sendDownloadError(((Exception)(((Throwable)object0))), "cancelDownload");
                }
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((Exception)object0), "it");
                Y.toast(Z0.ResizePhotoException_attach_fail);
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((Exception)object0), "it");
                Y.toast(Z0.ResizePhotoException_attach_fail);
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((CharacterStyle)object0), "it");
                return true;
            }
            case 8: {
                A.checkNotNullParameter(((KandinskyBuilder)object0), "$this$kandinsky");
                ((KandinskyBuilder)object0).imageLibrary(new c(29));
                ((KandinskyBuilder)object0).bitmapLoader(new g(0));
                return L.INSTANCE;
            }
            case 9: {
                A.checkNotNullParameter(((PhotoPickerConfig)object0), "<this>");
                return L.INSTANCE;
            }
            case 10: {
                A.checkNotNullParameter(((PhotoPickerConfig)object0), "<this>");
                return L.INSTANCE;
            }
            case 11: {
                return x.validate(object0);
            }
            case 12: {
                A.checkNotNullParameter(((r)object0), "converter");
                return (r)object0;
            }
            case 13: {
                Throwable throwable3 = (Throwable)object0;
                A.checkNotNullParameter(throwable3, "throwable");
                if(throwable3 instanceof UndeliverableException) {
                    throwable3 = ((UndeliverableException)throwable3).getCause();
                }
                if(throwable3 instanceof IOException) {
                    return L.INSTANCE;
                }
                if(throwable3 instanceof InterruptedException) {
                    return L.INSTANCE;
                }
                if(!(throwable3 instanceof NullPointerException) && !(throwable3 instanceof IllegalArgumentException)) {
                    if(throwable3 instanceof IllegalStateException) {
                        Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0 = Thread.currentThread().getUncaughtExceptionHandler();
                        if(thread$UncaughtExceptionHandler0 != null) {
                            thread$UncaughtExceptionHandler0.uncaughtException(Thread.currentThread(), throwable3);
                        }
                        return L.INSTANCE;
                    }
                    if(throwable3 != null) {
                        h.getInstance().recordException(throwable3);
                    }
                    return L.INSTANCE;
                }
                Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler1 = Thread.currentThread().getUncaughtExceptionHandler();
                if(thread$UncaughtExceptionHandler1 != null) {
                    thread$UncaughtExceptionHandler1.uncaughtException(Thread.currentThread(), throwable3);
                }
                return L.INSTANCE;
            }
            case 14: {
                A.checkNotNullParameter(((r)object0), "converter");
                return new i(((r)object0));
            }
            case 15: {
                Throwable throwable4 = (Throwable)object0;
                NotificationController notificationController0 = NotificationController.INSTANCE;
                notificationController0.getClass();
                if(NotificationController.o().getAllCount() == 0) {
                    notificationController0.cancel(0x457);
                }
                return L.INSTANCE;
            }
            case 16: {
                A.checkNotNullParameter(((b)object0), "_connection");
                d d0 = ((b)object0).prepare("DELETE FROM notificationData");
                try {
                    d0.step();
                }
                catch(Throwable throwable5) {
                    TWR.safeClose$NT(d0, throwable5);
                    throw throwable5;
                }
                d0.close();
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((b)object0), "_connection");
                d d1 = ((b)object0).prepare("SELECT count(mId) FROM notificationData");
                try {
                    if(d1.step()) {
                        v = (int)d1.getLong(0);
                    }
                }
                catch(Throwable throwable6) {
                    TWR.safeClose$NT(d1, throwable6);
                    throw throwable6;
                }
                d1.close();
                return v;
            }
            case 18: {
                A.checkNotNullParameter(((b)object0), "_connection");
                d d2 = ((b)object0).prepare("SELECT DISTINCT notificationId  FROM notificationData order by mId DESC");
                try {
                    object1 = new ArrayList();
                    while(d2.step()) {
                        ((ArrayList)object1).add(((int)d2.getLong(0)));
                    }
                }
                catch(Throwable throwable7) {
                    TWR.safeClose$NT(d2, throwable7);
                    throw throwable7;
                }
                d2.close();
                return object1;
            }
            case 19: {
                A.checkNotNullParameter(((String)object0), "it");
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((CorruptionException)object0), "it");
                return f.createEmpty();
            }
            case 22: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                return L.INSTANCE;
            }
            case 23: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                return L.INSTANCE;
            }
            case 24: {
                return CertifiedTableEnterCondition.a(((CertifiedTableGender)object0));
            }
            case 25: {
                return CertifiedTableEnterCondition.b(((CertifiedTableYearOfBirth)object0));
            }
            case 26: {
                A.checkNotNullParameter(((DrawScope)object0), "$this$Canvas");
                List list0 = h0.listOf(new b0[]{b0.box-impl(b0.copy-wmQWz5c$default(b0.Companion.getBlack-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, null)), b0.box-impl(b0.Companion.getTransparent-0d7_KjU())});
                DrawScope.drawRect-AsUm42w$default(((DrawScope)object0), O.verticalGradient-8A-3gB4$default(P.Companion, list0, 0.0f, 0.0f, 0, 14, null), 0L, 0L, 0.0f, null, null, 0, 0x7E, null);
                return L.INSTANCE;
            }
            case 27: {
                Integer integer0 = (Integer)object0;
                return L.INSTANCE;
            }
            case 28: {
                A.checkNotNullParameter(((Context)object0), "context");
                return new FrameLayout(((Context)object0));
            }
            default: {
                ((Integer)object0).intValue();
                return D.dp2px(62);
            }
        }
    }
}

