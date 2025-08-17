package ch.qos.logback.core.pattern.util;

import org.apache.commons.lang3.CharUtils;

/* loaded from: classes2.dex */
public class RegularEscapeUtil implements IEscapeUtil {
    public static String basicEscape(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt == '\\') {
                int i3 = i2 + 1;
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == 'n') {
                    cCharAt2 = '\n';
                } else if (cCharAt2 == 'r') {
                    cCharAt2 = CharUtils.f6829CR;
                } else if (cCharAt2 == 't') {
                    cCharAt2 = '\t';
                } else if (cCharAt2 == 'f') {
                    cCharAt2 = '\f';
                }
                char c = cCharAt2;
                i2 = i3;
                cCharAt = c;
            }
            sb.append(cCharAt);
            i = i2;
        }
        return sb.toString();
    }

    @Override // ch.qos.logback.core.pattern.util.IEscapeUtil
    public void escape(String str, StringBuffer stringBuffer, char c, int i) {
        char c2;
        if (str.indexOf(c) >= 0 || c == '\\') {
            stringBuffer.append(c);
            return;
        }
        if (c != '_') {
            if (c == 'n') {
                c2 = '\n';
            } else if (c == 'r') {
                c2 = CharUtils.f6829CR;
            } else {
                if (c != 't') {
                    throw new IllegalArgumentException("Illegal char '" + c + " at column " + i + ". Only \\\\, \\_" + formatEscapeCharsForListing(str) + ", \\t, \\n, \\r combinations are allowed as escape characters.");
                }
                c2 = '\t';
            }
            stringBuffer.append(c2);
        }
    }

    String formatEscapeCharsForListing(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(", \\").append(str.charAt(i));
        }
        return sb.toString();
    }
}
