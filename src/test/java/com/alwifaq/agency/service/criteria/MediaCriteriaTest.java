package com.alwifaq.agency.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MediaCriteriaTest {

    @Test
    void newMediaCriteriaHasAllFiltersNullTest() {
        var mediaCriteria = new MediaCriteria();
        assertThat(mediaCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void mediaCriteriaFluentMethodsCreatesFiltersTest() {
        var mediaCriteria = new MediaCriteria();

        setAllFilters(mediaCriteria);

        assertThat(mediaCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void mediaCriteriaCopyCreatesNullFilterTest() {
        var mediaCriteria = new MediaCriteria();
        var copy = mediaCriteria.copy();

        assertThat(mediaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(mediaCriteria)
        );
    }

    @Test
    void mediaCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var mediaCriteria = new MediaCriteria();
        setAllFilters(mediaCriteria);

        var copy = mediaCriteria.copy();

        assertThat(mediaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(mediaCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var mediaCriteria = new MediaCriteria();

        assertThat(mediaCriteria).hasToString("MediaCriteria{}");
    }

    private static void setAllFilters(MediaCriteria mediaCriteria) {
        mediaCriteria.id();
        mediaCriteria.type();
        mediaCriteria.url();
        mediaCriteria.thumbnailUrl();
        mediaCriteria.displayOrder();
        mediaCriteria.isPrimary();
        mediaCriteria.durationSeconds();
        mediaCriteria.sizeBytes();
        mediaCriteria.propertyId();
        mediaCriteria.distinct();
    }

    private static Condition<MediaCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getType()) &&
                condition.apply(criteria.getUrl()) &&
                condition.apply(criteria.getThumbnailUrl()) &&
                condition.apply(criteria.getDisplayOrder()) &&
                condition.apply(criteria.getIsPrimary()) &&
                condition.apply(criteria.getDurationSeconds()) &&
                condition.apply(criteria.getSizeBytes()) &&
                condition.apply(criteria.getPropertyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MediaCriteria> copyFiltersAre(MediaCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getType(), copy.getType()) &&
                condition.apply(criteria.getUrl(), copy.getUrl()) &&
                condition.apply(criteria.getThumbnailUrl(), copy.getThumbnailUrl()) &&
                condition.apply(criteria.getDisplayOrder(), copy.getDisplayOrder()) &&
                condition.apply(criteria.getIsPrimary(), copy.getIsPrimary()) &&
                condition.apply(criteria.getDurationSeconds(), copy.getDurationSeconds()) &&
                condition.apply(criteria.getSizeBytes(), copy.getSizeBytes()) &&
                condition.apply(criteria.getPropertyId(), copy.getPropertyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
