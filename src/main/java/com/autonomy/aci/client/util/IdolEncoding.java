package com.autonomy.aci.client.util;

import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IdolEncoding {
    private static final Pattern SEARCH_TEXT_SPECIAL_CHARS = Pattern.compile("[\\\\,{}():&\"~\\[\\]]");

    /**
     * Remove most characters that have special meaning in search text (notably ignoring '*')
     */
    public static String normalizeForSearchText(final String searchText) {
        return SEARCH_TEXT_SPECIAL_CHARS.matcher(searchText).replaceAll(" ");
    }

    /**
     * Escape most characters that have special meaning in fieldtext (notably ignoring '*').
     */
    public static String normalizeForFieldText(final String searchText) {
        // we only urlencode % because otherwise the result may not be url-decodeable
        return StringUtils.replaceEach(searchText,
                new String[] { ",",   "{",   "}",   "(",   ")",   ":",   "&",   "\"",  "~",   "[",   "]",   "%" },
                new String[] { "%2C", "%7B", "%7D", "%28", "%29", "%3A", "%26", "%22", "%7E", "%5B", "%5D", "%25" });
    }

    /**
     * Escape a vector string for use in a VECTOR{} fieldtext specifier.
     *
     * @param vector Comma-separated vector values
     * @return Safe vector string
     */
    public static String normalizeVectorForFieldText(final String vector) {
        // we only urlencode % because otherwise the result may not be url-decodeable
        return StringUtils.replaceEach(vector,
                new String[] { "{",   "}",   "(",   ")",   ":",   "&",   "\"",  "~",   "[",   "]",   "%" },
                new String[] { "%7B", "%7D", "%28", "%29", "%3A", "%26", "%22", "%7E", "%5B", "%5D", "%25" });
    }

    /**
     * Lowercase Boolean Operators to "escape" them in contains predicate queries
     */
    public static String escapeOperator(final String searchText) {
        final String[] operatorList = {
                "OR",
                "AND",
                "NOT",
                "EOR",
                "XOR",
                "BEFORE",
                "AFTER",
                "WHEN",
                "NOTWHEN",
                "SOUNDEX",
                "SYNONYM"
        };

        // operators that can be followed by a Integer N e.g. NEAR1
        // Since NEAR is a substring of PNEAR, etc, replace it after others to avoid replacing NEAR in PNEAR etc
        final String[] operatorNList = {
                "PNEAR",
                "DNEAR",
                "WNEAR",
                "YNEAR",
                "XNEAR",
                "NEAR",
                "SENTENCE",
                "DSENTENCE",
                "PARAGRAPH",
                "DREFUZZY"
        };

        String normString = searchText;
        // Lowercase any operators such as AND, OR, NEARN
        for (String operator : operatorList) {
            // Ensure operator is found as a whole word with word boundaries.
            normString = normString.replaceAll("\\b" + operator + "\\b",  operator.toLowerCase());
        }

        // Deal with OPERATORN e.g. DNEAR2 -> dnear2 or DNEAR -> dnear
        for (final String operator : operatorNList) {
            Pattern regex = Pattern.compile("\\b" + operator + "([\\d]+)?" + "\\b");
            Matcher m = regex.matcher(normString);
            if (m.find()) {
                final String s = m.group();
                normString = normString.replaceAll(s,  s.toLowerCase());
            }
        }
        return normString;
    }

}
