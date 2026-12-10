package com.alwifaq.agency.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class InquiryCriteriaTest {

    @Test
    void newInquiryCriteriaHasAllFiltersNullTest() {
        var inquiryCriteria = new InquiryCriteria();
        assertThat(inquiryCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void inquiryCriteriaFluentMethodsCreatesFiltersTest() {
        var inquiryCriteria = new InquiryCriteria();

        setAllFilters(inquiryCriteria);

        assertThat(inquiryCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void inquiryCriteriaCopyCreatesNullFilterTest() {
        var inquiryCriteria = new InquiryCriteria();
        var copy = inquiryCriteria.copy();

        assertThat(inquiryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(inquiryCriteria)
        );
    }

    @Test
    void inquiryCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var inquiryCriteria = new InquiryCriteria();
        setAllFilters(inquiryCriteria);

        var copy = inquiryCriteria.copy();

        assertThat(inquiryCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(inquiryCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var inquiryCriteria = new InquiryCriteria();

        assertThat(inquiryCriteria).hasToString("InquiryCriteria{}");
    }

    private static void setAllFilters(InquiryCriteria inquiryCriteria) {
        inquiryCriteria.id();
        inquiryCriteria.source();
        inquiryCriteria.status();
        inquiryCriteria.createdAt();
        inquiryCriteria.clientId();
        inquiryCriteria.propertyId();
        inquiryCriteria.enteredById();
        inquiryCriteria.processedById();
        inquiryCriteria.distinct();
    }

    private static Condition<InquiryCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSource()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedAt()) &&
                condition.apply(criteria.getClientId()) &&
                condition.apply(criteria.getPropertyId()) &&
                condition.apply(criteria.getEnteredById()) &&
                condition.apply(criteria.getProcessedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<InquiryCriteria> copyFiltersAre(InquiryCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSource(), copy.getSource()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedAt(), copy.getCreatedAt()) &&
                condition.apply(criteria.getClientId(), copy.getClientId()) &&
                condition.apply(criteria.getPropertyId(), copy.getPropertyId()) &&
                condition.apply(criteria.getEnteredById(), copy.getEnteredById()) &&
                condition.apply(criteria.getProcessedById(), copy.getProcessedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
