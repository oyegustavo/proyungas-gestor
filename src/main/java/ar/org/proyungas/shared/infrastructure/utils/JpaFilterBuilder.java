package ar.org.proyungas.shared.infrastructure.utils;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JpaFilterBuilder {

    private final Map<String, String> translations =
        Collections.unmodifiableMap(
            Stream.of(
                new AbstractMap.SimpleEntry<>("actionNumber", "actionNumber"),
                new AbstractMap.SimpleEntry<>("propertyOwner", "propertyOwner"),
                new AbstractMap.SimpleEntry<>("derivativeStatus", "derivativeStatus"),
                new AbstractMap.SimpleEntry<>("applicant", "applicant.id")
            ).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );

    private final Map<String, JpaFormatter> formatters =
        Collections.unmodifiableMap(
            Stream.of(
                new AbstractMap.SimpleEntry<>("actionNumber", new JpaStringFormatter()),
                new AbstractMap.SimpleEntry<>("propertyOwner", new JpaStringFormatter()),
                new AbstractMap.SimpleEntry<>("derivativeStatus", new JpaStringFormatter()),
                new AbstractMap.SimpleEntry<>("applicant", new JpaIntegerFormatter())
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
