package com.kakao.editortracker;

import U7.l;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Build;
import androidx.work.V;
import com.kakao.editortracker.data.Action;
import com.kakao.editortracker.data.EditorInfo;
import com.kakao.editortracker.data.Service;
import com.kakao.editortracker.data.UserAgent;
import com.kakao.editortracker.extension.ContextKt;
import java.util.Collection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0004\u0012\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\t\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001F\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001A\u00020\u000B2\u0012\u0010\u0015\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u000B0\tH\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0016\u001A\u00020\u000B2\u0006\u0010\u0018\u001A\u00020\u0004H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0019J#\u0010\u001B\u001A\u00020\u000B2\u0012\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000B0\tH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u0017J-\u0010\u001B\u001A\u00020\u000B2\b\u0010\u0018\u001A\u0004\u0018\u00010\u00042\u0012\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000B0\tH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CR\u0014\u0010\u001E\u001A\u00020\u001D8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001E\u0010\u001FR\u0014\u0010!\u001A\u00020 8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\'\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\'\u0010(R\u0018\u0010\u0018\u001A\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0018\u0010)R\u0016\u0010+\u001A\u00020*8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001A\u00020-8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010/\u00A8\u00060"}, d2 = {"Lcom/kakao/editortracker/KeditorTracker;", "Lcom/kakao/editortracker/EditorTracker;", "Landroid/content/Context;", "context", "", "serviceKey", "serviceDomain", "serviceReferrer", "serviceVersionName", "Lkotlin/Function1;", "Lcom/kakao/editortracker/EditorTrackerConfig$Builder;", "Lkotlin/L;", "configBuilder", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LU7/l;)V", "Lcom/kakao/editortracker/data/EditorInfo;", "editor", "Lcom/kakao/editortracker/data/Action;", "action", "track", "(Lcom/kakao/editortracker/data/EditorInfo;Lcom/kakao/editortracker/data/Action;)V", "editorBuilder", "load", "(LU7/l;)V", "editorVersion", "(Ljava/lang/String;)V", "clickBuilder", "click", "(Ljava/lang/String;LU7/l;)V", "Landroidx/work/V;", "workManager", "Landroidx/work/V;", "Lcom/kakao/editortracker/EditorTrackerConfig;", "config", "Lcom/kakao/editortracker/EditorTrackerConfig;", "Lcom/kakao/editortracker/EditorTrackDomain;", "trackDomain", "Lcom/kakao/editortracker/EditorTrackDomain;", "Lcom/kakao/editortracker/data/Service;", "service", "Lcom/kakao/editortracker/data/Service;", "Ljava/lang/String;", "", "isTrackEnabled", "Z", "Lcom/kakao/editortracker/data/UserAgent;", "userAgent", "Lcom/kakao/editortracker/data/UserAgent;", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorTracker implements EditorTracker {
    private final EditorTrackerConfig config;
    private String editorVersion;
    private boolean isTrackEnabled;
    private final Service service;
    private final EditorTrackDomain trackDomain;
    private final UserAgent userAgent;
    private final V workManager;

    public KeditorTracker(Context context0, String s, String s1, String s2, String s3, l l0) {
        A.checkNotNullParameter(context0, "context");
        String s7;
        String s6;
        String s5;
        String s4;
        A.checkNotNullParameter(s, "serviceKey");
        A.checkNotNullParameter(s1, "serviceDomain");
        A.checkNotNullParameter(s2, "serviceReferrer");
        A.checkNotNullParameter(s3, "serviceVersionName");
        A.checkNotNullParameter(l0, "configBuilder");
        super();
        V v0 = V.getInstance(context0);
        A.checkNotNullExpressionValue(v0, "getInstance(...)");
        this.workManager = v0;
        if(T.isBlank(s)) {
            s4 = ContextKt.getMetadata(context0, "com.kakao.editortracker.key");
            if(s4 == null) {
                s4 = "";
            }
        }
        else {
            s4 = s;
        }
        if(T.isBlank(s1)) {
            s5 = ContextKt.getMetadata(context0, "com.kakao.editortracker.domain");
            if(s5 == null) {
                s5 = "";
            }
        }
        else {
            s5 = s1;
        }
        if(T.isBlank(s2)) {
            s6 = ContextKt.getMetadata(context0, "com.kakao.editortracker.referrer");
            if(s6 == null) {
                s6 = "";
            }
        }
        else {
            s6 = s2;
        }
        if(T.isBlank(s3)) {
            s7 = ContextKt.getVersionName(context0);
            if(s7 == null) {
                s7 = "";
            }
        }
        else {
            s7 = s3;
        }
        Builder editorTrackerConfig$Builder0 = new Builder(s4, s5, s6, s7);
        l0.invoke(editorTrackerConfig$Builder0);
        EditorTrackerConfig editorTrackerConfig0 = editorTrackerConfig$Builder0.build();
        this.config = editorTrackerConfig0;
        this.trackDomain = editorTrackerConfig0.getTrackDomain();
        Service service0 = editorTrackerConfig0.getService();
        this.service = service0;
        this.isTrackEnabled = editorTrackerConfig0.isTrackEnabled();
        String s8 = Build.VERSION.RELEASE;
        A.checkNotNullExpressionValue(s8, "RELEASE");
        String s9 = context0.getResources().getBoolean(bool.isTablet) ? "tablet" : "mobile";
        String s10 = Build.MODEL;
        A.checkNotNullExpressionValue(s10, "MODEL");
        this.userAgent = new UserAgent("android", s8, null, null, s9, s10, "app", 12, null);
        if(T.isBlank(service0.getKey())) {
            String s11 = KeditorTrackerKt.access$getTAG$p();
            A.checkNotNullExpressionValue(s11, "access$getTAG$p(...)");
            Logger.INSTANCE.warn(s11, "service.key 는 필수 값 입니다.", new Object[0]);
            this.isTrackEnabled = false;
        }
        if(T.isBlank(service0.getDomain())) {
            String s12 = KeditorTrackerKt.access$getTAG$p();
            A.checkNotNullExpressionValue(s12, "access$getTAG$p(...)");
            Logger.INSTANCE.warn(s12, "service.domain 은 필수 값 입니다.", new Object[0]);
            this.isTrackEnabled = false;
        }
        if(!this.isTrackEnabled) {
            String s13 = KeditorTrackerKt.access$getTAG$p();
            A.checkNotNullExpressionValue(s13, "access$getTAG$p(...)");
            Logger.INSTANCE.warn(s13, "isTrackEnabled 가 false 로 로그를 수집하지 않습니다.", new Object[0]);
        }
        String s14 = editorTrackerConfig0.getEditorVersion();
        if(s14 != null && !T.isBlank(s14)) {
            this.load(new l() {
                {
                    KeditorTracker.this = keditorTracker0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((EditorInfo)object0));
                    return L.INSTANCE;
                }

                public final void invoke(EditorInfo editorInfo0) {
                    A.checkNotNullParameter(editorInfo0, "$this$load");
                    editorInfo0.setVersion(KeditorTracker.access$getConfig$p(KeditorTracker.this).getEditorVersion());
                    editorInfo0.setPlugins(KeditorTracker.access$getConfig$p(KeditorTracker.this).getEditorPlugins());
                }
            });
        }
        else {
            Collection collection0 = editorTrackerConfig0.getEditorPlugins();
            if(collection0 != null && !collection0.isEmpty()) {
                this.load(new l() {
                    {
                        KeditorTracker.this = keditorTracker0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((EditorInfo)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(EditorInfo editorInfo0) {
                        A.checkNotNullParameter(editorInfo0, "$this$load");
                        editorInfo0.setVersion(KeditorTracker.access$getConfig$p(KeditorTracker.this).getEditorVersion());
                        editorInfo0.setPlugins(KeditorTracker.access$getConfig$p(KeditorTracker.this).getEditorPlugins());
                    }
                });
            }
        }
    }

    public KeditorTracker(Context context0, String s, String s1, String s2, String s3, l l0, int v, s s4) {
        l l1 = (v & 0x20) == 0 ? l0 : com.kakao.editortracker.KeditorTracker.1.INSTANCE;
        this(context0, ((v & 2) == 0 ? s : ""), ((v & 4) == 0 ? s1 : ""), ((v & 8) == 0 ? s2 : ""), ((v & 16) == 0 ? s3 : ""), l1);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/editortracker/EditorTrackerConfig$Builder;", "Lkotlin/L;", "invoke", "(Lcom/kakao/editortracker/EditorTrackerConfig$Builder;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.editortracker.KeditorTracker.1 extends Lambda implements l {
            public static final com.kakao.editortracker.KeditorTracker.1 INSTANCE;

            static {
                com.kakao.editortracker.KeditorTracker.1.INSTANCE = new com.kakao.editortracker.KeditorTracker.1();
            }

            public com.kakao.editortracker.KeditorTracker.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Builder)object0));
                return L.INSTANCE;
            }

            public final void invoke(Builder editorTrackerConfig$Builder0) {
                A.checkNotNullParameter(editorTrackerConfig$Builder0, "$this$null");
            }
        }

    }

    public static final EditorTrackerConfig access$getConfig$p(KeditorTracker keditorTracker0) {
        return keditorTracker0.config;
    }

    @Override  // com.kakao.editortracker.EditorTracker
    public void click(l l0) {
        A.checkNotNullParameter(l0, "clickBuilder");
        this.click(this.editorVersion, l0);
    }

    @Override  // com.kakao.editortracker.EditorTracker
    public void click(String s, l l0) {
        A.checkNotNullParameter(l0, "clickBuilder");
        EditorInfo editorInfo0 = new EditorInfo(s, null, 2, null);
        Action action0 = new Action("click", null, null, null, null, null, null, 0x7E, null);
        l0.invoke(action0);
        this.track(editorInfo0, action0);
    }

    @Override  // com.kakao.editortracker.EditorTracker
    public void load(l l0) {
        A.checkNotNullParameter(l0, "editorBuilder");
        EditorInfo editorInfo0 = new EditorInfo(null, null, 3, null);
        l0.invoke(editorInfo0);
        this.editorVersion = editorInfo0.getVersion();
        this.track(editorInfo0, new Action("load", null, null, null, null, null, null, 0x7E, null));
    }

    @Override  // com.kakao.editortracker.EditorTracker
    public void load(String s) {
        A.checkNotNullParameter(s, "editorVersion");
        this.track(new EditorInfo(s, null, 2, null), new Action("load", null, null, null, null, null, null, 0x7E, null));
    }

    private final void track(EditorInfo editorInfo0, Action action0) {
        String s = KeditorTrackerKt.access$getTAG$p();
        A.checkNotNullExpressionValue(s, "access$getTAG$p(...)");
        Logger.INSTANCE.warn(s, "editor tracker is no longer functional and will only print this message.", new Object[0]);
    }
}

