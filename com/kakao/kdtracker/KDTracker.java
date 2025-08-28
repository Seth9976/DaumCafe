package com.kakao.kdtracker;

import U7.l;
import android.content.Context;
import android.webkit.URLUtil;
import com.kakao.editortracker.EditorTrackDomain;
import com.kakao.editortracker.EditorTrackerConfig.Builder;
import com.kakao.editortracker.KeditorTracker;
import com.kakao.editortracker.data.Action;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001D\u0010\u0011\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001A\u00020\u000B¢\u0006\u0004\b\u0013\u0010\u0003J=\u0010\u0018\u001A\u00020\u000B2\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001B\u001A\u0004\u0018\u00010\u001A8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010\u001DR\u0016\u0010\u0007\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0007\u0010\u001ER\u0016\u0010\b\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\b\u0010\u001ER\u0016\u0010\t\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\t\u0010\u001ER\u0016\u0010\n\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\n\u0010\u001E¨\u0006\u001F"}, d2 = {"Lcom/kakao/kdtracker/KDTracker;", "", "<init>", "()V", "", "isDebugMode", "", "serviceKey", "serviceDomain", "serviceVersionName", "versionName", "Lkotlin/L;", "registerApplicationInfo", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "serviceReferrer", "register", "(Landroid/content/Context;Ljava/lang/String;)V", "unRegister", "layer1", "layer2", "layer3", "command", "clickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kakao/editortracker/KeditorTracker;", "editorTracker", "Lcom/kakao/editortracker/KeditorTracker;", "Z", "Ljava/lang/String;", "kdtracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KDTracker {
    public static final KDTracker INSTANCE;
    private static KeditorTracker editorTracker;
    private static boolean isDebugMode;
    private static String serviceDomain;
    private static String serviceKey;
    private static String serviceVersionName;
    private static String versionName;

    static {
        KDTracker.INSTANCE = new KDTracker();
        KDTracker.serviceKey = "";
        KDTracker.serviceDomain = "";
        KDTracker.serviceVersionName = "";
        KDTracker.versionName = "";
    }

    private KDTracker() {
        super();
    }

    public final void clickEvent(String s, String s1, String s2, String s3) {
        KeditorTracker keditorTracker0 = KDTracker.editorTracker;
        if(keditorTracker0 != null) {
            keditorTracker0.click(new l(s1, s2, s3) {
                final String $command;
                final String $layer1;
                final String $layer2;
                final String $layer3;

                {
                    this.$layer1 = s;
                    this.$layer2 = s1;
                    this.$layer3 = s2;
                    this.$command = s3;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Action)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Action action0) {
                    A.checkNotNullParameter(action0, "$this$click");
                    action0.setLayer1(this.$layer1);
                    action0.setLayer2(this.$layer2);
                    action0.setLayer3(this.$layer3);
                    action0.setCommand(this.$command);
                }
            });
        }
    }

    public static void clickEvent$default(KDTracker kDTracker0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        if((v & 8) != 0) {
            s3 = null;
        }
        kDTracker0.clickEvent(s, s1, s2, s3);
    }

    public final void register(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "serviceReferrer");
        String s1 = KDTracker.serviceKey;
        String s2 = KDTracker.serviceDomain;
        if(!URLUtil.isValidUrl(s)) {
            s = "";
        }
        KDTracker.editorTracker = new KeditorTracker(context0, s1, s2, s, KDTracker.serviceVersionName, com.kakao.kdtracker.KDTracker.register.1.INSTANCE);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/editortracker/EditorTrackerConfig$Builder;", "Lkotlin/L;", "invoke", "(Lcom/kakao/editortracker/EditorTrackerConfig$Builder;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kdtracker.KDTracker.register.1 extends Lambda implements l {
            public static final com.kakao.kdtracker.KDTracker.register.1 INSTANCE;

            static {
                com.kakao.kdtracker.KDTracker.register.1.INSTANCE = new com.kakao.kdtracker.KDTracker.register.1();
            }

            public com.kakao.kdtracker.KDTracker.register.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Builder)object0));
                return L.INSTANCE;
            }

            public final void invoke(Builder editorTrackerConfig$Builder0) {
                A.checkNotNullParameter(editorTrackerConfig$Builder0, "$this$$receiver");
                editorTrackerConfig$Builder0.setDebugMode(KDTracker.isDebugMode);
                editorTrackerConfig$Builder0.setTrackDomain(EditorTrackDomain.Companion.from(editorTrackerConfig$Builder0.isDebugMode()));
                editorTrackerConfig$Builder0.setEditorVersion("photos-android-" + KDTracker.versionName);
            }
        }

    }

    public final void registerApplicationInfo(boolean z, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "serviceKey");
        A.checkNotNullParameter(s1, "serviceDomain");
        A.checkNotNullParameter(s2, "serviceVersionName");
        A.checkNotNullParameter(s3, "versionName");
        KDTracker.isDebugMode = z;
        KDTracker.serviceKey = s;
        KDTracker.serviceDomain = s1;
        KDTracker.serviceVersionName = s2;
        KDTracker.versionName = s3;
    }

    public final void unRegister() {
        KDTracker.editorTracker = null;
    }
}

