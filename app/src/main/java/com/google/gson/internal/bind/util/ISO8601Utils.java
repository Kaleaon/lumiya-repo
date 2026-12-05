package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class ISO8601Utils {
    private static final String UTC_ID = "UTC";
    private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone(UTC_ID);

    private static boolean checkOffset(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static String format(Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z) {
        return format(date, z, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb = new StringBuilder((timeZone.getRawOffset() != 0 ? "+hh:mm".length() : "Z".length()) + "yyyy-MM-ddThh:mm:ss".length() + (z ? ".sss".length() : 0));
        padInt(sb, gregorianCalendar.get(1), "yyyy".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(2) + 1, "MM".length());
        sb.append('-');
        padInt(sb, gregorianCalendar.get(5), "dd".length());
        sb.append('T');
        padInt(sb, gregorianCalendar.get(11), "hh".length());
        sb.append(':');
        padInt(sb, gregorianCalendar.get(12), "mm".length());
        sb.append(':');
        padInt(sb, gregorianCalendar.get(13), "ss".length());
        if (z) {
            sb.append('.');
            padInt(sb, gregorianCalendar.get(14), "sss".length());
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset == 0) {
            sb.append('Z');
        } else {
            int iAbs = Math.abs((offset / 60000) / 60);
            int iAbs2 = Math.abs((offset / 60000) % 60);
            sb.append(offset >= 0 ? '+' : '-');
            padInt(sb, iAbs, "hh".length());
            sb.append(':');
            padInt(sb, iAbs2, "mm".length());
        }
        return sb.toString();
    }

    private static int indexOfNonDigit(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    private static void padInt(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:87:0x0265  */
    /* JADX WARN: Code duplicated, block: B:88:0x0268  */
    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        Exception exc;
        String str2;
        String message;
        char cCharAt;
        int i;
        int i2;
        int i3;
        int i4;
        TimeZone timeZone;
        int length;
        try {
            int index = parsePosition.getIndex();
            int i5 = index + 4;
            int i6 = parseInt(str, index, i5);
            int i7 = !checkOffset(str, i5, '-') ? i5 : i5 + 1;
            int i8 = i7 + 2;
            int i9 = parseInt(str, i7, i8);
            int i10 = !checkOffset(str, i8, '-') ? i8 : i8 + 1;
            int i11 = i10 + 2;
            int i12 = parseInt(str, i10, i11);
            boolean zCheckOffset = checkOffset(str, i11, 'T');
            if (!zCheckOffset && str.length() <= i11) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(i6, i9 - 1, i12);
                parsePosition.setIndex(i11);
                return gregorianCalendar.getTime();
            }
            if (zCheckOffset) {
                int i13 = i11 + 1;
                int i14 = i13 + 2;
                int i15 = parseInt(str, i13, i14);
                int i16 = !checkOffset(str, i14, ':') ? i14 : i14 + 1;
                i11 = i16 + 2;
                int i17 = parseInt(str, i16, i11);
                if (checkOffset(str, i11, ':')) {
                    i11++;
                }
                if (str.length() <= i11 || (cCharAt = str.charAt(i11)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i3 = i17;
                    i = i15;
                    i4 = 0;
                    i2 = 0;
                } else {
                    int i18 = i11 + 2;
                    int i19 = parseInt(str, i11, i18);
                    if (i19 > 59 && i19 < 63) {
                        i19 = 59;
                    }
                    if (checkOffset(str, i18, '.')) {
                        int i20 = i18 + 1;
                        int iIndexOfNonDigit = indexOfNonDigit(str, i20 + 1);
                        int iMin = Math.min(iIndexOfNonDigit, i20 + 3);
                        int i21 = parseInt(str, i20, iMin);
                        switch (iMin - i20) {
                            case 1:
                                i21 *= 100;
                                break;
                            case 2:
                                i21 *= 10;
                                break;
                        }
                        i = i15;
                        i2 = i19;
                        i11 = iIndexOfNonDigit;
                        i3 = i17;
                        i4 = i21;
                    } else {
                        i = i15;
                        i2 = i19;
                        i11 = i18;
                        i3 = i17;
                        i4 = 0;
                    }
                }
            } else {
                i4 = 0;
                i2 = 0;
                i3 = 0;
                i = 0;
            }
            if (str.length() <= i11) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 == 'Z') {
                timeZone = TIMEZONE_UTC;
                length = i11 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i11);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i11 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = TIMEZONE_UTC;
                } else {
                    String str3 = "GMT" + strSubstring;
                    timeZone = TimeZone.getTimeZone(str3);
                    String id = timeZone.getID();
                    if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, i6);
            gregorianCalendar2.set(2, i9 - 1);
            gregorianCalendar2.set(5, i12);
            gregorianCalendar2.set(11, i);
            gregorianCalendar2.set(12, i3);
            gregorianCalendar2.set(13, i2);
            gregorianCalendar2.set(14, i4);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (NumberFormatException e) {
            e = e;
            exc = e;
            if (str != null) {
                str2 = '\"' + str + "'";
            } else {
                str2 = null;
            }
            message = exc.getMessage();
            if (message != null || message.isEmpty()) {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(exc);
            throw parseException;
        } catch (IllegalArgumentException e2) {
            exc = e2;
            if (str != null) {
                str2 = '\"' + str + "'";
            } else {
                str2 = null;
            }
            message = exc.getMessage();
            if (message != null) {
                message = "(" + exc.getClass().getName() + ")";
            } else {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(exc);
            throw parseException2;
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
            exc = e;
            if (str != null) {
                str2 = '\"' + str + "'";
            } else {
                str2 = null;
            }
            message = exc.getMessage();
            if (message != null) {
                message = "(" + exc.getClass().getName() + ")";
            } else {
                message = "(" + exc.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException3.initCause(exc);
            throw parseException3;
        }
    }

    private static int parseInt(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4 = 0;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i >= i2) {
            i3 = i;
        } else {
            i3 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = -iDigit;
        }
        while (i3 < i2) {
            int i5 = i3 + 1;
            int iDigit2 = Character.digit(str.charAt(i3), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i4 = (i4 * 10) - iDigit2;
            i3 = i5;
        }
        return -i4;
    }
}
