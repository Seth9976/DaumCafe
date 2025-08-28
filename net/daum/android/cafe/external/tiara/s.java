package net.daum.android.cafe.external.tiara;

import java.util.Map;
import kotlin.jvm.internal.A;

public abstract class s {
    public static final void clickUserAction(n n0, Page page0, Layer layer0, c c0) {
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(c0, "customProps");
        if(page0 == null) {
            page0 = n0 == null ? null : n0.getUserActionPage();
            if(page0 == null) {
                return;
            }
        }
        Map map0 = c0.toMap();
        t.click(Section.user_action, page0, layer0, map0);
    }

    public static void clickUserAction$default(n n0, Page page0, Layer layer0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            page0 = null;
        }
        s.clickUserAction(n0, page0, layer0, c0);
    }

    public static final void pageViewUserAction(n n0, c c0) {
        A.checkNotNullParameter(c0, "customProps");
        if(n0 != null) {
            Page page0 = n0.getUserActionPage();
            if(page0 != null) {
                Map map0 = c0.toMap();
                t.pageViewWithQuery$default(Section.user_action, page0, map0, null, 8, null);
            }
        }
    }

    public static final void viewImpUserAction(n n0, c c0) {
        A.checkNotNullParameter(c0, "customProps");
        if(n0 != null) {
            Page page0 = n0.getUserActionPage();
            if(page0 != null) {
                Layer layer0 = s.viewImpUserActionLayer(page0);
                if(layer0 != null) {
                    Map map0 = c0.toMap();
                    t.INSTANCE.viewImp(Section.user_action, n0.getUserActionPage(), layer0, map0);
                }
            }
        }
    }

    public static final Layer viewImpUserActionLayer(Page page0) {
        A.checkNotNullParameter(page0, "<this>");
        switch(r.$EnumSwitchMapping$0[page0.ordinal()]) {
            case 1: {
                return Layer.post_view;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                return Layer.post_feed;
            }
            default: {
                return null;
            }
        }
    }
}

