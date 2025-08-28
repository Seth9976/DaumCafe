package xd;

import D6.h;
import Ib.K;
import Ib.L;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.a1;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.Z;
import net.daum.android.cafe.extension.j;

public final class m {
    public static final int $stable = 8;
    public final Context a;
    public final int b;
    public final n c;

    public m(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, 0, 2, null);
    }

    public m(Context context0, int v) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = v;
        this.c = new n();
    }

    public m(Context context0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = a1.CafeAlertDialog;
        }
        this(context0, v);
    }

    // 去混淆评级： 低(20)
    public final m addCancelButtonIfAccessibilityEnabled() {
        return j.isAccessibilityEnabled(this.a) ? this.setNegativeButton(Z0.cancel, new pa.n(3)) : this;
    }

    public final q create() {
        q q0;
        n n0 = this.c;
        int v = this.b;
        Context context0 = this.a;
        if(n0.getAdapter() != null || n0.isSingleChoice() || n0.isMultiChoice()) {
            K k0 = K.inflate(LayoutInflater.from(context0));
            A.checkNotNullExpressionValue(k0, "inflate(...)");
            ConstraintLayout constraintLayout0 = k0.getRoot();
            A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
            q0 = new q(context0, v, constraintLayout0);
            ListView listView0 = k0.cafeAlertList;
            A.checkNotNullExpressionValue(listView0, "cafeAlertList");
            if(n0.getUseDp()) {
                q0.setTextSizeUseDP();
            }
            if(n0.getTitleSize() > 0) {
                q0.setCustomTitleSize(n0.getTitleSize());
            }
            WindowManager.LayoutParams windowManager$LayoutParams0 = null;
            if(n0.getTitle() != null || n0.getCheckBoxText() != null) {
                String s1 = n0.getTitle();
                if(s1 != null) {
                    q0.setTitle(s1);
                }
                String s2 = n0.getCheckBoxText();
                if(s2 != null) {
                    q0.setCheckBox(s2, n0.getCheckBoxChecked(), new xd.j(this, listView0, 0));
                    A.checkNotNullExpressionValue(k0.cafeAlertTitle, "cafeAlertTitle");
                    int v1 = D.dp2px(74);
                    Z.updateMargins$default(k0.cafeAlertTitle, v1, 0, 2, null);
                }
            }
            else {
                ViewKt.setGone(k0.cafeAlertHeadLine);
                ViewKt.setVisible(k0.cafeAlertNoHeadMargin);
            }
            ListAdapter listAdapter0 = n0.isMultiChoice() ? new o(context0, n0.getItems(), new xd.j(this, listView0, 1)) : n0.getAdapter();
            listView0.setAdapter(listAdapter0);
            if(n0.isSingleChoice()) {
                listView0.setChoiceMode(1);
            }
            else if(n0.isMultiChoice()) {
                listView0.setChoiceMode(2);
            }
            if(n0.getCheckedItem() != -1) {
                listView0.setItemChecked(n0.getCheckedItem(), true);
                listView0.setSelection(n0.getCheckedItem());
            }
            if(n0.getOnItemSelectedListener() != null) {
                listView0.setOnItemSelectedListener(n0.getOnItemSelectedListener());
            }
            if(n0.getListListener() != null) {
                listView0.setOnItemClickListener(new k(this, q0));
            }
            else if(n0.getOnMultiChoiceClickListener() != null) {
                listView0.setOnItemClickListener(new l(listView0, this, q0, k0));
            }
            if(n0.getPositiveButtonText() != null) {
                ViewKt.setVisible(k0.cafeAlertButtonWrap);
                if(n0.getNegativeButtonText() == null) {
                    q0.setAlertButton(n0.getPositiveButtonText(), new Bb.m(29, n0.getPositiveButtonListener(), this));
                }
                else {
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-1, -2);
                    k0.cafeAlertButtonWrap.setLayoutParams(linearLayout$LayoutParams0);
                    q0.setPositiveButton(n0.getPositiveButtonText(), new Bb.m(29, n0.getPositiveButtonListener(), this));
                }
            }
            if(n0.getNegativeButtonText() != null) {
                ViewKt.setVisible(k0.cafeAlertButtonWrap);
                if(n0.getPositiveButtonText() == null) {
                    q0.setAlertButton(n0.getNegativeButtonText(), new Bb.m(29, n0.getNegativeButtonListener(), this));
                }
                else {
                    LinearLayout.LayoutParams linearLayout$LayoutParams1 = new LinearLayout.LayoutParams(-1, -2);
                    k0.cafeAlertButtonWrap.setLayoutParams(linearLayout$LayoutParams1);
                    q0.setNegativeButton(n0.getNegativeButtonText(), n0.getNegativeButtonListener());
                }
            }
            if(n0.getPositiveButtonText() == null && n0.getNegativeButtonText() == null) {
                ViewKt.setVisible(k0.cafeAlertNoButtonMargin);
            }
            q0.setCancelable(n0.getCancelable());
            q0.setOnCancelListener(n0.getCancelListener());
            q0.setCanceledOnTouchOutside(n0.getDismissable());
            WindowManager.LayoutParams windowManager$LayoutParams1 = new WindowManager.LayoutParams();
            Window window0 = q0.getWindow();
            if(window0 != null) {
                windowManager$LayoutParams0 = window0.getAttributes();
            }
            windowManager$LayoutParams1.copyFrom(windowManager$LayoutParams0);
            windowManager$LayoutParams1.width = -1;
            Window window1 = q0.getWindow();
            if(window1 != null) {
                window1.setAttributes(windowManager$LayoutParams1);
            }
            ConstraintLayout constraintLayout1 = k0.getRoot();
            A.checkNotNullExpressionValue(constraintLayout1, "getRoot(...)");
            if(constraintLayout1.findViewById(T0.cafe_alert_outside_click_area) != null) {
                constraintLayout1.findViewById(T0.cafe_alert_outside_click_area).setOnTouchListener(new h(2, this, q0));
            }
        }
        else {
            L l0 = L.inflate(LayoutInflater.from(context0));
            A.checkNotNullExpressionValue(l0, "inflate(...)");
            A.checkNotNullExpressionValue(l0.cafeAlertPositiveBtn, "cafeAlertPositiveBtn");
            d d0 = G.getOrCreateKotlinClass(Button.class);
            j.applyAccessibilityInfo$default(l0.cafeAlertPositiveBtn, d0, null, null, null, null, null, 62, null);
            A.checkNotNullExpressionValue(l0.cafeAlertNegativeBtn, "cafeAlertNegativeBtn");
            d d1 = G.getOrCreateKotlinClass(Button.class);
            j.applyAccessibilityInfo$default(l0.cafeAlertNegativeBtn, d1, null, null, null, null, null, 62, null);
            A.checkNotNullExpressionValue(l0.cafeAlertNeutralBtn, "cafeAlertNeutralBtn");
            d d2 = G.getOrCreateKotlinClass(Button.class);
            j.applyAccessibilityInfo$default(l0.cafeAlertNeutralBtn, d2, null, null, null, null, null, 62, null);
            FrameLayout frameLayout0 = l0.getRoot();
            A.checkNotNullExpressionValue(frameLayout0, "getRoot(...)");
            q0 = new q(context0, v, frameLayout0);
            if(n0.getUseDp()) {
                q0.setTextSizeUseDP();
            }
            if(n0.getTitleSize() > 0) {
                q0.setCustomTitleSize(n0.getTitleSize());
            }
            if(n0.getTitle() != null) {
                q0.setTitle(n0.getTitle());
            }
            if(n0.getView() == null) {
                if(n0.getMessage() != null) {
                    if(n0.getTitle() == null) {
                        q0.setTitle(n0.getMessage());
                    }
                    else {
                        q0.setMessage(n0.getMessage());
                    }
                }
                String s = n0.getCheckBoxText();
                if(s != null) {
                    q0.setCheckBox(s, n0.getCheckBoxChecked(), n0.getCheckBoxClickListener());
                }
            }
            else {
                q0.setView(n0.getView());
            }
            if(n0.getPositiveButtonText() != null) {
                if(n0.getNegativeButtonText() != null || n0.getNeutralButtonText() != null) {
                    q0.setPositiveButton(n0.getPositiveButtonText(), n0.getPositiveButtonListener());
                }
                else {
                    q0.setAlertButton(n0.getPositiveButtonText(), n0.getPositiveButtonListener());
                }
            }
            if(n0.getNegativeButtonText() != null) {
                if(n0.getPositiveButtonText() != null || n0.getNeutralButtonText() != null) {
                    q0.setNegativeButton(n0.getNegativeButtonText(), n0.getNegativeButtonListener());
                }
                else {
                    q0.setAlertButton(n0.getNegativeButtonText(), n0.getNegativeButtonListener());
                }
            }
            if(n0.getNeutralButtonText() != null) {
                if(n0.getPositiveButtonText() != null || n0.getNegativeButtonText() != null) {
                    q0.setNeutralButton(n0.getNeutralButtonText(), n0.getNeutralButtonListener());
                }
                else {
                    q0.setAlertButton(n0.getNeutralButtonText(), n0.getNeutralButtonListener());
                }
            }
            if(n0.getPositiveButtonText() == null && n0.getNegativeButtonText() == null && n0.getNeutralButtonText() == null) {
                ViewKt.setGone(l0.cafeAlertButtonWrap);
            }
            ViewKt.setGone(l0.cafeAlertBtnTopBorder);
            q0.setCancelable(n0.getCancelable());
            q0.setOnCancelListener(n0.getCancelListener());
            q0.setCanceledOnTouchOutside(n0.getDismissable());
            q0.setOnDismissListener(n0.getDismissListener());
            FrameLayout frameLayout1 = l0.getRoot();
            A.checkNotNullExpressionValue(frameLayout1, "getRoot(...)");
            if(frameLayout1.findViewById(T0.cafe_alert_outside_click_area) != null) {
                frameLayout1.findViewById(T0.cafe_alert_outside_click_area).setOnTouchListener(new h(2, this, q0));
                return q0;
            }
        }
        return q0;
    }

    public final Context getContext() {
        return this.a;
    }

    public final n getModel() {
        return this.c;
    }

    public final int getTheme() {
        return this.b;
    }

    public final m setAdapter(ListAdapter listAdapter0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.c.setAdapter(listAdapter0);
        this.c.setListListener(dialogInterface$OnClickListener0);
        return this;
    }

    public final m setCancelable(boolean z) {
        this.c.setCancelable(z);
        return this;
    }

    public final m setCheckBox(int v) {
        return m.setCheckBox$default(this, v, false, null, 6, null);
    }

    public final m setCheckBox(int v, boolean z) {
        return m.setCheckBox$default(this, v, z, null, 4, null);
    }

    public final m setCheckBox(int v, boolean z, U7.l l0) {
        String s = this.a.getString(v);
        this.c.setCheckBoxText(s);
        this.c.setCheckBoxChecked(z);
        this.c.setCheckBoxClickListener(l0);
        return this;
    }

    public static m setCheckBox$default(m m0, int v, boolean z, U7.l l0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            l0 = null;
        }
        return m0.setCheckBox(v, z, l0);
    }

    public final m setCustomTitleSize(int v) {
        this.c.setTitleSize(v);
        return this;
    }

    public final m setDismissable(boolean z) {
        this.c.setDismissable(z);
        return this;
    }

    public final m setItems(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        return this.setItems(this.a.getResources().getStringArray(v), dialogInterface$OnClickListener0);
    }

    public final m setItems(List list0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        int v = V0.item_cafe_flatdialog_list;
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        return this.setAdapter(new ArrayAdapter(this.a, v, 0x1020014, list0), dialogInterface$OnClickListener0);
    }

    public final m setItems(String[] arr_s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        int v = V0.item_cafe_flatdialog_list;
        if(arr_s == null) {
            arr_s = new String[0];
        }
        return this.setAdapter(new ArrayAdapter(this.a, v, 0x1020014, arr_s), dialogInterface$OnClickListener0);
    }

    public final m setMessage(int v) {
        return this.setMessage(this.a.getResources().getString(v));
    }

    public final m setMessage(String s) {
        if(s != null && s.length() != 0) {
            this.c.setMessage(s);
        }
        return this;
    }

    public final m setMultiChoiceItems(List list0, boolean[] arr_z, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(arr_z, "checkedItems");
        A.checkNotNullParameter(dialogInterface$OnMultiChoiceClickListener0, "listener");
        this.c.setItems(list0);
        this.c.setCheckedItems(arr_z);
        this.c.setOnMultiChoiceClickListener(dialogInterface$OnMultiChoiceClickListener0);
        this.c.setMultiChoice(true);
        return this;
    }

    public final m setNegativeButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        return this.setNegativeButton(this.a.getResources().getString(v), dialogInterface$OnClickListener0);
    }

    public final m setNegativeButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.c.setNegativeButtonText(s);
        this.c.setNegativeButtonListener(dialogInterface$OnClickListener0);
        return this;
    }

    public final m setNeutralButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        return this.setNeutralButton(this.a.getResources().getString(v), dialogInterface$OnClickListener0);
    }

    public final m setNeutralButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.c.setNeutralButtonText(s);
        this.c.setNeutralButtonListener(dialogInterface$OnClickListener0);
        return this;
    }

    public final m setOnCancelListener(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        this.c.setCancelListener(dialogInterface$OnCancelListener0);
        return this;
    }

    public final m setOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        this.c.setDismissListener(dialogInterface$OnDismissListener0);
        return this;
    }

    public final m setPositiveButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        return this.setPositiveButton(this.a.getResources().getString(v), dialogInterface$OnClickListener0);
    }

    public final m setPositiveButton(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.c.setPositiveButtonText(s);
        this.c.setPositiveButtonListener(dialogInterface$OnClickListener0);
        return this;
    }

    public final m setSingleChoiceItems(ListAdapter listAdapter0, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.c.setAdapter(listAdapter0);
        this.c.setSingleChoice(true);
        this.c.setCheckedItem(v);
        this.c.setListListener(dialogInterface$OnClickListener0);
        return this;
    }

    public final m setSingleChoiceItems(List list0, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        A.checkNotNullParameter(list0, "items");
        return this.setSingleChoiceItems(new ArrayAdapter(this.a, V0.item_cafe_flatdialog_list, 0x1020014, list0), v, dialogInterface$OnClickListener0);
    }

    public final m setTitle(int v) {
        return this.setTitle(this.a.getString(v));
    }

    public final m setTitle(String s) {
        this.c.setTitle(s);
        return this;
    }

    public final m setUseDpText() {
        this.c.setUseDp(true);
        return this;
    }

    public final m setView(View view0) {
        this.c.setView(view0);
        return this;
    }

    public final q show() {
        q q0 = this.create();
        q0.setCanceledOnTouchOutside(this.c.getDismissable());
        try {
            q0.show();
        }
        catch(Exception unused_ex) {
        }
        return q0;
    }
}

