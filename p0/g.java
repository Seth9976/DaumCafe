package P0;

import android.graphics.drawable.Drawable;
import android.text.InputFilter.LengthFilter;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.DialerKeyListener;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TextKeyListener.Capitalize;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.widget.TextView.BufferType;
import android.widget.TextView;
import androidx.databinding.j;

public final class g {
    public static final int DECIMAL = 5;
    public static final int INTEGER = 1;
    public static final int SIGNED = 3;

    public g() {
        super();
    }

    public static void a(Drawable drawable0) {
        if(drawable0 != null) {
            drawable0.setBounds(0, 0, drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight());
        }
    }

    public static String getTextString(TextView textView0) {
        return textView0.getText().toString();
    }

    public static void setAutoText(TextView textView0, boolean z) {
        KeyListener keyListener0 = textView0.getKeyListener();
        TextKeyListener.Capitalize textKeyListener$Capitalize0 = TextKeyListener.Capitalize.NONE;
        int v = keyListener0 == null ? 0 : keyListener0.getInputType();
        if((v & 0x1000) != 0) {
            textKeyListener$Capitalize0 = TextKeyListener.Capitalize.CHARACTERS;
        }
        else if((v & 0x2000) != 0) {
            textKeyListener$Capitalize0 = TextKeyListener.Capitalize.WORDS;
        }
        else if((v & 0x4000) != 0) {
            textKeyListener$Capitalize0 = TextKeyListener.Capitalize.SENTENCES;
        }
        textView0.setKeyListener(TextKeyListener.getInstance(z, textKeyListener$Capitalize0));
    }

    public static void setBufferType(TextView textView0, TextView.BufferType textView$BufferType0) {
        textView0.setText(textView0.getText(), textView$BufferType0);
    }

    public static void setCapitalize(TextView textView0, TextKeyListener.Capitalize textKeyListener$Capitalize0) {
        textView0.setKeyListener(TextKeyListener.getInstance((textView0.getKeyListener().getInputType() & 0x8000) != 0, textKeyListener$Capitalize0));
    }

    public static void setDigits(TextView textView0, CharSequence charSequence0) {
        if(charSequence0 != null) {
            textView0.setKeyListener(DigitsKeyListener.getInstance(charSequence0.toString()));
            return;
        }
        if(textView0.getKeyListener() instanceof DigitsKeyListener) {
            textView0.setKeyListener(null);
        }
    }

    public static void setDrawableBottom(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawables();
        textView0.setCompoundDrawables(arr_drawable[0], arr_drawable[1], arr_drawable[2], drawable0);
    }

    public static void setDrawableEnd(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawablesRelative();
        textView0.setCompoundDrawablesRelative(arr_drawable[0], arr_drawable[1], drawable0, arr_drawable[3]);
    }

    public static void setDrawableLeft(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawables();
        textView0.setCompoundDrawables(drawable0, arr_drawable[1], arr_drawable[2], arr_drawable[3]);
    }

    public static void setDrawableRight(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawables();
        textView0.setCompoundDrawables(arr_drawable[0], arr_drawable[1], drawable0, arr_drawable[3]);
    }

    public static void setDrawableStart(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawablesRelative();
        textView0.setCompoundDrawablesRelative(drawable0, arr_drawable[1], arr_drawable[2], arr_drawable[3]);
    }

    public static void setDrawableTop(TextView textView0, Drawable drawable0) {
        g.a(drawable0);
        Drawable[] arr_drawable = textView0.getCompoundDrawables();
        textView0.setCompoundDrawables(arr_drawable[0], drawable0, arr_drawable[2], arr_drawable[3]);
    }

    public static void setImeActionLabel(TextView textView0, int v) {
        textView0.setImeActionLabel(textView0.getImeActionLabel(), v);
    }

    public static void setImeActionLabel(TextView textView0, CharSequence charSequence0) {
        textView0.setImeActionLabel(charSequence0, textView0.getImeActionId());
    }

