package com.alwifaq.agency.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PropertyCriteriaTest {

    @Test
    void newPropertyCriteriaHasAllFiltersNullTest() {
        var propertyCriteria = new PropertyCriteria();
        assertThat(propertyCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void propertyCriteriaFluentMethodsCreatesFiltersTest() {
        var propertyCriteria = new PropertyCriteria();

        setAllFilters(propertyCriteria);

        assertThat(propertyCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void propertyCriteriaCopyCreatesNullFilterTest() {
        var propertyCriteria = new PropertyCriteria();
        var copy = propertyCriteria.copy();

        assertThat(propertyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(propertyCriteria)
        );
    }

    @Test
    void propertyCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var propertyCriteria = new PropertyCriteria();
        setAllFilters(propertyCriteria);

        var copy = propertyCriteria.copy();

        assertThat(propertyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(propertyCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var propertyCriteria = new PropertyCriteria();

        assertThat(propertyCriteria).hasToString("PropertyCriteria{}");
    }

    private static void setAllFilters(PropertyCriteria propertyCriteria) {
        propertyCriteria.id();
        propertyCriteria.reference();
        propertyCriteria.title();
        propertyCriteria.offerType();
        propertyCriteria.propertyType();
        propertyCriteria.price();
        propertyCriteria.area();
        propertyCriteria.bedroomCount();
        propertyCriteria.address();
        propertyCriteria.latitude();
        propertyCriteria.longitude();
        propertyCriteria.publicationStatus();
        propertyCriteria.availabilityStatus();
        propertyCriteria.featured();
        propertyCriteria.viewCount();
        propertyCriteria.createdAt();
        propertyCriteria.publishedAt();
        propertyCriteria.updatedAt();
        propertyCriteria.cityId();
        propertyCriteria.districtId();
        propertyCriteria.createdById();
        propertyCriteria.amenityId();
        propertyCriteria.distinct();
    }

    private static Condition<PropertyCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReference()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getOfferType()) &&
                condition.apply(criteria.getPropertyType()) &&
                condition.apply(criteria.getPrice()) &&
                condition.apply(criteria.getArea()) &&
                condition.apply(criteria.getBedroomCount()) &&
                condition.apply(criteria.getAddress()) &&
                condition.apply(criteria.getLatitude()) &&
                condition.apply(criteria.getLongitude()) &&
                condition.apply(criteria.getPublicationStatus()) &&
                condition.apply(criteria.getAvailabilityStatus()) &&
                condition.apply(criteria.getFeatured()) &&
                condition.apply(criteria.getViewCount()) &&
                condition.apply(criteria.getCreatedAt()) &&
                condition.apply(criteria.getPublishedAt()) &&
                condition.apply(criteria.getUpdatedAt()) &&
                condition.apply(criteria.getCityId()) &&
                condition.apply(criteria.getDistrictId()) &&
                condition.apply(criteria.getCreatedById()) &&
                condition.apply(criteria.getAmenityId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PropertyCriteria> copyFiltersAre(PropertyCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReference(), copy.getReference()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getOfferType(), copy.getOfferType()) &&
                condition.apply(criteria.getPropertyType(), copy.getPropertyType()) &&
                condition.apply(criteria.getPrice(), copy.getPrice()) &&
                condition.apply(criteria.getArea(), copy.getArea()) &&
                condition.apply(criteria.getBedroomCount(), copy.getBedroomCount()) &&
                condition.apply(criteria.getAddress(), copy.getAddress()) &&
                condition.apply(criteria.getLatitude(), copy.getLatitude()) &&
                condition.apply(criteria.getLongitude(), copy.getLongitude()) &&
                condition.apply(criteria.getPublicationStatus(), copy.getPublicationStatus()) &&
                condition.apply(criteria.getAvailabilityStatus(), copy.getAvailabilityStatus()) &&
                condition.apply(criteria.getFeatured(), copy.getFeatured()) &&
                condition.apply(criteria.getViewCount(), copy.getViewCount()) &&
                condition.apply(criteria.getCreatedAt(), copy.getCreatedAt()) &&
                condition.apply(criteria.getPublishedAt(), copy.getPublishedAt()) &&
                condition.apply(criteria.getUpdatedAt(), copy.getUpdatedAt()) &&
                condition.apply(criteria.getCityId(), copy.getCityId()) &&
                condition.apply(criteria.getDistrictId(), copy.getDistrictId()) &&
                condition.apply(criteria.getCreatedById(), copy.getCreatedById()) &&
                condition.apply(criteria.getAmenityId(), copy.getAmenityId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
