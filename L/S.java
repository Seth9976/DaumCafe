package l;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ListAdapter;

public class s {
    public final o a;
    public final int b;

    public s(Context context0) {
        this(context0, t.e(context0, 0));
    }

    public s(Context context0, int v) {
        super();
        this.a = new o(new ContextThemeWrapper(context0, t.e(context0, v)));
        this.b = v;
    }

    public t create() {
        o o0 = this.a;
        t t0 = new t(o0.mContext, this.b);
        o0.apply(t0.g);
        t0.setCancelable(o0.mCancelable);
        if(o0.mCancelable) {
            t0.setCanceledOnTouchOutside(true);
        }
        t0.setOnCancelListener(o0.mOnCancelListener);
        t0.setOnDismissListener(o0.mOnDismissListener);
        DialogInterface.OnKeyListener dialogInterface$OnKeyListener0 = o0.mOnKeyListener;
        if(dialogInterface$OnKeyListener0 != null) {
            t0.setOnKeyListener(dialogInterface$OnKeyListener0);
        }
        return t0;
    }

    public Context getContext() {
        return this.a.mContext;
    }

    public s setAdapter(ListAdapter listAdapter0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mAdapter = listAdapter0;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setCancelable(boolean z) {
        this.a.mCancelable = z;
        return this;
    }

    public s setCursor(Cursor cursor0, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String s) {
        this.a.mCursor = cursor0;
        this.a.mLabelColumn = s;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setCustomTitle(View view0) {
        this.a.mCustomTitleView = view0;
        return this;
    }

    public s setIcon(int v) {
        this.a.mIconId = v;
        return this;
    }

    public s setIcon(Drawable drawable0) {
        this.a.mIcon = drawable0;
        return this;
    }

    public s setIconAttribute(int v) {
        TypedValue typedValue0 = new TypedValue();
        this.a.mContext.getTheme().resolveAttribute(v, typedValue0, true);
        this.a.mIconId = typedValue0.resourceId;
        return this;
    }

    @Deprecated
    public s setInverseBackgroundForced(boolean z) {
        this.a.mForceInverseBackground = z;
        return this;
    }

    public s setItems(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mItems = this.a.mContext.getResources().getTextArray(v);
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setItems(CharSequence[] arr_charSequence, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mItems = arr_charSequence;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setMessage(int v) {
        this.a.mMessage = this.a.mContext.getText(v);
        return this;
    }

    public s setMessage(CharSequence charSequence0) {
        this.a.mMessage = charSequence0;
        return this;
    }

    public s setMultiChoiceItems(int v, boolean[] arr_z, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        this.a.mItems = this.a.mContext.getResources().getTextArray(v);
        this.a.mOnCheckboxClickListener = dialogInterface$OnMultiChoiceClickListener0;
        this.a.mCheckedItems = arr_z;
        this.a.mIsMultiChoice = true;
        return this;
    }

    public s setMultiChoiceItems(Cursor cursor0, String s, String s1, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        this.a.mCursor = cursor0;
        this.a.mOnCheckboxClickListener = dialogInterface$OnMultiChoiceClickListener0;
        this.a.mIsCheckedColumn = s;
        this.a.mLabelColumn = s1;
        this.a.mIsMultiChoice = true;
        return this;
    }

    public s setMultiChoiceItems(CharSequence[] arr_charSequence, boolean[] arr_z, DialogInterface.OnMultiChoiceClickListener dialogInterface$OnMultiChoiceClickListener0) {
        this.a.mItems = arr_charSequence;
        this.a.mOnCheckboxClickListener = dialogInterface$OnMultiChoiceClickListener0;
        this.a.mCheckedItems = arr_z;
        this.a.mIsMultiChoice = true;
        return this;
    }

    public s setNegativeButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mNegativeButtonText = this.a.mContext.getText(v);
        this.a.mNegativeButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setNegativeButton(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mNegativeButtonText = charSequence0;
        this.a.mNegativeButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setNegativeButtonIcon(Drawable drawable0) {
        this.a.mNegativeButtonIcon = drawable0;
        return this;
    }

    public s setNeutralButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mNeutralButtonText = this.a.mContext.getText(v);
        this.a.mNeutralButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setNeutralButton(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mNeutralButtonText = charSequence0;
        this.a.mNeutralButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setNeutralButtonIcon(Drawable drawable0) {
        this.a.mNeutralButtonIcon = drawable0;
        return this;
    }

    public s setOnCancelListener(DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        this.a.mOnCancelListener = dialogInterface$OnCancelListener0;
        return this;
    }

    public s setOnDismissListener(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
        this.a.mOnDismissListener = dialogInterface$OnDismissListener0;
        return this;
    }

    public s setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        this.a.mOnItemSelectedListener = adapterView$OnItemSelectedListener0;
        return this;
    }

    public s setOnKeyListener(DialogInterface.OnKeyListener dialogInterface$OnKeyListener0) {
        this.a.mOnKeyListener = dialogInterface$OnKeyListener0;
        return this;
    }

    public s setPositiveButton(int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mPositiveButtonText = this.a.mContext.getText(v);
        this.a.mPositiveButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setPositiveButton(CharSequence charSequence0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mPositiveButtonText = charSequence0;
        this.a.mPositiveButtonListener = dialogInterface$OnClickListener0;
        return this;
    }

    public s setPositiveButtonIcon(Drawable drawable0) {
        this.a.mPositiveButtonIcon = drawable0;
        return this;
    }

    public s setRecycleOnMeasureEnabled(boolean z) {
        this.a.mRecycleOnMeasure = z;
        return this;
    }

    public s setSingleChoiceItems(int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mItems = this.a.mContext.getResources().getTextArray(v);
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        this.a.mCheckedItem = v1;
        this.a.mIsSingleChoice = true;
        return this;
    }

    public s setSingleChoiceItems(Cursor cursor0, int v, String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mCursor = cursor0;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        this.a.mCheckedItem = v;
        this.a.mLabelColumn = s;
        this.a.mIsSingleChoice = true;
        return this;
    }

    public s setSingleChoiceItems(ListAdapter listAdapter0, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mAdapter = listAdapter0;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        this.a.mCheckedItem = v;
        this.a.mIsSingleChoice = true;
        return this;
    }

    public s setSingleChoiceItems(CharSequence[] arr_charSequence, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.a.mItems = arr_charSequence;
        this.a.mOnClickListener = dialogInterface$OnClickListener0;
        this.a.mCheckedItem = v;
        this.a.mIsSingleChoice = true;
        return this;
    }

    public s setTitle(int v) {
        this.a.mTitle = this.a.mContext.getText(v);
        return this;
    }

    public s setTitle(CharSequence charSequence0) {
        this.a.mTitle = charSequence0;
        return this;
    }

    public s setView(int v) {
        this.a.mView = null;
        this.a.mViewLayoutResId = v;
        this.a.mViewSpacingSpecified = false;
        return this;
    }

    public s setView(View view0) {
        this.a.mView = view0;
        this.a.mViewLayoutResId = 0;
        this.a.mViewSpacingSpecified = false;
        return this;
    }

    @Deprecated
    public s setView(View view0, int v, int v1, int v2, int v3) {
        this.a.mView = view0;
        this.a.mViewLayoutResId = 0;
        this.a.mViewSpacingSpecified = true;
        this.a.mViewSpacingLeft = v;
        this.a.mViewSpacingTop = v1;
        this.a.mViewSpacingRight = v2;
        this.a.mViewSpacingBottom = v3;
        return this;
    }

    public t show() {
        t t0 = this.create();
        t0.show();
        return t0;
    }
}

