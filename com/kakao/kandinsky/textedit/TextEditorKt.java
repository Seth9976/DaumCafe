package com.kakao.kandinsky.textedit;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.W0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.textedit.contract.FontData;
import com.kakao.kandinsky.textedit.contract.InputState;
import com.kakao.kandinsky.textedit.ui.ColorPanelKt;
import com.kakao.kandinsky.textedit.ui.EditState;
import com.kakao.kandinsky.textedit.ui.EditTabBarKt;
import com.kakao.kandinsky.textedit.ui.TextInputKt;
import com.kakao.kandinsky.textedit.ui.TextStyleAndFontPanelKt;
import com.kakao.kandinsky.utils.Logger;
import com.kakao.kdtracker.KDTracker;
import g0.e;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.t;
import kotlin.text.T;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000T\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001AQ\u0010\f\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001A\u00020\u00052\u0014\u0010\t\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\b0\nH\u0007\u00A2\u0006\u0004\b\f\u0010\r\u001A]\u0010\u0012\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000E\u001A\u00020\u00052\u0006\u0010\u0010\u001A\u00020\u000F2\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\b0\nH\u0007\u00A2\u0006\u0004\b\u0012\u0010\u0013\u001Au\u0010\u0018\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000F0\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u000F2\b\b\u0002\u0010\u0017\u001A\u00020\u00162\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\b0\nH\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019\u001A\u001B\u0010\u001C\u001A\u00020\u001B*\u00020\u00052\u0006\u0010\u001A\u001A\u00020\u000FH\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001D\u001A\u001F\u0010 \u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020\u001EH\u0002\u00A2\u0006\u0004\b \u0010!\u001A\u0017\u0010\"\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u0000H\u0002\u00A2\u0006\u0004\b\"\u0010#\u001A+\u0010%\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\u00002\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u0000H\u0002\u00A2\u0006\u0004\b%\u0010&\u001A\u0017\u0010\'\u001A\u00020\b2\u0006\u0010\u0001\u001A\u00020\u0000H\u0002\u00A2\u0006\u0004\b\'\u0010#\u00A8\u0006*\u00B2\u0006\u000E\u0010(\u001A\u00020\u000F8\n@\nX\u008A\u008E\u0002\u00B2\u0006\u000E\u0010\u001F\u001A\u00020\u001E8\n@\nX\u008A\u008E\u0002\u00B2\u0006\u000E\u0010)\u001A\u00020\u00058\n@\nX\u008A\u008E\u0002\u00B2\u0006\u000E\u0010\u001A\u001A\u00020\u000F8\n@\nX\u008A\u008E\u0002"}, d2 = {"", "feature", "", "Lcom/kakao/kandinsky/textedit/contract/FontData;", "fontList", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "input", "Lkotlin/Function1;", "Lkotlin/L;", "onChange", "Lkotlin/Function0;", "onClose", "TextDecorationEditor", "(Ljava/lang/String;Ljava/util/List;Lcom/kakao/kandinsky/core/kdphoto/TextData;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "inputTextData", "", "inputWaterMark", "Lkotlin/Function2;", "TextSignatureEditor", "(Ljava/lang/String;Ljava/util/List;Lcom/kakao/kandinsky/core/kdphoto/TextData;ZLU7/p;LU7/a;Landroidx/compose/runtime/o;I)V", "Lkotlin/Pair;", "singleLine", "Lcom/kakao/kandinsky/textedit/TextEditorOption;", "option", "TextEditor", "(Ljava/lang/String;Ljava/util/List;Lkotlin/Pair;ZLcom/kakao/kandinsky/textedit/TextEditorOption;LU7/p;LU7/a;Landroidx/compose/runtime/o;II)V", "waterMark", "Landroidx/compose/ui/text/k0;", "getTextStyle", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;ZLandroidx/compose/runtime/o;I)Landroidx/compose/ui/text/k0;", "Lcom/kakao/kandinsky/textedit/ui/EditState;", "editState", "stateTrackerClickEvent", "(Ljava/lang/String;Lcom/kakao/kandinsky/textedit/ui/EditState;)V", "watermarkClickEvent", "(Ljava/lang/String;)V", "type", "trackerClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "confirmTrackerClickEvent", "showKeyboard", "textData", "textedit_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class TextEditorKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[EditState.values().length];
            try {
                arr_v[EditState.FONT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EditState.TEXT_COLOR.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EditState.BACKGROUND_COLOR.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EditState.KEYBOARD.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final void TextDecorationEditor(String s, List list0, TextData textData0, l l0, a a0, o o0, int v) {
        A.checkNotNullParameter(s, "feature");
        A.checkNotNullParameter(list0, "fontList");
        A.checkNotNullParameter(textData0, "input");
        A.checkNotNullParameter(l0, "onChange");
        A.checkNotNullParameter(a0, "onClose");
        o o1 = ((s)o0).startRestartGroup(108505048);
        CompositionLocalKt.CompositionLocalProvider(OrientationKt.getLocalOrientation().provides(Orientation.Portrait), b.rememberComposableLambda(0x8F654B18, true, new p(s, list0, textData0, l0, a0) {
            final String $feature;
            final List $fontList;
            final TextData $input;
            final l $onChange;
            final a $onClose;

            {
                this.$feature = s;
                this.$fontList = list0;
                this.$input = textData0;
                this.$onChange = l0;
                this.$onClose = a0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                String s = this.$feature;
                List list0 = this.$fontList;
                Pair pair0 = t.to(this.$input, Boolean.FALSE);
                TextEditorOption textEditorOption0 = new TextEditorOption(0.0f, 0.0f, 0L, 0L, 0L, false, 0x3F, null);
                ((s)o0).startReplaceGroup(0xB2702A6F);
                boolean z = ((s)o0).changed(this.$onChange);
                l l0 = this.$onChange;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new p() {
                        final l $onChange;

                        {
                            this.$onChange = l0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((TextData)object0), ((Boolean)object1).booleanValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(TextData textData0, boolean z) {
                            A.checkNotNullParameter(textData0, "textData");
                            l l0 = this.$onChange;
                            if(T.isBlank(textData0.getText())) {
                                textData0 = null;
                            }
                            l0.invoke(textData0);
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                TextEditorKt.access$TextEditor(s, list0, pair0, false, textEditorOption0, ((p)object0), this.$onClose, ((s)o0), 0x6C40, 0);
            }
        }, o1, 54), o1, a1.$stable | 0x30);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, list0, textData0, l0, a0, v) {
                final int $$changed;
                final String $feature;
                final List $fontList;
                final TextData $input;
                final l $onChange;
                final a $onClose;

                {
                    this.$feature = s;
                    this.$fontList = list0;
                    this.$input = textData0;
                    this.$onChange = l0;
                    this.$onClose = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextEditorKt.TextDecorationEditor(this.$feature, this.$fontList, this.$input, this.$onChange, this.$onClose, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void TextEditor(String s, List list0, Pair pair0, boolean z, TextEditorOption textEditorOption0, p p0, a a0, o o0, int v, int v1) {
        InputState inputState3;
        Object object7;
        o o1 = ((s)o0).startRestartGroup(-1084700417);
        boolean z1 = (v1 & 8) == 0 ? z : true;
        TextEditorOption textEditorOption1 = (v1 & 16) == 0 ? textEditorOption0 : new TextEditorOption(0.0f, 0.0f, 0L, 0L, 0L, false, 0x3F, null);
        s s1 = (s)o1;
        s1.startReplaceGroup(0x91D4F2AA);
        Object object0 = s1.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
            s1.updateRememberedValue(object0);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x91D4F2E1);
        Object object1 = s1.rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(EditState.FONT, null, 2, null);
            s1.updateRememberedValue(object1);
        }
        s1.endReplaceGroup();
        EditState editState0 = TextEditorKt.TextEditor$lambda$1(((D0)object0)) ? EditState.KEYBOARD : TextEditorKt.TextEditor$lambda$4(((D0)object1));
        s1.startReplaceGroup(0x91D4F377);
        Object object2 = s1.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = new FocusRequester();
            s1.updateRememberedValue(object2);
        }
        s1.endReplaceGroup();
        Object object3 = s1.consume(CompositionLocalsKt.getLocalFocusManager());
        L l0 = L.INSTANCE;
        s1.startReplaceGroup(0x91D4F3E7);
        Object object4 = s1.rememberedValue();
        if(object4 == n0.getEmpty()) {
            object4 = new p(((FocusRequester)object2), null) {
                final FocusRequester $focusRequester;
                int label;

                {
                    this.$focusRequester = focusRequester0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.1.1(this.$focusRequester, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    this.$focusRequester.requestFocus();
                    return L.INSTANCE;
                }
            };
            s1.updateRememberedValue(object4);
        }
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(l0, ((p)object4), s1, 70);
        s1.startReplaceGroup(0x91D4F42A);
        int v2 = v & 0x380 ^ 0x180;
        boolean z2 = v2 > 0x100 && s1.changed(pair0) || (v & 0x180) == 0x100;
        Object object5 = s1.rememberedValue();
        if(z2 || object5 == n0.getEmpty()) {
            object5 = S1.mutableStateOf$default(pair0.getFirst(), null, 2, null);
            s1.updateRememberedValue(object5);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x91D4F46F);
        boolean z3 = v2 > 0x100 && s1.changed(pair0) || (v & 0x180) == 0x100;
        Object object6 = s1.rememberedValue();
        if(z3 || object6 == n0.getEmpty()) {
            object7 = S1.mutableStateOf$default(pair0.getSecond(), null, 2, null);
            s1.updateRememberedValue(object7);
        }
        else {
            object7 = object6;
        }
        s1.endReplaceGroup();
        TextData textData0 = TextEditorKt.TextEditor$lambda$9(((D0)object5));
        Boolean boolean0 = Boolean.valueOf(TextEditorKt.TextEditor$lambda$12(((D0)object7)));
        s1.startReplaceGroup(0x91D4F4D7);
        boolean z4 = (0x70000 & v ^ 0x30000) > 0x20000 && s1.changed(p0) || (v & 0x30000) == 0x20000;
        boolean z5 = s1.changed(((D0)object5));
        boolean z6 = s1.changed(((D0)object7));
        Object object8 = s1.rememberedValue();
        if((z4 | z5 | z6) != 0 || object8 == n0.getEmpty()) {
            object8 = new p(p0, ((D0)object5), ((D0)object7), null) {
                final p $onChange;
                final D0 $textData$delegate;
                final D0 $waterMark$delegate;
                int label;

                {
                    this.$onChange = p0;
                    this.$textData$delegate = d00;
                    this.$waterMark$delegate = d01;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.2.1(this.$onChange, this.$textData$delegate, this.$waterMark$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    TextData textData0 = TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate);
                    Boolean boolean0 = O7.a.boxBoolean(TextEditorKt.access$TextEditor$lambda$12(this.$waterMark$delegate));
                    this.$onChange.invoke(textData0, boolean0);
                    return L.INSTANCE;
                }
            };
            s1.updateRememberedValue(object8);
        }
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(textData0, boolean0, ((p)object8), s1, 0x200);
        e e0 = (e)s1.consume(CompositionLocalsKt.getLocalDensity());
        Float float0 = TextEditorKt.TextEditor$lambda$9(((D0)object5)).getFontSize();
        s1.startReplaceGroup(0x91D4F564);
        boolean z7 = s1.changed(e0);
        boolean z8 = s1.changed(((D0)object5));
        int v3 = ((v & 0xE000 ^ 0x6000) <= 0x4000 || !s1.changed(textEditorOption1)) && (v & 0x6000) != 0x4000 ? 0 : 1;
        Object object9 = s1.rememberedValue();
        if((z7 | z8 | v3) != 0 || object9 == n0.getEmpty()) {
            object9 = new p(e0, textEditorOption1, ((D0)object5), null) {
                final e $density;
                final TextEditorOption $option;
                final D0 $textData$delegate;
                int label;

                {
                    this.$density = e0;
                    this.$option = textEditorOption0;
                    this.$textData$delegate = d00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.3.1(this.$density, this.$option, this.$textData$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    TextData textData0 = TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate);
                    long v = this.$option.getFontSize-XSAIIZE();
                    float f = this.$density.toPx--R2X_6o(v);
                    long v1 = this.$option.getLineHeight-XSAIIZE();
                    float f1 = this.$density.toPx--R2X_6o(v1);
                    long v2 = this.$option.getPadding-MYxV2XQ();
                    TextData textData1 = TextData.copy-A15cKkk$default(textData0, null, 0L, 0.0f, 0L, 0.0f, 0L, this.$density.toSize-XkaWNTQ(v2), false, false, false, 0, null, f, f1, 0xFBF, null);
                    TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData1);
                    return L.INSTANCE;
                }
            };
            s1.updateRememberedValue(object9);
        }
        s1.endReplaceGroup();
        EffectsKt.LaunchedEffect(e0, textEditorOption1, float0, ((p)object9), s1, v >> 9 & 0x70 | 0x1000);
        androidx.compose.ui.t t0 = w.Companion;
        w w0 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), W0.INSTANCE.getColorScheme(s1, W0.$stable).getScrim-0d7_KjU(), null, 2, null);
        Arrangement arrangement0 = Arrangement.INSTANCE;
        androidx.compose.ui.d d0 = g.Companion;
        int v4 = W0.$stable;
        n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s1, 0);
        int v5 = k.getCurrentCompositeKeyHash(s1, 0);
        androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(s1, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        W0 w00 = W0.INSTANCE;
        a a1 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a1);
        }
        else {
            s1.useNode();
        }
        p p1 = z.e(f1, s1, n00, s1, f0);
        if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v5)) {
            z.w(v5, s1, v5, p1);
        }
        Updater.set-impl(s1, w1, f1.getSetModifier());
        w w2 = SizeKt.fillMaxWidth$default(G.weight$default(H.INSTANCE, t0, 1.0f, false, 2, null), 0.0f, 1, null);
        s1.startReplaceGroup(0x1C0FAA31);
        Object object10 = s1.rememberedValue();
        if(object10 == n0.getEmpty()) {
            object10 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
            s1.updateRememberedValue(object10);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x1C0FAA93);
        Object object11 = s1.rememberedValue();
        if(object11 == n0.getEmpty()) {
            object11 = new a(((FocusRequester)object2)) {
                final FocusRequester $focusRequester;

                {
                    this.$focusRequester = focusRequester0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$focusRequester.requestFocus();
                }
            };
            s1.updateRememberedValue(object11);
        }
        s1.endReplaceGroup();
        w w3 = ClickableKt.clickable-O2vRcR0$default(w2, ((androidx.compose.foundation.interaction.o)object10), null, false, null, null, ((a)object11), 28, null);
        n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
        int v6 = k.getCurrentCompositeKeyHash(s1, 0);
        androidx.compose.runtime.F f2 = s1.getCurrentCompositionLocalMap();
        w w4 = androidx.compose.ui.n.materializeModifier(s1, w3);
        a a2 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a2);
        }
        else {
            s1.useNode();
        }
        p p2 = z.e(f1, s1, n01, s1, f2);
        if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
            z.w(v6, s1, v6, p2);
        }
        Updater.set-impl(s1, w4, f1.getSetModifier());
        String s2 = TextEditorKt.TextEditor$lambda$9(((D0)object5)).getText();
        k0 k00 = TextEditorKt.getTextStyle(TextEditorKt.TextEditor$lambda$9(((D0)object5)), TextEditorKt.TextEditor$lambda$12(((D0)object7)), s1, 0);
        long v7 = TextEditorKt.TextEditor$lambda$12(((D0)object7)) ? b0.Companion.getTransparent-0d7_KjU() : TextEditorKt.TextEditor$lambda$9(((D0)object5)).getBackgroundWithAlpha-0d7_KjU();
        long v8 = TextEditorKt.TextEditor$lambda$9(((D0)object5)).getPadding-NH-jbRc();
        s1.startReplaceGroup(0x3A367564);
        boolean z9 = s1.changed(((D0)object5));
        Object object12 = s1.rememberedValue();
        if(z9 || object12 == n0.getEmpty()) {
            object12 = new l(((D0)object5)) {
                final D0 $textData$delegate;

                {
                    this.$textData$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((String)object0));
                    return L.INSTANCE;
                }

                public final void invoke(String s) {
                    A.checkNotNullParameter(s, "it");
                    TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), s, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FFE, null);
                    TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                }
            };
            s1.updateRememberedValue(object12);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x3A3675AC);
        boolean z10 = s1.changed(((D0)object5));
        Object object13 = s1.rememberedValue();
        if(z10 || object13 == n0.getEmpty()) {
            object13 = new l(((D0)object5)) {
                final D0 $textData$delegate;

                {
                    this.$textData$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke-uvyYCjk(((O.r)object0).unbox-impl());
                    return L.INSTANCE;
                }

                public final void invoke-uvyYCjk(long v) {
                    TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, v, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FDF, null);
                    TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                }
            };
            s1.updateRememberedValue(object13);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x3A3675FD);
        int v9 = 0x380000 & v ^ 0x180000;
        boolean z11 = v9 > 0x100000 && s1.changed(a0) || (v & 0x180000) == 0x100000;
        Object object14 = s1.rememberedValue();
        if(z11 || object14 == n0.getEmpty()) {
            object14 = new a(a0) {
                final a $onClose;

                {
                    this.$onClose = a0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$onClose.invoke();
                }
            };
            s1.updateRememberedValue(object14);
        }
        s1.endReplaceGroup();
        s1.startReplaceGroup(0x3A367677);
        Object object15 = s1.rememberedValue();
        if(object15 == n0.getEmpty()) {
            object15 = new l(((D0)object0)) {
                final D0 $showKeyboard$delegate;

                {
                    this.$showKeyboard$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Boolean)object0).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z) {
                    Logger.INSTANCE.log("keyboard visible change " + z);
                    TextEditorKt.access$TextEditor$lambda$2(this.$showKeyboard$delegate, z);
                }
            };
            s1.updateRememberedValue(object15);
        }
        s1.endReplaceGroup();
        TextInputKt.TextInput-ca1Bfew(s2, k00, v7, v8, z1, ((l)object12), ((l)object13), ((a)object14), ((FocusRequester)object2), ((m)object3), ((l)object15), s1, v << 3 & 0xE000 | 0x46000000, 6);
        s1.endNode();
        w w5 = BackgroundKt.background-bw27NRU$default(ClickableKt.clickable-XHw0xAI$default(t0, false, null, null, com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4.INSTANCE, 6, null), w00.getColorScheme(s1, v4).getBackground-0d7_KjU(), null, 2, null);
        n0 n02 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s1, 0);
        int v10 = k.getCurrentCompositeKeyHash(s1, 0);
        androidx.compose.runtime.F f3 = s1.getCurrentCompositionLocalMap();
        w w6 = androidx.compose.ui.n.materializeModifier(s1, w5);
        a a3 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a3);
        }
        else {
            s1.useNode();
        }
        p p3 = z.e(f1, s1, n02, s1, f3);
        if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v10)) {
            z.w(v10, s1, v10, p3);
        }
        Updater.set-impl(s1, w6, f1.getSetModifier());
        boolean z12 = textEditorOption1.getEnableWaterMark();
        boolean z13 = TextEditorKt.TextEditor$lambda$12(((D0)object7));
        a a4 = FunctionStateKt.skippableLambda(new a(s, ((m)object3), ((FocusRequester)object2)) {
            final String $feature;
            final m $focusManager;
            final FocusRequester $focusRequester;

            {
                this.$feature = s;
                this.$focusManager = m0;
                this.$focusRequester = focusRequester0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                TextEditorKt.access$stateTrackerClickEvent(this.$feature, EditState.KEYBOARD);
                m.clearFocus$default(this.$focusManager, false, 1, null);
                this.$focusRequester.requestFocus();
            }
        }, s1, 0);
        l l1 = FunctionStateKt.skippableLambda(new l(s, ((m)object3), ((D0)object7), ((D0)object1)) {
            final D0 $editState$delegate;
            final String $feature;
            final m $focusManager;
            final D0 $waterMark$delegate;

            {
                this.$feature = s;
                this.$focusManager = m0;
                this.$waterMark$delegate = d00;
                this.$editState$delegate = d01;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((EditState)object0));
                return L.INSTANCE;
            }

            public final void invoke(EditState editState0) {
                A.checkNotNullParameter(editState0, "it");
                TextEditorKt.access$stateTrackerClickEvent(this.$feature, editState0);
                m.clearFocus$default(this.$focusManager, false, 1, null);
                TextEditorKt.access$TextEditor$lambda$13(this.$waterMark$delegate, false);
                TextEditorKt.access$TextEditor$lambda$5(this.$editState$delegate, editState0);
            }
        }, s1, 0);
        s1.startReplaceGroup(0x3A367A6B);
        boolean z14 = s1.changed(((D0)object7));
        int v11 = v & 14 ^ 6;
        boolean z15 = v11 > 4 && s1.changed(s) || (v & 6) == 4;
        Object object16 = s1.rememberedValue();
        if((z14 | z15) != 0 || object16 == n0.getEmpty()) {
            object16 = new l(s, ((FocusRequester)object2), ((D0)object7)) {
                final String $feature;
                final FocusRequester $focusRequester;
                final D0 $waterMark$delegate;

                {
                    this.$feature = s;
                    this.$focusRequester = focusRequester0;
                    this.$waterMark$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Boolean)object0).booleanValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z) {
                    TextEditorKt.access$TextEditor$lambda$13(this.$waterMark$delegate, z);
                    TextEditorKt.access$watermarkClickEvent(this.$feature);
                    if(z) {
                        this.$focusRequester.requestFocus();
                    }
                }
            };
            s1.updateRememberedValue(object16);
        }
        s1.endReplaceGroup();
        l l2 = FunctionStateKt.skippableLambda(((l)object16), s1, 0);
        s1.startReplaceGroup(976649069);
        D0 d00 = (D0)object5;
        boolean z16 = s1.changed(d00);
        boolean z17 = v11 > 4 && s1.changed(s) || (v & 6) == 4;
        int v12 = (v9 <= 0x100000 || !s1.changed(a0)) && (v & 0x180000) != 0x100000 ? 0 : 1;
        Object object17 = s1.rememberedValue();
        if((z16 | z17 | v12) != 0 || object17 == n0.getEmpty()) {
            object17 = new a(s, a0, d00) {
                final String $feature;
                final a $onClose;
                final D0 $textData$delegate;

                {
                    this.$feature = s;
                    this.$onClose = a0;
                    this.$textData$delegate = d00;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextData textData0 = TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate);
                    if(T.isBlank(textData0.getText())) {
                        textData0 = null;
                    }
                    if(textData0 != null) {
                        TextEditorKt.access$confirmTrackerClickEvent(this.$feature);
                    }
                    this.$onClose.invoke();
                }
            };
            s1.updateRememberedValue(object17);
        }
        s1.endReplaceGroup();
        EditTabBarKt.EditTabBar(editState0, z12, z13, a4, l1, l2, FunctionStateKt.skippableLambda(((a)object17), s1, 0), s1, 0);
        n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v13 = k.getCurrentCompositeKeyHash(s1, 0);
        androidx.compose.runtime.F f4 = s1.getCurrentCompositionLocalMap();
        w w7 = androidx.compose.ui.n.materializeModifier(s1, t0);
        a a5 = f1.getConstructor();
        if(s1.getApplier() == null) {
            k.invalidApplier();
        }
        s1.startReusableNode();
        if(s1.getInserting()) {
            s1.createNode(a5);
        }
        else {
            s1.useNode();
        }
        p p4 = z.e(f1, s1, n03, s1, f4);
        if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v13)) {
            z.w(v13, s1, v13, p4);
        }
        Updater.set-impl(s1, w7, f1.getSetModifier());
        boolean z18 = true;
        switch(WhenMappings.$EnumSwitchMapping$0[editState0.ordinal()]) {
            case 1: {
                s1.startReplaceGroup(-295986080);
                Boolean boolean1 = Boolean.valueOf(TextEditorKt.TextEditor$lambda$9(d00).getBold());
                s1.startReplaceGroup(0xEE5B9CB4);
                boolean z19 = v11 > 4 && s1.changed(s) || (v & 6) == 4;
                boolean z20 = s1.changed(d00);
                Object object18 = s1.rememberedValue();
                if((z19 | z20) != 0 || object18 == n0.getEmpty()) {
                    object18 = new l(s, d00) {
                        final String $feature;
                        final D0 $textData$delegate;

                        {
                            this.$feature = s;
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Boolean)object0).booleanValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            TextEditorKt.trackerClickEvent$default(this.$feature, "bold", null, 4, null);
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, z, false, false, 0, null, 0.0f, 0.0f, 0x3F7F, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object18);
                }
                s1.endReplaceGroup();
                InputState inputState0 = new InputState(boolean1, ((l)object18));
                Boolean boolean2 = Boolean.valueOf(TextEditorKt.TextEditor$lambda$9(d00).getItalic());
                s1.startReplaceGroup(0xEE5B9DAE);
                boolean z21 = v11 > 4 && s1.changed(s) || (v & 6) == 4;
                boolean z22 = s1.changed(d00);
                Object object19 = s1.rememberedValue();
                if((z21 | z22) != 0 || object19 == n0.getEmpty()) {
                    object19 = new l(s, d00) {
                        final String $feature;
                        final D0 $textData$delegate;

                        {
                            this.$feature = s;
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Boolean)object0).booleanValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            TextEditorKt.trackerClickEvent$default(this.$feature, "italic", null, 4, null);
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, z, false, 0, null, 0.0f, 0.0f, 0x3EFF, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object19);
                }
                s1.endReplaceGroup();
                InputState inputState1 = new InputState(boolean2, ((l)object19));
                Boolean boolean3 = Boolean.valueOf(TextEditorKt.TextEditor$lambda$9(d00).getUnderLine());
                s1.startReplaceGroup(0xEE5B9EB2);
                boolean z23 = v11 > 4 && s1.changed(s) || (v & 6) == 4;
                boolean z24 = s1.changed(d00);
                Object object20 = s1.rememberedValue();
                if((z23 | z24) != 0 || object20 == n0.getEmpty()) {
                    object20 = new l(s, d00) {
                        final String $feature;
                        final D0 $textData$delegate;

                        {
                            this.$feature = s;
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Boolean)object0).booleanValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            TextEditorKt.trackerClickEvent$default(this.$feature, "underline", null, 4, null);
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, z, 0, null, 0.0f, 0.0f, 0x3DFF, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object20);
                }
                s1.endReplaceGroup();
                InputState inputState2 = new InputState(boolean3, ((l)object20));
                s1.startReplaceGroup(0xEE5B9F99);
                if(z1) {
                    inputState3 = null;
                }
                else {
                    x x0 = x.box-impl(TextEditorKt.TextEditor$lambda$9(d00).getAlign-e0LSkKk());
                    s1.startReplaceGroup(0xEE5B9FCE);
                    if((v11 <= 4 || !s1.changed(s)) && (v & 6) != 4) {
                        z18 = false;
                    }
                    boolean z25 = s1.changed(d00);
                    Object object21 = s1.rememberedValue();
                    if((z25 | z18) != 0 || object21 == n0.getEmpty()) {
                        object21 = new l(s, d00) {
                            final String $feature;
                            final D0 $textData$delegate;

                            {
                                this.$feature = s;
                                this.$textData$delegate = d00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke-aXe7zB0(((x)object0).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-aXe7zB0(int v) {
                                String s = x.toString-impl(v).toLowerCase(Locale.ROOT);
                                A.checkNotNullExpressionValue(s, "toLowerCase(...)");
                                TextEditorKt.access$trackerClickEvent(this.$feature, "align", s);
                                TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, v, null, 0.0f, 0.0f, 0x3BFF, null);
                                TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                            }
                        };
                        s1.updateRememberedValue(object21);
                    }
                    s1.endReplaceGroup();
                    inputState3 = new InputState(x0, ((l)object21));
                }
                s1.endReplaceGroup();
                TextStyleAndFontPanelKt.TextStyleAndFontPanel(inputState0, inputState1, inputState2, inputState3, new InputState(TextEditorKt.TextEditor$lambda$9(d00).getFont(), new l(list0, s, d00) {
                    final String $feature;
                    final List $fontList;
                    final D0 $textData$delegate;

                    {
                        this.$fontList = list0;
                        this.$feature = s;
                        this.$textData$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Integer)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Integer integer0) {
                        String s1;
                        Object object0 = null;
                        for(Object object1: this.$fontList) {
                            if(A.areEqual(((FontData)object1).getResource(), integer0)) {
                                object0 = object1;
                                break;
                            }
                        }
                        String s = this.$feature;
                        if(((FontData)object0) == null) {
                            s1 = "기본서체";
                        }
                        else {
                            s1 = ((FontData)object0).getAlias();
                            if(s1 == null) {
                                s1 = "기본서체";
                            }
                        }
                        TextEditorKt.access$trackerClickEvent(s, "fontstyle", s1);
                        TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, 0, integer0, 0.0f, 0.0f, 0x37FF, null);
                        TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                    }
                }), list0, s1, 0x40000, 0);
                s1.endReplaceGroup();
                break;
            }
            case 2: {
                s1.startReplaceGroup(0xEE5B8106);
                Float float1 = TextEditorKt.TextEditor$lambda$9(d00).getAlpha();
                s1.startReplaceGroup(-295984305);
                boolean z26 = s1.changed(d00);
                Object object22 = s1.rememberedValue();
                if(z26 || object22 == n0.getEmpty()) {
                    object22 = new l(d00) {
                        final D0 $textData$delegate;

                        {
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Number)object0).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(float f) {
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, f, 0L, 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FFB, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object22);
                }
                s1.endReplaceGroup();
                InputState inputState4 = new InputState(float1, ((l)object22));
                b0 b00 = b0.box-impl(TextEditorKt.TextEditor$lambda$9(d00).getColor-0d7_KjU());
                s1.startReplaceGroup(0xEE5BA3B0);
                boolean z27 = s1.changed(d00);
                Object object23 = s1.rememberedValue();
                if(z27 || object23 == n0.getEmpty()) {
                    object23 = new l(d00) {
                        final D0 $textData$delegate;

                        {
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-8_81llA(((b0)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-8_81llA(long v) {
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, v, 0.0f, 0L, 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FFD, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object23);
                }
                s1.endReplaceGroup();
                InputState inputState5 = new InputState(b00, ((l)object23));
                s1.startReplaceGroup(0xEE5BA3F3);
                if((v11 <= 4 || !s1.changed(s)) && (v & 6) != 4) {
                    z18 = false;
                }
                Object object24 = s1.rememberedValue();
                if(z18 || object24 == n0.getEmpty()) {
                    object24 = new a(s) {
                        final String $feature;

                        {
                            this.$feature = s;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            TextEditorKt.trackerClickEvent$default(this.$feature, "fontcolor-degree", null, 4, null);
                        }
                    };
                    s1.updateRememberedValue(object24);
                }
                s1.endReplaceGroup();
                Triple triple0 = new Triple(inputState4, inputState5, ((a)object24));
                Object object25 = triple0.component1();
                Object object26 = triple0.component2();
                a a6 = (a)triple0.component3();
                float f5 = textEditorOption1.getTextAlpha();
                s1.startReplaceGroup(-295983830);
                boolean z28 = s1.changed(a6);
                Object object27 = s1.rememberedValue();
                if(z28 || object27 == n0.getEmpty()) {
                    object27 = new p(a6) {
                        final a $onDragStopped;

                        {
                            this.$onDragStopped = a0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((V)object0), ((Number)object1).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(V v0, float f) {
                            A.checkNotNullParameter(v0, "$this$ColorPanel");
                            this.$onDragStopped.invoke();
                        }
                    };
                    s1.updateRememberedValue(object27);
                }
                s1.endReplaceGroup();
                ColorPanelKt.ColorPanel(((InputState)object25), ((InputState)object26), f5, ((p)object27), s1, 0);
                s1.endReplaceGroup();
                break;
            }
            case 3: {
                s1.startReplaceGroup(0xEE5B8106);
                Float float2 = TextEditorKt.TextEditor$lambda$9(d00).getBackgroundAlpha();
                s1.startReplaceGroup(0xEE5BA632);
                boolean z29 = s1.changed(d00);
                Object object28 = s1.rememberedValue();
                if(z29 || object28 == n0.getEmpty()) {
                    object28 = new l(d00) {
                        final D0 $textData$delegate;

                        {
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((Number)object0).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(float f) {
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, 0L, f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FEF, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object28);
                }
                s1.endReplaceGroup();
                InputState inputState6 = new InputState(float2, ((l)object28));
                b0 b01 = b0.box-impl(TextEditorKt.TextEditor$lambda$9(d00).getBackground-0d7_KjU());
                s1.startReplaceGroup(0xEE5BA6A2);
                boolean z30 = s1.changed(d00);
                Object object29 = s1.rememberedValue();
                if(z30 || object29 == n0.getEmpty()) {
                    object29 = new l(d00) {
                        final D0 $textData$delegate;

                        {
                            this.$textData$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke-8_81llA(((b0)object0).unbox-impl());
                            return L.INSTANCE;
                        }

                        public final void invoke-8_81llA(long v) {
                            TextData textData0 = TextData.copy-A15cKkk$default(TextEditorKt.access$TextEditor$lambda$9(this.$textData$delegate), null, 0L, 0.0f, v, 0.0f, 0L, 0L, false, false, false, 0, null, 0.0f, 0.0f, 0x3FF7, null);
                            TextEditorKt.access$TextEditor$lambda$10(this.$textData$delegate, textData0);
                        }
                    };
                    s1.updateRememberedValue(object29);
                }
                s1.endReplaceGroup();
                InputState inputState7 = new InputState(b01, ((l)object29));
                s1.startReplaceGroup(0xEE5BA6EB);
                if((v11 <= 4 || !s1.changed(s)) && (v & 6) != 4) {
                    z18 = false;
                }
                Object object30 = s1.rememberedValue();
                if(z18 || object30 == n0.getEmpty()) {
                    object30 = new a(s) {
                        final String $feature;

                        {
                            this.$feature = s;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            TextEditorKt.trackerClickEvent$default(this.$feature, "backgroundcolor-degree", null, 4, null);
                        }
                    };
                    s1.updateRememberedValue(object30);
                }
                s1.endReplaceGroup();
                Triple triple1 = new Triple(inputState6, inputState7, ((a)object30));
                Object object31 = triple1.component1();
                Object object32 = triple1.component2();
                a a7 = (a)triple1.component3();
                float f6 = textEditorOption1.getBackgroundAlpha();
                s1.startReplaceGroup(-295983058);
                boolean z31 = s1.changed(a7);
                Object object33 = s1.rememberedValue();
                if(z31 || object33 == n0.getEmpty()) {
                    object33 = new p(a7) {
                        final a $onDragStopped;

                        {
                            this.$onDragStopped = a0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((V)object0), ((Number)object1).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(V v0, float f) {
                            A.checkNotNullParameter(v0, "$this$ColorPanel");
                            this.$onDragStopped.invoke();
                        }
                    };
                    s1.updateRememberedValue(object33);
                }
                s1.endReplaceGroup();
                ColorPanelKt.ColorPanel(((InputState)object31), ((InputState)object32), f6, ((p)object33), s1, 0);
                s1.endReplaceGroup();
                break;
            }
            default: {
                s1.startReplaceGroup(0xEE5BA88F);
                i1.Spacer(WindowInsetsPadding_androidKt.imePadding(t0), s1, 0);
                s1.endReplaceGroup();
            }
        }
        s1.endNode();
        s1.endNode();
        s1.endNode();
        u1 u10 = s1.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, list0, pair0, z1, textEditorOption1, p0, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final String $feature;
                final List $fontList;
                final Pair $input;
                final p $onChange;
                final a $onClose;
                final TextEditorOption $option;
                final boolean $singleLine;

                {
                    this.$feature = s;
                    this.$fontList = list0;
                    this.$input = pair0;
                    this.$singleLine = z;
                    this.$option = textEditorOption0;
                    this.$onChange = p0;
                    this.$onClose = a0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextEditorKt.access$TextEditor(this.$feature, this.$fontList, this.$input, this.$singleLine, this.$option, this.$onChange, this.$onClose, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4 extends Lambda implements a {
            public static final com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4 INSTANCE;

            static {
                com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4.INSTANCE = new com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4();
            }

            public com.kakao.kandinsky.textedit.TextEditorKt.TextEditor.4.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    private static final boolean TextEditor$lambda$1(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    private static final void TextEditor$lambda$10(D0 d00, TextData textData0) {
        d00.setValue(textData0);
    }

    private static final boolean TextEditor$lambda$12(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    private static final void TextEditor$lambda$13(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    private static final void TextEditor$lambda$2(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    private static final EditState TextEditor$lambda$4(D0 d00) {
        return (EditState)d00.getValue();
    }

    private static final void TextEditor$lambda$5(D0 d00, EditState editState0) {
        d00.setValue(editState0);
    }

    private static final TextData TextEditor$lambda$9(D0 d00) {
        return (TextData)d00.getValue();
    }

    public static final void TextSignatureEditor(String s, List list0, TextData textData0, boolean z, p p0, a a0, o o0, int v) {
        A.checkNotNullParameter(s, "feature");
        A.checkNotNullParameter(list0, "fontList");
        A.checkNotNullParameter(textData0, "inputTextData");
        A.checkNotNullParameter(p0, "onChange");
        A.checkNotNullParameter(a0, "onClose");
        o o1 = ((s)o0).startRestartGroup(-2041343091);
        CompositionLocalKt.CompositionLocalProvider(OrientationKt.getLocalOrientation().provides(Orientation.Portrait), b.rememberComposableLambda(0xE0A3C84D, true, new p(s, list0, textData0, z, p0, a0) {
            final String $feature;
            final List $fontList;
            final TextData $inputTextData;
            final boolean $inputWaterMark;
            final p $onChange;
            final a $onClose;

            {
                this.$feature = s;
                this.$fontList = list0;
                this.$inputTextData = textData0;
                this.$inputWaterMark = z;
                this.$onChange = p0;
                this.$onClose = a0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 11) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(this.$inputTextData, Boolean.valueOf(this.$inputWaterMark));
                TextEditorOption textEditorOption0 = new TextEditorOption(0.0f, 20.0f, 0L, 0L, g0.k.DpSize-YgX7TsA(14.0f, 10.0f), true, 13, null);
                TextEditorKt.access$TextEditor(this.$feature, this.$fontList, pair0, false, textEditorOption0, this.$onChange, this.$onClose, o0, 0x40, 8);
            }
        }, o1, 54), o1, a1.$stable | 0x30);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, list0, textData0, z, p0, a0, v) {
                final int $$changed;
                final String $feature;
                final List $fontList;
                final TextData $inputTextData;
                final boolean $inputWaterMark;
                final p $onChange;
                final a $onClose;

                {
                    this.$feature = s;
                    this.$fontList = list0;
                    this.$inputTextData = textData0;
                    this.$inputWaterMark = z;
                    this.$onChange = p0;
                    this.$onClose = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextEditorKt.TextSignatureEditor(this.$feature, this.$fontList, this.$inputTextData, this.$inputWaterMark, this.$onChange, this.$onClose, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$TextEditor(String s, List list0, Pair pair0, boolean z, TextEditorOption textEditorOption0, p p0, a a0, o o0, int v, int v1) {
        TextEditorKt.TextEditor(s, list0, pair0, z, textEditorOption0, p0, a0, o0, v, v1);
    }

    public static final void access$TextEditor$lambda$10(D0 d00, TextData textData0) {
        TextEditorKt.TextEditor$lambda$10(d00, textData0);
    }

    public static final boolean access$TextEditor$lambda$12(D0 d00) {
        return TextEditorKt.TextEditor$lambda$12(d00);
    }

    public static final void access$TextEditor$lambda$13(D0 d00, boolean z) {
        TextEditorKt.TextEditor$lambda$13(d00, z);
    }

    public static final void access$TextEditor$lambda$2(D0 d00, boolean z) {
        TextEditorKt.TextEditor$lambda$2(d00, z);
    }

    public static final void access$TextEditor$lambda$5(D0 d00, EditState editState0) {
        TextEditorKt.TextEditor$lambda$5(d00, editState0);
    }

    public static final TextData access$TextEditor$lambda$9(D0 d00) {
        return TextEditorKt.TextEditor$lambda$9(d00);
    }

    public static final void access$confirmTrackerClickEvent(String s) {
        TextEditorKt.confirmTrackerClickEvent(s);
    }

    public static final void access$stateTrackerClickEvent(String s, EditState editState0) {
        TextEditorKt.stateTrackerClickEvent(s, editState0);
    }

    public static final void access$trackerClickEvent(String s, String s1, String s2) {
        TextEditorKt.trackerClickEvent(s, s1, s2);
    }

    public static final void access$watermarkClickEvent(String s) {
        TextEditorKt.watermarkClickEvent(s);
    }

    private static final void confirmTrackerClickEvent(String s) {
        Pair pair0 = A.areEqual(s, "text-tab") ? t.to(null, "inserttextapply") : t.to("text-tab", "insertsignapply");
        KDTracker.clickEvent$default(KDTracker.INSTANCE, s, ((String)pair0.getFirst()), ((String)pair0.getSecond()), null, 8, null);
    }

    private static final k0 getTextStyle(TextData textData0, boolean z, o o0, int v) {
        k0 k01;
        ((s)o0).startReplaceGroup(0xB6F64D70);
        if(z) {
            ((s)o0).startReplaceGroup(-80737300);
            k0 k00 = textData0.getTextStyle(((s)o0), v & 14);
            androidx.compose.ui.text.font.T t0 = androidx.compose.ui.text.font.T.Companion.getNormal();
            int v1 = androidx.compose.ui.text.font.H.Companion.getNormal-_-LCdwA();
            androidx.compose.ui.text.style.z z1 = androidx.compose.ui.text.style.z.Companion.getNone();
            int v2 = x.Companion.getCenter-e0LSkKk();
            k01 = k0.copy-p1EtxEg$default(k00, e0.Color(0xFF999999L), 0L, t0, androidx.compose.ui.text.font.H.box-impl(v1), null, null, null, 0L, null, null, null, 0L, z1, null, null, v2, 0, 0L, null, null, null, 0, 0, null, 0xFF6FD2, null);
        }
        else {
            ((s)o0).startReplaceGroup(0xFB300CEB);
            k01 = textData0.getTextStyle(((s)o0), v & 14);
        }
        ((s)o0).endReplaceGroup();
        ((s)o0).endReplaceGroup();
        return k01;
    }

    private static final void stateTrackerClickEvent(String s, EditState editState0) {
        String s1;
        switch(WhenMappings.$EnumSwitchMapping$0[editState0.ordinal()]) {
            case 1: {
                s1 = "fontstyle";
                break;
            }
            case 2: {
                s1 = "fontcolor";
                break;
            }
            case 3: {
                s1 = "backgroundcolor";
                break;
            }
            case 4: {
                s1 = A.areEqual(s, "text-tab") ? "inputtext" : "addtext";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        TextEditorKt.trackerClickEvent$default(s, s1, null, 4, null);
    }

    private static final void trackerClickEvent(String s, String s1, String s2) {
        Triple triple0 = A.areEqual(s, "text-tab") ? new Triple(s1, s2, null) : new Triple("text-tab", s1, s2);
        KDTracker.INSTANCE.clickEvent(s, ((String)triple0.getFirst()), ((String)triple0.getSecond()), ((String)triple0.getThird()));
    }

    public static void trackerClickEvent$default(String s, String s1, String s2, int v, Object object0) {
        if((v & 4) != 0) {
            s2 = null;
        }
        TextEditorKt.trackerClickEvent(s, s1, s2);
    }

    private static final void watermarkClickEvent(String s) {
        TextEditorKt.trackerClickEvent$default(s, "watermark", null, 4, null);
    }
}

