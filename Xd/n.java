package xd;

import U7.l;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ListAdapter;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class n {
    public static final int $stable = 8;
    public DialogInterface.OnMultiChoiceClickListener A;
    public View a;
    public String b;
    public int c;
    public String d;
    public String e;
    public boolean f;
    public l g;
    public boolean h;
    public boolean i;
    public boolean j;
    public DialogInterface.OnCancelListener k;
    public String l;
    public DialogInterface.OnClickListener m;
    public String n;
    public DialogInterface.OnClickListener o;
    public String p;
    public DialogInterface.OnClickListener q;
    public ListAdapter r;
    public DialogInterface.OnClickListener s;
    public DialogInterface.OnDismissListener t;
    public AdapterView.OnItemSelectedListener u;
    public List v;
    public int w;
    public boolean[] x;
    public boolean y;
    public boolean z;

    public n() {
        super();
        this.h = true;
        this.i = true;
        this.v = h0.emptyList();
        this.w = -1;
        this.x = new boolean[0];
    }

    public final ListAdapter getAdapter() {
        return this.r;
    }

    public final DialogInterface.OnCancelListener getCancelListener() {
        return this.k;
    }

    public final boolean getCancelable() {
        return this.h;
    }

    public final boolean getCheckBoxChecked() {
        return this.f;
    }

    public final l getCheckBoxClickListener() {
        return this.g;
    }

    public final String getCheckBoxText() {
        return this.e;
    }

    public final int getCheckedItem() {
        return this.w;
    }

    public final boolean[] getCheckedItems() {
        return this.x;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.t;
    }

    public final boolean getDismissable() {
        return this.i;
    }

    public final List getItems() {
        return this.v;
    }

    public final DialogInterface.OnClickListener getListListener() {
        return this.s;
    }

    public final String getMessage() {
        return this.d;
    }

    public final DialogInterface.OnClickListener getNegativeButtonListener() {
        return this.o;
    }

    public final String getNegativeButtonText() {
        return this.n;
    }

    public final DialogInterface.OnClickListener getNeutralButtonListener() {
        return this.q;
    }

    public final String getNeutralButtonText() {
        return this.p;
    }

    public final AdapterView.OnItemSelectedListener getOnItemSelectedListener() {
        return this.u;
    }

    public final DialogInterface.OnMultiChoiceClickListener getOnMultiChoiceClickListener() {
        return this.A;
    }

    public final DialogInterface.OnClickListener getPositiveButtonListener() {
        return this.m;
    }

    public final String getPositiveButtonText() {
        return this.l;
    }

    public final String getTitle() {
        return this.b;
    }

    public final int getTitleSize() {
        return this.c;
    }

    public final boolean getUseDp() {
        return this.j;
    }

    public final View getView() {
        return this.a;
    }

    public final boolean isMultiChoice() {
        return this.y;
    }

    public final boolean isSingleChoice() {
        return this.z;
    }

    public final void setAdapter(ListAdapter listAdapter0) {
        this.r = listAdapter0;
    }

    public final void setCancelListener(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        this.k = dialogInterface$OnCancelListener0;
    }

    public final void setCancelable(boolean z) {
        this.h = z;
    }

    public final void setCheckBoxChecked(boolean z) {
        this.f = z;
    }

    public final void setCheckBoxClickListener(l l0) {
        this.g = l0;
    }

    public final void setCheckBoxText(String s) {
        this.e = s;
    }

    public final void setCheckedItem(int v) {
        this.w = v;
    }

    public final void setCheckedItems(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "<set-?>");
        this.x = arr_z;
    }

    public final void setDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        this.t = dialogInterface$OnDismissListener0;
    }

    public final void setDismissable(boolean z) {
        this.i = z;
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.v = list0;
    }

    public final void setListListener(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.s = dialogInterface$OnClickListener0;
    }

    public final void setMessage(String s) {
        this.d = s;
    }

    public final void setMultiChoice(boolean z) {
        this.y = z;
    }

    public final void setNegativeButtonListener(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.o = dialogInterface$OnClickListener0;
    }

    public final void setNegativeButtonText(String s) {
        this.n = s;
    }

    public final void setNeutralButtonListener(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.q = dialogInterface$OnClickListener0;
    }

    public final void setNeutralButtonText(String s) {
        this.p = s;
    }

    public final void setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        this.u = adapterView$OnItemSelectedListener0;
    }

    public final void setOnMultiChoiceClickListener(DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        this.A = dialogInterface$OnMultiChoiceClickListener0;
    }

    public final void setPositiveButtonListener(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.m = dialogInterface$OnClickListener0;
    }

    public final void setPositiveButtonText(String s) {
        this.l = s;
    }

    public final void setSingleChoice(boolean z) {
        this.z = z;
    }

    public final void setTitle(String s) {
        this.b = s;
    }

    public final void setTitleSize(int v) {
        this.c = v;
    }

    public final void setUseDp(boolean z) {
        this.j = z;
    }

    public final void setView(View view0) {
        this.a = view0;
    }
}

