package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import U7.a;
import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00060\bH&¢\u0006\u0004\b\n\u0010\u000BJ%\u0010\u000F\u001A\u00020\u00062\u0006\u0010\r\u001A\u00020\f2\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010R\u0016\u0010\u0014\u001A\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;", "", "", "checkString", "Lkotlin/Function1;", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "Lkotlin/L;", "onGrammarErrorFound", "Lkotlin/Function0;", "onComplete", "grammarCheckAsync", "(Ljava/lang/String;LU7/l;LU7/a;)V", "", "checkedAllGrammarErrors", "applyResultToView", "onGrammarCheckerClosed", "(ZLU7/a;)V", "", "getRequestCode", "()Ljava/lang/Integer;", "requestCode", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface GrammarChecker {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static Integer getRequestCode(GrammarChecker grammarChecker0) [...] // Inlined contents

        public static void onGrammarCheckerClosed(GrammarChecker grammarChecker0, boolean z, a a0) {
            A.checkNotNullParameter(a0, "applyResultToView");
            a0.invoke();
        }
    }

    Integer getRequestCode();

    void grammarCheckAsync(String arg1, l arg2, a arg3);

    void onGrammarCheckerClosed(boolean arg1, a arg2);
}

