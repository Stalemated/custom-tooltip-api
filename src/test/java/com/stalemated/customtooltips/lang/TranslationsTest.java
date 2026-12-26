package com.stalemated.customtooltips.lang;

import com.google.gson.JsonParser;
import com.stalemated.customtooltips.core.sorting.SortMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TranslationsTest {
    @ParameterizedTest
    @ValueSource(strings = {"es_es", "de_de"})
    void everyLanguageHasTheSameKeysAsEnglish(String language) throws Exception {
        assertEquals(keysOf("en_us"), keysOf(language));
    }

    @ParameterizedTest
    @EnumSource(SortMode.class)
    void everySortModeHasANameAndADescription(SortMode mode) throws Exception {
        assertTrue(keysOf("en_us").containsAll(Set.of(mode.translationKey(), mode.translationKey() + ".desc")));
    }

    private static Set<String> keysOf(String language) throws Exception {
        String file = "/assets/custom-tooltip-api/lang/" + language + ".json";
        try (Reader reader = new InputStreamReader(TranslationsTest.class.getResourceAsStream(file), StandardCharsets.UTF_8)) {
            return Set.copyOf(JsonParser.parseReader(reader).getAsJsonObject().keySet());
        }
    }
}
