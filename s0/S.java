package s0;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

public abstract class s {
    public static final Object a;

    static {
        s.a = new Object();
    }

    public static void persistLocales(Context context0, String s) {
        XmlSerializer xmlSerializer0;
        FileOutputStream fileOutputStream0;
        Object object0 = s.a;
        __monitor_enter(object0);
        try {
            if(s.equals("")) {
                context0.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                goto label_4;
            }
            fileOutputStream0 = context0.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_4:
        __monitor_exit(object0);
        return;
        try {
            try {
                fileOutputStream0 = context0.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                goto label_11;
            }
            catch(FileNotFoundException unused_ex) {
            }
            Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return;
        try {
        label_11:
            xmlSerializer0 = Xml.newSerializer();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
            try {
                xmlSerializer0.setOutput(fileOutputStream0, null);
                xmlSerializer0.startDocument("UTF-8", Boolean.TRUE);
                xmlSerializer0.startTag(null, "locales");
                xmlSerializer0.attribute(null, "application_locales", s);
                xmlSerializer0.endTag(null, "locales");
                xmlSerializer0.endDocument();
                goto label_28;
            }
            catch(Exception exception0) {
            }
            Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", exception0);
            if(fileOutputStream0 != null) {
                goto label_22;
            }
            goto label_34;
        }
        catch(Throwable throwable1) {
            goto label_25;
        }
        try {
        label_22:
            fileOutputStream0.close();
            goto label_34;
        }
        catch(IOException unused_ex) {
            goto label_34;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_25:
        if(fileOutputStream0 != null) {
            try {
                try {
                    fileOutputStream0.close();
                }
                catch(IOException unused_ex) {
                }
                throw throwable1;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        }
        throw throwable1;
    label_28:
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
                goto label_34;
            }
            catch(IOException unused_ex) {
                goto label_34;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(object0);
            throw throwable0;
        }
    label_34:
        __monitor_exit(object0);
    }

    public static String readLocales(Context context0) {
        FileInputStream fileInputStream0;
        String s;
        Object object0 = s.a;
        __monitor_enter(object0);
        try {
            s = "";
            try {
                fileInputStream0 = context0.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                goto label_7;
            }
            catch(FileNotFoundException unused_ex) {
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return "";
        try {
        label_7:
            XmlPullParser xmlPullParser0 = Xml.newPullParser();
            xmlPullParser0.setInput(fileInputStream0, "UTF-8");
            int v = xmlPullParser0.getDepth();
            while(true) {
                int v1 = xmlPullParser0.next();
                if(v1 == 1 || v1 == 3 && xmlPullParser0.getDepth() <= v) {
                    break;
                }
                if(v1 != 3 && v1 != 4 && xmlPullParser0.getName().equals("locales")) {
                    s = xmlPullParser0.getAttributeValue(null, "application_locales");
                    break;
                }
            }
            if(fileInputStream0 != null) {
                goto label_26;
            }
            goto label_27;
        }
        catch(XmlPullParserException | IOException unused_ex) {
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
            try {
                goto label_23;
            }
            catch(XmlPullParserException | IOException unused_ex) {
            }
        label_20:
            Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            if(fileInputStream0 != null) {
                goto label_26;
            }
            goto label_27;
        }
        catch(Throwable throwable1) {
            goto label_23;
        }
        goto label_26;
    label_23:
        if(fileInputStream0 == null) {
            throw throwable1;
        }
        else {
            try {
                try {
                    fileInputStream0.close();
                }
                catch(IOException unused_ex) {
                }
                throw throwable1;
                try {
                label_26:
                    fileInputStream0.close();
                }
                catch(IOException unused_ex) {
                }
            label_27:
                if(s.isEmpty()) {
                    context0.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                }
                goto label_33;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(object0);
        throw throwable0;
    label_33:
        __monitor_exit(object0);
        return s;
    }
}

