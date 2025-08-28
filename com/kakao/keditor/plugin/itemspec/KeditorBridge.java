package com.kakao.keditor.plugin.itemspec;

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
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.R.dimen;
import com.kakao.keditor.internal.KeditorAdapter;
import com.kakao.keditor.widget.KeditorEditText;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001A\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n2\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r2\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001A\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0015\u001A\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00102\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0018J7\u0010\u001C\u001A\u0004\u0018\u00010\u001A\"\b\b\u0000\u0010\u0017*\u00020\u00102\u0006\u0010\t\u001A\u00020\b2\u0012\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001A0\u0019H\u0016¢\u0006\u0004\b\u001C\u0010\u001DJ-\u0010\u001E\u001A\u0004\u0018\u00010\u001A2\u0006\u0010\t\u001A\u00020\b2\u0012\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001A0\u0019H\u0016¢\u0006\u0004\b\u001E\u0010\u001DJ\u0017\u0010\"\u001A\u00020!2\u0006\u0010 \u001A\u00020\u001FH\u0016¢\u0006\u0004\b\"\u0010#J\u001F\u0010\'\u001A\u00020\u001A2\u0006\u0010%\u001A\u00020$2\u0006\u0010&\u001A\u00020\rH\u0016¢\u0006\u0004\b\'\u0010(R\u001C\u0010-\u001A\u00020\r8&@&X¦\u000E¢\u0006\f\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/KeditorBridge;", "", "Lcom/kakao/keditor/KeditorView;", "findKeditorView", "()Lcom/kakao/keditor/KeditorView;", "Landroid/app/Activity;", "findActivity", "()Landroid/app/Activity;", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/z1;", "getHolder", "(Landroid/view/View;)Landroidx/recyclerview/widget/z1;", "", "getPosition", "(Landroid/view/View;)Ljava/lang/Integer;", "Lcom/kakao/keditor/KeditorItem;", "item", "indexOf", "(Lcom/kakao/keditor/KeditorItem;)I", "position", "getItem", "(I)Lcom/kakao/keditor/KeditorItem;", "T", "(Landroid/view/View;)Lcom/kakao/keditor/KeditorItem;", "Lkotlin/Function1;", "Lkotlin/L;", "block", "ifFoundItem", "(Landroid/view/View;LU7/l;)Lkotlin/L;", "ifFoundPosition", "", "type", "", "hasItemSpec", "(Ljava/lang/String;)Z", "Lcom/kakao/keditor/widget/KeditorEditText;", "keItemEdit", "offset", "renderEditTextScrollToOffset", "(Lcom/kakao/keditor/widget/KeditorEditText;I)V", "getEditorId", "()I", "setEditorId", "(I)V", "editorId", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface KeditorBridge {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static Activity findActivity(KeditorBridge keditorBridge0) {
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            Context context0 = keditorView0 == null ? null : keditorView0.getContext();
            return context0 instanceof Activity ? ((Activity)context0) : null;
        }

        public static KeditorView findKeditorView(KeditorBridge keditorBridge0) {
            int v = keditorBridge0.getEditorId();
            return Keditor.INSTANCE.findKeditorView(v);
        }

        public static z1 getHolder(KeditorBridge keditorBridge0, View view0) {
            A.checkNotNullParameter(view0, "view");
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            return keditorView0 == null ? null : keditorView0.getChildViewHolder(view0);
        }

        public static KeditorItem getItem(KeditorBridge keditorBridge0, int v) {
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            return keditorView0 == null ? null : keditorView0.getItem$keditor_release(v);
        }

        public static KeditorItem getItem(KeditorBridge keditorBridge0, View view0) {
            A.checkNotNullParameter(view0, "view");
            Integer integer0 = keditorBridge0.getPosition(view0);
            if(integer0 != null) {
                int v = integer0.intValue();
                if(v != -1) {
                    KeditorView keditorView0 = keditorBridge0.findKeditorView();
                    KeditorItem keditorItem0 = keditorView0 == null ? null : keditorView0.getItem$keditor_release(v);
                    return keditorItem0 == null ? null : keditorItem0;
                }
            }
            return null;
        }

        public static Integer getPosition(KeditorBridge keditorBridge0, View view0) {
            A.checkNotNullParameter(view0, "view");
            z1 z10 = keditorBridge0.getHolder(view0);
            Integer integer0 = null;
            if(z10 != null) {
                KeditorView keditorView0 = keditorBridge0.findKeditorView();
                Q0 q00 = keditorView0 == null ? null : keditorView0.getAdapter();
                if(q00 instanceof KeditorAdapter) {
                    integer0 = (KeditorAdapter)q00;
                }
                return integer0 == null ? -1 : ((KeditorAdapter)integer0).itemIndexAt(z10.getAdapterPosition());
            }
            return null;
        }

        public static boolean hasItemSpec(KeditorBridge keditorBridge0, String s) {
            A.checkNotNullParameter(s, "type");
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            if(keditorView0 != null) {
                ItemSpecs itemSpecs0 = keditorView0.getItemSpecs();
                return itemSpecs0 == null ? false : itemSpecs0.hasType(s);
            }
            return false;
        }

        public static L ifFoundItem(KeditorBridge keditorBridge0, View view0, l l0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(l0, "block");
            KeditorItem keditorItem0 = keditorBridge0.getItem(view0);
            if(keditorItem0 != null) {
                l0.invoke(keditorItem0);
                return L.INSTANCE;
            }
            return null;
        }

        public static L ifFoundPosition(KeditorBridge keditorBridge0, View view0, l l0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(l0, "block");
            Integer integer0 = keditorBridge0.getPosition(view0);
            if(integer0 != null) {
                l0.invoke(integer0);
                return L.INSTANCE;
            }
            return null;
        }

        public static int indexOf(KeditorBridge keditorBridge0, KeditorItem keditorItem0) {
            A.checkNotNullParameter(keditorItem0, "item");
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            return keditorView0 == null ? -1 : keditorView0.indexOf$keditor_release(keditorItem0);
        }

        public static void renderEditTextScrollToOffset(KeditorBridge keditorBridge0, KeditorEditText keditorEditText0, int v) {
            A.checkNotNullParameter(keditorEditText0, "keItemEdit");
            int[] arr_v = new int[2];
            int[] arr_v1 = new int[2];
            Rect rect0 = new Rect();
            Layout layout0 = keditorEditText0.getLayout();
            layout0.getLineBounds(layout0.getLineForOffset(v), rect0);
            KeditorView keditorView0 = keditorBridge0.findKeditorView();
            if(keditorView0 != null) {
                keditorView0.getLocationInWindow(arr_v);
                keditorEditText0.getLocationInWindow(arr_v1);
                int v1 = arr_v[1];
                int v2 = keditorView0.getHeight();
                int v3 = keditorView0.getResources().getDimensionPixelSize(dimen.ke_grammar_height_offset);
                keditorView0.scrollBy(0, arr_v1[1] + rect0.bottom - (v2 + v1 - v3));
            }
        }
    }

    Activity findActivity();

    KeditorView findKeditorView();

    int getEditorId();

    z1 getHolder(View arg1);

    KeditorItem getItem(int arg1);

    KeditorItem getItem(View arg1);

    Integer getPosition(View arg1);

    boolean hasItemSpec(String arg1);

    L ifFoundItem(View arg1, l arg2);

    L ifFoundPosition(View arg1, l arg2);

    int indexOf(KeditorItem arg1);

    void renderEditTextScrollToOffset(KeditorEditText arg1, int arg2);

    void setEditorId(int arg1);
}

