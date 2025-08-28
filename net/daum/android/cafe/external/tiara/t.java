package net.daum.android.cafe.external.tiara;

import android.app.Application;
import androidx.compose.animation.j0;
import bc.a;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.tiara.TiaraConfiguration;
import com.kakao.tiara.TiaraSettings;
import com.kakao.tiara.TiaraTracker;
import com.kakao.tiara.data.ActionKind;
import com.kakao.tiara.data.ContentList;
import com.kakao.tiara.data.LogBuilder;
import com.kakao.tiara.data.Meta;
import com.kakao.tiara.data.Search.Builder;
import com.kakao.tiara.data.Search;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.X;
import kotlinx.serialization.json.b;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.log.Logger.Tag;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.util.setting.l;
import net.daum.android.cafe.util.z;

public final class t {
    public static final int $stable;
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void click(Section section0, Page page0, Layer layer0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click$default(section0, page0, layer0, null, null, null, 56, null);
    }

    public static final void click(Section section0, Page page0, Layer layer0, Search search0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click$default(section0, page0, layer0, search0, null, null, 0x30, null);
    }

    public static final void click(Section section0, Page page0, Layer layer0, Search search0, i i0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click$default(section0, page0, layer0, search0, i0, null, 0x20, null);
    }

    public static final void click(Section section0, Page page0, Layer layer0, Search search0, i i0, Map map0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        String s = page0.getCode();
        String s1 = layer0.getCode();
        t.INSTANCE.click(section0.getCode(), s, s1, section0.getActionName() + "_" + page0.getActionName() + "_" + layer0.getActionName(), search0, i0, map0);
    }

    public static final void click(Section section0, Page page0, Layer layer0, String s, SearchType searchType0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(searchType0, "sType");
        Builder search$Builder0 = new Builder();
        if(s == null) {
            s = "";
        }
        Search search0 = search$Builder0.searchTerm(s).searchType(searchType0.name()).build();
        A.checkNotNullExpressionValue(search0, "build(...)");
        t.click$default(section0, page0, layer0, search0, null, null, 0x30, null);
    }

    public static final void click(Section section0, Page page0, Layer layer0, Map map0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click(section0, page0, layer0, null, null, map0);
    }

    public static final void click(Section section0, Page page0, Layer layer0, i i0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click(section0, page0, layer0, null, i0, null);
    }