    public static void setInputMethod(TextView textView0, CharSequence charSequence0) {
        try {
            textView0.setKeyListener(((KeyListener)Class.forName(charSequence0.toString()).newInstance()));
        }
        catch(ClassNotFoundException classNotFoundException0) {
            Log.e("TextViewBindingAdapters", "Could not create input method: " + charSequence0, classNotFoundException0);
        }
        catch(InstantiationException instantiationException0) {
            Log.e("TextViewBindingAdapters", "Could not create input method: " + charSequence0, instantiationException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.e("TextViewBindingAdapters", "Could not create input method: " + charSequence0, illegalAccessException0);
        }
    }

    public static void setLineSpacingExtra(TextView textView0, float f) {
        textView0.setLineSpacing(f, textView0.getLineSpacingMultiplier());
    }

    public static void setLineSpacingMultiplier(TextView textView0, float f) {
        textView0.setLineSpacing(textView0.getLineSpacingExtra(), f);
    }

    public static void setMaxLength(TextView textView0, int v) {
        InputFilter[] arr_inputFilter = textView0.getFilters();
        if(arr_inputFilter == null) {
            arr_inputFilter = new InputFilter[]{new InputFilter.LengthFilter(v)};
        }
        else {
            for(int v1 = 0; true; ++v1) {
                if(v1 >= arr_inputFilter.length) {
                    InputFilter[] arr_inputFilter1 = new InputFilter[arr_inputFilter.length + 1];
                    System.arraycopy(arr_inputFilter, 0, arr_inputFilter1, 0, arr_inputFilter.length);
                    arr_inputFilter1[arr_inputFilter.length] = new InputFilter.LengthFilter(v);
                    arr_inputFilter = arr_inputFilter1;
                    break;
                }
                InputFilter inputFilter0 = arr_inputFilter[v1];
                if(inputFilter0 instanceof InputFilter.LengthFilter) {
                    if(((InputFilter.LengthFilter)inputFilter0).getMax() == v) {
                        break;
                    }
                    arr_inputFilter[v1] = new InputFilter.LengthFilter(v);
                    break;
                }
            }
        }
        textView0.setFilters(arr_inputFilter);
    }

    public static void setNumeric(TextView textView0, int v) {
        textView0.setKeyListener(DigitsKeyListener.getInstance((v & 3) != 0, (v & 5) != 0));
    }

    public static void setPassword(TextView textView0, boolean z) {
        if(z) {
            textView0.setTransformationMethod(PasswordTransformationMethod.getInstance());
            return;
        }
        if(textView0.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textView0.setTransformationMethod(null);
        }
    }

    public static void setPhoneNumber(TextView textView0, boolean z) {
        if(z) {
            textView0.setKeyListener(DialerKeyListener.getInstance());
            return;
        }
        if(textView0.getKeyListener() instanceof DialerKeyListener) {
            textView0.setKeyListener(null);
        }
    }

    public static void setShadowColor(TextView textView0, int v) {
        float f = textView0.getShadowDx();
        float f1 = textView0.getShadowDy();
        textView0.setShadowLayer(textView0.getShadowRadius(), f, f1, v);
    }

    public static void setShadowDx(TextView textView0, float f) {
        int v = textView0.getShadowColor();
        float f1 = textView0.getShadowDy();
        textView0.setShadowLayer(textView0.getShadowRadius(), f, f1, v);
    }

    public static void setShadowDy(TextView textView0, float f) {
        int v = textView0.getShadowColor();
        float f1 = textView0.getShadowDx();
        textView0.setShadowLayer(textView0.getShadowRadius(), f1, f, v);
    }

    public static void setShadowRadius(TextView textView0, float f) {
        int v = textView0.getShadowColor();
        textView0.setShadowLayer(f, textView0.getShadowDx(), textView0.getShadowDy(), v);
    }

    public static void setText(TextView textView0, CharSequence charSequence0) {
        CharSequence charSequence1 = textView0.getText();
        if(charSequence0 != charSequence1 && (charSequence0 != null || charSequence1.length() != 0)) {
            if(charSequence0 instanceof Spanned) {
                if(!charSequence0.equals(charSequence1)) {
                    textView0.setText(charSequence0);
                    return;
                }
                return;
            }
            int v = 1;
            if(charSequence1 != null) {
                v = 0;
            }
            boolean z = false;
            if((charSequence0 == null ? 1 : 0) != v) {
                z = true;
            }
            else if(charSequence0 != null) {
                z = true;
                int v2 = charSequence0.length();
                if(v2 == charSequence1.length()) {
                    for(int v1 = 0; v1 < v2; ++v1) {
                        if(charSequence0.charAt(v1) != charSequence1.charAt(v1)) {
                            textView0.setText(charSequence0);
                            return;
                        }
                    }
                    return;
                }
            }
            if(z) {
                textView0.setText(charSequence0);
            }
        }
    }

    public static void setTextSize(TextView textView0, float f) {
        textView0.setTextSize(0, f);
    }

    public static void setTextWatcher(TextView textView0, e e0, f f0, d d0, j j0) {
        c c0 = e0 != null || d0 != null || f0 != null || j0 != null ? new c(j0) : null;
        TextWatcher textWatcher0 = (TextWatcher)b.trackListener(textView0, c0, R0.c.textWatcher);
        if(textWatcher0 != null) {
            textView0.removeTextChangedListener(textWatcher0);
        }
        if(c0 != null) {
            textView0.addTextChangedListener(c0);
        }
    }
}

