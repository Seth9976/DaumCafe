package c1;

import android.os.Build.VERSION;
import android.text.Layout.Alignment;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.style.AlignmentSpan.Standard;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.a0;
import androidx.glance.appwidget.j0;
import androidx.glance.text.c;
import androidx.glance.text.e;
import androidx.glance.text.f;
import androidx.glance.text.g;
import androidx.glance.text.h;
import androidx.glance.text.i;
import androidx.glance.text.j;
import androidx.glance.text.k;
import androidx.glance.text.m;
import e1.b;
import f1.a;
import g0.E;
import java.util.ArrayList;

public abstract class n {
    public static final void setText(RemoteViews remoteViews0, J0 j00, int v, String s, m m0, int v1, int v2) {
        Layout.Alignment layout$Alignment0;
        int v10;
        int v8;
        if(v1 != 0x7FFFFFFF) {
            C.setTextViewMaxLines(remoteViews0, v, v1);
        }
        if(m0 == null) {
            remoteViews0.setTextViewText(v, s);
            return;
        }
        SpannableString spannableString0 = new SpannableString(s);
        int v3 = spannableString0.length();
        E e0 = m0.getFontSize-U3a4LBI();
        int v4 = 2;
        if(e0 != null) {
            long v5 = e0.unbox-impl();
            if(!E.isSp-impl(v5)) {
                throw new IllegalArgumentException("Only Sp is currently supported for font sizes");
            }
            remoteViews0.setTextViewTextSize(v, 2, E.getValue-impl(v5));
        }
        ArrayList arrayList0 = new ArrayList();
        k k0 = m0.getTextDecoration-W4vNVHs();
        if(k0 != null) {
            int v6 = k0.unbox-impl();
            j j0 = k.Companion;
            if(k.contains-hcOHJN8(v6, j0.getLineThrough-ObZ5V_A())) {
                arrayList0.add(new StrikethroughSpan());
            }
            if(k.contains-hcOHJN8(v6, j0.getUnderline-ObZ5V_A())) {
                arrayList0.add(new UnderlineSpan());
            }
        }
        e e1 = m0.getFontStyle-xuO1esU();
        if(e1 != null) {
            if(!e.equals-impl0(e1.unbox-impl(), e.Companion.getItalic-zT8OX4g())) {
                v4 = 0;
            }
            arrayList0.add(new StyleSpan(v4));
        }
        g g0 = m0.getFontWeight-pJbD0qI();
        if(g0 != null) {
            int v7 = g0.unbox-impl();
            f f0 = g.Companion;
            if(g.equals-impl0(v7, f0.getBold-WjrlUT0())) {
                v8 = j0.Glance_AppWidget_TextAppearance_Bold;
            }
            else {
                v8 = g.equals-impl0(v7, f0.getMedium-WjrlUT0()) ? j0.Glance_AppWidget_TextAppearance_Medium : j0.Glance_AppWidget_TextAppearance_Normal;
            }
            arrayList0.add(new TextAppearanceSpan(j00.getContext(), v8));
        }
        c c0 = m0.getFontFamily();
        if(c0 != null) {
            arrayList0.add(new TypefaceSpan(c0.getFamily()));
        }
        i i0 = m0.getTextAlign-B6tg0O8();
        if(i0 != null) {
            int v9 = i0.unbox-impl();
            if(Build.VERSION.SDK_INT >= 0x1F) {
                c1.m m1 = c1.m.INSTANCE;
                h h0 = i.Companion;
                if(i.equals-impl0(v9, h0.getCenter-ROrN78o())) {
                    v10 = 1;
                }
                else if(i.equals-impl0(v9, h0.getLeft-ROrN78o())) {
                    v10 = 3;
                }
                else if(i.equals-impl0(v9, h0.getRight-ROrN78o())) {
                    v10 = 5;
                }
                else if(i.equals-impl0(v9, h0.getStart-ROrN78o())) {
                    v10 = 0x800003;
                }
                else if(i.equals-impl0(v9, h0.getEnd-ROrN78o())) {
                    v10 = 0x800005;
                }
                else {
                    Log.w("GlanceAppWidget", "Unknown TextAlign: " + i.toString-impl(v9));
                    v10 = 0x800003;
                }
                m1.setTextViewGravity(remoteViews0, v, v10 | v2);
            }
            else {
                boolean z = j00.isRtl();
                h h1 = i.Companion;
                if(i.equals-impl0(v9, h1.getCenter-ROrN78o())) {
                    layout$Alignment0 = Layout.Alignment.ALIGN_CENTER;
                }
                else if(!i.equals-impl0(v9, h1.getLeft-ROrN78o())) {
                    if(!i.equals-impl0(v9, h1.getRight-ROrN78o())) {
                        if(i.equals-impl0(v9, h1.getStart-ROrN78o())) {
                            layout$Alignment0 = Layout.Alignment.ALIGN_NORMAL;
                        }
                        else if(i.equals-impl0(v9, h1.getEnd-ROrN78o())) {
                            layout$Alignment0 = Layout.Alignment.ALIGN_OPPOSITE;
                        }
                        else {
                            Log.w("GlanceAppWidget", "Unknown TextAlign: " + i.toString-impl(v9));
                            layout$Alignment0 = Layout.Alignment.ALIGN_NORMAL;
                        }
                    }
                    else if(z) {
                        layout$Alignment0 = Layout.Alignment.ALIGN_NORMAL;
                    }
                    else {
                        layout$Alignment0 = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                }
                else if(z) {
                    layout$Alignment0 = Layout.Alignment.ALIGN_OPPOSITE;
                }
                else {
                    layout$Alignment0 = Layout.Alignment.ALIGN_NORMAL;
                }
                arrayList0.add(new AlignmentSpan.Standard(layout$Alignment0));
            }
        }
        for(Object object0: arrayList0) {
            spannableString0.setSpan(((ParcelableSpan)object0), 0, v3, 17);
        }
        remoteViews0.setTextViewText(v, spannableString0);
        a a0 = m0.getColor();
        if(a0 instanceof f1.j) {
            remoteViews0.setTextColor(v, e0.toArgb-8_81llA(((f1.j)a0).getColor-0d7_KjU()));
            return;
        }
        if(a0 instanceof f1.k) {
            if(Build.VERSION.SDK_INT >= 0x1F) {
                C.setTextViewTextColorResource(remoteViews0, v, ((f1.k)a0).getResId());
                return;
            }
            remoteViews0.setTextColor(v, e0.toArgb-8_81llA(a0.getColor-vNxB06k(j00.getContext())));
            return;
        }
        if(a0 instanceof b) {
            if(Build.VERSION.SDK_INT >= 0x1F) {
                C.setTextViewTextColor(remoteViews0, v, e0.toArgb-8_81llA(((b)a0).getDay-0d7_KjU()), e0.toArgb-8_81llA(((b)a0).getNight-0d7_KjU()));
                return;
            }
            remoteViews0.setTextColor(v, e0.toArgb-8_81llA(a0.getColor-vNxB06k(j00.getContext())));
            return;
        }
        Log.w("GlanceAppWidget", "Unexpected text color: " + a0);
    }

    public static void setText$default(RemoteViews remoteViews0, J0 j00, int v, String s, m m0, int v1, int v2, int v3, Object object0) {
        if((v3 & 0x20) != 0) {
            v2 = 0x30;
        }
        n.setText(remoteViews0, j00, v, s, m0, v1, v2);
    }

    public static final void translateEmittableText(RemoteViews remoteViews0, J0 j00, androidx.glance.text.a a0) {
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.Text, a0.getModifier());
        n.setText$default(remoteViews0, j00, a00.getMainViewId(), a0.getText(), a0.getStyle(), a0.getMaxLines(), 0, 0x20, null);
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, a0.getModifier(), a00);
    }
}

