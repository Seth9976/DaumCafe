package com.kakao.keditor.plugin;

import U7.l;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Layout;
import android.view.View;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorItemKt;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.R.dimen;
import com.kakao.keditor.event.common.AddItem;
import com.kakao.keditor.internal.KeditorAdapter;
import com.kakao.keditor.plugin.pluginspec.PluginSpecs;
import com.kakao.keditor.request.FocusedRequest;
import com.kakao.keditor.widget.KeditorEditText;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001A!\u0010\u0004\u001A\u00020\u0003*\u0012\u0012\u000E\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\u00A2\u0006\u0004\b\u0004\u0010\u0005\u001A0\u0010\t\u001A\u00020\u0007\"\n\b\u0000\u0010\u0006\u0018\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\b\u001A\u00020\u0007H\u0086\b\u00A2\u0006\u0004\b\t\u0010\n\u001A\u0017\u0010\f\u001A\u0004\u0018\u00010\u000B*\u0006\u0012\u0002\b\u00030\u0001\u00A2\u0006\u0004\b\f\u0010\r\u001A\u0017\u0010\u000F\u001A\u0004\u0018\u00010\u000E*\u0006\u0012\u0002\b\u00030\u0001\u00A2\u0006\u0004\b\u000F\u0010\u0010\u001A\u001F\u0010\u0014\u001A\u0004\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0014\u0010\u0015\u001A\u001F\u0010\u0016\u001A\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0016\u0010\u0017\u001A\u001F\u0010\u0019\u001A\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0018\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001A\u001A+\u0010\u001B\u001A\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u001B\u0010\u001C\u001A?\u0010 \u001A\u0004\u0018\u00010\u001E\"\b\b\u0000\u0010\u0006*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0012\u001A\u00020\u00112\u0012\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\u0004\b \u0010!\u001A3\u0010\"\u001A\u0004\u0018\u00010\u001E*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0012\u001A\u00020\u00112\u0012\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\u0004\b\"\u0010!\u001AA\u0010&\u001A\u00020\u0007\"\b\b\u0000\u0010\u0006*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010#\u001A\u00020\u00072\u0016\u0010%\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000$\"\u0004\u0018\u00018\u0000\u00A2\u0006\u0004\b&\u0010\'\u001A)\u0010&\u001A\u00020\u0007\"\b\b\u0000\u0010\u0006*\u00020\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010)\u001A\u00020(\u00A2\u0006\u0004\b&\u0010*\u001A1\u0010/\u001A\u00020\u001E\"\b\b\u0000\u0010\u0006*\u00020+*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010-\u001A\u00020,2\u0006\u0010.\u001A\u00020\u0007\u00A2\u0006\u0004\b/\u00100\u00A8\u00061"}, d2 = {"Ljava/lang/Class;", "Lcom/kakao/keditor/plugin/KeditorPlugin;", "Lcom/kakao/keditor/KeditorItem;", "", "type", "(Ljava/lang/Class;)Ljava/lang/String;", "T", "", "ifNotFound", "pluginId", "(Lcom/kakao/keditor/plugin/KeditorPlugin;I)I", "Lcom/kakao/keditor/KeditorView;", "findKeditorView", "(Lcom/kakao/keditor/plugin/KeditorPlugin;)Lcom/kakao/keditor/KeditorView;", "Landroid/app/Activity;", "findActivity", "(Lcom/kakao/keditor/plugin/KeditorPlugin;)Landroid/app/Activity;", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/z1;", "getHolder", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Landroid/view/View;)Landroidx/recyclerview/widget/z1;", "getPosition", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Landroid/view/View;)Ljava/lang/Integer;", "item", "indexOf", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Lcom/kakao/keditor/KeditorItem;)Ljava/lang/Integer;", "getItem", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Landroid/view/View;)Lcom/kakao/keditor/KeditorItem;", "Lkotlin/Function1;", "Lkotlin/L;", "block", "ifFoundItem", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Landroid/view/View;LU7/l;)Lkotlin/L;", "ifFoundPosition", "position", "", "items", "insert", "(Lcom/kakao/keditor/plugin/KeditorPlugin;I[Lcom/kakao/keditor/KeditorItem;)I", "Lcom/kakao/keditor/request/FocusedRequest;", "focusedRequest", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Lcom/kakao/keditor/request/FocusedRequest;)I", "Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;", "Lcom/kakao/keditor/widget/KeditorEditText;", "keItemEdit", "offset", "renderEditTextScrollToOffset", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Lcom/kakao/keditor/widget/KeditorEditText;I)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorPluginKt {
    public static final Activity findActivity(KeditorPlugin keditorPlugin0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        Context context0 = keditorView0 == null ? null : keditorView0.getContext();
        return context0 instanceof Activity ? ((Activity)context0) : null;
    }

    public static final KeditorView findKeditorView(KeditorPlugin keditorPlugin0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        return Keditor.INSTANCE.findKeditorView(keditorPlugin0.getEditorId());
    }

    public static final z1 getHolder(KeditorPlugin keditorPlugin0, View view0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(view0, "view");
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        return keditorView0 == null ? null : keditorView0.getChildViewHolder(view0);
    }

    public static final KeditorItem getItem(KeditorPlugin keditorPlugin0, View view0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(view0, "view");
        Integer integer0 = KeditorPluginKt.getPosition(keditorPlugin0, view0);
        if(integer0 != null) {
            int v = integer0.intValue();
            if(v != -1) {
                KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
                KeditorItem keditorItem0 = keditorView0 == null ? null : keditorView0.getItem$keditor_release(v);
                return keditorItem0 == null ? null : keditorItem0;
            }
        }
        return null;
    }

    public static final Integer getPosition(KeditorPlugin keditorPlugin0, View view0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(view0, "view");
        z1 z10 = KeditorPluginKt.getHolder(keditorPlugin0, view0);
        Integer integer0 = null;
        if(z10 != null) {
            KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
            Q0 q00 = keditorView0 == null ? null : keditorView0.getAdapter();
            if(q00 instanceof KeditorAdapter) {
                integer0 = (KeditorAdapter)q00;
            }
            return integer0 == null ? -1 : ((KeditorAdapter)integer0).itemIndexAt(z10.getAdapterPosition());
        }
        return null;
    }

    public static final L ifFoundItem(KeditorPlugin keditorPlugin0, View view0, l l0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(l0, "block");
        KeditorItem keditorItem0 = KeditorPluginKt.getItem(keditorPlugin0, view0);
        if(keditorItem0 != null) {
            l0.invoke(keditorItem0);
            return L.INSTANCE;
        }
        return null;
    }

    public static final L ifFoundPosition(KeditorPlugin keditorPlugin0, View view0, l l0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(l0, "block");
        Integer integer0 = KeditorPluginKt.getPosition(keditorPlugin0, view0);
        if(integer0 != null) {
            l0.invoke(integer0);
            return L.INSTANCE;
        }
        return null;
    }

    public static final Integer indexOf(KeditorPlugin keditorPlugin0, KeditorItem keditorItem0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(keditorItem0, "item");
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        return keditorView0 == null ? null : keditorView0.indexOf$keditor_release(keditorItem0);
    }

    public static final int insert(KeditorPlugin keditorPlugin0, int v, KeditorItem[] arr_keditorItem) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(arr_keditorItem, "items");
        int v2 = 1;
        for(int v1 = 0; v1 < arr_keditorItem.length; ++v1) {
            KeditorItem keditorItem0 = arr_keditorItem[v1];
            if(keditorItem0 != null) {
                keditorPlugin0.post(new AddItem(((int)(v + v2)), keditorItem0, false, 4, null));
                Integer integer0 = KeditorPluginKt.indexOf(keditorPlugin0, keditorItem0);
                if(integer0 != null) {
                    v2 = (int)integer0;
                }
                ++v2;
            }
        }
        return v + v2;
    }

    public static final int insert(KeditorPlugin keditorPlugin0, FocusedRequest focusedRequest0) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(focusedRequest0, "focusedRequest");
        int v = focusedRequest0.getFocusedPosition();
        KeditorItem keditorItem0 = focusedRequest0.getFocusedItem();
        if(keditorItem0 == null) {
            keditorItem0 = null;
        }
        return KeditorPluginKt.insert(keditorPlugin0, v, new KeditorItem[]{keditorItem0});
    }

    public static final int pluginId(KeditorPlugin keditorPlugin0, int v) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        if(keditorView0 != null) {
            PluginSpecs pluginSpecs0 = keditorView0.getPluginSpecs();
            A.reifiedOperationMarker(4, "T");
            return pluginSpecs0.pluginId(KeditorItemKt.type(KeditorItem.class));
        }
        return v;
    }

    public static int pluginId$default(KeditorPlugin keditorPlugin0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = -1;
        }
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        if(keditorView0 != null) {
            PluginSpecs pluginSpecs0 = keditorView0.getPluginSpecs();
            A.reifiedOperationMarker(4, "T");
            return pluginSpecs0.pluginId(KeditorItemKt.type(KeditorItem.class));
        }
        return v;
    }

    public static final void renderEditTextScrollToOffset(KeditorPlugin keditorPlugin0, KeditorEditText keditorEditText0, int v) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(keditorEditText0, "keItemEdit");
        int[] arr_v = new int[2];
        int[] arr_v1 = new int[2];
        Rect rect0 = new Rect();
        Layout layout0 = keditorEditText0.getLayout();
        layout0.getLineBounds(layout0.getLineForOffset(v), rect0);
        KeditorView keditorView0 = KeditorPluginKt.findKeditorView(keditorPlugin0);
        if(keditorView0 != null) {
            keditorView0.getLocationInWindow(arr_v);
            keditorEditText0.getLocationInWindow(arr_v1);
            int v1 = arr_v[1];
            int v2 = keditorView0.getHeight();
            int v3 = keditorView0.getResources().getDimensionPixelSize(dimen.ke_grammar_height_offset);
            keditorView0.scrollBy(0, arr_v1[1] + rect0.bottom - (v2 + v1 - v3));
        }
    }

    public static final String type(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        KeditorPluginType keditorPluginType0 = (KeditorPluginType)class0.getAnnotation(KeditorPluginType.class);
        if(keditorPluginType0 != null) {
            String s = keditorPluginType0.type();
            if(s != null) {
                return s;
            }
        }
        throw new Exception("[" + class0 + "] KeditorPlugin must have KeditorPluginType annotation!");
    }
}

