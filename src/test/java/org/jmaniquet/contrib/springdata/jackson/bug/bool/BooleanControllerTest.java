package org.jmaniquet.contrib.springdata.jackson.bug.bool;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.assertArg;
import static org.mockito.Mockito.verify;
import static org.springframework.http.MediaType.APPLICATION_JSON;

import java.util.function.Consumer;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

class BooleanControllerTest {

    @WebMvcTest(controllers = BooleanController.class)
    private static abstract class AbstractIntegerControllerTest<T extends BooleanDto> {

        @Autowired
        private MockMvcTester mvc;

        @MockitoBean
        protected BooleanService service;

        private String uri;
        private Class<T> expectedDtoClass;

        public AbstractIntegerControllerTest(String uri, Class<T> expectedDtoClass) {
            this.uri = uri;
            this.expectedDtoClass = expectedDtoClass;
        }

        @ParameterizedTest
        @ValueSource(strings = {
        		"""
        		{
        			"booleanPrimitive": true,
        			"booleanObject": true
        		}
        		""",
        		"""
        		{
        			"booleanPrimitive": "true",
        			"booleanObject": "true"
        		}
        		"""
        })
        void withNonDefaultValues(String json) {
            mvc.post()
                .uri(this.uri)
                .contentType(APPLICATION_JSON)
                .content(json)
                .exchange()
                .assertThat()
                .hasStatusOk();

            verify(service).doNothing(assertArg(
                    request -> assertThat(request).isInstanceOfSatisfying(expectedDtoClass, verifyNonDefaultValues()))
            );
        }

        private Consumer<T> verifyNonDefaultValues() {
            return dto -> assertSoftly(softly -> {
                softly.assertThat(dto.isBooleanPrimitive()).isTrue();
                softly.assertThat(dto.getBooleanObject()).isTrue();
            });
        }

        @ParameterizedTest
        @ValueSource(strings = {
        		"""
        		{
        			"booleanPrimitive": false,
        			"booleanObject": null
        		}
        		""",
        		"""
        		{
        			"booleanPrimitive": "false",
        			"booleanObject": "null"
        		}
        		"""
        })
        void withDefaultValues(String json) {
            mvc.post()
                .uri(this.uri)
                .contentType(APPLICATION_JSON)
                .content(json)
                .exchange()
                .assertThat()
                .hasStatusOk();

            verify(service).doNothing(assertArg(
                    request -> assertThat(request).isInstanceOfSatisfying(expectedDtoClass, verifyDefaultValues()))
            );
        }

        @Test
        void withJsonMissingProperties() {
            testWithMissingOrNullProperty("{}");
        }

        @Test
        void withJsonNullProperties() {
            testWithMissingOrNullProperty(
            		"""
            		{
            			"booleanPrimitive": null,
            			"booleanObject": null
            		}
            		""");
        }

        private void testWithMissingOrNullProperty(String content) {
            mvc.post()
                .uri("/boolean/no-lombok")
                .contentType(APPLICATION_JSON)
                .content(content)
                .exchange()
                .assertThat()
                .hasStatusOk();

            verify(service).doNothing(assertArg(verifyDefaultValues()));
        }

        private Consumer<T> verifyDefaultValues() {
            return dto -> assertSoftly(softly -> {
                softly.assertThat(dto.isBooleanPrimitive()).isFalse();
                softly.assertThat(dto.getBooleanObject()).isNull();
            });
        }
    }

    @Nested
    class NoLombokTest extends AbstractIntegerControllerTest<BooleanDtoWithoutLombok> {

        public NoLombokTest() {
            super("/boolean/no-lombok", BooleanDtoWithoutLombok.class);
        }
    }

    @Nested
    class WithLombokDataTest extends AbstractIntegerControllerTest<BooleanDtoWithLombokData> {

        public WithLombokDataTest() {
            super("/boolean/lombok/data-only", BooleanDtoWithLombokData.class);
        }
    }

    @Nested
    class WithLombokDataAndBuilderTest extends AbstractIntegerControllerTest<BooleanDtoWithLombokDataAndBuilder> {

        public WithLombokDataAndBuilderTest() {
            super("/boolean/lombok/data-and-builder", BooleanDtoWithLombokDataAndBuilder.class);
        }
    }
}
