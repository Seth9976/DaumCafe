package com.kakao.keditor;

import U7.a;
import U7.l;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import com.google.common.base.z;
import com.kakao.editortracker.EditorTrackDomain;
import com.kakao.editortracker.EditorTracker;
import com.kakao.editortracker.EditorTrackerConfig.Builder;
import com.kakao.editortracker.KeditorTracker;
import com.kakao.editortracker.data.Action;
import com.kakao.keditor.config.KeditorConfigKt;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.extension.PackageManagerKt;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpecs;
import com.kakao.keditor.standard.KeditorStandardKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import w0.t;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000B\b\u00C6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001A\u00020\u0005*\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b\t\u0010\nJY\u0010\u0019\u001A\u00020\u00162\u0006\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\b2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\u0016\u0010\u0013\u001A\u0012\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u00110\u00102\u0012\u0010\u0015\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u0010H\u0000\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001C\u001A\u00020\u0016*\u00020\u0004H\u0000\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0013\u0010\u001E\u001A\u00020\u0016*\u00020\u0004H\u0000\u00A2\u0006\u0004\b\u001D\u0010\u001BJ\u0017\u0010!\u001A\u0004\u0018\u00010\u00042\u0006\u0010 \u001A\u00020\u001F\u00A2\u0006\u0004\b!\u0010\"J:\u0010&\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010#\u0018\u00012\n\b\u0002\u0010 \u001A\u0004\u0018\u00010\u001F2\u0006\u0010$\u001A\u00020\b2\n\b\u0002\u0010%\u001A\u0004\u0018\u00018\u0000H\u0086\b\u00A2\u0006\u0004\b&\u0010\'J\u0015\u0010)\u001A\u00020\u00162\u0006\u0010(\u001A\u00020\b\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u0004\u0018\u00010+\u00A2\u0006\u0004\b,\u0010-J/\u00101\u001A\u00020\u00162\b\u0010.\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010/\u001A\u0004\u0018\u00010\b2\n\b\u0002\u00100\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b1\u00102J\u0015\u00104\u001A\u00020\u00162\u0006\u00103\u001A\u00020\b\u00A2\u0006\u0004\b4\u0010*J9\u00105\u001A\u00020\u00162\b\u00103\u001A\u0004\u0018\u00010\b2\b\u0010.\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010/\u001A\u0004\u0018\u00010\b2\n\b\u0002\u00100\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b5\u00106J\u001B\u00107\u001A\u00020\u0016*\u00020\u00012\b\u00107\u001A\u0004\u0018\u00010\u0001\u00A2\u0006\u0004\b7\u00108J\u0015\u0010:\u001A\u00020\u00162\u0006\u00109\u001A\u00020\u0004\u00A2\u0006\u0004\b:\u0010\u001BR\"\u0010\f\u001A\u00020\u000B8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b\f\u0010;\u001A\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001A\u0010A\u001A\u00020@8\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\bA\u0010B\u001A\u0004\bC\u0010DR$\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u0010E\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0015\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u00108\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b\u0015\u0010JR&\u0010\u0013\u001A\u0012\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u00110\u00108\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b\u0013\u0010JR(\u0010M\u001A\u0004\u0018\u00010K2\b\u0010L\u001A\u0004\u0018\u00010K8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\bM\u0010N\u001A\u0004\bO\u0010PR \u0010R\u001A\u000E\u0012\u0004\u0012\u00020\u001F\u0012\u0004\u0012\u00020\u00040Q8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bR\u0010SR/\u0010U\u001A\u001A\u0012\u0004\u0012\u00020\u001F\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010T0Q8\u0006\u00A2\u0006\f\n\u0004\bU\u0010S\u001A\u0004\bV\u0010WR\"\u0010X\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010Q8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\bX\u0010SR*\u0010Y\u001A\u00020\u00052\u0006\u0010L\u001A\u00020\u00058\u0006@@X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bY\u0010Z\u001A\u0004\bY\u0010[\"\u0004\b\\\u0010]R\u001D\u0010&\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010T8F\u00A2\u0006\u0006\u001A\u0004\b^\u0010W\u00A8\u0006_"}, d2 = {"Lcom/kakao/keditor/Keditor;", "", "<init>", "()V", "Lcom/kakao/keditor/KeditorView;", "", "isRegistered", "(Lcom/kakao/keditor/KeditorView;)Z", "", "version", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "configFile", "Lcom/kakao/keditor/delegate/ImageLoader;", "imageLoader", "Lkotlin/Function0;", "", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "itemSpecListFunction", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "pluginSpecListFunction", "Lkotlin/L;", "initialize$keditor_release", "(Landroid/content/Context;Ljava/lang/String;Lcom/kakao/keditor/delegate/ImageLoader;LU7/a;LU7/a;)V", "initialize", "register$keditor_release", "(Lcom/kakao/keditor/KeditorView;)V", "register", "unregister$keditor_release", "unregister", "", "editorId", "findKeditorView", "(I)Lcom/kakao/keditor/KeditorView;", "T", "key", "defaultValue", "config", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "fontName", "setCustomFont", "(Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "getCustomFont", "()Landroid/graphics/Typeface;", "layer1", "layer2", "layer3", "clickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "editorVersion", "loadEventWithVersion", "clickEventWithVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "log", "(Ljava/lang/Object;Ljava/lang/Object;)V", "keditorView", "initEditorView", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "idGenerator", "Ljava/util/concurrent/atomic/AtomicInteger;", "getIdGenerator$keditor_release", "()Ljava/util/concurrent/atomic/AtomicInteger;", "Lcom/kakao/keditor/delegate/ImageLoader;", "getImageLoader", "()Lcom/kakao/keditor/delegate/ImageLoader;", "setImageLoader", "(Lcom/kakao/keditor/delegate/ImageLoader;)V", "LU7/a;", "Lcom/kakao/editortracker/EditorTracker;", "<set-?>", "editorTracker", "Lcom/kakao/editortracker/EditorTracker;", "getEditorTracker", "()Lcom/kakao/editortracker/EditorTracker;", "", "keditorViews", "Ljava/util/Map;", "", "localConfigs", "getLocalConfigs", "()Ljava/util/Map;", "_config", "isDebugMode", "Z", "()Z", "setDebugMode$keditor_release", "(Z)V", "getConfig", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Keditor {
    public static final Keditor INSTANCE;
    private static Map _config;
    public static Context context;
    private static EditorTracker editorTracker;
    private static final AtomicInteger idGenerator;
    private static ImageLoader imageLoader;
    private static boolean isDebugMode;
    private static a itemSpecListFunction;
    private static final Map keditorViews;
    private static final Map localConfigs;
    private static a pluginSpecListFunction;

    static {
        Keditor.INSTANCE = new Keditor();
        Keditor.idGenerator = new AtomicInteger();
        Keditor.keditorViews = new LinkedHashMap();
        Keditor.localConfigs = new LinkedHashMap();
    }

    private Keditor() {
        super();
    }

    public final void clickEvent(String s, String s1, String s2) {
        EditorTracker editorTracker0 = Keditor.editorTracker;
        if(editorTracker0 != null) {
            editorTracker0.click(new l(s1, s2) {
                final String $layer1;
                final String $layer2;
                final String $layer3;

                {
                    this.$layer1 = s;
                    this.$layer2 = s1;
                    this.$layer3 = s2;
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
                }
            });
        }
    }

    public static void clickEvent$default(Keditor keditor0, String s, String s1, String s2, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        keditor0.clickEvent(s, s1, s2);
    }

    public final void clickEventWithVersion(String s, String s1, String s2, String s3) {
        EditorTracker editorTracker0 = Keditor.editorTracker;
        if(editorTracker0 != null) {
            editorTracker0.click(s, new l(s2, s3) {
                final String $layer1;
                final String $layer2;
                final String $layer3;

                {
                    this.$layer1 = s;
                    this.$layer2 = s1;
                    this.$layer3 = s2;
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
                }
            });
        }
    }

    public static void clickEventWithVersion$default(Keditor keditor0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 4) != 0) {
            s2 = null;
        }
        if((v & 8) != 0) {
            s3 = null;
        }
        keditor0.clickEventWithVersion(s, s1, s2, s3);
    }

    public final Object config(Integer integer0, String s, Object object0) {
        Object object1;
        A.checkNotNullParameter(s, "key");
        if(integer0 != null && KeditorStandardKt.getOr(this.getLocalConfigs(), integer0, null) != null && ((Map)z.h(this, integer0)).containsKey(s)) {
            object1 = ((Map)z.h(this, integer0)).get(s);
            A.reifiedOperationMarker(2, "T");
            return object1 == null ? object0 : object1;
        }
        object1 = this.getConfig().get(s);
        A.reifiedOperationMarker(2, "T");
        return object1 == null ? object0 : object1;
    }

    public static Object config$default(Keditor keditor0, Integer integer0, String s, Object object0, int v, Object object1) {
        Object object2;
        if((v & 1) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            object0 = null;
        }
        A.checkNotNullParameter(s, "key");
        if(integer0 != null && KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) != null && ((Map)z.h(keditor0, integer0)).containsKey(s)) {
            object2 = ((Map)z.h(keditor0, integer0)).get(s);
            A.reifiedOperationMarker(2, "T");
            return object2 == null ? object0 : object2;
        }
        object2 = keditor0.getConfig().get(s);
        A.reifiedOperationMarker(2, "T");
        return object2 == null ? object0 : object2;
    }

    public final KeditorView findKeditorView(int v) {
        return (KeditorView)Keditor.keditorViews.get(v);
    }

    public final Map getConfig() {
        Map map0 = Keditor._config;
        if(map0 == null) {
            A.throwUninitializedPropertyAccessException("_config");
            return null;
        }
        return map0;
    }

    public final Context getContext() {
        Context context0 = Keditor.context;
        if(context0 != null) {
            return context0;
        }
        A.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final Typeface getCustomFont() {
        Map map0 = Keditor._config;
        String s = null;
        if(map0 == null) {
            A.throwUninitializedPropertyAccessException("_config");
            map0 = null;
        }
        if(KeditorStandardKt.getOr(map0, "custom_font", null) != null) {
            Context context0 = this.getContext();
            Resources resources0 = this.getContext().getResources();
            Map map1 = Keditor._config;
            if(map1 == null) {
                A.throwUninitializedPropertyAccessException("_config");
                map1 = null;
            }
            Object object0 = KeditorStandardKt.getOr(map1, "custom_font", null);
            if(object0 != null) {
                s = object0.toString();
            }
            return t.getFont(context0, resources0.getIdentifier(s, "font", this.getContext().getPackageName()));
        }
        return Typeface.DEFAULT;
    }

    public final EditorTracker getEditorTracker() {
        return Keditor.editorTracker;
    }

    public final AtomicInteger getIdGenerator$keditor_release() {
        return Keditor.idGenerator;
    }

    public final ImageLoader getImageLoader() {
        return Keditor.imageLoader;
    }

    public final Map getLocalConfigs() {
        return Keditor.localConfigs;
    }

    public final void initEditorView(KeditorView keditorView0) {
        A.checkNotNullParameter(keditorView0, "keditorView");
        PluginSpecs pluginSpecs0 = new PluginSpecs(this.getContext());
        a a0 = Keditor.pluginSpecListFunction;
        a a1 = null;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("pluginSpecListFunction");
            a0 = null;
        }
        pluginSpecs0.add(((List)a0.invoke()));
        ItemSpecs itemSpecs0 = new ItemSpecs(this.getContext());
        a a2 = Keditor.itemSpecListFunction;
        if(a2 == null) {
            A.throwUninitializedPropertyAccessException("itemSpecListFunction");
        }
        else {
            a1 = a2;
        }
        itemSpecs0.add(((List)a1.invoke()));
        keditorView0.initWithPlugins(pluginSpecs0, itemSpecs0);
    }

    public final void initialize$keditor_release(Context context0, String s, ImageLoader imageLoader0, a a0, a a1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "configFile");
        A.checkNotNullParameter(a0, "itemSpecListFunction");
        A.checkNotNullParameter(a1, "pluginSpecListFunction");
        Keditor.INSTANCE.setContext(context0);
        Keditor.imageLoader = imageLoader0;
        Map map0 = KeditorConfigKt.loadConfig(this, s);
        if(map0 != null) {
            Map map1 = G0.toMutableMap(map0);
            if(map1 != null) {
                Keditor._config = map1;
                Keditor.itemSpecListFunction = a0;
                Keditor.pluginSpecListFunction = a1;
                return;
            }
        }
        throw new Exception("Missing config");
    }

    public static void initialize$keditor_release$default(Keditor keditor0, Context context0, String s, ImageLoader imageLoader0, a a0, a a1, int v, Object object0) {
        if((v & 2) != 0) {
            s = "keditor/ke_config_internal.json";
        }
        if((v & 4) != 0) {
            imageLoader0 = null;
        }
        keditor0.initialize$keditor_release(context0, s, imageLoader0, a0, a1);
    }

    public final boolean isDebugMode() {
        return Keditor.isDebugMode;
    }

    private final boolean isRegistered(KeditorView keditorView0) {
        Integer integer0 = keditorView0.getEditorId();
        return Keditor.keditorViews.containsKey(integer0);
    }

    public final void loadEventWithVersion(String s) {
        A.checkNotNullParameter(s, "editorVersion");
        EditorTracker editorTracker0 = Keditor.editorTracker;
        if(editorTracker0 != null) {
            editorTracker0.load(s);
        }
    }

    public final void log(Object object0, Object object1) {
        A.checkNotNullParameter(object0, "<this>");
        if(Keditor.isDebugMode) {
            Log.d("Keditor", String.valueOf(object1));
        }
    }

    public final void register$keditor_release(KeditorView keditorView0) {
        String s4;
        String s3;
        String s2;
        String s1;
        A.checkNotNullParameter(keditorView0, "<this>");
        if(!this.isRegistered(keditorView0)) {
            Keditor.keditorViews.put(keditorView0.getEditorId(), keditorView0);
            Map map0 = keditorView0.getEditorConfig$keditor_release();
            if(map0 != null) {
                Keditor.localConfigs.put(keditorView0.getEditorId(), map0);
            }
            Context context0 = keditorView0.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            Integer integer0 = keditorView0.getEditorId();
            String s = null;
            if(KeditorStandardKt.getOr(this.getLocalConfigs(), integer0, null) == null || !((Map)z.h(this, integer0)).containsKey("service_key")) {
                Object object1 = this.getConfig().get("service_key");
                if(!(object1 instanceof String)) {
                    object1 = null;
                }
                s1 = (String)object1;
            }
            else {
                Object object0 = ((Map)z.h(this, integer0)).get("service_key");
                if(!(object0 instanceof String)) {
                    object0 = null;
                }
                s1 = (String)object0;
            }
            if(s1 == null) {
                s1 = null;
            }
            Integer integer1 = keditorView0.getEditorId();
            if(KeditorStandardKt.getOr(this.getLocalConfigs(), integer1, null) == null || !((Map)z.h(this, integer1)).containsKey("service_domain")) {
                Object object3 = this.getConfig().get("service_domain");
                if(!(object3 instanceof String)) {
                    object3 = null;
                }
                s2 = (String)object3;
            }
            else {
                Object object2 = ((Map)z.h(this, integer1)).get("service_domain");
                if(!(object2 instanceof String)) {
                    object2 = null;
                }
                s2 = (String)object2;
            }
            if(s2 == null) {
                s2 = null;
            }
            Integer integer2 = keditorView0.getEditorId();
            if(KeditorStandardKt.getOr(this.getLocalConfigs(), integer2, null) == null || !((Map)z.h(this, integer2)).containsKey("service_referrer")) {
                Object object5 = this.getConfig().get("service_referrer");
                if(!(object5 instanceof String)) {
                    object5 = null;
                }
                s3 = (String)object5;
            }
            else {
                Object object4 = ((Map)z.h(this, integer2)).get("service_referrer");
                if(!(object4 instanceof String)) {
                    object4 = null;
                }
                s3 = (String)object4;
            }
            if(s3 == null) {
                s3 = null;
            }
            Integer integer3 = keditorView0.getEditorId();
            if(KeditorStandardKt.getOr(this.getLocalConfigs(), integer3, null) == null || !((Map)z.h(this, integer3)).containsKey("service_version_name")) {
                Object object7 = this.getConfig().get("service_version_name");
                if(!(object7 instanceof String)) {
                    object7 = null;
                }
                s4 = (String)object7;
            }
            else {
                Object object6 = ((Map)z.h(this, integer3)).get("service_version_name");
                if(!(object6 instanceof String)) {
                    object6 = null;
                }
                s4 = (String)object6;
            }
            if(s4 != null) {
                s = s4;
            }
            Keditor.editorTracker = new KeditorTracker(context0, (s1 == null ? "" : s1), (s2 == null ? "" : s2), (s3 == null ? "" : s3), (s == null ? "" : s), new l() {
                final KeditorView $this_register;

                {
                    this.$this_register = keditorView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Builder)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Builder editorTrackerConfig$Builder0) {
                    A.checkNotNullParameter(editorTrackerConfig$Builder0, "$this$$receiver");
                    editorTrackerConfig$Builder0.setDebugMode(Keditor.INSTANCE.isDebugMode());
                    editorTrackerConfig$Builder0.setEditorVersion("ke-android-0.19.12");
                    Iterable iterable0 = this.$this_register.getPluginSpecs().getPlugins();
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                    for(Object object0: iterable0) {
                        arrayList0.add(((PluginSpec)object0).type());
                    }
                    editorTrackerConfig$Builder0.setEditorPlugins(arrayList0);
                    editorTrackerConfig$Builder0.setTrackDomain(EditorTrackDomain.Companion.from(editorTrackerConfig$Builder0.isDebugMode()));
                }
            });
        }
    }

    public final void setContext(Context context0) {
        A.checkNotNullParameter(context0, "<set-?>");
        Keditor.context = context0;
    }

    public final void setCustomFont(String s) {
        A.checkNotNullParameter(s, "fontName");
        Map map0 = Keditor._config;
        if(map0 == null) {
            A.throwUninitializedPropertyAccessException("_config");
            map0 = null;
        }
        map0.put("custom_font", s);
    }

    public final void setDebugMode$keditor_release(boolean z) {
        Keditor.isDebugMode = z;
    }

    public final void setImageLoader(ImageLoader imageLoader0) {
        Keditor.imageLoader = imageLoader0;
    }

    public final void unregister$keditor_release(KeditorView keditorView0) {
        A.checkNotNullParameter(keditorView0, "<this>");
        if(this.isRegistered(keditorView0)) {
            Keditor.keditorViews.remove(keditorView0.getEditorId());
            Keditor.localConfigs.remove(keditorView0.getEditorId());
            Keditor.editorTracker = null;
        }
    }

    public final String version() {
        PackageManager packageManager0 = this.getContext().getPackageManager();
        if(packageManager0 != null) {
            String s = this.getContext().getPackageName();
            A.checkNotNullExpressionValue(s, "getPackageName(...)");
            PackageInfo packageInfo0 = PackageManagerKt.getPackageInfoCompat(packageManager0, s, 0);
            return packageInfo0 == null ? null : packageInfo0.versionName;
        }
        return null;
    }
}

