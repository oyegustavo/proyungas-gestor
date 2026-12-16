package ar.org.proyungas.shared.infrastructure.utils;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JpaTechnicalEvaluationFilterBuilder {

    private final Map<String, String> translations =
        Collections.unmodifiableMap(
            Stream.of(
                new AbstractMap.SimpleEntry<>("technician", "technician"),
                new AbstractMap.SimpleEntry<>("result", "result")
            ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );

    private final Map<String, JpaFormatter> formatters =
        Collections.unmodifiableMap(
            Stream.of(
                new AbstractMap.SimpleEntry<>("technician", new JpaStringFormatter()),
                new AbstractMap.SimpleEntry<>("result", new JpaStringFormatter())
            ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );

    // ✅ Register the domain filter classes explicitly
    private final Map<Class<? extends Filter>, JpaFilter> jpaFilterFactory =
        Collections.unmodifiableMap(
            Stream.of(
                new AbstractMap.SimpleEntry<>(EqualsFilter.class, new JpaEqualsFilter()),
                new AbstractMap.SimpleEntry<>(ContainsFilter.class, new JpaContainsFilter())
            ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );

    public JpaFilter build(Filter filter) {
        JpaFilter jpaFilter = jpaFilterFactory.get(filter.getClass());
        if (jpaFilter == null) {
            throw new IllegalArgumentException("No JpaFilter registered for " + filter.getClass().getName());
        }
        return jpaFilter.fromDomain(filter)
                        .formatValues(formatters)
                        .translateField(translations);
    }
}
