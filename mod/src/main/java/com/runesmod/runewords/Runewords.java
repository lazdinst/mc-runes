package com.runesmod.runewords;

import java.util.List;
import java.util.Map;

public final class Runewords {
    private Runewords() {
    }

    public record Runeword(String id, String displayName, List<String> effects) {
    }

    // ORDER MATTERS
    private static final Map<List<String>, Runeword> WORDS = Map.of(
            List.of("tir", "el"), new Runeword("steel", "Steel",
                    List.of("+20 Attack Damage", "+Speed I on hit (5s)")));

    /** Exact ordered match (sequence must be complete & exact). */
    public static Runeword matchExact(List<String> orderedRunes, int socketCount) {
        if (orderedRunes.size() != socketCount)
            return null; // require full completion
        return WORDS.get(orderedRunes);
    }
}
