package org.jmaniquet.contrib.springdata.jackson.bug.integer;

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

class IntegerControllerTest {

    @WebMvcTest(controllers = IntegerController.class)
    private static abstract class AbstractIntegerControllerTest<T extends IntegerDto> {

        @Autowired
        private MockMvcTester mvc;

        @MockitoBean
        protected IntegerService service;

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
        			"intPrimitive": 1,
        			"intObject": 1
        		}
        		""",
        		"""
        		{
        			"intPrimitive": "1",
        			"intObject": "1"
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
                softly.assertThat(dto.getIntPrimitive()).isEqualTo(1);
                softly.assertThat(dto.getIntObject()).isEqualTo(1);
            });
        }

        @ParameterizedTest
        @ValueSource(strings = {
        		"""
        		{
        			"intPrimitive": 0,
        			"intObject": null
        		}
        		""",
        		"""
        		{
        			"intPrimitive": "0",
        			"intObject": "null"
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
            			"intPrimitive": null,
            			"intObject": null
            		}
            		""");
        }

        private void testWithMissingOrNullProperty(String content) {
            mvc.post()
                .uri("/integer/no-lombok")
                .contentType(APPLICATION_JSON)
                .content(content)
                .exchange()
                .assertThat()
                .hasStatusOk();

            verify(service).doNothing(assertArg(verifyDefaultValues()));
        }

        private Consumer<T> verifyDefaultValues() {
            return dto -> assertSoftly(softly -> {
                softly.assertThat(dto.getIntPrimitive()).isEqualTo(0);
                softly.assertThat(dto.getIntObject()).isNull();
            });
        }
    }

    @Nested
    class NoLombokTest extends AbstractIntegerControllerTest<IntegerDtoWithoutLombok> {

        public NoLombokTest() {
            super("/integer/no-lombok", IntegerDtoWithoutLombok.class);
        }
    }

    @Nested
    class WithLombokDataTest extends AbstractIntegerControllerTest<IntegerDtoWithLombokData> {

        public WithLombokDataTest() {
            super("/integer/lombok/data-only", IntegerDtoWithLombokData.class);
        }
    }

    @Nested
    class WithLombokDataAndBuilderTest extends AbstractIntegerControllerTest<IntegerDtoWithLombokDataAndBuilder> {

        public WithLombokDataAndBuilderTest() {
            super("/integer/lombok/data-and-builder", IntegerDtoWithLombokDataAndBuilder.class);
        }
    }
}
