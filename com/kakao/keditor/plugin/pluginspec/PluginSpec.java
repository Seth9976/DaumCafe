package com.kakao.keditor.plugin.pluginspec;

import Bb.h;
import U7.l;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.contentcapture.a;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.KeditorBridge;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.toolbar.ToolbarIconFactory;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000F\u0010\u0004\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001A\u0004\u0018\u00010\u00142\u0006\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001A0\u00192\b\b\u0002\u0010\u0018\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0019\u0010\u001E\u001A\u00020\u00172\b\b\u0002\u0010\u001D\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u001E\u0010\u001FR$\u0010$\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00198&@&X¦\u000E¢\u0006\f\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001E\u0010)\u001A\u0004\u0018\u00010\u00148&@&X¦\u000E¢\u0006\f\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(R\u001E\u0010.\u001A\u0004\u0018\u00010\u00178&@&X¦\u000E¢\u0006\f\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001E\u00101\u001A\u0004\u0018\u00010\u00178&@&X¦\u000E¢\u0006\f\u001A\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001E\u0010\u000E\u001A\u0004\u0018\u00010\r8&@&X¦\u000E¢\u0006\f\u001A\u0004\b2\u00103\"\u0004\b4\u00105R\u001E\u0010;\u001A\u0004\u0018\u0001068&@&X¦\u000E¢\u0006\f\u001A\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/itemspec/KeditorBridge;", "Lcom/kakao/keditor/plugin/pluginspec/RequestHandler;", "", "addToolbarOverlayMenu", "()Z", "", "type", "()Ljava/lang/String;", "typeOf", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/L;", "initPluginSpec", "(Landroid/content/Context;Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "runIconClick", "()V", "Landroid/view/View;", "createIconForContextMenu", "(Landroid/content/Context;)Landroid/view/View;", "", "focusPosition", "", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItems", "(I)Ljava/util/List;", "ifNotFound", "pluginId", "(I)I", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "itemSpecKeys", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuIcon", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuResource", "getContextMenuDescription", "setContextMenuDescription", "contextMenuDescription", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "toolbarOverlayMenuItem", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface PluginSpec extends KeditorBridge, RequestHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static boolean addToolbarOverlayMenu(PluginSpec pluginSpec0) [...] // Inlined contents

        public static View createIconForContextMenu(PluginSpec pluginSpec0, Context context0) {
            A.checkNotNullParameter(context0, "context");
            Integer integer0 = pluginSpec0.getContextMenuResource();
            Integer integer1 = pluginSpec0.getContextMenuDescription();
            return ToolbarIconFactory.INSTANCE.createContextMenuIcon(context0, integer0, integer1);
        }

        public static List createKeditorItems(PluginSpec pluginSpec0, int v) {
            return h0.emptyList();
        }

        public static List createKeditorItems$default(PluginSpec pluginSpec0, int v, int v1, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createKeditorItems");
            }
            if((v1 & 1) != 0) {
                v = -1;
            }
            return pluginSpec0.createKeditorItems(v);
        }

        public static Activity findActivity(PluginSpec pluginSpec0) {
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.findActivity(pluginSpec0);
        }

        public static KeditorView findKeditorView(PluginSpec pluginSpec0) {
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.findKeditorView(pluginSpec0);
        }

        public static z1 getHolder(PluginSpec pluginSpec0, View view0) {
            A.checkNotNullParameter(view0, "view");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.getHolder(pluginSpec0, view0);
        }

        public static KeditorItem getItem(PluginSpec pluginSpec0, int v) {
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.getItem(pluginSpec0, v);
        }

        public static KeditorItem getItem(PluginSpec pluginSpec0, View view0) {
            A.checkNotNullParameter(view0, "view");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.getItem(pluginSpec0, view0);
        }

        public static Integer getPosition(PluginSpec pluginSpec0, View view0) {
            A.checkNotNullParameter(view0, "view");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.getPosition(pluginSpec0, view0);
        }

        public static boolean hasItemSpec(PluginSpec pluginSpec0, String s) {
            A.checkNotNullParameter(s, "type");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.hasItemSpec(pluginSpec0, s);
        }

        public static L ifFoundItem(PluginSpec pluginSpec0, View view0, l l0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(l0, "block");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.ifFoundItem(pluginSpec0, view0, l0);
        }

        public static L ifFoundPosition(PluginSpec pluginSpec0, View view0, l l0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(l0, "block");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.ifFoundPosition(pluginSpec0, view0, l0);
        }

        public static int indexOf(PluginSpec pluginSpec0, KeditorItem keditorItem0) {
            A.checkNotNullParameter(keditorItem0, "item");
            return com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.indexOf(pluginSpec0, keditorItem0);
        }

        public static void initPluginSpec(PluginSpec pluginSpec0, Context context0, ItemSpecs itemSpecs0) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(itemSpecs0, "itemSpecs");
            if(pluginSpec0.getItemSpecKeys() == null) {
                throw new Exception("PluginSpec must required itemSpecKeys");
            }
            List list0 = pluginSpec0.getItemSpecKeys();
            A.checkNotNull(list0);
            View view0 = null;
            if(!list0.isEmpty()) {
                List list1 = pluginSpec0.getItemSpecKeys();
                A.checkNotNull(list1);
                if(!(list1 instanceof Collection) || !list1.isEmpty()) {
                    for(Object object0: list1) {
                        String s = (String)object0;
                        for(Object object1: itemSpecs0.getItemSpecList()) {
                            if(!((RootItemSpec)object1).typeOf(s)) {
                                continue;
                            }
                            goto label_20;
                        }
                        object1 = null;
                    label_20:
                        if(object1 == null) {
                            continue;
                        }
                        goto label_25;
                    }
                }
                List list2 = pluginSpec0.getItemSpecKeys();
                A.checkNotNull(list2);
                throw new Exception(a.p(s0.joinToString$default(list2, null, null, null, 0, null, PluginSpec.initPluginSpec.2.INSTANCE, 0x1F, null), " cannot found in itemSpecs"));
            }
        label_25:
            pluginSpec0.setItemSpecs(itemSpecs0);
            View view1 = pluginSpec0.createIconForContextMenu(context0);
            if(view1 != null) {
                view1.setOnClickListener(new h(pluginSpec0, 14));
                view0 = view1;
            }
            pluginSpec0.setContextMenuIcon(view0);
        }

        private static void initPluginSpec$lambda$3$lambda$2(PluginSpec pluginSpec0, View view0) {
            A.checkNotNullParameter(pluginSpec0, "this$0");
            pluginSpec0.runIconClick();
        }

        public static void onRequest(PluginSpec pluginSpec0, PluginSpecRequest pluginSpecRequest0) {
            A.checkNotNullParameter(pluginSpecRequest0, "request");
            com.kakao.keditor.plugin.pluginspec.RequestHandler.DefaultImpls.onRequest(pluginSpec0, pluginSpecRequest0);
        }

        public static int pluginId(PluginSpec pluginSpec0, int v) {
            KeditorView keditorView0 = pluginSpec0.findKeditorView();
            return keditorView0 == null ? v : keditorView0.getPluginId(pluginSpec0);
        }

        public static int pluginId$default(PluginSpec pluginSpec0, int v, int v1, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pluginId");
            }
            if((v1 & 1) != 0) {
                v = -1;
            }
            return pluginSpec0.pluginId(v);
        }

        public static void renderEditTextScrollToOffset(PluginSpec pluginSpec0, KeditorEditText keditorEditText0, int v) {
            A.checkNotNullParameter(keditorEditText0, "keItemEdit");
            com.kakao.keditor.plugin.itemspec.KeditorBridge.DefaultImpls.renderEditTextScrollToOffset(pluginSpec0, keditorEditText0, v);
        }

        public static void runIconClick(PluginSpec pluginSpec0) {
            AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(DefaultImpls.createKeditorItems$default(pluginSpec0, 0, 1, null), 0, false, false, 14, null);
            KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
        }

        public static String type(PluginSpec pluginSpec0) {
            return PluginSpecKt.type(pluginSpec0.getClass());
        }

        public static boolean typeOf(PluginSpec pluginSpec0, String s) {
            A.checkNotNullParameter(s, "type");
            return A.areEqual(s, PluginSpecKt.type(pluginSpec0.getClass()));
        }
    }

    boolean addToolbarOverlayMenu();

    View createIconForContextMenu(Context arg1);

    List createKeditorItems(int arg1);

    Integer getContextMenuDescription();

    View getContextMenuIcon();

    Integer getContextMenuResource();

    List getItemSpecKeys();

    ItemSpecs getItemSpecs();

    ToolbarOverlayMenuItem getToolbarOverlayMenuItem();

    void initPluginSpec(Context arg1, ItemSpecs arg2);

    int pluginId(int arg1);

    void runIconClick();

    void setContextMenuDescription(Integer arg1);

    void setContextMenuIcon(View arg1);

    void setContextMenuResource(Integer arg1);

    void setItemSpecKeys(List arg1);

    void setItemSpecs(ItemSpecs arg1);

    void setToolbarOverlayMenuItem(ToolbarOverlayMenuItem arg1);

    String type();

    boolean typeOf(String arg1);
}

