package com.autonomy.aci.client.util;

import org.junit.Assert;
import org.junit.Test;

public class IdolEncodingTest {

    @Test
    public void testNormalizeForSearchText_specialCharacters() {
        Assert.assertEquals("a b c d e f g h i j k l m",
                IdolEncoding.normalizeForSearchText("a\\b,c{d}e(f)g:h&i\"j~k[l]m"));
    }

    @Test
    public void testNormalizeForSearchText_wildcardAndPlainText() {
        Assert.assertEquals("foo* bar", IdolEncoding.normalizeForSearchText("foo* bar"));
    }

    @Test
    public void testNormalizeForFieldText_specialCharacters() {
        Assert.assertEquals("%2C%7B%7D%28%29%3A%26%22%7E%5B%5D%25",
                IdolEncoding.normalizeForFieldText(",{}():&\"~[]%"));
    }

    @Test
    public void testNormalizeForFieldText_wildcardAndPlainText() {
        Assert.assertEquals("foo* bar", IdolEncoding.normalizeForFieldText("foo* bar"));
    }

    @Test
    public void testNormalizeVectorForFieldText_specialCharacters() {
        Assert.assertEquals("%7B%7D%28%29%3A%26%22%7E%5B%5D%25",
                IdolEncoding.normalizeVectorForFieldText("{}():&\"~[]%"));
    }

    @Test
    public void testNormalizeVectorForFieldText() {
        Assert.assertEquals("1.5,-2,3", IdolEncoding.normalizeVectorForFieldText("1.5,-2,3"));
    }

    @Test
    public void testEscapeOperator_simpleOperators() {
        Assert.assertEquals("cats and dogs or mice not birds",
                IdolEncoding.escapeOperator("cats AND dogs OR mice NOT birds"));
    }

    @Test
    public void testEscapeOperator_numberedOperators() {
        Assert.assertEquals("a near b dnear2 c", IdolEncoding.escapeOperator("a NEAR b DNEAR2 c"));
    }

    @Test
    public void testEscapeOperator_embeddedInWords() {
        Assert.assertEquals("ANDROID ORANGE", IdolEncoding.escapeOperator("ANDROID ORANGE"));
    }

    @Test
    public void testEscapeOperator_lowercaseInput() {
        Assert.assertEquals("and or near", IdolEncoding.escapeOperator("and or near"));
    }

}