    public final void click(String s, String s1, String s2, String s3, Search search0, i i0, Map map0) {
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "page");
        A.checkNotNullParameter(s2, "layer");
        A.checkNotNullParameter(s3, "actionName");
        com.kakao.tiara.data.Click.Builder click$Builder0 = new com.kakao.tiara.data.Click.Builder().layer1(s2);
        if(i0 != null) {
            if(z.isNotEmpty(i0.getClickUrl())) {
                click$Builder0.clickUrl(i0.getClickUrl());
            }
            if(z.isNotEmpty(i0.getCopy())) {
                click$Builder0.copy(i0.getCopy());
            }
        }
        LogBuilder logBuilder0 = this.getInstance().trackEvent(s3).section(s).page(s + "_" + s1).click(click$Builder0.build());
        if(search0 != null) {
            logBuilder0.actionKind(ActionKind.Search);
            logBuilder0.search(search0);
        }
        logBuilder0.customProps(map0).track().flush();
        Logger.Tag logger$Tag0 = Logger.Tag.TIARA;
        a.e(logger$Tag0, androidx.compose.ui.contentcapture.a.s(androidx.compose.ui.contentcapture.a.w("NewTiara ----> Click : ", s, ">", s1, ">"), s2, " ------ ", s3), new Object[0]);
        if(i0 != null) {
            a.e(logger$Tag0, "NewTiara \\--- " + i0, new Object[0]);
        }
    }

    public static void click$default(Section section0, Page page0, Layer layer0, Search search0, i i0, Map map0, int v, Object object0) {
        t.click(section0, page0, layer0, ((v & 8) == 0 ? search0 : null), ((v & 16) == 0 ? i0 : null), ((v & 0x20) == 0 ? map0 : null));
    }

    public static void click$default(t t0, String s, String s1, String s2, String s3, Search search0, i i0, Map map0, int v, Object object0) {
        t0.click(s, s1, s2, s3, ((v & 16) == 0 ? search0 : null), ((v & 0x20) == 0 ? i0 : null), ((v & 0x40) == 0 ? map0 : null));
    }

    @f
    public final void clickUserAction(Page page0, Layer layer0, c c0) {
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(c0, "customProps");
        Map map0 = c0.toMap();
        t.click(Section.user_action, page0, layer0, map0);
    }

    public final TiaraTracker getInstance() {
        TiaraTracker tiaraTracker0 = TiaraTracker.get("daumcafe.m.app");
        if(tiaraTracker0 == null) {
            TiaraSettings tiaraSettings0 = new com.kakao.tiara.TiaraSettings.Builder().deployment((l.isDev() ? "dev" : "production")).batchInterval(10).batchSize(5).kakaoAppKey(KakaoSdk.INSTANCE.getAppKey()).build();
            A.checkNotNullExpressionValue(tiaraSettings0, "build(...)");
            return TiaraTracker.newInstance("daumcafe.m.app", tiaraSettings0);
        }
        return tiaraTracker0;
    }

    public final void initialize(Application application0, boolean z) {
        A.checkNotNullParameter(application0, "application");
        TiaraConfiguration tiaraConfiguration0 = new com.kakao.tiara.TiaraConfiguration.Builder().sessionTimeout(300).syncTiaraUserToWebview(true).build();
        A.checkNotNullExpressionValue(tiaraConfiguration0, "build(...)");
        TiaraTracker.initialize(application0, tiaraConfiguration0);
        if(z) {
            this.getInstance();
        }
    }

    public static void initialize$default(t t0, Application application0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        t0.initialize(application0, z);
    }

    public static final void pageView(Section section0, Page page0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        t.pageViewWithQuery(section0, page0, null, null);
    }

    public static final void pageViewWithQuery(Section section0, Page page0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        t.pageViewWithQuery$default(section0, page0, null, null, 12, null);
    }

    public static final void pageViewWithQuery(Section section0, Page page0, Map map0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        t.pageViewWithQuery$default(section0, page0, map0, null, 8, null);
    }

    public static final void pageViewWithQuery(Section section0, Page page0, Map map0, Meta meta0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        String s = page0.getCode();
        t.INSTANCE.pageViewWithQuery(section0.getCode(), s, j0.p(section0.getActionName(), "_", page0.getActionName()), page0.getActionKind(), map0, meta0);
    }

    public final void pageViewWithQuery(String s, String s1, String s2, ActionKind actionKind0, Map map0, Meta meta0) {
        Map map1;
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "page");
        A.checkNotNullParameter(s2, "actionName");
        Logger.Tag logger$Tag0 = Logger.Tag.TIARA;
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("NewTiara ----> PageView : ", s, ">", s1, " ----------- ");
        stringBuilder0.append(s2);
        a.e(logger$Tag0, stringBuilder0.toString(), new Object[0]);
        LogBuilder logBuilder0 = this.getInstance().trackPage(s2).section(s).page(s + "_" + s1);
        if(actionKind0 != null) {
            logBuilder0.actionKind(actionKind0);
            if(meta0 != null) {
                logBuilder0.pageMeta(meta0);
            }
        }
        if(map0 == null) {
            map1 = new LinkedHashMap();
        }
        else {
            map1 = G0.toMutableMap(map0);
            if(map1 == null) {
                map1 = new LinkedHashMap();
            }
        }
        map1.put("display_mode", h0.INSTANCE.getDisplayMode());
        a.e(logger$Tag0, "NewTiara ----> " + map1, new Object[0]);
        logBuilder0.customProps(map1).track().flush();
    }

    public static void pageViewWithQuery$default(Section section0, Page page0, Map map0, Meta meta0, int v, Object object0) {
        if((v & 4) != 0) {
            map0 = null;
        }
        if((v & 8) != 0) {
            meta0 = null;
        }
        t.pageViewWithQuery(section0, page0, map0, meta0);
    }

    public static void pageViewWithQuery$default(t t0, String s, String s1, String s2, ActionKind actionKind0, Map map0, Meta meta0, int v, Object object0) {
        t0.pageViewWithQuery(s, s1, s2, ((v & 8) == 0 ? actionKind0 : null), ((v & 16) == 0 ? map0 : null), ((v & 0x20) == 0 ? meta0 : null));
    }

    public static final void usageView(Section section0, Page page0, long v, Map map0) {
        Map map1;
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        String s = j0.p(section0.getActionName(), "_", page0.getActionName());
        LogBuilder logBuilder0 = t.INSTANCE.getInstance().trackUsage(s).section(section0.getCode()).page(section0.getCode() + "_" + page0.getCode()).usage(new com.kakao.tiara.data.Usage.Builder().duration(String.valueOf(v)).build());
        if(map0 == null) {
            map1 = new LinkedHashMap();
        }
        else {
            map1 = G0.toMutableMap(map0);
            if(map1 == null) {
                map1 = new LinkedHashMap();
            }
        }
        map1.put("display_mode", h0.INSTANCE.getDisplayMode());
        a.e(Logger.Tag.TIARA, "NewTiara ----> " + map1, new Object[0]);
        logBuilder0.customProps(map1).track().flush();
        a.e(Logger.Tag.TIARA, "NewTiara ----> Usage : " + section0 + ">" + page0 + " ------ " + s + " ------ " + v + " ms", new Object[0]);
        if(l.isDev()) {
            Y.toast((s + ":" + v + " ms"));
        }
    }

    public static void usageView$default(Section section0, Page page0, long v, Map map0, int v1, Object object0) {
        if((v1 & 8) != 0) {
            map0 = null;
        }
        t.usageView(section0, page0, v, map0);
    }

    public final void viewImp(String s, String s1, String s2, String s3, Map map0) {
        String s4;
        A.checkNotNullParameter(s, "section");
        A.checkNotNullParameter(s1, "page");
        A.checkNotNullParameter(s2, "layer");
        A.checkNotNullParameter(s3, "actionName");
        if(map0 == null) {
            s4 = null;
        }
        else {
            b.Default.getSerializersModule();
            X x0 = new X(I0.INSTANCE, I0.INSTANCE);
            s4 = b.Default.encodeToString(x0, map0);
        }
        LogBuilder logBuilder0 = this.getInstance().trackViewImp(s3).section(s).page(s + "_" + s1);
        ContentList contentList0 = new ContentList();
        com.kakao.tiara.data.ViewImpContent.Builder viewImpContent$Builder0 = new com.kakao.tiara.data.ViewImpContent.Builder().layer1(s2);
        if(s4 != null) {
            viewImpContent$Builder0.impExtraInfo(s4);
        }
        contentList0.addContent(viewImpContent$Builder0.build());
        logBuilder0.viewImpContents(contentList0).track();
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("NewTiara ----> ViewImp : ", s, ">", s1, ">");
        com.google.common.base.z.z(stringBuilder0, s2, ">", s4, " ------ ");
        stringBuilder0.append(s3);
        a.e(Logger.Tag.TIARA, stringBuilder0.toString(), new Object[0]);
    }

    public final void viewImp(Section section0, Page page0, Layer layer0, Map map0) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(map0, "customProps");
        this.viewImp(section0.getCode(), page0.getCode(), layer0.getCode(), section0.getActionName() + "_" + page0.getActionName() + "_" + layer0.getActionName(), map0);
    }

    @f
    public final void viewImpUserAction(Page page0, c c0) {
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(c0, "customProps");
        Layer layer0 = s.viewImpUserActionLayer(page0);
        if(layer0 == null) {
            return;
        }
        Map map0 = c0.toMap();
        this.viewImp(Section.user_action, page0, layer0, map0);
    }
}

